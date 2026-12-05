package com.google.android.gms.analytics;

import android.content.Context;
import com.google.android.gms.internal.gtm.zzbx;
import com.google.android.gms.internal.gtm.zzfc;
import com.google.android.gms.internal.gtm.zzfu;
import defpackage.w;
import in.juspay.hyperutil.constants.LogLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f20278a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f20279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.lottie.network.d f20280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f20281e;

    public a(e eVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Context context) {
        if (context == null) {
            com.google.gson.internal.c.s("context cannot be null");
            throw null;
        }
        this.f20278a = uncaughtExceptionHandler;
        this.b = eVar;
        this.f20280d = new com.airbnb.lottie.network.d(context, new ArrayList());
        this.f20279c = context.getApplicationContext();
        zzfc.zzd("ExceptionReporter created, original handler is ".concat(uncaughtExceptionHandler == null ? "null" : uncaughtExceptionHandler.getClass().getName()));
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) throws Throwable {
        String string;
        int length;
        int length2;
        com.airbnb.lottie.network.d dVar = this.f20280d;
        if (dVar != null) {
            StackTraceElement stackTraceElement = null;
            String name = thread != null ? thread.getName() : null;
            Throwable cause = th;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            Throwable cause2 = th;
            while (cause2.getCause() != null) {
                cause2 = cause2.getCause();
            }
            StackTraceElement[] stackTrace = cause2.getStackTrace();
            if (stackTrace != null && (length2 = stackTrace.length) != 0) {
                int i2 = 0;
                loop2: while (true) {
                    if (i2 >= length2) {
                        stackTraceElement = stackTrace[0];
                        break;
                    }
                    StackTraceElement stackTraceElement2 = stackTrace[i2];
                    String className = stackTraceElement2.getClassName();
                    Iterator it = ((TreeSet) dVar.b).iterator();
                    while (it.hasNext()) {
                        if (className.startsWith((String) it.next())) {
                            stackTraceElement = stackTraceElement2;
                            break loop2;
                        }
                    }
                    i2++;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(cause.getClass().getSimpleName());
            if (stackTraceElement != null) {
                String[] strArrSplit = stackTraceElement.getClassName().split("\\.");
                String str = (strArrSplit == null || (length = strArrSplit.length) <= 0) ? "unknown" : strArrSplit[length - 1];
                String methodName = stackTraceElement.getMethodName();
                int lineNumber = stackTraceElement.getLineNumber();
                StringBuilder sbW = w.w(" (@", str, ":", methodName, ":");
                sbW.append(lineNumber);
                sbW.append(")");
                sb.append(sbW.toString());
            }
            if (name != null) {
                sb.append(" {" + name + "}");
            }
            string = sb.toString();
        } else {
            string = "UncaughtException";
        }
        zzfc.zzd("Reporting uncaught exception: ".concat(string));
        c cVar = new c(false);
        cVar.b("&t", LogLevel.EXCEPTION);
        cVar.b("&exd", string);
        cVar.b("&exf", zzfu.zzc(true));
        this.b.d(cVar.a());
        if (this.f20281e == null) {
            this.f20281e = b.o(this.f20279c);
        }
        b bVar = this.f20281e;
        bVar.n();
        ((zzbx) bVar.f899f).zzf().zzn();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f20278a;
        if (uncaughtExceptionHandler != null) {
            zzfc.zzd("Passing exception to the original handler");
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
