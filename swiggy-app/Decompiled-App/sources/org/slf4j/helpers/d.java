package org.slf4j.helpers;

import java.lang.reflect.Method;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.event.EventRecordingLogger;
import org.slf4j.event.Level;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements org.slf4j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f90824a;
    public volatile org.slf4j.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f90825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Method f90826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EventRecordingLogger f90827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Queue f90828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f90829g;

    public d(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z) {
        this.f90824a = str;
        this.f90828f = linkedBlockingQueue;
        this.f90829g = z;
    }

    @Override // org.slf4j.b
    public final boolean a(Level level) {
        return g().a(level);
    }

    @Override // org.slf4j.b
    public final void b(String str, Object... objArr) {
        g().b(str, objArr);
    }

    @Override // org.slf4j.b
    public final void c(Object obj, String str, Object obj2) {
        g().c(obj, str, obj2);
    }

    @Override // org.slf4j.b
    public final void d(String str, Throwable th) {
        g().d(str, th);
    }

    @Override // org.slf4j.b
    public final void debug(String str) {
        g().debug(str);
    }

    @Override // org.slf4j.b
    public final void e(String str) {
        g().e(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && d.class == obj.getClass() && this.f90824a.equals(((d) obj).f90824a);
    }

    @Override // org.slf4j.b
    public final void f(Object obj, String str) {
        g().f(obj, str);
    }

    public final org.slf4j.b g() {
        if (this.b != null) {
            return this.b;
        }
        if (this.f90829g) {
            return NOPLogger.f90821a;
        }
        if (this.f90827e == null) {
            Queue queue = this.f90828f;
            EventRecordingLogger eventRecordingLogger = new EventRecordingLogger();
            eventRecordingLogger.b = this;
            eventRecordingLogger.f90817a = this.f90824a;
            eventRecordingLogger.f90818c = queue;
            this.f90827e = eventRecordingLogger;
        }
        return this.f90827e;
    }

    @Override // org.slf4j.b
    public final String getName() {
        return this.f90824a;
    }

    public final boolean h() {
        Boolean bool = this.f90825c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f90826d = this.b.getClass().getMethod("log", org.slf4j.event.a.class);
            this.f90825c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f90825c = Boolean.FALSE;
        }
        return this.f90825c.booleanValue();
    }

    public final int hashCode() {
        return this.f90824a.hashCode();
    }

    @Override // org.slf4j.b
    public final boolean isDebugEnabled() {
        return g().isDebugEnabled();
    }

    @Override // org.slf4j.b
    public final boolean isErrorEnabled() {
        return g().isErrorEnabled();
    }

    @Override // org.slf4j.b
    public final boolean isInfoEnabled() {
        return g().isInfoEnabled();
    }

    @Override // org.slf4j.b
    public final boolean isTraceEnabled() {
        return g().isTraceEnabled();
    }

    @Override // org.slf4j.b
    public final boolean isWarnEnabled() {
        return g().isWarnEnabled();
    }

    @Override // org.slf4j.b
    public final void warn(String str) {
        g().warn(str);
    }
}
