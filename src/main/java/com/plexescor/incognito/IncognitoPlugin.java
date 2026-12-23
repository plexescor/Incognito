package com.plexescor.incognito;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.LoggerContext;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class IncognitoPlugin extends JavaPlugin {

    private IncognitoConfig incognitoConfig;
    private ConsoleLogFilter logFilter;
    private StealthListener stealthListener;

    @Override
    public void onLoad() {
        incognitoConfig = new IncognitoConfig(this);
        incognitoConfig.reload();

        logFilter = new ConsoleLogFilter(incognitoConfig);
        logFilter.start();

        LoggerContext ctx = (LoggerContext) LogManager.getContext(false);
        ctx.getConfiguration().getRootLogger().addFilter(logFilter);
        ctx.updateLoggers();
    }

    @Override
    public void onEnable() {
        stealthListener = new StealthListener(incognitoConfig);
        PluginManager pm = Bukkit.getPluginManager();
        pm.registerEvents(stealthListener, this);
        pm.registerEvents(new CommandBlocker(incognitoConfig), this);
        pm.registerEvents(new DeathMessageListener(incognitoConfig), this);

        PluginCommand cmd = getCommand("incognito");
        if (cmd != null) {
            IncognitoCommand executor = new IncognitoCommand(incognitoConfig, stealthListener);
            cmd.setExecutor(executor);
            cmd.setTabCompleter(executor);
        }

        stealthListener.syncTabListForAllOnline();
    }

    @Override
    public void onDisable() {
        if (logFilter != null) {
            LoggerContext ctx = (LoggerContext) LogManager.getContext(false);
            if (ctx != null) {
                ctx.getConfiguration().getRootLogger().removeFilter(logFilter);
                logFilter.stop();
                ctx.updateLoggers();
            }
        }
    }
}
