# Incognito

A lightweight **Paper 26.4.1** plugin that keeps who is online on your server private.

## Features

Every feature is enabled by default and can be turned on or off individually in `config.yml`:

- **Hidden Server List Count** — Always shows `0` players online in the multiplayer server list.
- **Hidden Server List Hover** — Removes player names from the hover tooltip in the multiplayer server list.
- **Hidden Tab List** — Keeps the in-game Tab menu self-only so players cannot see who else is online.
- **Silent Join & Leave** — Hides join and leave messages from in-game chat.
- **Clean Server Console** — Hides player login, join, leave, and disconnect lines from the server console and logs.
- **Intercepted `/list` Commands** — Makes `/list` (and player-name tab-completions) report `0` players online.
- **Masked Kill Messages** — If a killer is invisible or wearing a mob head (skeleton, wither skeleton, zombie, creeper, piglin, or dragon), the death message says `<player> was slain` instead of revealing who killed them.
- **Masked Victim Messages** — If the dying player is invisible or wearing a mob head, their name is replaced with `Someone` (e.g. `Someone fell from a high place`, `Someone was killed by <killer>`, or `Someone was slain` if both are masked).

## Installation

1. Build the plugin JAR with Gradle (`gradle build`) and grab the `.jar` from `build/libs/`.
2. Drop the `.jar` into your server's `plugins/` folder.
3. Start or restart your Paper `26.4.1` server. A default `plugins/Incognito/config.yml` will be created automatically.

## Commands & Permissions

| Command | Description | Permission |
| :--- | :--- | :--- |
| `/incognito reload` | Reloads `config.yml` without restarting the server. | `incognito.admin` (default: OP) |

## Configuration (`config.yml`)

```yaml
hide-player-count-in-server-list: true
hide-player-names-in-server-list-hover: true
hide-tab-list: true
disable-join-messages: true
disable-leave-messages: true
hide-player-list-from-console-logging: true
block-list-commands: true
suppress-death-message-if-killer-invisible-or-disguised: true
anonymize-death-message-if-victim-invisible-or-disguised: true
```

## License

This project is licensed under the [GNU General Public License v3.0](LICENSE).
