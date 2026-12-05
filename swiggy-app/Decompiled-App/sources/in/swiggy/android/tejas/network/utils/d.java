package in.swiggy.android.tejas.network.utils;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface d {
    long delayMs() default 500;

    long maxDelayMs() default 5000;

    int maxRetries() default 3;
}
