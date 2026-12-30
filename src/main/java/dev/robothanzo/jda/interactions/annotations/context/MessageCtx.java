package dev.robothanzo.jda.interactions.annotations.context;

import net.dv8tion.jda.api.Permission;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Method annotated with this annotation will be registered as a message context menu application command at startup
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface MessageCtx {
    /**
     * The name of the command.
     * Defaults to the method name.
     */
    String value() default "";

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
