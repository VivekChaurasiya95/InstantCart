package androidx.compose.material;

import android.view.View;
import androidx.compose.runtime.h1;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import app.rive.runtime.kotlin.RiveAnimationView;
import in.swiggy.android.compose.screen.host.a2;
import in.swiggy.android.compose.screen.host.y1;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.tejas.commons.feature.referral.model.MediaReferralData;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6098a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6103g;

    public /* synthetic */ z(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i2) {
        this.f6098a = i2;
        this.b = obj;
        this.f6099c = obj2;
        this.f6100d = obj3;
        this.f6101e = obj4;
        this.f6102f = obj5;
        this.f6103g = obj6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v23, types: [androidx.lifecycle.LifecycleObserver, in.swiggy.android.compose.search.navigation.s] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        androidx.compose.ui.graphics.drawscope.d dVar;
        float f2;
        int i2 = this.f6098a;
        int i3 = 0;
        Object obj2 = this.f6103g;
        Object obj3 = this.f6102f;
        Object obj4 = this.f6101e;
        Object obj5 = this.f6100d;
        Object obj6 = this.f6099c;
        Object obj7 = this.b;
        switch (i2) {
            case 0:
                w wVar = (w) obj7;
                androidx.compose.runtime.y2 y2Var = (androidx.compose.runtime.y2) obj4;
                androidx.compose.runtime.y2 y2Var2 = (androidx.compose.runtime.y2) obj3;
                androidx.compose.runtime.y2 y2Var3 = (androidx.compose.runtime.y2) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                float fFloor = (float) Math.floor(dVar2.v0(2.0f));
                long j2 = ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.y2) obj6).getValue()).f7017a;
                long j3 = ((androidx.compose.ui.graphics.a0) ((androidx.compose.runtime.y2) obj5).getValue()).f7017a;
                float fV0 = dVar2.v0(2.0f);
                float f3 = fFloor / 2.0f;
                androidx.compose.ui.graphics.drawscope.h hVar = new androidx.compose.ui.graphics.drawscope.h(fFloor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar2.h() >> 32));
                boolean zD = androidx.compose.ui.graphics.a0.d(j2, j3);
                androidx.compose.ui.graphics.drawscope.g gVar = androidx.compose.ui.graphics.drawscope.g.f7088a;
                if (zD) {
                    dVar = dVar2;
                    androidx.compose.ui.graphics.drawscope.d.T(dVar, j2, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fV0)) << 32) | (((long) Float.floatToRawIntBits(fV0)) & 4294967295L), gVar, 226);
                    f2 = fFloor;
                } else {
                    dVar = dVar2;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloor)) << 32) | (((long) Float.floatToRawIntBits(fFloor)) & 4294967295L);
                    float f4 = fIntBitsToFloat - (fFloor * 2.0f);
                    f2 = fFloor;
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
                    float fMax = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fV0 - f2);
                    androidx.compose.ui.graphics.drawscope.d.T(dVar, j2, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L), gVar, 224);
                    float f5 = fIntBitsToFloat - f2;
                    float f6 = fV0 - f3;
                    androidx.compose.ui.graphics.drawscope.d.T(dVar, j3, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), hVar, 224);
                }
                long j4 = ((androidx.compose.ui.graphics.a0) y2Var.getValue()).f7017a;
                float fFloatValue = ((Number) y2Var2.getValue()).floatValue();
                float fFloatValue2 = ((Number) y2Var3.getValue()).floatValue();
                androidx.compose.ui.graphics.drawscope.h hVar2 = new androidx.compose.ui.graphics.drawscope.h(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, 0, null, 26);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar.h() >> 32));
                float fH = in.swiggy.android.widget.list.expandable.cta.di.a.H(0.4f, 0.5f, fFloatValue2);
                float fH2 = in.swiggy.android.widget.list.expandable.cta.di.a.H(0.7f, 0.5f, fFloatValue2);
                float fH3 = in.swiggy.android.widget.list.expandable.cta.di.a.H(0.5f, 0.5f, fFloatValue2);
                float fH4 = in.swiggy.android.widget.list.expandable.cta.di.a.H(0.3f, 0.5f, fFloatValue2);
                wVar.f6040a.l();
                androidx.compose.ui.graphics.l lVar = wVar.f6040a;
                lVar.i(0.2f * fIntBitsToFloat2, fH3 * fIntBitsToFloat2);
                lVar.h(fH * fIntBitsToFloat2, fH2 * fIntBitsToFloat2);
                lVar.h(0.8f * fIntBitsToFloat2, fIntBitsToFloat2 * fH4);
                androidx.compose.ui.graphics.n nVar = wVar.b;
                nVar.c(lVar);
                androidx.compose.ui.graphics.l lVar2 = wVar.f6041c;
                lVar2.l();
                nVar.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, nVar.f7196a.getLength() * fFloatValue, lVar2);
                androidx.compose.ui.graphics.drawscope.d.j0(dVar, wVar.f6041c, j4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, hVar2, 52);
                return Unit.f87273a;
            case 1:
                List list = (List) obj7;
                List list2 = (List) obj6;
                androidx.compose.foundation.lazy.l lVar3 = (androidx.compose.foundation.lazy.l) obj;
                lVar3.getClass();
                androidx.compose.foundation.lazy.l.m(lVar3, null, new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.i(4, (Function0) obj5, (Float) obj4), true, 1204563104), 3);
                lVar3.n(list.size(), null, new in.swiggy.address.ui.editaddressV2.j(list, 0), new androidx.compose.runtime.internal.f(new in.swiggy.address.ui.editaddressV2.k(list, (Function1) obj3, (Function0) obj2, i3), true, 802480018));
                if (!list2.isEmpty()) {
                    androidx.compose.foundation.lazy.l.m(lVar3, null, in.swiggy.address.ui.editaddressV2.n.f28919a, 3);
                }
                lVar3.n(list2.size(), null, new in.swiggy.address.ui.editaddressV2.j(list2, 1), new androidx.compose.runtime.internal.f(new in.swiggy.address.ui.editaddressV2.l(list2, i3), true, 802480018));
                return Unit.f87273a;
            case 2:
                final in.swiggy.android.compose.search.navigation.c0 c0Var = (in.swiggy.android.compose.search.navigation.c0) obj7;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) obj6;
                final in.swiggy.android.compose.search.state.l lVar4 = (in.swiggy.android.compose.search.state.l) obj5;
                final androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj4;
                final androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) obj3;
                final androidx.compose.ui.platform.f2 f2Var = (androidx.compose.ui.platform.f2) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                ?? r1 = new LifecycleEventObserver() { // from class: in.swiggy.android.compose.search.navigation.s
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        c0 c0Var2 = c0Var;
                        in.swiggy.android.commonapp.search.compose.analytics.a aVar = c0Var2.f36346g;
                        in.swiggy.android.compose.search.state.l lVar5 = lVar4;
                        in.swiggy.android.commonapp.search.compose.result.overlays.k kVar = lVar5.f37525m;
                        lifecycleOwner2.getClass();
                        event.getClass();
                        int i4 = b0.f36339a[event.ordinal()];
                        h1 h1Var2 = h1Var;
                        boolean zO = false;
                        if (i4 != 1) {
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    return;
                                }
                                ((androidx.compose.ui.focus.m) jVar).c(false);
                                f2 f2Var2 = f2Var;
                                if (f2Var2 != null) {
                                    ((j1) f2Var2).a();
                                    return;
                                }
                                return;
                            }
                            h1Var2.setValue(Boolean.FALSE);
                            lVar5.C = false;
                            kVar.k();
                            lVar5.u4();
                            if (aVar.f31377d) {
                                aVar.f31377d = false;
                                aVar.b.b("search-pl");
                                return;
                            }
                            return;
                        }
                        a2 a2Var = c0Var2.f36347h;
                        a2Var.f34619a.a(new y1(false, false));
                        aVar.a(((f1) lVar5.c0.f87960a.getValue()).b);
                        if (!aVar.f31377d) {
                            aVar.f31377d = true;
                            String str = aVar.f31378e;
                            if (str != null) {
                                in.swiggy.android.analytics.gtm.b.d(str);
                            }
                            aVar.b.a("search-pl");
                        }
                        if (!lVar5.x) {
                            boolean z = lVar5.C;
                            lVar5.C = true;
                            if (!z && !kVar.f31646i) {
                                q0 q0Var = kVar.o;
                                q0Var.l(null, in.swiggy.android.compose.search.result.overlays.e0.a((in.swiggy.android.compose.search.result.overlays.e0) q0Var.getValue(), null, false, false, false, true, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 111));
                                kVar.f31639a.f();
                            }
                            lVar5.u4();
                            if (!z) {
                                in.swiggy.android.compose.search.result.m mVar = lVar5.p0;
                                in.swiggy.android.compose.search.result.b0 b0Var = mVar.z;
                                if (b0Var != null) {
                                    mVar.z = null;
                                    zO = mVar.o(b0Var);
                                }
                                if (zO) {
                                    lVar5.k4(in.swiggy.android.compose.search.core.q.f36138a);
                                }
                            }
                        }
                        h1Var2.setValue(Boolean.TRUE);
                    }
                };
                c0Var.f36346g.f31375a.h("explore");
                lifecycleOwner.getLifecycle().addObserver(r1);
                return new androidx.navigation3.runtime.b(h1Var, lVar4, lifecycleOwner, r1, c0Var);
            case 3:
                in.swiggy.android.rive.p pVar = (in.swiggy.android.rive.p) obj7;
                in.swiggy.android.composer.feature.referral.data.h0 h0Var = (in.swiggy.android.composer.feature.referral.data.h0) obj6;
                in.swiggy.android.referral.i0 i0Var = (in.swiggy.android.referral.i0) obj5;
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) obj4;
                MediaReferralData mediaReferralData = (MediaReferralData) obj3;
                Function1 function1 = (Function1) obj2;
                View view = (View) obj;
                view.getClass();
                boolean z = view instanceof RiveAnimationView;
                if (z && !((Boolean) h1Var2.getValue()).booleanValue()) {
                    try {
                        in.swiggy.android.rive.o.g((RiveAnimationView) view);
                        coil3.svg.internal.a aVar = pVar.f62943a;
                        in.swiggy.android.rive.r rVar = aVar instanceof in.swiggy.android.rive.r ? (in.swiggy.android.rive.r) aVar : null;
                        ((RiveAnimationView) view).setAssetLoader(null);
                        ((RiveAnimationView) view).addEventListener(new in.swiggy.android.composer.feature.referral.ui.toing.h(view, h0Var, mediaReferralData, function1));
                        if (rVar != null) {
                            ((RiveAnimationView) view).setRiveBytes(rVar.b, pVar.b, pVar.f62944c, pVar.f62945d, pVar.f62946e, pVar.f62947f, pVar.f62948g, pVar.f62949h, pVar.f62950i);
                        }
                        for (Pair pair : pVar.f62951j) {
                            ((RiveAnimationView) view).setTextRunValue((String) pair.f87263a, (String) pair.b);
                        }
                        HashMap map = new HashMap();
                        map.put("isSuccess", "true");
                        map.put("asset", pVar.f62953l);
                        pVar.f62952k.a("rive_render", map);
                        h0Var.f38228d.invoke("create-ticket");
                        in.swiggy.android.referral.j0 j0Var = h0Var.f38230f;
                        Boolean bool = Boolean.TRUE;
                        j0Var.invoke(bool);
                        ((RiveAnimationView) view).setVisibility(0);
                        h1Var2.setValue(bool);
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.k(e2);
                        in.swiggy.android.rive.o.g((RiveAnimationView) view);
                        in.swiggy.android.rive.o.e(pVar);
                        i0Var.invoke();
                    }
                    break;
                } else if (!z) {
                    i0Var.invoke();
                }
                return Unit.f87273a;
            case 4:
                List list3 = (List) obj7;
                androidx.compose.foundation.lazy.l lVar5 = (androidx.compose.foundation.lazy.l) obj;
                lVar5.getClass();
                lVar5.n(list3.size(), new androidx.compose.runtime.s0(12, new yf(20), list3), new in.swiggy.address.ui.editaddressV2.j(list3, 10), new androidx.compose.runtime.internal.f(new in.swiggy.android.composer.feature.shoppingList.ui.k(list3, list3, (androidx.compose.runtime.h1) obj6, (Function2) obj5, (Function1) obj4, (Function1) obj3, (in.swiggy.android.composer.feature.shoppingList.data.a) obj2), true, 2039820996));
                androidx.compose.foundation.lazy.l.m(lVar5, null, in.swiggy.android.composer.feature.shoppingList.ui.b.f38916a, 3);
                return Unit.f87273a;
            case 5:
                ((androidx.compose.runtime.d0) obj).getClass();
                return new in.swiggy.android.widget.discovery.facets.compose.o((in.swiggy.android.widget.discovery.facets.compose.s) obj7, (androidx.compose.foundation.lazy.d0) obj6, (DiscoveryFacetsRowType) obj5, (androidx.compose.runtime.h1) obj4, (androidx.compose.runtime.h1) obj3, (androidx.compose.runtime.h1) obj2);
            case 6:
                Ref$LongRef ref$LongRef = (Ref$LongRef) obj7;
                androidx.compose.runtime.h1 h1Var3 = (androidx.compose.runtime.h1) obj6;
                androidx.compose.runtime.h1 h1Var4 = (androidx.compose.runtime.h1) obj5;
                androidx.compose.runtime.h1 h1Var5 = (androidx.compose.runtime.h1) obj4;
                androidx.compose.runtime.q2 q2Var = (androidx.compose.runtime.q2) obj3;
                androidx.compose.runtime.q2 q2Var2 = (androidx.compose.runtime.q2) obj2;
                long jLongValue = ((Long) obj).longValue();
                long j5 = jLongValue - ref$LongRef.f87428a;
                ref$LongRef.f87428a = jLongValue;
                if (((Number) h1Var3.getValue()).longValue() >= 200) {
                    h1Var4.setValue(Double.valueOf(((Number) h1Var4.getValue()).doubleValue() + j5));
                    if (((Number) h1Var4.getValue()).doubleValue() > 460.0d) {
                        h1Var4.setValue(Double.valueOf(((Number) h1Var4.getValue()).doubleValue() - 460.0d));
                        h1Var3.setValue(0L);
                        h1Var5.setValue(Boolean.valueOf(!((Boolean) h1Var5.getValue()).booleanValue()));
                    }
                    float fCos = (((float) Math.cos(((((Number) h1Var4.getValue()).doubleValue() / 460.0d) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
                    float f7 = ((Boolean) h1Var5.getValue()).booleanValue() ? fCos * 254.0f : (1.0f - fCos) * 254.0f;
                    if (!((Boolean) h1Var5.getValue()).booleanValue()) {
                        q2Var.j((q2Var2.i() - f7) + q2Var.i());
                    }
                    q2Var2.j(f7);
                } else {
                    h1Var3.setValue(Long.valueOf(((Number) h1Var3.getValue()).longValue() + j5));
                }
                q2Var.j((((j5 * 230.0f) / 1000.0f) + q2Var.i()) % 360.0f);
                return Unit.f87273a;
            case 7:
                List list4 = (List) obj7;
                androidx.compose.foundation.lazy.l lVar6 = (androidx.compose.foundation.lazy.l) obj;
                lVar6.getClass();
                lVar6.n(list4.size(), new in.swiggy.android.widget.rig.compose.x(3, list4, new in.swiggy.android.widget.restaurant.collection.header.compose.a(20, (Function2) obj6, (in.swiggy.android.widget.slot.list.compose.a) obj5)), new in.swiggy.address.ui.editaddressV2.j(list4, 23), new androidx.compose.runtime.internal.f(new in.swiggy.android.compose.instamart.giftcard.orders.ui.j(list4, (in.swiggy.android.widget.compose.factory.a) obj4, (in.swiggy.android.widget.compose.kit.k0) obj3, (in.swiggy.android.widget.compose.kit.v) obj2, 2), true, 2039820996));
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.restaurant.card.compose.r1 r1Var = (in.swiggy.android.widget.restaurant.card.compose.r1) obj7;
                in.swiggy.android.widget.unserviceable.restaurant.compose.factory.a aVar2 = (in.swiggy.android.widget.unserviceable.restaurant.compose.factory.a) obj6;
                in.swiggy.android.widget.unserviceable.restaurant.compose.factory.b bVar = (in.swiggy.android.widget.unserviceable.restaurant.compose.factory.b) obj5;
                in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a aVar3 = (in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a) obj4;
                Map map2 = (Map) obj3;
                in.swiggy.android.widget.compose.kit.h hVar3 = (in.swiggy.android.widget.compose.kit.h) obj2;
                in.swiggy.android.widget.compose.kit.b bVar2 = (in.swiggy.android.widget.compose.kit.b) obj;
                bVar2.getClass();
                if (bVar2.equals(in.swiggy.android.widget.unserviceable.restaurant.compose.a.f78944a) && ((Boolean) r1Var.invoke()).booleanValue()) {
                    aVar2.onClick();
                    if (((Boolean) r1Var.invoke()).booleanValue()) {
                        bVar.f78963d.p(aVar3.a(), map2 != null ? new HashMap(map2) : null, aVar3.getContextMetadata(), hVar3.f69877a);
                    }
                }
                return Unit.f87273a;
        }
    }
}
