# JDAInteractions

JDAInteractions is a library aiming to simplify the process of creating interactions for the popular Discord API wrapper
JDA.

### Download

[![](https://jitpack.io/v/RobotHanzo/JDAInteractions.svg)](https://jitpack.io/#RobotHanzo/JDAInteractions)
```groovy
repositories {
    mavenCentral()
    maven("https://jitpack.io/")
}

dependencies {
    implementation("net.dv8tion:JDA:${jdaVersion}") // You should include your own copy of JDA
    implementation("com.github.robothanzo:JDAInteractions:${jdaInteractionsVersion}")
}
```

### Permissions and server-only commands

`@Command`, `@UserCtx` and `@MessageCtx` accept `defaultPermissions` and `guildOnly`:

```java
@Command(description = "Server settings", defaultPermissions = Permission.MANAGE_SERVER, guildOnly = true)
public class Settings {
    @Subcommand(description = "Show the settings")
    public void show(SlashCommandInteractionEvent event) { /* ... */ }
}
```

Default permissions apply to a whole command, including all of its subcommands. They are only defaults: server admins
can override them, so keep a permission check in the handler if access must not be widened.

### Examples

Refer to the example folder for more information.

### Dependencies

[JDA](https://github.com/DV8FromTheWorld/JDA) by [DV8FromTheWorld](https://github.com/DV8FromTheWorld)

[Reflections](https://github.com/ronmamo/reflections) by [ronmamo](https://github.com/ronmamo)

[Lombok](https://projectlombok.org/) by lombok team