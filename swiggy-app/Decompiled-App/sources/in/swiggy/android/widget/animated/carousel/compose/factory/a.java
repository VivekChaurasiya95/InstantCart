package in.swiggy.android.widget.animated.carousel.compose.factory;

import android.content.Context;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.activity.compose.l;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s0;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.drawscope.h;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.unit.m;
import app.rive.runtime.kotlin.RiveAnimationView;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.pushbase.internal.r;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.compose.instamart.print.composable.u;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_tooltip_kit.g;
import in.swiggy.android.instamart_tooltip_kit.y0;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.BoltMenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.widget.compact.item.compose.kit.i;
import in.swiggy.android.widget.compose.kit.f1;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.q;
import in.swiggy.android.widget.discovery.card.compose.kit.p;
import in.swiggy.android.widget.grid.compose.k;
import in.swiggy.android.widget.grid.compose.z;
import in.swiggy.android.widget.instamart.item.grid.viewModel.q1;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.o;
import in.swiggy.android.widget.menu.header.compose.kit.r0;
import in.swiggy.android.widget.menu.reorder.compose.j;
import in.swiggy.android.widget.restaurant.card.compose.RestaurantCardExtraActionType;
import in.swiggy.android.widget.restaurant.card.compose.a1;
import in.swiggy.android.widget.restaurant.card.compose.v0;
import in.swiggy.android.widget.restaurant.card.compose.x;
import in.swiggy.android.widget.restaurant.card.compose.x1;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68823a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f68824c;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f68823a = i2;
        this.b = obj;
        this.f68824c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:147:0x0418  */
    /* JADX WARN: Code duplicated, block: B:148:0x041c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0424  */
    /* JADX WARN: Code duplicated, block: B:151:0x045c  */
    /* JADX WARN: Code duplicated, block: B:49:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x01b8  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.tejas.commons.feature.reels.d data;
        MenuItem menuItemG;
        Restaurant restaurantJ;
        Pair pair;
        a0 a0VarE0;
        in.swiggy.android.listingkit.actions.c y0Var;
        j jVar;
        Object eVar;
        String str;
        int i2 = this.f68823a;
        int i3 = 20;
        boolean z = false;
        z = false;
        Object obj2 = null;
        Object obj3 = this.f68824c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) obj4;
                IndexedValue indexedValue = (IndexedValue) obj3;
                int i4 = indexedValue.f87283a;
                ReelListingEntity reelListingEntity = (ReelListingEntity) indexedValue.b;
                in.swiggy.android.listingkit.handlers.a aVar = bVar.u;
                if (!bVar.x) {
                    bVar.v();
                    if (bVar.g() && (menuItemG = (data = reelListingEntity.getData()).g()) != null && (restaurantJ = data.j()) != null && ((ICartService) bVar.f68832i.get()).getCart().c0(menuItemG) > 0) {
                        BoltMenuItemEntity boltMenuItemEntity = new BoltMenuItemEntity(new ListingMenuItem(menuItemG, restaurantJ, null, null, null, 28, null), data.a(), data.c());
                        boltMenuItemEntity.setDeeplink(data.c().getLink());
                        if (aVar != null) {
                            bVar.s(data, i4);
                            aVar.Q0(boltMenuItemEntity);
                        } else {
                            bVar.f68834k.f69854a.a(new f1(boltMenuItemEntity, new r(bVar, data, i4, 17)));
                        }
                    }
                }
                return Unit.f87273a;
            case 1:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.o(((Number) ((in.swiggy.android.widget.cart.crouton.compose.f) obj4).f69149j.f69121h.d()).floatValue());
                w0Var.G(((Number) ((androidx.compose.animation.core.b) obj3).d()).floatValue());
                return Unit.f87273a;
            case 2:
                g1 g1Var = (g1) obj3;
                m mVar = (m) obj;
                if (!((i) obj4).t) {
                    s2 s2Var = (s2) g1Var;
                    if (((int) (mVar.f8737a & 4294967295L)) > s2Var.i()) {
                        s2Var.j((int) (mVar.f8737a & 4294967295L));
                    }
                }
                return Unit.f87273a;
            case 3:
                ((Function1) obj4).invoke(new in.swiggy.android.widget.delivery.rating.compose.kit.b(((in.swiggy.android.widget.delivery.rating.compose.kit.d) obj3).f70237c, ((Integer) obj).intValue()));
                return Unit.f87273a;
            case 4:
                final h1 h1Var = (h1) obj3;
                ((d0) obj).getClass();
                AccessibilityManager accessibilityManager = (AccessibilityManager) ((Context) obj4).getSystemService(AccessibilityManager.class);
                if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                    z = true;
                }
                h1Var.setValue(Boolean.valueOf(z));
                AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: in.swiggy.android.widget.discovery.card.compose.a
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z2) {
                        h1Var.setValue(Boolean.valueOf(z2));
                    }
                };
                if (accessibilityManager != null) {
                    accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener);
                }
                return new l(i3, accessibilityManager, accessibilityStateChangeListener);
            case 5:
                ArrayList arrayList = (ArrayList) obj3;
                androidx.compose.ui.draw.d dVar = (androidx.compose.ui.draw.d) obj;
                dVar.getClass();
                int i5 = ((p) obj4).b;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar.f6924a.h() & 4294967295L));
                int i6 = ((i5 % 360) + 360) % 360;
                if (i6 == 0) {
                    float f2 = fIntBitsToFloat2 / 2.0f;
                    pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32)));
                } else if (i6 == 45) {
                    pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)));
                } else if (i6 == 90) {
                    float f3 = fIntBitsToFloat / 2.0f;
                    pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)));
                } else if (i6 == 135) {
                    pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)));
                } else if (i6 == 180) {
                    float f4 = fIntBitsToFloat2 / 2.0f;
                    pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32)));
                } else if (i6 == 225) {
                    pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32)));
                } else if (i6 == 270) {
                    float f5 = fIntBitsToFloat / 2.0f;
                    pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(f5)) << 32)));
                } else if (i6 != 315) {
                    float f6 = fIntBitsToFloat2 / 2.0f;
                    pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32)));
                } else {
                    pair = new Pair(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L)), new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32)));
                }
                return dVar.a(new in.swiggy.address.formV2.ui.r(new m0(0, ((androidx.compose.ui.geometry.b) pair.f87263a).f6991a, ((androidx.compose.ui.geometry.b) pair.b).f6991a, null, arrayList), 3));
            case 6:
                y2 y2Var = (y2) obj3;
                w0 w0Var2 = (w0) obj;
                w0Var2.getClass();
                if (((in.swiggy.android.widget.entity.masthead.compose.kit.j) obj4).f71331i) {
                    w0Var2.o(((Number) y2Var.getValue()).floatValue());
                    w0Var2.t(((Number) y2Var.getValue()).floatValue());
                    w0Var2.b(((Number) y2Var.getValue()).floatValue());
                }
                return Unit.f87273a;
            case 7:
                k kVar = (k) obj4;
                z zVar = (z) obj3;
                float f7 = zVar.f71792a;
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                in.swiggy.android.widget.grid.compose.j jVar2 = kVar.f71638a;
                List listJ = kotlin.collections.a0.j(jVar2, kVar.b, kVar.f71639c, kVar.f71640d);
                if (!(listJ instanceof Collection) || !listJ.isEmpty()) {
                    Iterator it = listJ.iterator();
                    while (it.hasNext()) {
                        if (((in.swiggy.android.widget.grid.compose.j) it.next()) != null) {
                        }
                    }
                    if (f7 == zVar.b && f7 == zVar.f71793c && f7 == zVar.f71794d && f7 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        if (jVar2 == null) {
                            return Unit.f87273a;
                        }
                        a0VarE0 = com.payu.otpparser.d.e0(jVar2.f71630a);
                        if (a0VarE0 != null) {
                            return Unit.f87273a;
                        }
                        long j2 = a0VarE0.f7017a;
                        long jH = dVar2.h();
                        float fV0 = dVar2.v0(f7);
                        androidx.compose.ui.graphics.drawscope.d.T(dVar2, j2, 0L, jH, (((long) Float.floatToRawIntBits(fV0)) << 32) | (((long) Float.floatToRawIntBits(fV0)) & 4294967295L), new h(dVar2.v0(jVar2.b), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30), 224);
                        return Unit.f87273a;
                    }
                } else if (f7 == zVar.b) {
                    if (jVar2 == null) {
                        return Unit.f87273a;
                    }
                    a0VarE0 = com.payu.otpparser.d.e0(jVar2.f71630a);
                    if (a0VarE0 != null) {
                        return Unit.f87273a;
                    }
                    long j3 = a0VarE0.f7017a;
                    long jH2 = dVar2.h();
                    float fV1 = dVar2.v0(f7);
                    androidx.compose.ui.graphics.drawscope.d.T(dVar2, j3, 0L, jH2, (((long) Float.floatToRawIntBits(fV1)) << 32) | (((long) Float.floatToRawIntBits(fV1)) & 4294967295L), new h(dVar2.v0(jVar2.b), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30), 224);
                    return Unit.f87273a;
                }
                com.payu.otpparser.d.N(dVar2, kVar.f71638a, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L));
                com.payu.otpparser.d.N(dVar2, kVar.b, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)))) & 4294967295L));
                com.payu.otpparser.d.N(dVar2, kVar.f71639c, 0L, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)))) & 4294967295L));
                com.payu.otpparser.d.N(dVar2, kVar.f71640d, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)))) & 4294967295L));
                return Unit.f87273a;
            case 8:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                y.h(b0Var, (String) obj4);
                if (!((in.swiggy.android.widget.grid.open.item.v4.compose.kit.k) obj3).f72653f.f72666a) {
                    b0Var.a(w.f8263j, Unit.f87273a);
                }
                return Unit.f87273a;
            case 9:
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                y.h(b0Var2, (String) obj4);
                if (!((in.swiggy.android.widget.grid.open.item.v4.compose.kit.j) obj3).f72642f.f72666a) {
                    b0Var2.a(w.f8263j, Unit.f87273a);
                }
                return Unit.f87273a;
            case 10:
                int i7 = ((q) obj4).b;
                obj3.getClass();
                return (in.swiggy.android.analytics.attribution.b) ((in.swiggy.android.listingkit.interfaces.e) obj).a(i7, (RestaurantEntity) obj3);
            case 11:
                q1 q1Var = (q1) obj4;
                String str2 = (String) obj;
                str2.getClass();
                in.swiggy.android.listingkit.interfaces.k kVar2 = q1Var.f74185k;
                kVar2.getClass();
                q1Var.A1(EventType.CLICK, (OfferCallout) obj3);
                kVar2.c(p0.e(new Pair("IS_DYNAMIC_HEIGHT", Boolean.TRUE), new Pair("CROSS_BUTTON_POSITION", PopUpWidgetCrossButtonPosition.TOP_RIGHT), new Pair("SEND_GENERIC_DYNAMIC_WIDGET_EVENTS", Boolean.FALSE)), StringsKt.K(str2, Labels.Android.WEBVIEW, false) ? "OPEN_WEB_VIEW_HALF_CARD" : "deeplink", str2);
                return Unit.f87273a;
            case 12:
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                listingCardEntity.getClass();
                listingCardEntity.setAnalyticsData((AnalyticsData) obj4);
                in.swiggy.android.dish.impl.a aVar2 = ((in.swiggy.android.widget.item.meals.d) obj3).f74522f;
                if (aVar2 != null) {
                    aVar2.d(listingCardEntity);
                    return Unit.f87273a;
                }
                Intrinsics.l("dishClickNavigationService");
                throw null;
            case 13:
                in.swiggy.android.widget.item.meals.d dVar3 = (in.swiggy.android.widget.item.meals.d) obj4;
                in.swiggy.android.instamart_tooltip_kit.j jVar3 = (in.swiggy.android.instamart_tooltip_kit.j) obj;
                jVar3.getClass();
                Object obj5 = ((Ref$ObjectRef) obj3).f87429a;
                if (obj5 == null) {
                    Intrinsics.l("delegate");
                    throw null;
                }
                in.swiggy.android.instamart_tooltip_kit.k kVar3 = (in.swiggy.android.instamart_tooltip_kit.k) obj5;
                if (jVar3 instanceof g) {
                    y0Var = new in.swiggy.android.instamart_tooltip_kit.a(((g) jVar3).f54354a);
                } else if (jVar3 instanceof in.swiggy.android.instamart_tooltip_kit.i) {
                    y0Var = new y0(((in.swiggy.android.instamart_tooltip_kit.i) jVar3).f54360a);
                } else {
                    if (!jVar3.equals(in.swiggy.android.instamart_tooltip_kit.h.f54357a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    y0Var = in.swiggy.android.instamart_tooltip_kit.e.f54330a;
                }
                in.swiggy.android.listingkit.handlers.c cVar = dVar3.f74528l;
                if (cVar != null) {
                    cVar.I2(y0Var, kVar3);
                }
                return Unit.f87273a;
            case 14:
                String str3 = (String) obj3;
                b0 b0Var3 = (b0) obj;
                b0Var3.getClass();
                y.h(b0Var3, ((in.swiggy.android.widget.label.compose.f) obj4).f74570f);
                if (str3 != null) {
                    y.e(b0Var3, str3, new in.swiggy.android.cappingsdk.periodic.module.b(15));
                }
                return Unit.f87273a;
            case 15:
                RiveAnimationView riveAnimationView = (RiveAnimationView) obj4;
                ((Context) obj).getClass();
                riveAnimationView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                riveAnimationView.setContentDescription(((in.swiggy.android.widget.lottie.compose.a) obj3).n);
                return riveAnimationView;
            case 16:
                Function1 function1 = (Function1) obj4;
                in.swiggy.android.widget.menu.cross.sell.compose.kit.i iVar = (in.swiggy.android.widget.menu.cross.sell.compose.kit.i) obj;
                iVar.getClass();
                if (((Boolean) ((y2) obj3).getValue()).booleanValue()) {
                    function1.invoke(iVar);
                }
                return Unit.f87273a;
            case 17:
                in.swiggy.android.widget.menu.filter.badge.compose.factory.b bVar2 = (in.swiggy.android.widget.menu.filter.badge.compose.factory.b) obj4;
                in.swiggy.android.widget.menu.filter.badge.compose.kit.f fVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.f) obj3;
                if (((Boolean) obj).booleanValue()) {
                    bVar2.r = true;
                    bVar2.b.p.invoke(new o(fVar.f75253a, fVar.b));
                }
                return Unit.f87273a;
            case 18:
                final androidx.compose.ui.graphics.painter.c cVar2 = (androidx.compose.ui.graphics.painter.c) obj4;
                final androidx.compose.ui.graphics.q qVar = (androidx.compose.ui.graphics.q) obj3;
                androidx.compose.ui.draw.d dVar4 = (androidx.compose.ui.draw.d) obj;
                dVar4.getClass();
                float fL0 = dVar4.l0() * 48.0f;
                final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fL0)) << 32) | (((long) Float.floatToRawIntBits(fL0)) & 4294967295L);
                final float fIntBitsToFloat3 = Float.intBitsToFloat((int) (4294967295L & dVar4.f6924a.h())) - fL0;
                return dVar4.b(new Function1() { // from class: in.swiggy.android.widget.menu.header.compose.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        float f8 = fIntBitsToFloat3;
                        androidx.compose.ui.graphics.painter.c cVar3 = cVar2;
                        long j4 = jFloatToRawIntBits;
                        androidx.compose.ui.graphics.q qVar2 = qVar;
                        androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj6;
                        h0Var.getClass();
                        h0Var.a();
                        androidx.compose.ui.graphics.drawscope.b bVar3 = h0Var.f7814a;
                        androidx.work.impl.model.z zVar2 = bVar3.b;
                        long jY = zVar2.y();
                        zVar2.k().save();
                        try {
                            androidx.appcompat.app.v.C((androidx.appcompat.app.v) zVar2.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f8, 1);
                            androidx.compose.ui.graphics.painter.c.h(cVar3, h0Var, j4, qVar2, 2);
                            defpackage.w.C(zVar2, jY);
                            androidx.work.impl.model.z zVar3 = bVar3.b;
                            long jY2 = zVar3.y();
                            zVar3.k().save();
                            try {
                                androidx.appcompat.app.v vVar = (androidx.appcompat.app.v) zVar3.b;
                                androidx.work.impl.model.z zVar4 = (androidx.work.impl.model.z) vVar.b;
                                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (zVar4.y() >> 32)) / 2.0f;
                                vVar.x(-1.0f, 1.0f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (zVar4.y() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat4) << 32));
                                androidx.appcompat.app.v.C(vVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f8, 1);
                                androidx.compose.ui.graphics.painter.c.h(cVar3, h0Var, j4, qVar2, 2);
                                return Unit.f87273a;
                            } finally {
                                defpackage.w.C(zVar3, jY2);
                            }
                        } catch (Throwable th) {
                            defpackage.w.C(zVar2, jY);
                            throw th;
                        }
                    }
                });
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.menu.header.compose.factory.d dVar5 = (in.swiggy.android.widget.menu.header.compose.factory.d) obj4;
                in.swiggy.android.widget.menu.header.compose.factory.f fVar2 = (in.swiggy.android.widget.menu.header.compose.factory.f) obj3;
                long j4 = dVar5.f75412e - 1;
                dVar5.f75412e = j4;
                if (j4 <= 0) {
                    dVar5.f75414g = true;
                    Function1 function2 = fVar2.f75422d.p;
                    String strP = dVar5.f75409a.p();
                    if (strP == null) {
                        strP = "";
                    }
                    function2.invoke(new r0(strP));
                    LambdaSubscriber lambdaSubscriber = dVar5.f75415h;
                    if (lambdaSubscriber != null) {
                        SubscriptionHelper.cancel(lambdaSubscriber);
                    }
                }
                c0 c0Var = dVar5.f75413f;
                in.swiggy.android.widget.menu.header.compose.kit.f1 f1VarV = fVar2.v(dVar5);
                q0 q0Var = (q0) c0Var;
                q0Var.getClass();
                q0Var.l(null, f1VarV);
                return Unit.f87273a;
            case 20:
                String str4 = (String) obj;
                str4.getClass();
                Function1 function3 = ((in.swiggy.android.widget.compose.kit.y) obj4).f69998a;
                for (Object obj6 : ((in.swiggy.android.widget.menu.reorder.compose.a0) obj3).f75716f) {
                    if (((j) obj6).f75775a.equals(str4)) {
                        obj2 = obj6;
                        jVar = (j) obj2;
                        if ((jVar != null ? jVar.w : 0) <= 0) {
                            eVar = new in.swiggy.android.widget.menu.reorder.compose.a(str4);
                        } else {
                            eVar = new in.swiggy.android.widget.menu.reorder.compose.e(str4);
                        }
                        function3.invoke(eVar);
                        return Unit.f87273a;
                    }
                }
                jVar = (j) obj2;
                if ((jVar != null ? jVar.w : 0) <= 0) {
                    eVar = new in.swiggy.android.widget.menu.reorder.compose.a(str4);
                } else {
                    eVar = new in.swiggy.android.widget.menu.reorder.compose.e(str4);
                }
                function3.invoke(eVar);
                return Unit.f87273a;
            case 21:
                c0 c0Var2 = (c0) obj4;
                in.swiggy.android.widget.menu.reorder.compose.factory.d dVar6 = (in.swiggy.android.widget.menu.reorder.compose.factory.d) obj3;
                in.swiggy.android.widget.compose.kit.b bVar3 = (in.swiggy.android.widget.compose.kit.b) obj;
                bVar3.getClass();
                if (bVar3.equals(in.swiggy.android.widget.menu.reorder.compose.k.f75787a)) {
                    q0 q0Var2 = (q0) c0Var2;
                    if (!((Boolean) q0Var2.getValue()).booleanValue()) {
                        in.swiggy.android.analytics.interfaces.a aVar3 = dVar6.f75761a;
                        Restaurant restaurantA = dVar6.f75769j.a();
                        if (restaurantA == null || (str = restaurantA.mId) == null) {
                            str = "-";
                        }
                        aVar3.d(aVar3.g("menu", "click-reorder-footer", str, "-"));
                        q0Var2.l(null, Boolean.TRUE);
                    }
                }
                return Unit.f87273a;
            case 22:
                ArrayList arrayList2 = (ArrayList) obj3;
                s1 s1Var = (s1) obj;
                s1Var.getClass();
                for (in.swiggy.android.widget.presearchquery.compose.e eVar2 : ((in.swiggy.android.widget.presearchquery.compose.d) obj4).f76153a) {
                    s1.k(s1Var, (t1) arrayList2.get(eVar2.f76167a), eVar2.b, eVar2.f76168c);
                }
                return Unit.f87273a;
            case 23:
                List list = (List) obj4;
                androidx.compose.foundation.lazy.staggeredgrid.d dVar7 = (androidx.compose.foundation.lazy.staggeredgrid.d) obj;
                dVar7.getClass();
                dVar7.f4156a.a(list.size(), new androidx.compose.foundation.lazy.staggeredgrid.c(new s0(26, new in.swiggy.android.widget.grid.open.item.v4.compose.a(11), list), new in.swiggy.address.ui.editaddressV2.j(list, i3), new androidx.compose.runtime.internal.f(new u(2, list, (Function2) obj3), true, -1466459515)));
                return Unit.f87273a;
            case 24:
                String str5 = (String) obj;
                str5.getClass();
                ((in.swiggy.android.widget.compose.kit.y) obj4).f69998a.invoke(new in.swiggy.android.widget.primary.filters.compose.kit.f(str5, ((k0) obj3).f69919d.f69847a));
                return Unit.f87273a;
            case 25:
                ((Function1) obj4).invoke(new in.swiggy.android.widget.rating.item.compose.kit.b(((in.swiggy.android.widget.rating.item.compose.kit.d) obj3).f76577c, ((Integer) obj).intValue()));
                return Unit.f87273a;
            case 26:
                RestaurantCardExtraActionType restaurantCardExtraActionType = (RestaurantCardExtraActionType) obj;
                restaurantCardExtraActionType.getClass();
                ((in.swiggy.android.widget.compose.kit.y) obj4).f69998a.invoke(new x(((v0) obj3).f77121c, restaurantCardExtraActionType));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                RestaurantCardExtraActionType restaurantCardExtraActionType2 = (RestaurantCardExtraActionType) obj;
                restaurantCardExtraActionType2.getClass();
                ((in.swiggy.android.widget.compose.kit.y) obj4).f69998a.invoke(new a1(((x1) obj3).f77143c, restaurantCardExtraActionType2));
                return Unit.f87273a;
            case 28:
                String str6 = (String) obj4;
                in.swiggy.android.widget.rig.compose.kit.e eVar3 = (in.swiggy.android.widget.rig.compose.kit.e) obj3;
                b0 b0Var4 = (b0) obj;
                b0Var4.getClass();
                if (str6 == null) {
                    str6 = eVar3.f77681c;
                }
                if (str6 != null) {
                    y.h(b0Var4, str6);
                }
                return Unit.f87273a;
            default:
                y2 y2Var2 = (y2) obj4;
                w0 w0Var3 = (w0) obj;
                w0Var3.getClass();
                w0Var3.o(((Number) y2Var2.getValue()).floatValue());
                w0Var3.t(((Number) y2Var2.getValue()).floatValue());
                w0Var3.b(((Number) ((y2) obj3).getValue()).floatValue());
                return Unit.f87273a;
        }
    }
}
