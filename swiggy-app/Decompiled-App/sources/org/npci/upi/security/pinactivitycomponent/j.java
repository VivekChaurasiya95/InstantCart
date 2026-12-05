package org.npci.upi.security.pinactivitycomponent;

import android.os.Process;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public class j implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f90688a = "\n";

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        LogInstrumentation.e("Exception!!!", "************ LOCATION OF ERROR ************\n\nNPCI Common Library" + this.f90688a + "\n************ CAUSE OF ERROR ************\n\n" + stringWriter.toString() + this.f90688a);
        Process.killProcess(Process.myPid());
    }
}
