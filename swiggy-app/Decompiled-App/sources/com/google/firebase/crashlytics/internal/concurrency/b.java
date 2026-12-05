package com.google.firebase.crashlytics.internal.concurrency;

import android.content.IntentFilter;
import androidx.camera.core.x0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.lazy.b0;
import androidx.compose.material.b2;
import androidx.navigation.p0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.c;
import com.google.android.gms.tasks.e;
import com.google.android.gms.tasks.f;
import com.google.android.gms.tasks.h;
import com.google.android.gms.tasks.q;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.otpparser.SMSReceiver;
import in.juspay.hyperqr.InputImageScanner;
import in.juspay.hyperqr.QRCodeAnalyzer;
import in.juspay.hypersmshandler.SmsConsentHandler;
import in.juspay.hypersmshandler.SmsRetriever;
import in.juspay.hypersmshandler.Tracker;
import in.swiggy.android.accounts.servicelines.j;
import in.swiggy.android.accounts.toing.g;
import in.swiggy.android.commonapp.search.compose.result.overlays.l;
import io.reactivex.t;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements c, f, e, OnCompleteListener, io.reactivex.functions.c, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23200a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(g gVar, in.swiggy.android.accounts.toing.a aVar) {
        this.f23200a = 16;
        this.b = gVar;
    }

    public void a(String str, String str2, Map map) {
        b3 b3Var = (b3) this.b;
        HashMap map2 = new HashMap();
        map2.putAll(map);
        b3Var.invoke(str2, map2);
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f23200a;
        Object obj2 = this.b;
        switch (i2) {
            case 13:
                ((in.swiggy.android.accounts.servicelines.g) obj2).invoke(obj);
                break;
            case 14:
            case 16:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            default:
                ((b2) obj2).invoke(obj);
                break;
            case 15:
                ((j) obj2).invoke(obj);
                break;
            case 17:
                ((in.swiggy.android.accounts.viewmodel.c) obj2).invoke(obj);
                break;
            case 18:
                ((in.swiggy.android.accounts.components.ui.header.e) obj2).invoke(obj);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.android.accounts.viewmodel.c) obj2).invoke(obj);
                break;
            case 20:
                ((in.swiggy.android.accounts.components.ui.header.e) obj2).invoke(obj);
                break;
            case 26:
                ((l) obj2).invoke(obj);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((l) obj2).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        int i2 = this.f23200a;
        Object obj2 = this.b;
        switch (i2) {
            case 8:
                obj.getClass();
                return (in.swiggy.android.tejas.f) ((in.swiggy.android.accounts.order.a) obj2).invoke(obj);
            case 9:
                obj.getClass();
                return (t) ((in.swiggy.android.accounts.order.a) obj2).invoke(obj);
            case 10:
                obj.getClass();
                return (in.swiggy.android.tejas.f) ((in.swiggy.android.accounts.order.a) obj2).invoke(obj);
            case 11:
                obj.getClass();
                return (t) ((in.swiggy.android.accounts.order.a) obj2).invoke(obj);
            case 12:
                obj.getClass();
                return (Unit) ((in.swiggy.android.accounts.servicelines.g) obj2).invoke(obj);
            default:
                obj.getClass();
                return (Unit) ((j) obj2).invoke(obj);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) throws Exception {
        int i2 = this.f23200a;
        Object obj = this.b;
        switch (i2) {
            case 5:
                QRCodeAnalyzer.analyze$lambda$2((x0) obj, task);
                break;
            default:
                g gVar = (g) obj;
                task.getClass();
                if (!task.r()) {
                    in.swiggy.android.accounts.toing.a.a("launchReviewFlow", task.m());
                } else {
                    gVar.invoke();
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        int i2 = this.f23200a;
        Object obj = this.b;
        switch (i2) {
            case 4:
                InputImageScanner.scanImage$lambda$1((InputImageScanner) obj, exc);
                break;
            case 5:
            default:
                ((in.swiggy.android.apputils.appUpdate.e) obj).f30285c.a(new in.swiggy.android.apputils.appUpdate.b(exc));
                break;
            case 6:
                SmsConsentHandler.a((Tracker) obj, exc);
                break;
            case 7:
                SmsRetriever.a((SmsRetriever) obj, exc);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) throws Exception {
        int i2 = this.f23200a;
        Object obj2 = this.b;
        switch (i2) {
            case 3:
                com.payu.otpparser.a aVar = (com.payu.otpparser.a) obj2;
                com.payu.otpparser.b.a("Consent SmsRetriever success");
                if (aVar.f25144c == null) {
                    SMSReceiver sMSReceiver = new SMSReceiver();
                    sMSReceiver.f25147a = aVar;
                    aVar.f25144c = sMSReceiver;
                    androidx.compose.ui.graphics.b.n(aVar.f25143a, aVar.f25144c, new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED"), 2);
                }
                break;
            case 21:
                ((in.swiggy.android.analytics.thirdparty.moengage.a) obj2).invoke(obj);
                break;
            case 22:
                ((b0) obj2).invoke(obj);
                break;
            case 23:
                ((p0) obj2).invoke(obj);
                break;
            default:
                ((coil3.disk.a) obj2).invoke(obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(Task task) {
        int i2 = this.f23200a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return CrashlyticsWorker.lambda$submitTaskOnSuccess$5((h) obj, task);
            default:
                return FirebaseRemoteConfig.lambda$ensureInitialized$0((q) obj, task);
        }
    }

    public /* synthetic */ b(Object obj, int i2) {
        this.f23200a = i2;
        this.b = obj;
    }
}
