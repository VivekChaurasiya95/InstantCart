package com.wibmo.threeds2.sdk.ui;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.APIConstants;
import com.wibmo.threeds2.sdk.cfg.ConfigParameters;
import com.wibmo.threeds2.sdk.event.ACSPageEvents;
import com.wibmo.threeds2.sdk.pojo.CReq;
import com.wibmo.threeds2.sdk.pojo.CRes;
import com.wibmo.threeds2.sdk.pojo.ErrorMessages;
import defpackage.w;
import in.juspay.hyperpayu.PayUBridge;
import in.swiggy.android.nux.databinding.a0;
import kotlin.jvm.internal.Ref$LongRef;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public abstract class a extends AppCompatActivity implements TraceFieldInterface {
    public static com.wibmo.threeds2.sdk.impl.e w;
    public static a x;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CRes f27239i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ErrorMessages f27240j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.wibmo.threeds2.sdk.impl.a f27241k;
    public r p;
    public q q;
    public boolean s;
    public ConfigParameters t;
    public CReq u;
    public Trace v;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final rx.internal.util.f f27242l = new rx.internal.util.f(1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public rx.k f27243m = null;
    public boolean n = false;
    public boolean o = false;
    public Boolean r = Boolean.FALSE;

    public static com.payu.threedsui.uiCustomisation.c C0(a aVar) {
        aVar.getClass();
        CRes cRes = w.f27234i;
        if (cRes == null) {
            aVar.u.getSdkTransID();
            aVar.u.getAcsTransID();
            aVar.u.getThreeDSServerTransID();
        } else {
            cRes.getSdkTransID();
            cRes.getAcsTransID();
            cRes.getThreeDSServerTransID();
        }
        return new com.payu.threedsui.uiCustomisation.c("N", "User Cancelled the transaction");
    }

    public final void D0(boolean z) {
        ConfigParameters configParameters = in.swiggy.android.widgetlist.menufooter.di.a.f79551c;
        this.t = configParameters;
        if (configParameters == null || !configParameters.f27190f) {
            this.r = Boolean.FALSE;
        } else {
            this.q = new q(this, this.t.f27191g);
            this.r = Boolean.TRUE;
        }
        this.p = new r(this);
        if (!this.s) {
            if (this.r.booleanValue()) {
                this.q.show();
            } else {
                this.p.show();
            }
        }
        rx.d.a(new p(this, z)).e(rx.schedulers.a.a().b).b(rx.android.schedulers.a.a()).c(new p(this, z));
    }

    public final void E0() {
        ConfigParameters configParameters = w.n;
        if (configParameters == null || !configParameters.f27190f) {
            this.r = Boolean.FALSE;
        } else {
            this.r = Boolean.TRUE;
        }
        if (this.r.booleanValue()) {
            try {
                Activity ownerActivity = w.w.getOwnerActivity();
                if (ownerActivity != null && !ownerActivity.isFinishing()) {
                    t.f(w.w);
                    return;
                }
                try {
                    t.f(w.w);
                    return;
                } catch (Exception e2) {
                    LogInstrumentation.e("wibmo.3dssdk.CllBase", e2.getMessage());
                    return;
                }
            } catch (Exception e3) {
                LogInstrumentation.e("wibmo.3dssdk.CllBase", e3.getMessage());
                Toast.makeText(x, "Error Toast1: " + e3.getMessage(), 1).show();
                return;
            }
        }
        try {
            Activity ownerActivity2 = w.v.getOwnerActivity();
            if (ownerActivity2 != null && !ownerActivity2.isFinishing()) {
                t.g(w.v);
                return;
            }
            try {
                t.g(w.v);
            } catch (Exception e4) {
                LogInstrumentation.e("wibmo.3dssdk.CllBase", e4.getMessage());
            }
        } catch (Exception e5) {
            LogInstrumentation.e("wibmo.3dssdk.CllBase", e5.getMessage());
            Toast.makeText(x, "Error Toast2: " + e5.getMessage(), 1).show();
        }
    }

    public final void H0() throws JSONException {
        w.f27232g.x(ACSPageEvents.CLOSED);
        E0();
        androidx.appcompat.app.i iVar = new androidx.appcompat.app.i(this);
        iVar.f265a.f236f = getString(com.wibmo.threeds2.sdk.h.confirm_cancel);
        iVar.b(getString(com.wibmo.threeds2.sdk.h.label_yes), new o((ChallengeNativeActivity) this, 0));
        iVar.a(getString(com.wibmo.threeds2.sdk.h.label_no), new n(0));
        androidx.appcompat.app.j jVarCreate = iVar.create();
        jVarCreate.setCancelable(false);
        try {
            if (jVarCreate.isShowing() || isFinishing()) {
                return;
            }
            jVarCreate.show();
            jVarCreate.g(-2).setTextColor(Color.parseColor("#4AA8D8"));
            jVarCreate.g(-1).setTextColor(Color.parseColor("#4AA8D8"));
        } catch (Throwable th) {
            LogInstrumentation.e("wibmo.3dssdk.CllBase", "Error: " + th, th);
            K0();
        }
    }

    public final void J0() {
        com.payu.threedsui.uiCustomisation.c cVar;
        CRes cRes = this.f27239i;
        if (cRes == null || !APIConstants.CHALLENGE_SUCCESS_VALUE.equals(cRes.getChallengeCompletionInd())) {
            N0();
            return;
        }
        if (this.f27239i.getTransStatus() != null) {
            boolean z = this.n;
            CRes cRes2 = this.f27239i;
            if (z) {
                cRes2.getSdkTransID();
                cVar = new com.payu.threedsui.uiCustomisation.c(this.f27239i.getTransStatus(), "User Cancelled the transaction");
            } else {
                cRes2.getSdkTransID();
                cVar = new com.payu.threedsui.uiCustomisation.c(this.f27239i.getTransStatus(), "");
            }
        } else {
            this.f27239i.getSdkTransID();
            cVar = new com.payu.threedsui.uiCustomisation.c(this.f27239i.getChallengeCompletionInd(), "");
        }
        this.f27239i.getAcsTransID();
        this.f27239i.getThreeDSServerTransID();
        if (this.n) {
            w.f27232g.B(cVar);
        } else {
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = w.f27232g;
            String str = cVar.f25281a;
            Activity activity = (Activity) aVar.b;
            if (!activity.isDestroyed() && !activity.isFinishing()) {
                com.google.android.gms.internal.ads.a.n(((Ref$LongRef) aVar.f73383c).f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, str));
            }
            PayUBridge.AnonymousClass1 anonymousClass1 = (PayUBridge.AnonymousClass1) aVar.f73384d;
            str.getClass();
            anonymousClass1.onSuccess(str);
        }
        finish();
    }

    public final void K0() {
        CRes cRes = this.f27239i;
        if (cRes == null || cRes.getAcsUiType() == null || !this.f27239i.getAcsUiType().equals(APIConstants.WIBMO_SDK_MAX_TIMEOUT)) {
            D0(false);
            return;
        }
        if (this.o) {
            D0(false);
            return;
        }
        if (this.f27239i.getAcsHTMLRefreshHTML() == null) {
            D0(false);
        } else {
            if (this.f27239i.getAcsHTMLRefreshHTML().isEmpty()) {
                return;
            }
            this.o = true;
            N0();
        }
    }

    public abstract void N0();

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public final void _nr_setTrace(Trace trace) {
        try {
            this.v = trace;
        } catch (Exception unused) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() throws JSONException {
        com.wibmo.threeds2.sdk.impl.e eVar = w;
        if (eVar != null) {
            eVar.f27232g.x(ACSPageEvents.BACK_PRESSED);
        }
        E0();
        androidx.appcompat.app.i iVar = new androidx.appcompat.app.i(this);
        iVar.f265a.f236f = getString(com.wibmo.threeds2.sdk.h.confirm_cancel);
        iVar.b(getString(com.wibmo.threeds2.sdk.h.label_yes), new o(this, 1));
        iVar.a(getString(com.wibmo.threeds2.sdk.h.label_no), new n(1));
        androidx.appcompat.app.j jVarCreate = iVar.create();
        jVarCreate.setCancelable(false);
        try {
            if (jVarCreate.isShowing() || isFinishing()) {
                return;
            }
            jVarCreate.show();
            jVarCreate.g(-2).setTextColor(Color.parseColor("#4AA8D8"));
            jVarCreate.g(-1).setTextColor(Color.parseColor("#4AA8D8"));
        } catch (Throwable th) {
            LogInstrumentation.e("wibmo.3dssdk.CllBase", "Error: " + th, th);
            D0(false);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("a");
        rx.k kVarC = null;
        try {
            TraceMachine.enterMethod(this.v, "a#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "a#onCreate", null);
        }
        super.onCreate(bundle);
        setTitle(com.wibmo.threeds2.sdk.h.challenge_activity_title);
        x = this;
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            com.wibmo.threeds2.sdk.impl.e eVar = w;
            if (eVar != null) {
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = eVar.f27232g;
                String string = getResources().getString(com.wibmo.threeds2.sdk.h.extras_was_null_in_activity);
                PayUBridge.AnonymousClass1 anonymousClass1 = (PayUBridge.AnonymousClass1) aVar.f73384d;
                Ref$LongRef ref$LongRef = (Ref$LongRef) aVar.f73383c;
                Activity activity = (Activity) aVar.b;
                if (string == null || string.length() == 0) {
                    com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "ThreeDS SDK Challenge Response ThreeDS SDK Challenge Response: Run time error is null");
                    anonymousClass1.onError(6, "Something went wrong, please try again");
                } else {
                    com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, string));
                    anonymousClass1.onError(6, string);
                }
            }
            finish();
            TraceMachine.exitMethod();
            return;
        }
        this.f27240j = (ErrorMessages) extras.getSerializable("ErrorMessages");
        this.f27239i = (CRes) extras.getSerializable("CRes");
        if (!getResources().getBoolean(com.wibmo.threeds2.sdk.a.wibmo_sdk_allow_screenshots)) {
            getWindow().setFlags(8192, 8192);
        }
        if (this.f27241k == null && w != null) {
            com.wibmo.threeds2.sdk.impl.a aVar2 = new com.wibmo.threeds2.sdk.impl.a(x);
            this.f27241k = aVar2;
            aVar2.f27221f = new com.google.android.material.snackbar.g(this, 5);
            aVar2.f27219d = System.currentTimeMillis();
            if (aVar2.f27221f != null) {
                rx.plugins.a aVar3 = rx.d.b;
                rx.d dVarA = rx.d.a(new a0(rx.schedulers.a.a().f91078a, 24));
                kVarC = new rx.d(new rx.internal.operators.b(dVarA.f90972a, rx.internal.operators.f.f91006a)).e(rx.schedulers.a.a().b).b(rx.android.schedulers.a.a()).c(new com.google.android.exoplayer2.text.pgs.c(aVar2, 16));
                aVar2.f27222g = kVarC;
            } else {
                com.google.gson.internal.c.t("action cant not be null!");
            }
            this.f27243m = kVarC;
            this.f27242l.c(kVarC);
        }
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        rx.k kVar = this.f27243m;
        if (kVar != null) {
            this.f27242l.d(kVar);
            this.f27243m.b();
            this.f27241k = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != com.wibmo.threeds2.sdk.d.menu_cancel) {
            if (menuItem.getItemId() != com.wibmo.threeds2.sdk.d.menu_test) {
                return super.onOptionsItemSelected(menuItem);
            }
            LogInstrumentation.w("wibmo.3dssdk.CllBase", "no sdkChallengeListener!");
            return true;
        }
        if (!this.f27239i.getAcsUiType().equals(APIConstants.WIBMO_SDK_MAX_TIMEOUT)) {
            D0(false);
            return true;
        }
        if (this.o) {
            D0(false);
            return true;
        }
        if (this.f27239i.getAcsHTMLRefreshHTML() == null) {
            D0(false);
            return true;
        }
        if (!this.f27239i.getAcsHTMLRefreshHTML().isEmpty()) {
            this.o = true;
            N0();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }
}
