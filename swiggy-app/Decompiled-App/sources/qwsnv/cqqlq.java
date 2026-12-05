package qwsnv;

import android.os.AsyncTask;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.newrelic.agent.android.util.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public final class cqqlq extends AsyncTask implements TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public final /* synthetic */ boolean f90881chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public final /* synthetic */ boolean f90882cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final /* synthetic */ String f90883irjuc;

    /* JADX INFO: renamed from: jmbjl, reason: collision with root package name */
    public final /* synthetic */ qwsnv f90884jmbjl;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public final /* synthetic */ Map f90885jmjou;

    /* JADX INFO: renamed from: qwsnv, reason: collision with root package name */
    public final /* synthetic */ chmha f90886qwsnv;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public final /* synthetic */ String f90887rmqfk;

    public cqqlq(chmha chmhaVar, String str, boolean z, boolean z2, Map map, String str2, qwsnv qwsnvVar) {
        this.f90886qwsnv = chmhaVar;
        this.f90883irjuc = str;
        this.f90882cqqlq = z;
        this.f90881chmha = z2;
        this.f90885jmjou = map;
        this.f90887rmqfk = str2;
        this.f90884jmbjl = qwsnvVar;
    }

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "cqqlq#doInBackground", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "cqqlq#doInBackground", null);
        }
        chmha chmhaVar = this.f90886qwsnv;
        String str = this.f90883irjuc;
        boolean z = this.f90882cqqlq;
        boolean z2 = this.f90881chmha;
        Object map = this.f90885jmjou;
        String str2 = this.f90887rmqfk;
        jmjou.jmjou jmjouVar = chmhaVar.f90877irjuc;
        if (map == null) {
            jmjouVar.getClass();
            map = new HashMap();
        }
        jmjou.jmjou.chmha chmhaVar2 = (jmjou.jmjou.chmha) jmjouVar.irjuc(jmjou.jmjou.chmha.class);
        chmhaVar2.put(PaymentConstants.URL, str);
        chmhaVar2.put("isPost", Boolean.valueOf(z));
        chmhaVar2.put("useCache", Boolean.valueOf(z2));
        chmhaVar2.put("defaultCache", Boolean.FALSE);
        chmhaVar2.put("headers", map);
        chmhaVar2.put(Constants.SessionReplay.OFFLINE_KEY_BODY, str2);
        chmha.irjuc irjucVarCqqlq = ((jmbjl) jmjouVar.irjuc(jmbjl.class, chmhaVar2)).cqqlq();
        TraceMachine.exitMethod();
        return irjucVarCqqlq;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "cqqlq#onPostExecute", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "cqqlq#onPostExecute", null);
        }
        chmha.irjuc irjucVar = (chmha.irjuc) obj;
        qwsnv qwsnvVar = this.f90884jmbjl;
        if (qwsnvVar == null) {
            irjucVar.getClass();
        } else if (irjucVar.f90878chmha) {
            qwsnvVar.cqqlq(irjucVar.f90879cqqlq);
        } else {
            qwsnvVar.irjuc(irjucVar.f90879cqqlq, irjucVar.f90880irjuc);
        }
        TraceMachine.exitMethod();
    }
}
