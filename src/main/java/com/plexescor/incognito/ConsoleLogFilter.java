package com.plexescor.incognito;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.Logger;
import org.apache.logging.log4j.core.filter.AbstractFilter;
import org.apache.logging.log4j.message.Message;

import java.util.regex.Pattern;

public final class ConsoleLogFilter extends AbstractFilter {

    private static final Pattern JOIN_LEAVE_PATTERN = Pattern.compile(
        ".*(UUID of player .* is |logged in with entity id|joined the game|left the game|lost connection:|Disconnecting ).*"
    );

    private final IncognitoConfig config;

    public ConsoleLogFilter(IncognitoConfig config) {
        this.config = config;
    }

    @Override
    public Result filter(LogEvent event) {
        return check(event.getMessage().getFormattedMessage());
    }

    @Override
    public Result filter(Logger logger, Level level, Marker marker, Message msg, Throwable t) {
        return check(msg.getFormattedMessage());
    }

    @Override
    public Result filter(Logger logger, Level level, Marker marker, String msg, Object... params) {
        return check(msg);
    }

    private Result check(String message) {
        if (!config.hidePlayerListFromConsoleLogging()) {
            return Result.NEUTRAL;
        }
        if (message != null && JOIN_LEAVE_PATTERN.matcher(message).matches()) {
            return Result.DENY;
        }
        return Result.NEUTRAL;
    }
}
