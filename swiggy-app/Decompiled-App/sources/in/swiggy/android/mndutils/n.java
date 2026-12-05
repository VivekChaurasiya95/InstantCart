package in.swiggy.android.mndutils;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.a0;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.q;
import androidx.camera.camera2.internal.compat.v;
import androidx.camera.camera2.internal.y;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.processing.o;
import androidx.compose.runtime.h1;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.caverock.androidsvg.q1;
import com.google.android.datatransport.cct.internal.ComplianceData$ProductIdOrigin;
import com.google.android.datatransport.cct.internal.p;
import com.google.android.datatransport.cct.internal.s;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.gms.ads.internal.client.b2;
import com.google.android.gms.internal.measurement.zzdq;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.h0;
import com.google.android.gms.measurement.internal.t1;
import com.google.android.play.core.integrity.t;
import com.google.android.play.core.integrity.x;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.swiggy.android.dw.schema.model.v2.k0;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import in.swiggy.address.v5.ui.map.j;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.search.result.overlays.p0;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.widget.instamart.item.component.e0;
import in.swiggy.dls.componentkit.basecrouton.models.d0;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.do_component_kit.databinding.f1;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.u;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.n;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class n implements androidx.camera.core.impl.utils.futures.c, t1, com.google.android.play.integrity.internal.i, com.swiggy.android.dw.schema.mutator.a, in.swiggy.android.dls.imageloading.b, in.swiggy.android.dls.imageloading.f, in.swiggy.android.commonsui.ui.fragment.f, u, rx.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57223a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f57224c;

    public n(Context context, int i2) {
        this.f57223a = i2;
        context.getClass();
        switch (i2) {
            case 25:
                z zVarD = androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_popup, null, false, null);
                zVarD.getClass();
                f1 f1Var = (f1) zVarD;
                this.f57224c = f1Var;
                f1Var.w.setLayoutManager(new LinearLayoutManager(context));
                break;
            default:
                this.b = context;
                this.f57224c = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(this, 14));
                break;
        }
    }

    public static String g(Object obj) {
        if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b) {
            return CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE;
        }
        if (obj instanceof VideoCard) {
            return CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO;
        }
        if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) {
            return "lottie";
        }
        if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a) {
            return "dynamic_widget";
        }
        return null;
    }

    public static String h(in.swiggy.android.track.v4.viewmodels.immersiveads.e eVar) {
        if ((eVar instanceof in.swiggy.android.track.v4.viewmodels.immersiveads.a) || (eVar instanceof in.swiggy.android.track.v4.viewmodels.immersiveads.d)) {
            return CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE;
        }
        if (eVar instanceof in.swiggy.android.track.v4.viewmodels.immersiveads.m) {
            return CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO;
        }
        if (eVar instanceof in.swiggy.android.track.v4.viewmodels.immersiveads.k) {
            return "lottie";
        }
        if (eVar instanceof in.swiggy.android.track.v4.viewmodels.immersiveads.c) {
            return "dynamic_widget";
        }
        return null;
    }

    public static AnalyticsData i(in.swiggy.android.track.v4.viewmodels.immersiveads.e eVar) {
        if (eVar instanceof in.swiggy.android.track.v4.viewmodels.immersiveads.a) {
            return ((in.swiggy.android.track.v4.viewmodels.immersiveads.a) eVar).o.o.c();
        }
        if (eVar instanceof in.swiggy.android.track.v4.viewmodels.immersiveads.d) {
            return ((in.swiggy.android.track.v4.viewmodels.immersiveads.d) eVar).o.c();
        }
        if (eVar instanceof in.swiggy.android.track.v4.viewmodels.immersiveads.m) {
            return ((in.swiggy.android.track.v4.viewmodels.immersiveads.m) eVar).o.getAnalytics();
        }
        if (eVar instanceof in.swiggy.android.track.v4.viewmodels.immersiveads.k) {
            return ((in.swiggy.android.track.v4.viewmodels.immersiveads.k) eVar).o.b();
        }
        if (eVar instanceof in.swiggy.android.track.v4.viewmodels.immersiveads.c) {
            return ((in.swiggy.android.track.v4.viewmodels.immersiveads.c) eVar).o.b();
        }
        return null;
    }

    public static String k(Object obj) {
        AnalyticsData analyticsDataB;
        if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b) {
            return ((in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b) obj).g();
        }
        if (obj instanceof VideoCard) {
            return ((VideoCard) obj).getId();
        }
        if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) {
            return ((in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) obj).g();
        }
        if (!(obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a) || (analyticsDataB = ((in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a) obj).b()) == null) {
            return null;
        }
        return analyticsDataB.getValue();
    }

    public static String n(String str, boolean z) {
        return in.swiggy.android.feature.egregiouscart.d.f(str, "current_view", z ? "map" : "ImmersiveAds");
    }

    public static ThirdPartyAdsTracker o(Object obj) {
        if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b) {
            return ((in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b) obj).f();
        }
        if (obj instanceof VideoCard) {
            return ((VideoCard) obj).getExternalMarketing();
        }
        if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) {
            return ((in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) obj).f();
        }
        if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a) {
            return ((in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a) obj).f();
        }
        return null;
    }

    public static String t(Object obj) {
        AnalyticsData analyticsDataB;
        if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b) {
            AnalyticsData analyticsDataC = ((in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b) obj).c();
            if (analyticsDataC != null) {
                return analyticsDataC.getScreenName();
            }
            return null;
        }
        if (obj instanceof VideoCard) {
            AnalyticsData analytics = ((VideoCard) obj).getAnalytics();
            if (analytics != null) {
                return analytics.getScreenName();
            }
            return null;
        }
        if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) {
            AnalyticsData analyticsDataB2 = ((in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) obj).b();
            if (analyticsDataB2 != null) {
                return analyticsDataB2.getScreenName();
            }
            return null;
        }
        if (!(obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a) || (analyticsDataB = ((in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a) obj).b()) == null) {
            return null;
        }
        return analyticsDataB.getScreenName();
    }

    public static String w(String str, boolean z) {
        return in.swiggy.android.feature.egregiouscart.d.f(str, CTAData.TYPE_TRANSITION, z ? "Auto" : "manual");
    }

    public void A(Order order) {
        in.swiggy.android.analytics.firebase.b bVar = (in.swiggy.android.analytics.firebase.b) this.b;
        AppType appType = (AppType) this.f57224c;
        appType.getClass();
        String str = in.swiggy.android.analytics.firebase.e.f30004a[appType.ordinal()] == 1 ? "toing_firstorder" : "first_order_firebase";
        Bundle bundleB = com.airbnb.lottie.compose.a.b(FirebaseAnalytics.Param.CURRENCY, "INR");
        if (order != null) {
            String str2 = order.mOrderId;
            if (str2 == null) {
                str2 = "";
            }
            bundleB.putString(FirebaseAnalytics.Param.TRANSACTION_ID, str2);
            bundleB.putDouble("value", order.mTotalAmount);
        }
        bVar.b(str, bundleB);
    }

    public void B() {
        in.swiggy.android.analytics.firebase.b bVar = (in.swiggy.android.analytics.firebase.b) this.b;
        Bundle bundle = new Bundle();
        bundle.putString("manufacturer", Build.MANUFACTURER);
        String str = Build.MODEL;
        bundle.putString("device_model", str != null ? com.airbnb.lottie.compose.a.m("\\s", str, "") : null);
        bundle.putString("os_version", Build.VERSION.RELEASE);
        bVar.b("homepage_viewed", bundle);
    }

    public void C(String str, String str2, Double d2) {
        double dDoubleValue = d2.doubleValue();
        str.getClass();
        str2.getClass();
        if (((AppType) this.f57224c) != AppType.Instamart) {
            return;
        }
        in.swiggy.android.analytics.firebase.b bVar = (in.swiggy.android.analytics.firebase.b) this.b;
        Bundle bundleG = a1.g(FirebaseAnalytics.Param.CURRENCY, "INR", "item_id", str2);
        bundleG.putString(FirebaseAnalytics.Param.ITEM_NAME, str);
        bundleG.putDouble("currency_value", dDoubleValue);
        bVar.b("instamart_add_to_cart", bundleG);
    }

    public void D(String str, String str2, Double d2) {
        double dDoubleValue = d2.doubleValue();
        str.getClass();
        str2.getClass();
        if (((AppType) this.f57224c) != AppType.Instamart) {
            return;
        }
        in.swiggy.android.analytics.firebase.b bVar = (in.swiggy.android.analytics.firebase.b) this.b;
        Bundle bundleG = a1.g(FirebaseAnalytics.Param.CURRENCY, "INR", "item_id", str2);
        bundleG.putString(FirebaseAnalytics.Param.ITEM_NAME, str);
        bundleG.putDouble("currency_value", dDoubleValue);
        bVar.b(FirebaseAnalytics.Event.REMOVE_FROM_CART, bundleG);
    }

    public void E(MenuItem menuItem) {
        in.swiggy.android.analytics.firebase.b bVar = (in.swiggy.android.analytics.firebase.b) this.b;
        AppType appType = (AppType) this.f57224c;
        appType.getClass();
        String str = in.swiggy.android.analytics.firebase.c.f30002a[appType.ordinal()] == 1 ? "toing_addtocart" : "food_add_to_cart";
        Bundle bundleB = com.airbnb.lottie.compose.a.b(FirebaseAnalytics.Param.CURRENCY, "INR");
        if (menuItem != null) {
            bundleB.putString("item_id", menuItem.mId);
            bundleB.putString(FirebaseAnalytics.Param.ITEM_NAME, menuItem.mName);
        }
        bVar.b(str, bundleB);
    }

    public void F(HashMap map) {
        in.swiggy.android.analytics.firebase.b bVar = (in.swiggy.android.analytics.firebase.b) this.b;
        Bundle bundleB = com.airbnb.lottie.compose.a.b(FirebaseAnalytics.Param.CURRENCY, "INR");
        bundleB.putString(FirebaseAnalytics.Param.COUPON, (String) map.get("coupon_applied"));
        bundleB.putString("value", (String) map.get("total_amount"));
        bVar.b("order_confirmation_failed", bundleB);
    }

    public void G(Order order) {
        in.swiggy.android.analytics.firebase.b bVar = (in.swiggy.android.analytics.firebase.b) this.b;
        AppType appType = (AppType) this.f57224c;
        appType.getClass();
        String str = in.swiggy.android.analytics.firebase.f.f30005a[appType.ordinal()] == 1 ? "toing_purchase" : "ecommerce_purchase";
        Bundle bundleB = com.airbnb.lottie.compose.a.b(FirebaseAnalytics.Param.CURRENCY, "INR");
        if (order != null) {
            String str2 = order.mCouponApplied;
            if (str2 == null) {
                str2 = "";
            }
            bundleB.putString(FirebaseAnalytics.Param.COUPON, str2);
            bundleB.putDouble("value", order.mTotalAmount);
        }
        bVar.b(str, bundleB);
    }

    public void H() {
        in.swiggy.android.analytics.firebase.b bVar = (in.swiggy.android.analytics.firebase.b) this.b;
        Bundle bundle = new Bundle();
        bundle.putString("manufacturer", Build.MANUFACTURER);
        String str = Build.MODEL;
        bundle.putString("device_model", str != null ? com.airbnb.lottie.compose.a.m("\\s", str, "") : null);
        bundle.putString("os_version", Build.VERSION.RELEASE);
        bVar.b("toing_homepageview", bundle);
    }

    public void I() {
        ((in.swiggy.android.analytics.firebase.b) this.b).b("toing_signup", new Bundle());
    }

    public void L(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        executor.getClass();
        stateCallback.getClass();
        try {
            ((CameraManager) this.b).openCamera(str, new y(executor, stateCallback), ((v) this.f57224c).b);
        } catch (CameraAccessException e2) {
            throw new CameraAccessExceptionCompat(e2);
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        switch (this.f57223a) {
            case 18:
                break;
            case 23:
                ((e0) this.b).f73948l = null;
                in.swiggy.android.clusterwidget.databinding.g gVar = (in.swiggy.android.clusterwidget.databinding.g) this.f57224c;
                if (((FrameLayout) gVar.b).getVisibility() == 0) {
                    ((FrameLayout) gVar.b).setVisibility(8);
                }
                break;
            default:
                Integer num = ((d0) this.b).f80009e;
                if (num != null) {
                    CroutonView croutonView = (CroutonView) this.f57224c;
                    croutonView.getBinding().f80508m.setImageResource(num.intValue());
                }
                break;
        }
    }

    public void N(androidx.camera.core.impl.utils.executor.k kVar, a0 a0Var) {
        q qVar;
        v vVar = (v) this.f57224c;
        synchronized (vVar.f1031a) {
            try {
                qVar = (q) vVar.f1031a.get(a0Var);
                if (qVar == null) {
                    qVar = new q(kVar, a0Var);
                    vVar.f1031a.put(a0Var, qVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((CameraManager) this.b).registerAvailabilityCallback(qVar, vVar.b);
    }

    public void O() {
        this.f57224c = null;
    }

    public void P(s sVar) {
        this.b = sVar;
    }

    public void Q(ComplianceData$ProductIdOrigin complianceData$ProductIdOrigin) {
        this.f57224c = complianceData$ProductIdOrigin;
    }

    public void R(CameraManager.AvailabilityCallback availabilityCallback) {
        q qVar;
        if (availabilityCallback != null) {
            v vVar = (v) this.f57224c;
            synchronized (vVar.f1031a) {
                qVar = (q) vVar.f1031a.remove(availabilityCallback);
            }
        } else {
            qVar = null;
        }
        if (qVar != null) {
            synchronized (qVar.f1000c) {
                qVar.f1001d = true;
            }
        }
        ((CameraManager) this.b).unregisterAvailabilityCallback(qVar);
    }

    @Override // com.google.android.play.integrity.internal.k
    public /* bridge */ /* synthetic */ Object a() {
        com.google.android.play.integrity.internal.h hVar = (com.google.android.play.integrity.internal.h) this.f57224c;
        return new com.google.android.play.core.integrity.m((t) ((com.google.android.play.integrity.internal.h) this.b).a(), (x) hVar.a());
    }

    public p b() {
        return new p((s) this.b, (ComplianceData$ProductIdOrigin) this.f57224c);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        final b2 b2Var = (b2) this.b;
        if (((Boolean) ((Function0) b2Var.f20071m).invoke()).booleanValue()) {
            final com.airbnb.lottie.network.f fVar = (com.airbnb.lottie.network.f) this.f57224c;
            ((Function1) fVar.f14457c).invoke(new Function1() { // from class: in.swiggy.android.feature.home.recordpermission.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    b2 b2Var2 = b2Var;
                    j jVar = new j(b2Var2, zBooleanValue, fVar, 5);
                    if (((j9) b2Var2.f20070l) != null) {
                        n.w(LifecycleOwnerKt.getLifecycleScope((AppCompatActivity) b2Var2.f20062d), null, null, new RecordAudioPermissionDelegate$runPermissionCallbackIfCurrent$1(b2Var2, jVar, null), 3);
                    } else if (((Boolean) ((Function0) b2Var2.f20071m).invoke()).booleanValue()) {
                        jVar.invoke();
                    }
                    return Unit.f87273a;
                }
            });
        }
    }

    public ICartService d(Restaurant restaurant) {
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) this.b;
        String str = restaurant != null ? restaurant.mId : null;
        if (str == null) {
            str = "";
        }
        return CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        b2 b2Var = (b2) this.b;
        if (((Boolean) ((Function0) b2Var.f20071m).invoke()).booleanValue()) {
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) b2Var.f20064f;
            String str = b2Var.f20060a;
            ((in.swiggy.android.mxn.feature.floatingwidget.view.a) b2Var.f20061c).getClass();
            ((in.swiggy.android.analytics.interfaces.a) b2Var.f20064f).d(aVar.s(str, "click-microphone-permission-card", "deny", 9999, in.swiggy.android.searchutils.c.k(null, null), b2Var.a()));
        }
    }

    public void f(com.google.android.exoplayer2.extractor.l lVar, com.google.android.exoplayer2.extractor.ts.d0 d0Var) {
        com.google.android.exoplayer2.extractor.v[] vVarArr = (com.google.android.exoplayer2.extractor.v[]) this.f57224c;
        for (int i2 = 0; i2 < vVarArr.length; i2++) {
            d0Var.a();
            d0Var.b();
            com.google.android.exoplayer2.extractor.v vVarY = lVar.y(d0Var.f17579c, 3);
            o0 o0Var = (o0) ((List) this.b).get(i2);
            String str = o0Var.f18089l;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String strValueOf = String.valueOf(str);
            com.google.android.exoplayer2.util.c.f(z, strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "));
            String str2 = o0Var.f18079a;
            if (str2 == null) {
                d0Var.b();
                str2 = (String) d0Var.f17581e;
            }
            n0 n0Var = new n0();
            n0Var.f18058a = str2;
            n0Var.f18067k = str;
            n0Var.f18060d = o0Var.f18081d;
            n0Var.f18059c = o0Var.f18080c;
            n0Var.C = o0Var.D;
            n0Var.f18069m = o0Var.n;
            vVarY.b(new o0(n0Var));
            vVarArr[i2] = vVarY;
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        switch (this.f57223a) {
            case 18:
                AppCompatImageView appCompatImageView = (AppCompatImageView) this.b;
                appCompatImageView.post(new in.swiggy.android.commonsui.bindingadapters.b(17, appCompatImageView, (Function0) this.f57224c));
                break;
            case 23:
                in.swiggy.android.clusterwidget.databinding.g gVar = (in.swiggy.android.clusterwidget.databinding.g) this.f57224c;
                if (((FrameLayout) gVar.b).getVisibility() != 0) {
                    ((FrameLayout) gVar.b).setVisibility(0);
                    break;
                }
                break;
        }
    }

    public CameraCharacteristics l(String str) throws CameraAccessExceptionCompat {
        try {
            return ((CameraManager) this.b).getCameraCharacteristics(str);
        } catch (CameraAccessException e2) {
            throw new CameraAccessExceptionCompat(e2);
        }
    }

    public Set m() {
        return Collections.EMPTY_SET;
    }

    @Override // io.reactivex.u
    public void onError(Throwable th) {
        ((u) this.f57224c).onError(th);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onFailure(Throwable th) {
        int i2 = ((androidx.camera.core.processing.m) this.b).f1805f;
        if (i2 == 2 && (th instanceof CancellationException)) {
            in.swiggy.android.instamart_widgets.di.b.s("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
        } else {
            in.swiggy.android.instamart_widgets.di.b.i0("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: ".concat(in.swiggy.android.dovoucher.di.a.k(i2)), th);
        }
    }

    @Override // io.reactivex.u
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.replace((AtomicReference) this.b, bVar);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onSuccess(Object obj) {
        switch (this.f57223a) {
            case 2:
                androidx.camera.core.processing.n nVar = (androidx.camera.core.processing.n) obj;
                nVar.getClass();
                try {
                    ((o) ((androidx.camera.core.imagecapture.k) this.f57224c).f1365c).b(nVar);
                } catch (ProcessingException e2) {
                    in.swiggy.android.instamart_widgets.di.b.v("DualSurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e2);
                    return;
                }
                break;
            default:
                ((u) this.f57224c).onSuccess(obj);
                break;
        }
    }

    public in.swiggy.android.analytics.gtm.c p(String str, Object obj, int i2, int i3, String str2, Boolean bool) {
        AnalyticsData analyticsDataB;
        boolean z = obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b;
        if (z || (obj instanceof VideoCard) || (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) || (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a)) {
            if (z) {
                analyticsDataB = ((in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b) obj).c();
            } else if (obj instanceof VideoCard) {
                analyticsDataB = ((VideoCard) obj).getAnalytics();
            } else if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) {
                analyticsDataB = ((in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) obj).b();
            } else {
                analyticsDataB = obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a ? ((in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a) obj).b() : null;
            }
            if (analyticsDataB != null) {
                String context = analyticsDataB.getContext();
                if (context == null) {
                    context = analyticsDataB.getContext();
                } else if (bool != null) {
                    context = n(context, bool.equals(Boolean.TRUE));
                }
                return ((in.swiggy.android.analytics.interfaces.a) this.b).s(analyticsDataB.getScreenName(), str, analyticsDataB.getValue(), i2, context, q(str2, i3, g(obj), analyticsDataB.getExtraData()));
            }
        }
        return null;
    }

    public LinkedHashMap q(String str, int i2, String str2, Map map) {
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i2));
        linkedHashMap.put("requestId", str);
        if (!linkedHashMap.containsKey("type")) {
            if (str2 == null) {
                str2 = "-";
            }
            linkedHashMap.put("type", str2);
        }
        if (((BusinessLine) this.f57224c) == BusinessLine.Instamart) {
            linkedHashMap.put("bl", "IM");
        }
        return linkedHashMap;
    }

    public List r() {
        return (List) this.b;
    }

    @Override // rx.f
    public void request(long j2) {
        rx.internal.operators.h hVar = (rx.internal.operators.h) this.f57224c;
        if (hVar.f91008e == Thread.currentThread()) {
            ((rx.f) this.b).request(j2);
        } else {
            hVar.f91009f.b.c(new rx.internal.operators.g(this, j2));
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void s(Drawable drawable) {
        p0.g((Ref$BooleanRef) this.b, (h1) this.f57224c, drawable);
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public void u() {
        p0.g((Ref$BooleanRef) this.b, (h1) this.f57224c, null);
    }

    @Override // com.swiggy.android.dw.schema.mutator.a
    public m1 v() {
        k0 k0Var = (k0) this.b;
        k0 k0Var2 = (k0) this.f57224c;
        if (k0Var2 == null) {
            return k0Var;
        }
        String str = k0Var2.b;
        k1 k1Var = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        new k0(str, k1Var, str);
        return k0.c(k0Var, null, in.swiggy.android.widget.multisizemxn.item.n.u(k0Var.f26049c, k0Var2.f26049c, k1Var), (String) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(k0Var.f26050d, k0Var2.f26050d, str), 1);
    }

    public void x(String str, String str2, Bundle bundle, long j2) {
        try {
            ((zzdq) this.b).zza(str, str2, bundle, j2);
        } catch (RemoteException e2) {
            com.google.android.gms.measurement.internal.f1 f1Var = ((AppMeasurementDynamiteService) this.f57224c).f21316a;
            if (f1Var != null) {
                h0 h0Var = f1Var.f21418i;
                com.google.android.gms.measurement.internal.f1.d(h0Var);
                h0Var.f21446j.c("Event interceptor threw exception", e2);
            }
        }
    }

    public boolean y() {
        return ((in.swiggy.android.analytics.firebase.b) this.b).f30000c;
    }

    public void z(String str, HashMap map) {
        in.swiggy.android.analytics.firebase.b bVar = (in.swiggy.android.analytics.firebase.b) this.b;
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Boolean) {
                bundle.putBoolean(str2, ((Boolean) value).booleanValue());
            } else if (value instanceof String) {
                bundle.putString(str2, (String) value);
            } else if (value instanceof Double) {
                bundle.putDouble(str2, ((Number) value).doubleValue());
            } else if (value instanceof Long) {
                bundle.putLong(str2, ((Number) value).longValue());
            }
        }
        bVar.b(str, bundle);
    }

    private final void J() {
    }

    private final void K() {
    }

    public /* synthetic */ n(Object obj, Object obj2, boolean z, int i2) {
        this.f57223a = i2;
        this.b = obj;
        this.f57224c = obj2;
    }

    public /* synthetic */ n(int i2, Object obj, Object obj2) {
        this.f57223a = i2;
        this.f57224c = obj;
        this.b = obj2;
    }

    public n(k0 k0Var, k0 k0Var2) {
        this.f57223a = 13;
        k0Var.getClass();
        this.b = k0Var;
        this.f57224c = k0Var2;
    }

    public n(in.swiggy.android.repositories.interfaces.a aVar, SharedPreferences sharedPreferences) {
        this.f57223a = 0;
        aVar.getClass();
        sharedPreferences.getClass();
        this.b = aVar;
        this.f57224c = sharedPreferences;
    }

    public n(Context context, LocationManager locationManager) {
        this.f57223a = 20;
        context.getClass();
        locationManager.getClass();
        this.b = context;
        this.f57224c = locationManager;
    }

    public n(ICartServiceProvider iCartServiceProvider, in.swiggy.android.listingkit.interfaces.x xVar) {
        this.f57223a = 22;
        iCartServiceProvider.getClass();
        xVar.getClass();
        this.b = iCartServiceProvider;
        this.f57224c = xVar;
    }

    public n(q1 q1Var) {
        this.f57223a = 5;
        this.b = q1Var;
    }

    public n(in.swiggy.android.analytics.firebase.b bVar, SharedPreferences sharedPreferences, AppType appType) {
        this.f57223a = 15;
        bVar.getClass();
        sharedPreferences.getClass();
        appType.getClass();
        this.b = bVar;
        this.f57224c = appType;
    }

    public n(in.swiggy.android.analytics.interfaces.a aVar, BusinessLine businessLine) {
        this.f57223a = 21;
        aVar.getClass();
        businessLine.getClass();
        this.b = aVar;
        this.f57224c = businessLine;
    }

    public n(List list) {
        this.f57223a = 7;
        this.b = list;
        this.f57224c = new com.google.android.exoplayer2.extractor.v[list.size()];
    }

    public n(Context context, v vVar) {
        this.f57223a = 1;
        this.b = (CameraManager) context.getSystemService("camera");
        this.f57224c = vVar;
    }

    public n(byte[] bArr, byte[] bArr2) {
        this.f57223a = 12;
        if (bArr != null) {
            this.b = bArr;
            if (bArr2 != null) {
                this.f57224c = bArr2;
                return;
            } else {
                com.google.gson.internal.c.t("The authentication tag must not be null");
                throw null;
            }
        }
        com.google.gson.internal.c.t("The cipher text must not be null");
        throw null;
    }

    public n(int i2) {
        this.f57223a = i2;
        switch (i2) {
            case 11:
                com.mixpanel.android.mpmetrics.m mVar = new com.mixpanel.android.mpmetrics.m();
                mVar.b = new JSONObject();
                this.b = new com.google.android.exoplayer2.text.cea.i(mVar);
                break;
        }
    }
}
