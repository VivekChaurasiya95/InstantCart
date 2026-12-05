package org.slf4j.helpers;

/* JADX INFO: loaded from: classes8.dex */
public class NOPLogger extends NamedLoggerBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NOPLogger f90821a = new NOPLogger();
    private static final long serialVersionUID = -517220405410904473L;

    @Override // org.slf4j.b
    public final void b(String str, Object... objArr) {
    }

    @Override // org.slf4j.b
    public final void d(String str, Throwable th) {
    }

    @Override // org.slf4j.b
    public final void debug(String str) {
    }

    @Override // org.slf4j.b
    public final void e(String str) {
    }

    @Override // org.slf4j.b
    public final String getName() {
        return "NOP";
    }

    @Override // org.slf4j.b
    public final boolean isDebugEnabled() {
        return false;
    }

    @Override // org.slf4j.b
    public final boolean isErrorEnabled() {
        return false;
    }

    @Override // org.slf4j.b
    public final boolean isInfoEnabled() {
        return false;
    }

    @Override // org.slf4j.b
    public final boolean isTraceEnabled() {
        return false;
    }

    @Override // org.slf4j.b
    public final boolean isWarnEnabled() {
        return false;
    }

    @Override // org.slf4j.b
    public final void warn(String str) {
    }

    @Override // org.slf4j.b
    public final void f(Object obj, String str) {
    }

    @Override // org.slf4j.b
    public final void c(Object obj, String str, Object obj2) {
    }
}
