package com.wibmo.threeds2.sdk.impl;

import android.app.Activity;
import android.content.Intent;
import com.google.android.gms.measurement.internal.v;
import com.google.android.gms.measurement.internal.x;
import com.google.android.material.internal.l;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.APIConstants;
import com.wibmo.threeds2.sdk.error.SDKRuntimeException;
import com.wibmo.threeds2.sdk.pojo.CRes;
import com.wibmo.threeds2.sdk.pojo.ErrorMessages;
import com.wibmo.threeds2.sdk.ui.ChallengeHtmlActivity;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import com.wibmo.threeds2.sdk.ui.c;
import com.wibmo.threeds2.sdk.ui.r;
import com.wibmo.threeds2.sdk.ui.t;
import defpackage.w;
import in.juspay.hyperpayu.PayUBridge;
import in.swiggy.android.track.v4.performance.f;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.j0;
import org.json.JSONException;
import rx.d;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements rx.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f27223a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f27224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f27225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Serializable f27226e;

    public b(f fVar, long j2, j0 j0Var, Long l2) {
        fVar.getClass();
        this.f27224c = fVar;
        this.f27223a = j2;
        this.f27225d = j0Var;
        this.f27226e = l2;
    }

    public boolean a(f fVar) {
        fVar.getClass();
        return (!Intrinsics.e((f) this.f27224c, fVar) || ((j0) this.f27225d).isCancelled() || this.b) ? false : true;
    }

    @Override // rx.e
    public void d() {
    }

    @Override // rx.e
    public void onError(Throwable th) throws JSONException {
        e eVar = (e) this.f27226e;
        if (this.b) {
            if (eVar.x.booleanValue()) {
                t.f(eVar.w);
            } else {
                t.g((r) this.f27224c);
            }
        }
        th.getMessage();
        if (th.getMessage() != null && th.getMessage().toString().contains("timeout")) {
            com.google.net.cronet.okhttptransport.b.f((Activity) this.f27225d, eVar.n.f27187c, "doChallenge", "sdk_challenge_timeout_error_errorMessage: " + th.getMessage(), "error", "low", com.google.net.cronet.okhttptransport.b.d(this.f27223a));
            eVar.f27232g.X();
            d.a(new l(this, 11)).e(rx.schedulers.a.a().b).b(rx.android.schedulers.a.a()).c(new x(25));
        } else if (th.getMessage().contains("We could not Decrypt CRes")) {
            d.a(new com.google.android.material.snackbar.e(this, 9)).e(rx.schedulers.a.a().b).b(rx.android.schedulers.a.a()).c(new v(26));
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = eVar.f27232g;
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
            c cVar = eVar.f27236k;
            if (cVar != null) {
                cVar.dismiss();
            } else {
                LogInstrumentation.w("wibmo.3dssdk.Txn", "lastProgressDialog was null!");
            }
        } else {
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = eVar.f27232g;
            String message2 = th.getMessage();
            PayUBridge.AnonymousClass1 anonymousClass2 = (PayUBridge.AnonymousClass1) aVar2.f73384d;
            Ref$LongRef ref$LongRef2 = (Ref$LongRef) aVar2.f73383c;
            Activity activity2 = (Activity) aVar2.b;
            if (message2 == null || message2.length() == 0) {
                com.google.android.gms.internal.ads.a.n(ref$LongRef2.f87428a, activity2, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "ThreeDS SDK Challenge Response ThreeDS SDK Challenge Response: Run time error is null");
                anonymousClass2.onError(6, "Something went wrong, please try again");
            } else {
                com.google.android.gms.internal.ads.a.n(ref$LongRef2.f87428a, activity2, LoggingConstants.THREE_DS_CHALLENGE_FLOW, w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, message2));
                anonymousClass2.onError(6, message2);
            }
        }
        c cVar2 = eVar.f27236k;
        if (cVar2 != null) {
            cVar2.dismiss();
        } else {
            LogInstrumentation.w("wibmo.3dssdk.Txn", "lastProgressDialog was null!");
        }
    }

    @Override // rx.e
    public void onNext(Object obj) throws JSONException {
        String errorDetail;
        r rVar = (r) this.f27224c;
        boolean z = this.b;
        Activity activity = (Activity) this.f27225d;
        e eVar = (e) this.f27226e;
        CRes cRes = eVar.f27234i;
        if (cRes == null || eVar.f27235j != null) {
            if (z) {
                if (eVar.x.booleanValue()) {
                    t.f(eVar.w);
                } else {
                    t.g(rVar);
                }
            }
            eVar.f27235j.getAcsTransID();
            eVar.f27235j.getErrorCode();
            eVar.f27235j.getErrorDescription();
            eVar.f27235j.getErrorDetail();
            eVar.f27235j.getErrorComponent();
            eVar.f27235j.getErrorMessageType();
            eVar.f27235j.getMessageType();
            String errorDescription = eVar.f27235j.getErrorDescription();
            ErrorMessages errorMessages = eVar.f27235j;
            if (errorDescription != null) {
                errorDetail = errorMessages.getErrorDescription();
            } else {
                errorDetail = errorMessages.getErrorDetail() != null ? eVar.f27235j.getErrorDetail() : "Timeout";
            }
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = eVar.f27232g;
            eVar.f27235j.getErrorCode();
            PayUBridge.AnonymousClass1 anonymousClass1 = (PayUBridge.AnonymousClass1) aVar.f73384d;
            Ref$LongRef ref$LongRef = (Ref$LongRef) aVar.f73383c;
            Activity activity2 = (Activity) aVar.b;
            if (errorDetail == null || errorDetail.length() == 0) {
                com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity2, LoggingConstants.THREE_DS_CHALLENGE_FLOW, "ThreeDS SDK Challenge Response ThreeDS SDK Challenge Response: Run time error is null");
                anonymousClass1.onError(6, "Something went wrong, please try again");
            } else {
                com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, activity2, LoggingConstants.THREE_DS_CHALLENGE_FLOW, w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, errorDetail));
                anonymousClass1.onError(6, errorDetail);
            }
        } else {
            cRes.getAcsUiType();
            if (eVar.f27234i.getAcsUiType() == null) {
                if (z) {
                    if (eVar.x.booleanValue()) {
                        t.f(eVar.w);
                    } else {
                        t.g(rVar);
                    }
                }
                eVar.f27234i.getSdkTransID();
                String transStatus = eVar.f27234i.getTransStatus();
                eVar.f27234i.getAcsTransID();
                eVar.f27234i.getThreeDSServerTransID();
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar2 = eVar.f27232g;
                aVar2.getClass();
                Activity activity3 = (Activity) aVar2.b;
                if (!activity3.isDestroyed() && !activity3.isFinishing()) {
                    com.google.android.gms.internal.ads.a.n(((Ref$LongRef) aVar2.f73383c).f87428a, activity3, LoggingConstants.THREE_DS_CHALLENGE_FLOW, w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, transStatus));
                }
                PayUBridge.AnonymousClass1 anonymousClass2 = (PayUBridge.AnonymousClass1) aVar2.f73384d;
                transStatus.getClass();
                anonymousClass2.onSuccess(transStatus);
            } else {
                if (eVar.n.f27192h && !eVar.f27234i.getAcsUiType().equals("01")) {
                    throw new SDKRuntimeException("There is an issue with the card. It can be due to card expiry or blockage of card or some issue with the bank.", null);
                }
                Intent intent = eVar.f27234i.getAcsUiType().equals(APIConstants.WIBMO_SDK_MAX_TIMEOUT) ? new Intent(activity, (Class<?>) ChallengeHtmlActivity.class) : new Intent(activity, (Class<?>) ChallengeNativeActivity.class);
                intent.putExtra("CRes", eVar.f27234i);
                intent.putExtra("ErrorMessages", eVar.f27235j);
                activity.startActivity(intent);
            }
        }
        c cVar = eVar.f27236k;
        if (cVar != null) {
            cVar.dismiss();
        } else {
            LogInstrumentation.w("wibmo.3dssdk.Txn", "lastProgressDialog was null!");
        }
    }

    public b(e eVar, boolean z, r rVar, Activity activity, long j2, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar) {
        this.f27226e = eVar;
        this.b = z;
        this.f27224c = rVar;
        this.f27225d = activity;
        this.f27223a = j2;
    }
}
