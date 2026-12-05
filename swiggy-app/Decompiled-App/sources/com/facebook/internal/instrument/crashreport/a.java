package com.facebook.internal.instrument.crashreport;

import coil3.network.g;
import com.facebook.internal.instrument.InstrumentData$Type;
import com.payu.otpparser.d;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Thread.UncaughtExceptionHandler {
    public static final in.swiggy.android.discovery.sheets.a b = new in.swiggy.android.discovery.sheets.a(22);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f16294c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f16295a;

    public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f16295a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        thread.getClass();
        th.getClass();
        Throwable th2 = null;
        loop0: for (Throwable cause = th; cause != null && cause != th2; cause = cause.getCause()) {
            StackTraceElement[] stackTrace = cause.getStackTrace();
            stackTrace.getClass();
            for (StackTraceElement stackTraceElement : stackTrace) {
                stackTraceElement.getClass();
                if (coil3.svg.internal.a.F(stackTraceElement)) {
                    d.E(th);
                    g.t(th, InstrumentData$Type.CrashReport).b();
                    break loop0;
                }
            }
            th2 = cause;
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f16295a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
