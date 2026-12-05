package com.wibmo.threeds2.sdk.ui;

import android.app.Activity;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import com.wibmo.threeds2.sdk.pojo.CReq;
import com.wibmo.threeds2.sdk.pojo.CRes;
import com.wibmo.threeds2.sdk.pojo.ErrorMessages;
import defpackage.w;
import in.juspay.hyperpayu.PayUBridge;
import kotlin.jvm.internal.Ref$LongRef;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements rx.b, rx.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f27272a;
    public final /* synthetic */ a b;

    public /* synthetic */ p(a aVar, boolean z) {
        this.b = aVar;
        this.f27272a = z;
    }

    @Override // rx.b
    public void f(rx.j jVar) {
        a aVar = this.b;
        try {
            aVar.n = true;
            CReq cReqI = a.w.i();
            aVar.u = cReqI;
            if (this.f27272a) {
                cReqI.setChallengeCancel("04");
            } else {
                cReqI.setChallengeCancel("01");
            }
            a.w.b(aVar.u, a.x);
            jVar.onNext(new Boolean(true));
        } catch (Throwable th) {
            try {
                LogInstrumentation.e("wibmo.3dssdk.CllBase", "Error: " + th, th);
                jVar.onError(th);
            } finally {
                jVar.d();
            }
        }
    }

    @Override // rx.e
    public void onError(Throwable th) throws JSONException {
        q qVar;
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = a.w.f27232g;
        String message = th.getMessage();
        PayUBridge.AnonymousClass1 anonymousClass1 = (PayUBridge.AnonymousClass1) aVar.f73384d;
        Ref$LongRef ref$LongRef = (Ref$LongRef) aVar.f73383c;
        Activity activity = (Activity) aVar.b;
        if (message == null || message.length() == 0) {
            com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "ThreeDS SDK Challenge Response ThreeDS SDK Challenge Response: Run time error is null");
            anonymousClass1.onError(6, "Something went wrong, please try again");
        } else {
            com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, message));
            anonymousClass1.onError(6, message);
        }
        a aVar2 = this.b;
        if (!aVar2.r.booleanValue() || (qVar = aVar2.q) == null || !qVar.isShowing() || aVar2.s) {
            r rVar = aVar2.p;
            if (rVar != null && rVar.isShowing() && !aVar2.s) {
                t.g(aVar2.p);
            }
        } else {
            t.f(aVar2.q);
        }
        LogInstrumentation.e("wibmo.3dssdk.CllBase", "We have error: " + th, th);
        CReq cReq = aVar2.u;
        if (cReq != null) {
            cReq.getSdkTransID();
            aVar2.u.getAcsTransID();
            aVar2.u.getThreeDSServerTransID();
        }
        if (this.f27272a) {
            com.google.net.cronet.okhttptransport.b.e(aVar2, aVar2.t.f27187c, "dealWithUserCancel", "sdk_challenge_timeout_error_errorCode: " + aVar2.f27240j.getErrorCode() + ", acsTransID: " + aVar2.f27240j.getAcsTransID(), "error", "medium");
            a.w.f27232g.X();
        } else {
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = a.w.f27232g;
            aVar3.getClass();
            Activity activity2 = (Activity) aVar3.b;
            if (!activity2.isDestroyed() && !activity2.isFinishing()) {
                com.google.android.gms.internal.ads.a.n(((Ref$LongRef) aVar3.f73383c).f87428a, activity2, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "ThreeDS SDK Challenge Response User Cancelled the transaction");
            }
            ((PayUBridge.AnonymousClass1) aVar3.f73384d).onError(5, "User Cancelled the transaction");
        }
        aVar2.finish();
    }

    @Override // rx.e
    public void onNext(Object obj) throws JSONException {
        com.wibmo.threeds2.sdk.impl.e eVar = a.w;
        CRes cRes = eVar.f27234i;
        a aVar = this.b;
        aVar.f27239i = cRes;
        ErrorMessages errorMessages = eVar.f27235j;
        aVar.f27240j = errorMessages;
        if (errorMessages == null || !errorMessages.getErrorCode().equals("402")) {
            CRes cRes2 = aVar.f27239i;
            if (cRes2 == null) {
                aVar.u.getSdkTransID();
                aVar.u.getAcsTransID();
                aVar.u.getThreeDSServerTransID();
            } else {
                cRes2.getSdkTransID();
                aVar.f27239i.getAcsTransID();
                aVar.f27239i.getThreeDSServerTransID();
            }
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = a.w.f27232g;
            aVar2.getClass();
            Activity activity = (Activity) aVar2.b;
            if (!activity.isDestroyed() && !activity.isFinishing()) {
                com.google.android.gms.internal.ads.a.n(((Ref$LongRef) aVar2.f73383c).f87428a, activity, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "ThreeDS SDK Challenge Response User Cancelled the transaction");
            }
            ((PayUBridge.AnonymousClass1) aVar2.f73384d).onError(5, "User Cancelled the transaction");
        } else {
            com.google.net.cronet.okhttptransport.b.e(aVar, aVar.t.f27187c, "dealWithUserCancel", "sdk_challenge_timeout_error_errorCode: " + aVar.f27240j.getErrorCode() + ", acsTransID: " + aVar.f27240j.getAcsTransID(), "error", "medium");
            a.w.f27232g.X();
        }
        aVar.finish();
    }

    @Override // rx.e
    public void d() {
    }
}
