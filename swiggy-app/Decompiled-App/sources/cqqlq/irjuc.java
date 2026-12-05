package cqqlq;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.AsyncTask;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.ads.a;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.payu.threedsbase.constants.APIConstants;
import com.phonepe.intent.sdk.api.RequestCallback;
import jmjou.jmjou;
import jmjou.rmqfk;
import krrvc.oohtx;
import krrvc.rcibs;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public final class irjuc implements rmqfk, ServiceConnection {

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public String f27318chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public String f27319cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou f27320irjuc;

    /* JADX INFO: renamed from: jmbjl, reason: collision with root package name */
    public irjuc.irjuc f27321jmbjl;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public RequestCallback f27322jmjou;

    /* JADX INFO: renamed from: qwsnv, reason: collision with root package name */
    public final AsyncTaskC0042irjuc f27323qwsnv = new AsyncTaskC0042irjuc();

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public String f27324rmqfk;

    /* JADX INFO: renamed from: cqqlq.irjuc$irjuc, reason: collision with other inner class name */
    @Instrumented
    public class AsyncTaskC0042irjuc extends AsyncTask implements TraceFieldInterface {
        public Trace _nr_trace;

        public AsyncTaskC0042irjuc() {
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
            String str = null;
            try {
                TraceMachine.enterMethod(this._nr_trace, "irjuc$irjuc#doInBackground", null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod(null, "irjuc$irjuc#doInBackground", null);
            }
            try {
                rcibs.irjuc("SDKtoAppConnection", "Making Request");
                irjuc irjucVar = irjuc.this;
                String strIrjuc = irjucVar.f27321jmbjl.irjuc(irjucVar.f27319cqqlq, irjucVar.f27318chmha, irjucVar.f27324rmqfk);
                new JSONObject(strIrjuc).put("timestamp", System.currentTimeMillis());
                irjuc irjucVar2 = irjuc.this;
                jmjou jmjouVar = irjucVar2.f27320irjuc;
                String str2 = irjucVar2.f27319cqqlq;
                jmjouVar.getClass();
                jmjou.irjuc(str2, strIrjuc);
                str = strIrjuc;
            } catch (Exception e2) {
                rcibs.irjuc("SDKtoAppConnection", "CAUGHT EXCEPTION: " + e2.getMessage(), e2);
            }
            TraceMachine.exitMethod();
            return str;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Object obj) {
            try {
                TraceMachine.enterMethod(this._nr_trace, "irjuc$irjuc#onPostExecute", null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod(null, "irjuc$irjuc#onPostExecute", null);
            }
            String str = (String) obj;
            super.onPostExecute(str);
            irjuc irjucVar = irjuc.this;
            synchronized (irjucVar) {
                try {
                    if (irjucVar.f27322jmjou != null) {
                        rcibs.irjuc("SDKtoAppConnection", "Got Response");
                        irjucVar.f27322jmjou.onResponse(str);
                        irjucVar.f27322jmjou = null;
                    }
                } finally {
                    TraceMachine.exitMethod();
                }
            }
            irjuc.this.f27320irjuc.getClass();
            jmjou.f87239irjuc.unbindService(irjuc.this);
        }
    }

    @Override // jmjou.rmqfk
    public final void init(jmjou jmjouVar, jmjou.chmha chmhaVar) {
        this.f27320irjuc = jmjouVar;
        this.f27319cqqlq = (String) chmhaVar.irjuc("request", null);
        this.f27318chmha = (String) chmhaVar.irjuc("constraints", null);
        this.f27322jmjou = (RequestCallback) chmhaVar.irjuc("callback", null);
        String str = this.f27319cqqlq;
        jmjouVar.getClass();
        if (jmjou.irjuc(str) != null) {
            try {
                String str2 = (String) jmjou.irjuc(this.f27319cqqlq);
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject.has("timestamp")) {
                    if (System.currentTimeMillis() - jSONObject.getLong("timestamp") >= 300000) {
                        rcibs.irjuc("SDKtoAppConnection", "Sending Cached Response");
                        irjuc(str2);
                        return;
                    }
                    rcibs.irjuc("SDKtoAppConnection", "Cached Data expired fetching again.");
                }
            } catch (Exception e2) {
                rcibs.irjuc("SDKtoAppConnection", e2.getMessage(), e2);
            }
        }
        Intent intent = new Intent();
        intent.setAction("com.phonepe.app.remote.service.MERCHANTSERVICE");
        intent.setComponent(new ComponentName(oohtx.cqqlq(jmjouVar), "com.phonepe.app.external.sdksupport.MerchantService"));
        intent.addFlags(1);
        this.f27324rmqfk = jmjou.f87239irjuc.getPackageName();
        int i2 = 0;
        boolean zBindService = false;
        while (i2 < 20) {
            i2++;
            zBindService = jmjou.f87239irjuc.bindService(intent, this, 1);
            if (zBindService) {
                break;
            }
        }
        if (!zBindService) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(APIConstants.PAYMENT_API_RESULT, false);
                jSONObject2.put("phonepeResponded", false);
                irjuc(JSONObjectInstrumentation.toString(jSONObject2));
            } catch (JSONException unused) {
                synchronized (this) {
                    if (this.f27322jmjou != null) {
                        rcibs.irjuc("SDKtoAppConnection", "Got Response");
                        this.f27322jmjou.onResponse(null);
                        this.f27322jmjou = null;
                    }
                }
            }
        }
        StringBuilder sbI = a.i("initConnection: Result: ", " Count: ", i2, " Thread: ", zBindService);
        sbI.append(Thread.currentThread().getName());
        rcibs.irjuc("SDKtoAppConnection", sbI.toString());
    }

    public final synchronized void irjuc(String str) {
        if (this.f27322jmjou != null) {
            rcibs.irjuc("SDKtoAppConnection", "Got Response");
            this.f27322jmjou.onResponse(str);
            this.f27322jmjou = null;
        }
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return false;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        rcibs.irjuc("SDKtoAppConnection", "onBindingDied: " + componentName.flattenToString());
        if (this.f27323qwsnv.getStatus() == AsyncTask.Status.PENDING) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(APIConstants.PAYMENT_API_RESULT, false);
                jSONObject.put("phonepeResponded", false);
                irjuc(JSONObjectInstrumentation.toString(jSONObject));
            } catch (JSONException unused) {
                synchronized (this) {
                    if (this.f27322jmjou != null) {
                        rcibs.irjuc("SDKtoAppConnection", "Got Response");
                        this.f27322jmjou.onResponse(null);
                        this.f27322jmjou = null;
                    }
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        irjuc.irjuc c0144irjuc;
        int i2 = irjuc.irjuc.AbstractBinderC0143irjuc.f86952irjuc;
        if (iBinder == null) {
            c0144irjuc = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.phonepe.app.external.sdksupport.MerchantBridge");
            c0144irjuc = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof irjuc.irjuc)) ? new irjuc.irjuc.AbstractBinderC0143irjuc.C0144irjuc(iBinder) : (irjuc.irjuc) iInterfaceQueryLocalInterface;
        }
        this.f27321jmbjl = c0144irjuc;
        if (this.f27323qwsnv.getStatus() == AsyncTask.Status.PENDING) {
            AsyncTaskC0042irjuc asyncTaskC0042irjuc = this.f27323qwsnv;
            Void[] voidArr = new Void[0];
            if (asyncTaskC0042irjuc == null) {
                asyncTaskC0042irjuc.execute(voidArr);
            } else {
                AsyncTaskInstrumentation.execute(asyncTaskC0042irjuc, voidArr);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        rcibs.irjuc("SDKtoAppConnection", "onServiceDisconnected: " + componentName.flattenToString());
        if (this.f27323qwsnv.getStatus() == AsyncTask.Status.PENDING) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(APIConstants.PAYMENT_API_RESULT, false);
                jSONObject.put("phonepeResponded", false);
                irjuc(JSONObjectInstrumentation.toString(jSONObject));
            } catch (JSONException unused) {
                synchronized (this) {
                    if (this.f27322jmjou != null) {
                        rcibs.irjuc("SDKtoAppConnection", "Got Response");
                        this.f27322jmjou.onResponse(null);
                        this.f27322jmjou = null;
                    }
                }
            }
        }
    }
}
