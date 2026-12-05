package qwsnv;

import androidx.annotation.NonNull;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public final class chmha implements jmjou.rmqfk, jmjou {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public ThreadPoolExecutor f90876cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou.jmjou f90877irjuc;

    public static class irjuc implements jmjou.rmqfk {

        /* JADX INFO: renamed from: chmha, reason: collision with root package name */
        public boolean f90878chmha;

        /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
        public String f90879cqqlq;

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public int f90880irjuc;

        @Override // jmjou.rmqfk
        public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        }

        @Override // jmjou.rmqfk
        public final boolean isCachingAllowed() {
            return false;
        }
    }

    @Override // jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        this.f90877irjuc = jmjouVar;
        this.f90876cqqlq = ((krrvc.jmbjl) jmjouVar.irjuc(krrvc.jmbjl.class)).f88732irjuc;
    }

    @Override // qwsnv.jmjou
    public final void irjuc(String str, Map map, String str2, @NonNull qwsnv qwsnvVar) {
        AsyncTaskInstrumentation.executeOnExecutor(new cqqlq(this, str, true, false, map, str2, qwsnvVar), this.f90876cqqlq, new Void[0]);
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return true;
    }
}
