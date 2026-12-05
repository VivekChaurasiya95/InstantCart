package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;
import org.slf4j.event.EventRecordingLogger;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractLogger implements org.slf4j.b, Serializable {
    private static final long serialVersionUID = -2529255052481744503L;

    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    @Override // org.slf4j.b
    public final void b(String str, Object... objArr) {
        Throwable th;
        Level level = Level.DEBUG;
        if (objArr.length == 0) {
            th = null;
        } else {
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                th = (Throwable) obj;
            } else {
                th = null;
            }
        }
        if (th == null) {
            g(level, objArr);
            return;
        }
        if (objArr.length == 0) {
            defpackage.e.f("non-sensical empty or null argument array");
            return;
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        if (length > 0) {
            System.arraycopy(objArr, 0, objArr2, 0, length);
        }
        g(level, objArr2);
    }

    @Override // org.slf4j.b
    public final void c(Object obj, String str, Object obj2) {
        Level level = Level.DEBUG;
        if (obj2 instanceof Throwable) {
            g(level, new Object[]{obj});
        } else {
            g(level, new Object[]{obj, obj2});
        }
    }

    @Override // org.slf4j.b
    public final void d(String str, Throwable th) {
        g(Level.DEBUG, null);
    }

    @Override // org.slf4j.b
    public final void debug(String str) {
        g(Level.DEBUG, null);
    }

    @Override // org.slf4j.b
    public final void e(String str) {
        g(Level.TRACE, null);
    }

    @Override // org.slf4j.b
    public final void f(Object obj, String str) {
        g(Level.DEBUG, new Object[]{obj});
    }

    public abstract void g(Level level, Object[] objArr);

    public Object readResolve() throws ObjectStreamException {
        return org.slf4j.d.c(((EventRecordingLogger) this).f90817a);
    }

    @Override // org.slf4j.b
    public final void warn(String str) {
        g(Level.WARN, null);
    }
}
