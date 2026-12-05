package androidx.camera.camera2.internal.compat;

import android.graphics.Bitmap;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.camera.camera2.internal.f2;
import androidx.camera.core.g1;
import androidx.camera.core.impl.i0;
import androidx.camera.core.p0;
import androidx.camera.core.p1;
import androidx.camera.core.q0;
import androidx.camera.core.r1;
import androidx.camera.core.u0;
import com.amazon.android.apay.commonlibrary.instrumentationlib.logger.KuberMetricEventsLogger;
import com.facebook.appevents.iap.InAppPurchaseUtils$IAPProductType;
import com.facebook.appevents.ml.ModelManager$Task;
import com.facebook.internal.x;
import com.google.android.exoplayer2.source.c0;
import com.google.android.exoplayer2.source.h0;
import com.google.android.exoplayer2.source.n0;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import in.juspay.hyperqr.CameraStreamScanner;
import in.juspay.hyperqr.QrBridge;
import in.juspay.hypersdk.core.JuspayServices;
import in.juspay.hypersdk.utils.LogType;
import in.juspay.hypersdk.utils.TrackerFallback;
import in.juspay.hyperupi.UPIBridge;
import in.juspay.hyperupi.commonLibrary.v18.CL18;
import in.swiggy.android.widget.instamart.item.component.QuantityAttributeComponent;
import java.lang.reflect.Proxy;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f954a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f957e;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f954a = i2;
        this.b = obj;
        this.f955c = obj2;
        this.f956d = obj3;
        this.f957e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String[] strArrG;
        boolean zG;
        int i2 = this.f954a;
        int i3 = 1;
        int i4 = 0;
        Object obj = this.f957e;
        Object obj2 = this.f956d;
        Object obj3 = this.f955c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                ((CameraCaptureSession.CaptureCallback) ((androidx.camera.camera2.internal.o) obj4).b).onCaptureCompleted((CameraCaptureSession) obj3, (CaptureRequest) obj2, (TotalCaptureResult) obj);
                break;
            case 1:
                ((CameraCaptureSession.CaptureCallback) ((androidx.camera.camera2.internal.o) obj4).b).onCaptureProgressed((CameraCaptureSession) obj3, (CaptureRequest) obj2, (CaptureResult) obj);
                break;
            case 2:
                ((CameraCaptureSession.CaptureCallback) ((androidx.camera.camera2.internal.o) obj4).b).onCaptureFailed((CameraCaptureSession) obj3, (CaptureRequest) obj2, (CaptureFailure) obj);
                break;
            case 3:
                p0 p0Var = u0.z;
                ((u0) obj4).H((p1) obj3, (Executor) obj2, (q0) obj);
                break;
            case 4:
                androidx.camera.view.t tVar = (androidx.camera.view.t) obj4;
                Surface surface = (Surface) obj3;
                androidx.concurrent.futures.m mVar = (androidx.concurrent.futures.m) obj2;
                r1 r1Var = (r1) obj;
                in.swiggy.android.instamart_widgets.di.b.s("TextureViewImpl", "Safe to release surface.");
                i0 i0Var = tVar.f2035l;
                if (i0Var != null) {
                    i0Var.d();
                    tVar.f2035l = null;
                }
                surface.release();
                if (tVar.f2030g == mVar) {
                    tVar.f2030g = null;
                }
                if (tVar.f2031h == r1Var) {
                    tVar.f2031h = null;
                }
                break;
            case 5:
                KuberMetricEventsLogger.a((String) obj4, (String) obj3, (KuberMetricEventsLogger) obj2, (String) obj);
                break;
            case 6:
                com.facebook.appevents.iap.l lVar = (com.facebook.appevents.iap.l) obj4;
                Runnable runnable = (Runnable) obj3;
                InAppPurchaseUtils$IAPProductType inAppPurchaseUtils$IAPProductType = (InAppPurchaseUtils$IAPProductType) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.iap.l.class)) {
                    try {
                        Class cls = lVar.f16077e;
                        inAppPurchaseUtils$IAPProductType.getClass();
                        com.facebook.appevents.iap.t.F(lVar.f16081i, lVar.b, lVar.d(), lVar.f16083k.a(inAppPurchaseUtils$IAPProductType, arrayList), Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new com.facebook.appevents.iap.k(lVar, runnable, i4)));
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.iap.l.class);
                        return;
                    }
                    break;
                }
                break;
            case 7:
                com.facebook.appevents.iap.m mVar2 = (com.facebook.appevents.iap.m) obj4;
                Runnable runnable2 = (Runnable) obj3;
                InAppPurchaseUtils$IAPProductType inAppPurchaseUtils$IAPProductType2 = (InAppPurchaseUtils$IAPProductType) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.iap.m.class)) {
                    try {
                        Class cls2 = mVar2.n;
                        Object objNewProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new com.facebook.appevents.iap.k(mVar2, new Object[]{runnable2}, i3));
                        Object objF = mVar2.f(inAppPurchaseUtils$IAPProductType2, arrayList2);
                        if (objF != null) {
                            com.facebook.appevents.iap.t.F(mVar2.v, mVar2.b, mVar2.d(), objF, objNewProxyInstance);
                        }
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.iap.m.class);
                        return;
                    }
                    break;
                }
                break;
            case 8:
                JSONObject jSONObject = (JSONObject) obj4;
                String str = (String) obj3;
                com.facebook.appevents.suggestedevents.f fVar = (com.facebook.appevents.suggestedevents.f) obj2;
                String str2 = (String) obj;
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.suggestedevents.f.class)) {
                    try {
                        str.getClass();
                        try {
                            String lowerCase = x.S(com.facebook.k.a()).toLowerCase();
                            lowerCase.getClass();
                            float[] fArrC = com.facebook.appevents.suggestedevents.a.c(lowerCase, jSONObject);
                            String strE = com.facebook.appevents.suggestedevents.a.e(str, fVar.f16235d, lowerCase);
                            if (fArrC != null && (strArrG = com.facebook.appevents.ml.f.g(ModelManager$Task.MTML_APP_EVENT_PREDICTION, new float[][]{fArrC}, new String[]{strE})) != null) {
                                String str3 = strArrG[0];
                                com.facebook.appevents.suggestedevents.b.a(str2, str3);
                                if (!Intrinsics.e(str3, "other")) {
                                    HashSet hashSet = com.facebook.appevents.suggestedevents.f.f16232e;
                                    com.facebook.appevents.suggestedevents.a.k(str3, str, fArrC);
                                }
                            }
                        } catch (Exception unused) {
                            return;
                        }
                    } catch (Throwable th3) {
                        com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.appevents.suggestedevents.f.class);
                        return;
                    }
                    break;
                }
                break;
            case 9:
                ((n0) obj3).m(((com.android.volley.toolbox.d) obj4).f14933a, (h0) obj2, (c0) obj);
                break;
            case 10:
                ((UserMetadata) obj4).lambda$setNewSession$0((String) obj3, (Map) obj2, (List) obj);
                break;
            case 11:
                com.moengage.richnotification.internal.builder.d dVar = (com.moengage.richnotification.internal.builder.d) obj4;
                com.moengage.core.internal.model.t tVar2 = (com.moengage.core.internal.model.t) dVar.f24783d;
                String str4 = (String) obj3;
                com.google.net.cronet.okhttptransport.b bVar = (com.google.net.cronet.okhttptransport.b) obj2;
                int[] iArr = (int[]) obj;
                try {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.richnotification.internal.builder.a(str4, i4, dVar), 7);
                    Bitmap bitmapO = in.swiggy.android.swiggylynx.utils.f.o(tVar2.b.d().f23938d, str4);
                    if (bitmapO != null) {
                        String str5 = (String) ((com.moengage.pushbase.internal.model.b) dVar.f24782c).f24696a.f24753a;
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) bVar.b;
                        try {
                            String strM = com.moengage.core.internal.utils.d.m(str4);
                            aVar.W(str5, strM, bitmapO);
                            zG = aVar.G(str5, strM);
                        } catch (NoSuchAlgorithmException e2) {
                            com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) bVar.f23455a).a(), 1, e2, null, new com.moengage.richnotification.internal.builder.i(bVar, 17), 4);
                            zG = false;
                        }
                        if (zG) {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.richnotification.internal.builder.a(str4, i3, dVar), 7);
                            iArr[0] = iArr[0] + 1;
                        }
                    }
                } catch (Throwable th4) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th4, null, new com.moengage.richnotification.internal.i(dVar, 12), 4);
                    return;
                }
                break;
            case 12:
                CameraStreamScanner.startCamera$lambda$4$lambda$3((CameraStreamScanner) obj4, (androidx.camera.core.q) obj3, (g1) obj2, (androidx.camera.core.i0) obj);
                break;
            case 13:
                QrBridge.generateCustomQRCode$lambda$11$lambda$10((ImageView) obj4, (Bitmap) obj3, (QrBridge) obj2, (String) obj);
                break;
            case 14:
                ((TrackerFallback) obj4).lambda$log$0((JuspayServices) obj3, (JSONObject) obj2, (LogType) obj);
                break;
            case 15:
                UPIBridge.process$lambda$5$lambda$4((UPIBridge) obj4, (JSONObject) obj3, (JSONObject) obj2, (Function1) obj);
                break;
            case 16:
                CL18.getChallenge$lambda$4((CL18) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 17:
                in.swiggy.android.instamart_widgets_kit.bindingadapters.n.b((TextView) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
            case 18:
                ViewGroup viewGroup = (ViewGroup) obj4;
                View view = (View) obj3;
                QuantityAttributeComponent quantityAttributeComponent = (QuantityAttributeComponent) obj2;
                View view2 = (View) obj;
                int i5 = QuantityAttributeComponent.f73853c;
                if (viewGroup.getWidth() > 0) {
                    if (quantityAttributeComponent.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_18dp) + view.getWidth() >= viewGroup.getWidth()) {
                        view2.setVisibility(8);
                    }
                }
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                f2.j0((f2) obj4, (in.swiggy.android.widget.instamart.item.component.shoppingList.b) obj3, (String) obj2, (String) obj);
                break;
            default:
                ImageView imageView = (ImageView) obj4;
                String strB = ((in.swiggy.android.dls.imageloading.h) obj3).b(imageView.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_30dp), 0, (String) obj2);
                imageView.setTag(imageView.getId(), strB);
                ((in.swiggy.android.dls.imageloading.g) obj).a(strB, imageView, new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(imageView, strB));
                break;
        }
    }
}
