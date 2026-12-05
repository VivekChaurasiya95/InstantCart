package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class GlideException extends Exception {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final StackTraceElement[] f15139f = new StackTraceElement[0];
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f15140a;
    public com.bumptech.glide.load.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DataSource f15141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Class f15142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15143e;

    public GlideException(String str, List list) {
        this.f15143e = str;
        setStackTrace(f15139f);
        this.f15140a = list;
    }

    public static void a(Throwable th, ArrayList arrayList) {
        if (!(th instanceof GlideException)) {
            arrayList.add(th);
            return;
        }
        Iterator it = ((GlideException) th).f15140a.iterator();
        while (it.hasNext()) {
            a((Throwable) it.next(), arrayList);
        }
    }

    public static void b(List list, y yVar) throws IOException {
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            yVar.append("Cause (");
            int i3 = i2 + 1;
            yVar.append(String.valueOf(i3));
            yVar.append(" of ");
            yVar.append(String.valueOf(size));
            yVar.append("): ");
            Throwable th = (Throwable) list.get(i2);
            if (th instanceof GlideException) {
                ((GlideException) th).f(yVar);
            } else {
                c(th, yVar);
            }
            i2 = i3;
        }
    }

    public static void c(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(ComposeSessionReplayConstants.Formats.COLON_SPACE).append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            kotlinx.io.a.n(th);
        }
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        return arrayList;
    }

    public final void e() {
        ArrayList arrayListD = d();
        int size = arrayListD.size();
        int i2 = 0;
        while (i2 < size) {
            StringBuilder sb = new StringBuilder("Root cause (");
            int i3 = i2 + 1;
            sb.append(i3);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            LogInstrumentation.i("Glide", sb.toString(), (Throwable) arrayListD.get(i2));
            i2 = i3;
        }
    }

    public final void f(Appendable appendable) {
        c(this, appendable);
        try {
            b(this.f15140a, new y(appendable));
        } catch (IOException e2) {
            kotlinx.io.a.n(e2);
        }
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f15143e);
        sb.append(this.f15142d != null ? ", " + this.f15142d : "");
        sb.append(this.f15141c != null ? ", " + this.f15141c : "");
        sb.append(this.b != null ? ", " + this.b : "");
        ArrayList<Throwable> arrayListD = d();
        if (arrayListD.isEmpty()) {
            return sb.toString();
        }
        if (arrayListD.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(arrayListD.size());
            sb.append(" root causes:");
        }
        for (Throwable th : arrayListD) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        f(System.err);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        f(printStream);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        f(printWriter);
    }

    public GlideException(String str) {
        this(str, Collections.EMPTY_LIST);
    }
}
