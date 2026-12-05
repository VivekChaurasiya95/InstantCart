package org.slf4j;

import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    default boolean a(Level level) {
        int i2 = level.toInt();
        if (i2 == 0) {
            return isTraceEnabled();
        }
        if (i2 == 10) {
            return isDebugEnabled();
        }
        if (i2 == 20) {
            return isInfoEnabled();
        }
        if (i2 == 30) {
            return isWarnEnabled();
        }
        if (i2 == 40) {
            return isErrorEnabled();
        }
        kotlinx.io.a.h(level, "Level [", "] not recognized.");
        return false;
    }

    void b(String str, Object... objArr);

    void c(Object obj, String str, Object obj2);

    void d(String str, Throwable th);

    void debug(String str);

    void e(String str);

    void f(Object obj, String str);

    String getName();

    boolean isDebugEnabled();

    boolean isErrorEnabled();

    boolean isInfoEnabled();

    boolean isTraceEnabled();

    boolean isWarnEnabled();

    void warn(String str);
}
