/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Target(value={ElementType.METHOD})
@Retention(value=RetentionPolicy.RUNTIME)
public @interface 3T {
    public int 8() default 2;
}

