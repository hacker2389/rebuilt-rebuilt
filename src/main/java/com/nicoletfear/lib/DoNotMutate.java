package com.nicoletfear.lib;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Tells Pitest not to modify this method during mutation testing. Useful to make sure methods like
 * {@link AutoCloseable#close()} stay as written to avoid memory leaks.
 */
@Retention(RetentionPolicy.CLASS)
@Target(ElementType.METHOD)
public @interface DoNotMutate {}
