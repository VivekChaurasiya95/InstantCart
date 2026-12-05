package in.swiggy.android.nux.databinding;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.camera2.internal.f2;
import androidx.compose.runtime.s0;
import androidx.databinding.ObservableField;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.juspay.services.HyperServices;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.imCart.g0;
import in.swiggy.android.nux.loginsignup.e0;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive.RiveEventAction;
import in.swiggy.android.widgetitem.dishfirst.item.RecommendedDishFirstImmersiveItem;
import in.swiggy.dls.componentkit.coupons.ui.CouponCardView;
import in.swiggy.dls.componentkit.nba.NBAItem;
import in.swiggy.dls.componentkit.reminderWidgetV2.ui.ReminderWidgetV2Item;
import in.swiggy.dls.do_component_kit.offerwidget.v1.AddonOfferItemV1;
import in.swiggy.dls.do_component_kit.offerwidget.v3.AddonOfferItemV3;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferTabbedPageV3;
import in.swiggy.dls.im.componentkit.image.ZoomableImageView;
import java.io.File;
import java.io.FileInputStream;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlinx.coroutines.flow.q0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 implements androidx.databinding.i, in.swiggy.android.payment.utility.a, com.google.android.gms.tasks.f, in.swiggy.android.view.overscroll.recycler.a, in.swiggy.android.rive.g, in.swiggy.android.dls.imageloading.c, g0, in.swiggy.android.dls.imageloading.f, org.chromium.net.c, rx.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60549a;
    public Object b;

    public a0(byte b, int i2) {
        this.f60549a = i2;
        switch (i2) {
            case 9:
                this.b = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
                break;
            case 20:
                this.b = new io.ktor.util.collections.a();
                break;
            case 23:
                this.b = new org.jose4j.base64url.internal.apache.commons.codec.binary.a(-1, true, null);
                break;
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        switch (this.f60549a) {
            case 10:
                ((RecommendedDishFirstImmersiveItem) this.b).f79472a.f80587i.setVisibility(8);
                break;
            case 11:
                CouponCardView couponCardView = (CouponCardView) this.b;
                Drawable drawable = couponCardView.getContext().getDrawable(in.swiggy.dls.componentkit.f.dls_ck_imagecard_placeholder_medium_light);
                ImageView imageView = (ImageView) couponCardView.f80305a.f79270j;
                androidx.work.impl.utils.a.q(imageView, false);
                imageView.setImageDrawable(drawable);
                break;
            case 12:
                ((NBAItem) this.b).f81186a.f80419e.setVisibility(8);
                break;
            case 13:
                AppCompatImageView appCompatImageView = ((ReminderWidgetV2Item) this.b).f81745a.B;
                appCompatImageView.getClass();
                androidx.work.impl.utils.a.f(appCompatImageView, false);
                break;
            case 14:
                in.swiggy.android.nux.fragments.b.P((ImageView) this.b, false);
                break;
            case 15:
                ((AddonOfferItemV1) this.b).f83037c.setBackground(null);
                break;
            case 16:
                ((AddonOfferItemV3) this.b).f83114e.setBackground(null);
                break;
            case 17:
                ((OfferTabbedPageV3) this.b).b.x.setImageDrawable(null);
                break;
            default:
                ((in.swiggy.dls.im.componentkit.items.viewholder.b) this.b).w.getClass();
                break;
        }
    }

    @Override // in.swiggy.android.rive.g
    public void Q(RiveEventAction riveEventAction) {
        ((in.swiggy.android.widget.background.layout.compose.factory.d) this.b).c(new in.swiggy.android.widget.background.layout.compose.kit.h(riveEventAction.getKey()));
    }

    @Override // in.swiggy.android.dls.imageloading.c
    public void R(String str, in.swiggy.android.dls.imageloading.b bVar) {
        str.getClass();
        f2 f2Var = (f2) this.b;
        Context applicationContext = ((in.swiggy.android.commonsui.utils.dls.i) f2Var.f1069d).b.getApplicationContext();
        applicationContext.getClass();
        in.swiggy.android.commonsui.utils.dls.b bVar2 = new in.swiggy.android.commonsui.utils.dls.b(applicationContext, str, bVar);
        in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.b(applicationContext).f(applicationContext);
        eVar.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) f2Var.f1068c;
        sharedPreferences.getClass();
        com.facebook.appevents.j.O(sharedPreferences.getString("image_decoding_rgb_565_enabled", "true"), true);
        androidx.appcompat.widget.a aVar = new androidx.appcompat.widget.a(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, true);
        com.bumptech.glide.l lVarA = ((com.bumptech.glide.l) ((com.bumptech.glide.l) eVar.l().v(in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color)).X(str).C(new com.bumptech.glide.load.engine.d(BucketKey$BucketKeyValue.AGGRESSIVE))).K(bVar2).a(new in.swiggy.android.commonsui.glide.g(applicationContext, true));
        com.bumptech.glide.load.resource.drawable.d dVar = new com.bumptech.glide.load.resource.drawable.d();
        dVar.f15532a = aVar;
        lVarA.d0(dVar).b0();
    }

    public void T(String str, boolean z) {
        ((in.swiggy.android.analytics.newrelic.b) this.b).a("signup_completed", p0.e(new Pair("source", str), new Pair("email_id_added", Boolean.valueOf(z))));
    }

    public void Z(in.swiggy.dls.componentkit.view.recycler.c cVar) {
        cVar.getClass();
        androidx.activity.a.z(((io.ktor.util.collections.a) this.b).a(cVar));
    }

    @Override // in.swiggy.android.payment.utility.a
    public void a() {
        in.swiggy.android.payment.utility.juspay.b bVar = (in.swiggy.android.payment.utility.juspay.b) this.b;
        bVar.f61790m = false;
        bVar.t.onNext(Unit.f87273a);
    }

    public void a0(String str, boolean z) {
        in.swiggy.android.commons.utils.w.e("GAPUtils", "Cust Id: " + str + " Logged In State: " + z);
        com.google.android.gms.analytics.e eVar = (com.google.android.gms.analytics.e) ((CommonAppApplication) ((in.swiggy.android.interfaces.e) this.b)).Z.getF87262a();
        eVar.e("&uid", str);
        if (z) {
            com.google.android.gms.analytics.c cVar = new com.google.android.gms.analytics.c();
            cVar.b("&ec", "User Status");
            cVar.b("&ea", "Logged In");
            eVar.d(cVar.a());
            return;
        }
        com.google.android.gms.analytics.c cVar2 = new com.google.android.gms.analytics.c();
        cVar2.b("&ec", "User Status");
        cVar2.b("&ea", "Logged Out");
        eVar.d(cVar2.a());
    }

    @Override // androidx.databinding.i
    public void b() {
        ObservableField observableField;
        c0 c0Var = (c0) this.b;
        String strS = com.bumptech.glide.d.S(c0Var.E);
        e0 e0Var = c0Var.J;
        if (e0Var == null || (observableField = e0Var.c0) == null) {
            return;
        }
        observableField.f(strS);
    }

    @Override // in.swiggy.android.payment.utility.a
    public void c(String str, String str2) {
        in.swiggy.android.payment.utility.juspay.b bVar = (in.swiggy.android.payment.utility.juspay.b) this.b;
        bVar.f61785h = str;
        bVar.f61786i = str2;
        JSONObject jSONObject = new JSONObject(kotlin.jvm.internal.m.t().c(new in.swiggy.android.tejas.payment.model.juspay.request.r(new in.swiggy.android.tejas.payment.model.juspay.request.r.a(str))));
        HyperServices hyperServices = bVar.f61784g;
        if (hyperServices != null) {
            hyperServices.process(jSONObject);
        }
        bVar.j(jSONObject);
    }

    @Override // in.swiggy.android.payment.utility.a
    public void e() {
        in.swiggy.android.payment.utility.juspay.b bVar = (in.swiggy.android.payment.utility.juspay.b) this.b;
        bVar.f61790m = false;
        bVar.t.onNext(Unit.f87273a);
    }

    @Override // rx.b
    public void f(rx.j jVar) {
        rx.h hVarA = ((rx.i) this.b).a();
        jVar.f91066a.c(hVarA);
        rx.internal.operators.c cVar = new rx.internal.operators.c(jVar, hVarA);
        long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        rx.subscriptions.b bVar = new rx.subscriptions.b(1);
        rx.g gVar = new rx.g(hVarA, nanos, nanos, bVar, cVar, 60000000000L);
        rx.subscriptions.b bVar2 = new rx.subscriptions.b(1);
        bVar.c(bVar2);
        bVar2.c(hVarA.d(gVar, 0L, TimeUnit.MINUTES));
    }

    @Override // org.chromium.net.c
    public FileChannel g() {
        return new FileInputStream((File) this.b).getChannel();
    }

    @Override // in.swiggy.android.imCart.g0
    public q0 h() {
        return (q0) this.b;
    }

    @Override // in.swiggy.android.view.overscroll.recycler.a
    public boolean i() {
        return !((RecyclerView) ((com.google.net.cronet.okhttptransport.b) this.b).f23455a).canScrollVertically(-1);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        switch (this.f60549a) {
            case 10:
                ((RecommendedDishFirstImmersiveItem) this.b).f79472a.f80587i.setVisibility(0);
                break;
            case 11:
                CouponCardView couponCardView = (CouponCardView) this.b;
                if (couponCardView.getDataModel() == null) {
                    androidx.work.impl.utils.a.q((ImageView) couponCardView.f80305a.f79270j, false);
                }
                break;
            case 12:
                break;
            case 13:
                AppCompatImageView appCompatImageView = ((ReminderWidgetV2Item) this.b).f81745a.B;
                appCompatImageView.getClass();
                androidx.work.impl.utils.a.q(appCompatImageView, false);
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                break;
            default:
                in.swiggy.dls.im.componentkit.items.viewholder.b bVar = (in.swiggy.dls.im.componentkit.items.viewholder.b) this.b;
                ((ZoomableImageView) bVar.u.f31141c).post(new in.swiggy.android.widget.multisizemxn.item.e(bVar, 24));
                bVar.w.getClass();
                break;
        }
    }

    public ArrayList k(List list) {
        int i2;
        List list2 = list;
        ArrayList arrayListS = androidx.activity.a.s(list2);
        int size = list2.size();
        int i3 = 1;
        while (i3 < size) {
            in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) list2.get(i3 - 1);
            in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) list2.get(i3);
            eVar.getClass();
            eVar2.getClass();
            double d2 = eVar.f85061a;
            double d3 = eVar.b;
            double d4 = eVar2.f85061a;
            double d5 = (eVar2.b * 0.017453292519943295d) - (d3 * 0.017453292519943295d);
            double dAtan = Math.atan(Math.tan(d2 * 0.017453292519943295d) * 0.996647189328169d);
            double dAtan2 = Math.atan(Math.tan(d4 * 0.017453292519943295d) * 0.996647189328169d);
            double dCos = Math.cos(dAtan);
            double dCos2 = Math.cos(dAtan2);
            double dSin = Math.sin(dAtan);
            double dSin2 = Math.sin(dAtan2);
            double d6 = dCos * dCos2;
            double d7 = dSin * dSin2;
            double d8 = 0.0d;
            double d9 = 0.0d;
            double d10 = 0.0d;
            int i4 = 0;
            double d11 = d5;
            while (true) {
                if (i4 >= 20) {
                    i2 = size;
                    break;
                }
                double dCos3 = Math.cos(d11);
                double dSin3 = Math.sin(d11);
                double d12 = dCos2 * dSin3;
                double d13 = (dCos * dSin2) - ((dSin * dCos2) * dCos3);
                i2 = size;
                int i5 = i4;
                double dSqrt = Math.sqrt((d13 * d13) + (d12 * d12));
                double d14 = dSin;
                double d15 = (dCos3 * d6) + d7;
                double dAtan3 = Math.atan2(dSqrt, d15);
                double d16 = dSqrt == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0.0d : (dSin3 * d6) / dSqrt;
                double d17 = 1.0d - (d16 * d16);
                double d18 = d17 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0.0d : d15 - ((d7 * 2.0d) / d17);
                double d19 = 0.006739496756586903d * d17;
                double d20 = ((((((320.0d - (175.0d * d19)) * d19) - 768.0d) * d19) + 4096.0d) * (d19 / 16384.0d)) + 1.0d;
                double d21 = (((((74.0d - (47.0d * d19)) * d19) - 128.0d) * d19) + 256.0d) * (d19 / 1024.0d);
                double d22 = (((4.0d - (d17 * 3.0d)) * 0.0033528106718309896d) + 4.0d) * 2.0955066698943685E-4d * d17;
                double d23 = d18 * d18;
                double d24 = ((((((d23 * 2.0d) - 1.0d) * d15) - (((d23 * 4.0d) - 3.0d) * ((((dSqrt * 4.0d) * dSqrt) - 3.0d) * ((d21 / 6.0d) * d18)))) * (d21 / 4.0d)) + d18) * d21 * dSqrt;
                double d25 = ((((((((2.0d * d18) * d18) - 1.0d) * d22 * d15) + d18) * dSqrt * d22) + dAtan3) * (1.0d - d22) * 0.0033528106718309896d * d16) + d5;
                if (Math.abs((d25 - d11) / d25) < 1.0E-12d) {
                    d9 = dAtan3;
                    d10 = d24;
                    d8 = d20;
                    break;
                }
                i4 = i5 + 1;
                size = i2;
                d9 = dAtan3;
                dSin = d14;
                d11 = d25;
                d10 = d24;
                d8 = d20;
            }
            double d26 = ((d9 - d10) * (6356752.3142d * d8)) / 5.0d;
            int i6 = (int) d26;
            if (1 <= i6) {
                int i7 = 1;
                while (true) {
                    double d27 = ((double) i7) / d26;
                    double d28 = eVar2.f85061a;
                    double d29 = eVar.f85061a;
                    double d30 = ((d28 - d29) * d27) + d29;
                    double d31 = eVar2.b;
                    int i8 = i7;
                    double d32 = eVar.b;
                    arrayListS.add(new in.swiggy.koordinates.core.e(d30, ((d31 - d32) * d27) + d32));
                    if (i8 != i6) {
                        i7 = i8 + 1;
                    }
                }
            }
            i3++;
            size = i2;
            list2 = list;
        }
        return arrayListS;
    }

    @Override // in.swiggy.android.rive.g
    public void l() {
        ((in.swiggy.android.widget.background.layout.compose.factory.d) this.b).c(in.swiggy.android.widget.background.layout.compose.kit.i.f69030a);
    }

    @Override // in.swiggy.android.view.overscroll.recycler.a
    public boolean m() {
        return !((RecyclerView) ((com.google.net.cronet.okhttptransport.b) this.b).f23455a).canScrollVertically(1);
    }

    @Override // in.swiggy.android.rive.g
    public void n() {
        ((in.swiggy.android.widget.background.layout.compose.factory.d) this.b).c(in.swiggy.android.widget.background.layout.compose.kit.j.f69031a);
    }

    @Override // com.google.android.gms.tasks.f
    public /* synthetic */ void onSuccess(Object obj) {
        ((s0) this.b).invoke(obj);
    }

    private final void U() {
    }

    private final void V() {
    }

    private final void W() {
    }

    private final void X() {
    }

    private final void Y() {
    }

    public a0(in.swiggy.android.analytics.newrelic.b bVar) {
        this.f60549a = 1;
        bVar.getClass();
        this.b = bVar;
    }

    public a0(SearchEntryPoint searchEntryPoint, int i2) {
        Object fVar;
        this.f60549a = 3;
        if (in.swiggy.android.searchresults.cache.a.f63959a[searchEntryPoint.ordinal()] == 1) {
            fVar = new in.swiggy.android.dls.titleBar.delegate.f(i2);
        } else {
            fVar = new in.swiggy.android.imshoppinglist.databinding.f(11);
        }
        this.b = fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a0(Application application) {
        this.f60549a = 5;
        this.b = (in.swiggy.android.interfaces.e) application;
    }

    public /* synthetic */ a0(Object obj, int i2) {
        this.f60549a = i2;
        this.b = obj;
    }

    public a0(int i2) {
        this.f60549a = 21;
        kotlinx.atomicfu.c[] cVarArr = new kotlinx.atomicfu.c[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            cVarArr[i3] = _COROUTINE.a.f(null);
        }
        this.b = cVarArr;
    }
}
