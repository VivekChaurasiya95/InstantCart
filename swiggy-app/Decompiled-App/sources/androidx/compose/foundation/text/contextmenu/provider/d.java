package androidx.compose.foundation.text.contextmenu.provider;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.o;
import androidx.compose.foundation.text.n;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w1;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.q;
import com.google.android.gms.maps.model.LatLng;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.android.dw.renderer.compose.h;
import com.swiggy.android.dw.renderer.compose.view.y;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.b0;
import com.swiggy.android.dw.schema.model.v2.e0;
import com.swiggy.android.dw.schema.model.v2.g1;
import com.swiggy.android.dw.schema.model.v2.h0;
import com.swiggy.android.dw.schema.model.v2.i;
import com.swiggy.android.dw.schema.model.v2.k0;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.t0;
import com.swiggy.android.dw.schema.model.v2.w;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.accounts.components.ui.header.s;
import in.swiggy.android.compose.screen.host.Header;
import in.swiggy.android.compose.screen.host.RecipientType;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.TextInput;
import in.swiggy.android.compose.search.result.f0;
import in.swiggy.android.compose.search.result.filters.a0;
import in.swiggy.android.compose.search.result.filters.c0;
import in.swiggy.android.compose.search.result.filters.u;
import in.swiggy.android.compose.search.result.overlays.p0;
import in.swiggy.android.compose.search.result.overlays.q0;
import in.swiggy.android.compose.search.result.overlays.r0;
import in.swiggy.android.compose.search.screen.v;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g2;
import in.swiggy.android.instamart.discovery.landing.compose.screen.t1;
import in.swiggy.android.rating.compose.screen.p;
import in.swiggy.android.swiggylocation.animator.MarkerPositionAnimator;
import in.swiggy.android.swiggylocation.animator.MarkerRotationAnimator;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.HalfCardPopUpInfoData;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.track.v4.viewmodels.widgetvm.d0;
import in.swiggy.android.widget.discovery.card.compose.kit.t;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import okio.s0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4677a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4680e;

    public /* synthetic */ d(g2 g2Var, in.swiggy.android.widget.compose.factory.a aVar, q qVar, androidx.compose.runtime.internal.f fVar, int i2) {
        this.f4677a = 18;
        this.f4678c = g2Var;
        this.f4680e = aVar;
        this.b = qVar;
        this.f4679d = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x034b  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int length;
        List listSubList;
        String context;
        int i2 = this.f4677a;
        Object obj3 = this.f4680e;
        Object obj4 = this.f4679d;
        Object obj5 = this.f4678c;
        Object obj6 = this.b;
        switch (i2) {
            case 0:
                q qVar = (q) obj6;
                h1 h1Var = (h1) obj5;
                androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) obj4;
                c cVar = (c) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objU = i0Var.U();
                    w0 w0Var = l.f6605a;
                    if (objU == w0Var) {
                        objU = new n(4, h1Var);
                        i0Var.t0(objU);
                    }
                    q qVarB = j1.b(qVar, (Function1) objU);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, true);
                    int iHashCode = Long.hashCode(i0Var.T);
                    k kVarM = i0Var.m();
                    q qVarD = j.d(i0Var, qVarB);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    fVar.invoke(i0Var, 0);
                    Object objU2 = i0Var.U();
                    if (objU2 == w0Var) {
                        objU2 = new o(5, h1Var);
                        i0Var.t0(objU2);
                    }
                    cVar.b((Function0) objU2, i0Var, 6);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                m1 m1Var = (m1) obj5;
                w wVar = (w) obj4;
                q qVar2 = (q) obj6;
                h hVar = (h) obj3;
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (!i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    i0Var2.c0();
                } else if (m1Var instanceof i) {
                    i0Var2.j0(88623480);
                    in.swiggy.android.listingkit.e.a((i) m1Var, wVar, qVar2, i0Var2, 0);
                    i0Var2.s(false);
                } else if (m1Var instanceof t0) {
                    i0Var2.j0(88625946);
                    in.swiggy.android.instamart_widgets.di.b.h((t0) m1Var, wVar, qVar2, i0Var2, 0);
                    i0Var2.s(false);
                } else if (m1Var instanceof a1) {
                    i0Var2.j0(88628439);
                    com.swiggy.android.dw.renderer.compose.view.a.e((a1) m1Var, wVar, qVar2, i0Var2, 0);
                    i0Var2.s(false);
                } else if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.r) {
                    i0Var2.j0(88630872);
                    com.swiggy.android.dw.renderer.compose.view.a.b((com.swiggy.android.dw.schema.model.v2.r) m1Var, wVar, qVar2, i0Var2, 0);
                    i0Var2.s(false);
                } else if (m1Var instanceof h0) {
                    i0Var2.j0(88633369);
                    com.swiggy.android.dw.renderer.compose.view.a.c((h0) m1Var, wVar, qVar2, i0Var2, 0);
                    i0Var2.s(false);
                } else if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.o) {
                    i0Var2.j0(88635831);
                    y.a((com.swiggy.android.dw.schema.model.v2.o) m1Var, wVar, qVar2, i0Var2, 0);
                    i0Var2.s(false);
                } else if (m1Var instanceof g1) {
                    i0Var2.j0(88638277);
                    y.i(hVar, (g1) m1Var, wVar, qVar2, i0Var2, 0);
                    i0Var2.s(false);
                } else if (m1Var instanceof e0) {
                    i0Var2.j0(88641190);
                    com.swiggy.android.dw.renderer.compose.view.i.a(hVar, qVar2, (e0) m1Var, wVar, i0Var2, 0);
                    i0Var2.s(false);
                } else if (m1Var instanceof b0) {
                    i0Var2.j0(88644055);
                    y.b((b0) m1Var, wVar, qVar2, i0Var2, 0);
                    i0Var2.s(false);
                } else if (m1Var instanceof com.swiggy.android.dw.schema.model.v2.w0) {
                    i0Var2.j0(88646422);
                    com.swiggy.android.dw.renderer.compose.view.a.d((com.swiggy.android.dw.schema.model.v2.w0) m1Var, wVar, qVar2, i0Var2, 0);
                    i0Var2.s(false);
                } else {
                    if (!(m1Var instanceof k0)) {
                        throw defpackage.w.y(88622920, i0Var2, false);
                    }
                    i0Var2.j0(88648791);
                    y.e((k0) m1Var, wVar, qVar2, i0Var2, 0);
                    i0Var2.s(false);
                }
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.commons.utils.c.b((in.swiggy.address.formV2.statemanagers.buildingPhoto.j) obj6, (String) obj5, (Function0) obj4, (Function0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                androidx.transition.o.e((in.swiggy.address.formV2.data.j) obj6, (String) obj5, (Function0) obj4, (Function0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.giftcard.customization.ui.n.o((Header) obj6, (ArrayList) obj5, (RecipientType) obj4, (Function1) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.giftcard.customization.ui.n.k((TextInput) obj6, (String) obj5, (String) obj4, (Function1) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.giftcard.orders.ui.k.a((in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h) obj5, (Function0) obj4, (Function1) obj3, (q) obj6, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.commons.utils.c.n((String) obj5, (String) obj4, (q) obj6, (Function0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 8:
                in.swiggy.android.compose.search.navigation.i iVar = (in.swiggy.android.compose.search.navigation.i) obj6;
                in.swiggy.android.compose.search.navigation.j jVar = (in.swiggy.android.compose.search.navigation.j) obj5;
                androidx.compose.runtime.internal.f fVar2 = (androidx.compose.runtime.internal.f) obj4;
                SearchRoute searchRoute = (SearchRoute) obj3;
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    androidx.compose.runtime.j.b(new w1[]{in.swiggy.android.compose.search.navigation.h.f36373a.a(iVar), in.swiggy.android.compose.search.navigation.k.f36397a.a(jVar)}, androidx.compose.runtime.internal.g.d(358509762, new s(29, fVar2, searchRoute), i0Var3), i0Var3, 56);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.android.compose.search.result.m mVar4 = (in.swiggy.android.compose.search.result.m) obj6;
                in.swiggy.android.compose.search.result.filters.i0 i0Var4 = (in.swiggy.android.compose.search.result.filters.i0) obj4;
                u uVar = (u) obj3;
                a0 a0Var = (a0) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                if (mVar4.q((in.swiggy.android.compose.search.result.h) obj5)) {
                    mVar4.y(i0Var4, new c0(uVar.f36837a.f70641a, a0Var, zBooleanValue));
                }
                return Unit.f87273a;
            case 10:
                ((Integer) obj2).getClass();
                p0.c((r0) obj5, (Function1) obj4, (Function0) obj3, (q) obj6, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 11:
                ((Integer) obj2).getClass();
                p0.d((q0) obj6, (in.swiggy.android.dls.imageloading.c) obj5, (Function0) obj4, (Function0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 12:
                f0 f0Var = (f0) obj6;
                in.swiggy.android.compose.search.screen.w wVar2 = (in.swiggy.android.compose.search.screen.w) obj5;
                in.swiggy.android.compose.search.result.overlays.f fVar3 = (in.swiggy.android.compose.search.result.overlays.f) obj4;
                Function1 function1 = (Function1) obj3;
                m mVar5 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    v.a(f0Var, wVar2, fVar3, function1, i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 13:
                ((Integer) obj2).getClass();
                com.google.android.play.core.splitinstall.l.a((HalfCardPopUpInfoData) obj6, (Function0) obj5, (Function1) obj4, (Function1) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.dish.dishviewmodels.h0.d((androidx.compose.ui.text.h) obj5, (in.swiggy.android.tejas.feature.listing.collection.model.g) obj4, (Function0) obj3, (q) obj6, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.onboarding.compose.giftreveal.g.a((q) obj6, (in.swiggy.android.composer.feature.onboarding.data.c) obj5, (Function2) obj4, (Function0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.floatingcta.ui.d.c((String) obj5, (Integer) obj4, (Function0) obj3, (q) obj6, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 17:
                ((Integer) obj2).getClass();
                in.swiggy.android.nux.loginlimit.h.b((com.airbnb.lottie.j) obj5, (Map) obj4, (Function0) obj3, (q) obj6, (m) obj, androidx.compose.runtime.j.t(3073));
                return Unit.f87273a;
            case 18:
                ((Integer) obj2).getClass();
                t1.g((g2) obj5, (in.swiggy.android.widget.compose.factory.a) obj3, (q) obj6, (androidx.compose.runtime.internal.f) obj4, (m) obj, androidx.compose.runtime.j.t(3137));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.rating.compose.screen.i.c((p) obj5, (Function0) obj4, (Function0) obj3, (q) obj6, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 20:
                MarkerPositionAnimator markerPositionAnimator = (MarkerPositionAnimator) obj6;
                Long l2 = (Long) obj5;
                Function0 function2 = (Function0) obj4;
                Function0 function3 = (Function0) obj3;
                com.google.android.gms.maps.model.e eVar = (com.google.android.gms.maps.model.e) obj;
                com.google.android.gms.maps.model.g gVar = (com.google.android.gms.maps.model.g) obj2;
                eVar.getClass();
                gVar.getClass();
                List listA = gVar.a();
                LatLng[] latLngArr = (listA == null || (listSubList = listA.subList(0, markerPositionAnimator.f64719c)) == null) ? null : (LatLng[]) listSubList.toArray(new LatLng[0]);
                ArrayList arrayList = new ArrayList();
                if (latLngArr != null && (length = latLngArr.length - 1) >= 0) {
                    int i3 = 0;
                    while (true) {
                        int i4 = i3 + 1;
                        arrayList.add(latLngArr[i3]);
                        if (i4 <= length) {
                            i3 = i4;
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i5 = 1; i5 < size; i5++) {
                    Object obj7 = arrayList.get(i5 - 1);
                    obj7.getClass();
                    arrayList2.add(Float.valueOf(in.swiggy.android.discovery.services.b0.t((LatLng) obj7, (LatLng) arrayList.get(i5))));
                }
                LatLng[] latLngArr2 = (LatLng[]) arrayList.toArray(new LatLng[0]);
                long jLongValue = l2 != null ? l2.longValue() : 1800L;
                if (latLngArr2.length > 1) {
                    LatLng latLng = (LatLng) x.H(latLngArr2);
                    try {
                        if (latLngArr2.length < 100 || l2 != null) {
                            markerPositionAnimator.c(l2, latLngArr2, function2, function3);
                        } else {
                            markerPositionAnimator.d(eVar, latLng, function2, function3);
                        }
                    } catch (Throwable th) {
                        in.swiggy.android.commons.utils.w.l("MarkerPositionAnimator", th);
                        LatLng latLngA = eVar.a();
                        latLngA.getClass();
                        eVar.f(in.swiggy.android.discovery.services.b0.t(latLngA, latLng));
                        eVar.e(latLng);
                        markerPositionAnimator.a(10L, function3, false);
                    }
                    break;
                }
                MarkerRotationAnimator markerRotationAnimator = new MarkerRotationAnimator(eVar, arrayList2, (int) (jLongValue - 200));
                boolean z = l2 != null;
                if (markerRotationAnimator.f64721a != null) {
                    Float[] fArr = (Float[]) markerRotationAnimator.b.toArray(new Float[0]);
                    if (fArr.length > 1 && (fArr.length < 50 || z)) {
                        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(markerRotationAnimator, "markerRotation", new in.swiggy.android.swiggylocation.animator.a(0), Arrays.copyOf(fArr, fArr.length));
                        objectAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
                        objectAnimatorOfObject.setDuration(markerRotationAnimator.f64722c);
                        objectAnimatorOfObject.addListener(new in.swiggy.android.dash.binding.b(3));
                        objectAnimatorOfObject.start();
                    }
                }
                return Unit.f87273a;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.dovoucher.di.a.a((in.swiggy.android.track.editreceiverdetails.handlers.a) obj5, (String) obj4, (String) obj3, (q) obj6, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 22:
                TrackOrderType trackOrderType = (TrackOrderType) obj6;
                View view = (View) obj5;
                String str = (String) obj4;
                in.swiggy.android.referral.y yVar = (in.swiggy.android.referral.y) obj3;
                m mVar6 = (m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                i0 i0Var6 = (i0) mVar6;
                if (i0Var6.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(androidx.camera.core.impl.utils.executor.i.S(trackOrderType), androidx.compose.runtime.internal.g.d(-1938183881, new in.swiggy.android.feature.landing.service.b(8, view, str, yVar), i0Var6), i0Var6, 48);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 23:
                in.swiggy.android.track.v4.data.statuswidget.model.f fVar4 = (in.swiggy.android.track.v4.data.statuswidget.model.f) obj6;
                d0 d0Var = (d0) obj5;
                CTA cta = (CTA) obj4;
                AnalyticsData analyticsData = (AnalyticsData) obj3;
                WeakReference weakReference = (WeakReference) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                weakReference.getClass();
                if (fVar4 != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 != null) {
                        String str2 = fVar4.f66614a;
                        String strJ = d0Var.j();
                        String str3 = d0Var.f67676j;
                        dagger.a aVar = d0Var.c1;
                        if (aVar == null) {
                            Intrinsics.l("trackOrderIdRepository");
                            throw null;
                        }
                        TrackOrderType trackOrderType2 = ((in.swiggy.android.track.v4.repository.e) aVar.get()).b;
                        in.swiggy.android.analytics.interfaces.a aVarX3 = d0Var.X3();
                        in.swiggy.android.payment.utility.placeorder.e eVar2 = new in.swiggy.android.payment.utility.placeorder.e(27, d0Var, analyticsData);
                        str2.getClass();
                        str3.getClass();
                        if (in.swiggy.android.commons.utils.c.f31944c == null) {
                            Context context2 = view2.getContext();
                            context2.getClass();
                            ComposeView composeView = new ComposeView(context2, null, 0, 6, null);
                            composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.address.searchLocation.ui.headerButton.c(trackOrderType2, composeView, view2, str2, zBooleanValue2, strJ, str3, aVarX3, eVar2), true, 1994666409));
                            in.swiggy.android.commons.utils.c.f31944c = composeView;
                            ViewGroup viewGroup = (ViewGroup) view2.getParent();
                            if (viewGroup != null) {
                                viewGroup.addView(in.swiggy.android.commons.utils.c.f31944c);
                            }
                            aVarX3.a(aVarX3.f(9999, strJ, "impression-chat-tooltip", str3, in.swiggy.android.feature.egregiouscart.d.f("{}", "subtext", str2)));
                            in.swiggy.android.analytics.interfaces.a aVarX4 = d0Var.X3();
                            in.swiggy.android.analytics.interfaces.a aVarX5 = d0Var.X3();
                            String strJ2 = d0Var.j();
                            String str4 = d0Var.f67676j;
                            int i6 = d0Var.f67678l;
                            if (analyticsData == null || (context = analyticsData.getContext()) == null) {
                                context = "-";
                            } else {
                                if (StringsKt.T(context)) {
                                    context = null;
                                }
                                if (context == null) {
                                    context = "-";
                                }
                            }
                            aVarX4.a(aVarX5.f(i6, strJ2, "impression-order-info-tooltip", str4, context));
                        }
                    }
                } else {
                    d0Var.Z3(cta, analyticsData);
                }
                return Unit.f87273a;
            case 24:
                String str5 = (String) obj6;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj5;
                in.swiggy.android.web.utility.d dVar = (in.swiggy.android.web.utility.d) obj4;
                in.swiggy.android.web.tejas.resources.l lVar = (in.swiggy.android.web.tejas.resources.l) obj3;
                InputStream inputStream = (InputStream) obj;
                String str6 = (String) obj2;
                inputStream.getClass();
                str6.getClass();
                File file = new File(str6, "temp");
                if (file.exists()) {
                    file.delete();
                }
                okio.k0 k0Var = new okio.k0(com.facebook.internal.x.G0(inputStream));
                File file2 = new File(str6, str5);
                okio.i0 i0Var7 = new okio.i0(new okio.d0(new FileOutputStream(file, false), new s0()));
                ref$ObjectRef.f87429a = i0Var7;
                i0Var7.T(k0Var);
                okio.g gVar2 = (okio.g) ref$ObjectRef.f87429a;
                if (gVar2 != null) {
                    gVar2.close();
                }
                in.swiggy.android.web.utility.f fVar5 = dVar.b;
                String path = file.getPath();
                path.getClass();
                fVar5.getClass();
                if (in.swiggy.android.web.utility.f.a(path).equalsIgnoreCase(lVar.getSha256Hash())) {
                    file.renameTo(file2);
                }
                return Unit.f87273a;
            case 25:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.deal.and.offer.compose.r.i((in.swiggy.android.widget.deal.and.offer.compose.kit.l) obj5, (in.swiggy.android.widget.deal.and.offer.compose.kit.v) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (q) obj6, (m) obj, androidx.compose.runtime.j.t(65));
                return Unit.f87273a;
            case 26:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.deal.and.offer.compose.r.j((in.swiggy.android.widget.deal.and.offer.compose.kit.l) obj5, (in.swiggy.android.widget.deal.and.offer.compose.kit.m) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (q) obj6, (m) obj, androidx.compose.runtime.j.t(65));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.deal.and.offer.compose.r.g((in.swiggy.android.widget.deal.and.offer.compose.kit.n) obj6, (in.swiggy.android.widget.deal.and.offer.compose.kit.a) obj5, (in.swiggy.android.widget.deal.and.offer.compose.kit.p) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (m) obj, androidx.compose.runtime.j.t(577));
                return Unit.f87273a;
            case 28:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.discovery.card.compose.k.g((t) obj5, (Function0) obj4, (Function0) obj3, (q) obj6, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            default:
                q qVar3 = (q) obj6;
                List list = (List) obj5;
                in.swiggy.android.widget.discovery.card.compose.kit.o oVar = (in.swiggy.android.widget.discovery.card.compose.kit.o) obj4;
                String str7 = oVar.b;
                Function0 function4 = (Function0) obj3;
                m mVar7 = (m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                i0 i0Var8 = (i0) mVar7;
                if (i0Var8.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    androidx.compose.ui.f fVar6 = androidx.compose.ui.b.f6889l;
                    androidx.compose.foundation.layout.h hVar2 = new androidx.compose.foundation.layout.h(10.0f, true, new androidx.appcompat.app.c0(false));
                    q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.c(qVar3, com.moengage.pushbase.a.W(list, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), 16.0f, 96.0f, 16.0f, 25.0f);
                    i2 i2VarA = androidx.compose.foundation.layout.g2.a(hVar2, fVar6, i0Var8, 54);
                    int iHashCode2 = Long.hashCode(i0Var8.T);
                    k kVarM2 = i0Var8.m();
                    q qVarD2 = j.d(i0Var8, qVarN);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function5 = androidx.compose.ui.node.f.b;
                    i0Var8.n0();
                    if (i0Var8.S) {
                        i0Var8.l(function5);
                    } else {
                        i0Var8.w0();
                    }
                    Function2 function6 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var8, i2VarA, function6);
                    Function2 function7 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var8, kVarM2, function7);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    Function2 function8 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var8, numValueOf, function8);
                    Function1 function9 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var8, function9);
                    Function2 function10 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var8, qVarD2, function10);
                    r1 r1Var = new r1(1.0f, true);
                    androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var8, 0);
                    int iHashCode3 = Long.hashCode(i0Var8.T);
                    k kVarM3 = i0Var8.m();
                    q qVarD3 = j.d(i0Var8, r1Var);
                    i0Var8.n0();
                    if (i0Var8.S) {
                        i0Var8.l(function5);
                    } else {
                        i0Var8.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var8, a0VarA, function6);
                    androidx.compose.runtime.j.r(i0Var8, kVarM3, function7);
                    androidx.activity.a.u(iHashCode3, i0Var8, function8, i0Var8, function9);
                    androidx.compose.runtime.j.r(i0Var8, qVarD3, function10);
                    com.facebook.internal.x.g(oVar.f70454a, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 2, null, 2, false, null, false, null, null, null, i0Var8, 1597872, 0, 8104);
                    boolean zT = StringsKt.T(str7);
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    if (zT) {
                        i0Var8.j0(-2134762854);
                    } else {
                        x0.D(i0Var8, -2096152013, nVar, 1.0f, i0Var8);
                        com.facebook.internal.x.g(str7, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 2, null, 2, false, null, false, null, null, null, i0Var8, 1597872, 0, 8104);
                    }
                    i0Var8.s(false);
                    i0Var8.s(true);
                    ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.ON;
                    String str8 = oVar.f70455c;
                    in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(in.swiggy.android.dls.compose.superbutton.n.f44511e, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str8, str8, (in.swiggy.android.dls.compose.superbutton.i) null, function4, 1536), n2.z(nVar, null, 3), null, null, null, null, i0Var8, 48, 60);
                    i0Var8.s(true);
                } else {
                    i0Var8.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ d(m1 m1Var, w wVar, q qVar, h hVar) {
        this.f4677a = 1;
        this.f4678c = m1Var;
        this.f4679d = wVar;
        this.b = qVar;
        this.f4680e = hVar;
    }

    public /* synthetic */ d(int i2, int i3, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f4677a = i3;
        this.b = obj;
        this.f4678c = obj2;
        this.f4679d = obj3;
        this.f4680e = obj4;
    }

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, q qVar, int i2, int i3) {
        this.f4677a = i3;
        this.f4678c = obj;
        this.f4679d = obj2;
        this.f4680e = obj3;
        this.b = qVar;
    }

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f4677a = i2;
        this.b = obj;
        this.f4678c = obj2;
        this.f4679d = obj3;
        this.f4680e = obj4;
    }

    public /* synthetic */ d(String str, String str2, q qVar, Function0 function0, int i2) {
        this.f4677a = 7;
        this.f4678c = str;
        this.f4679d = str2;
        this.b = qVar;
        this.f4680e = function0;
    }
}
