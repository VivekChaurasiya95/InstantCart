package in.swiggy.swiggylytics.core.impl;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.swiggylytics.core.interfaces.ILogger;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class DefaultLogger implements ILogger {
    @Override // in.swiggy.swiggylytics.core.interfaces.ILogger
    public final void a(String str, Exception exc) {
        LogInstrumentation.e("DefaultLogger", str, exc);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.ILogger
    public final void b(Throwable th) {
        LogInstrumentation.e("DefaultLogger", Thread.currentThread().getName(), th);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.ILogger
    public final void d(String str, String str2) {
        LogInstrumentation.d(str, str2);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.ILogger
    public final void e(String str, String str2) {
        LogInstrumentation.e(str, str2);
    }
}
