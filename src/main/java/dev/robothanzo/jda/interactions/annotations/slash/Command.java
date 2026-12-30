package dev.robothanzo.jda.interactions.annotations.slash;

import net.dv8tion.jda.api.Permission;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Class annotated with this annotation will be registered as a command group at startup
 * Method annotated with this annotation will be registered as a subcommand at startup
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface Command {
    /**
     * The name of the command (group)
     * Defaults to the lowercase method (class) name
     */
    String value() default "";

    /**
     * The description of the command (group)
     * Defaults to the name of the command (group).
     */
    String description() default "";

    /**
     * Permissions a member needs to see and use the command by default. Server admins can override this in their
     * integration settings. Leaving it empty lets everyone use the command.
     * <br>
     * Discord sets this per command, not per subcommand.
     */
    Permission[] defaultPermissions() default {};

    /**
     * Whether the command can only be used inside servers, and not in direct messages.
     */
    boolean guildOnly() default false;
}
