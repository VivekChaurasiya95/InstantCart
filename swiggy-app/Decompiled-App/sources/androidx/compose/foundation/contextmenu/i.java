package androidx.compose.foundation.contextmenu;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.view.View;
import androidx.compose.animation.p;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.a1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.lazy.s;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.t0;
import androidx.compose.ui.graphics.w;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.PastOrderCTAEnum;
import defpackage.r;
import in.swiggy.address.formV2.statemanagers.voiceDirections.VoiceRecordingState;
import in.swiggy.android.accounts.components.data.header.t;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.c2;
import in.swiggy.android.compose.screen.host.h2;
import in.swiggy.android.compose.screen.host.j1;
import in.swiggy.android.compose.screen.host.j3;
import in.swiggy.android.compose.screen.host.r2;
import in.swiggy.android.compose.screen.host.t7;
import in.swiggy.android.compose.search.result.filters.f0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imPdp.viewmodels.u;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.widget.cart.crouton.compose.z;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3002a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3003c;

    public /* synthetic */ i(List list, Function1 function1) {
        this.f3002a = 19;
        this.f3003c = list;
        this.b = function1;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0050 A[PHI: r8
  0x0050: PHI (r8v9 kotlin.Unit) = (r8v7 kotlin.Unit), (r8v7 kotlin.Unit), (r8v10 kotlin.Unit) binds: [B:14:0x0053, B:16:0x0057, B:10:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x006c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    private final Object a(Object obj, Object obj2, Object obj3) {
        in.swiggy.android.facets.a aVar;
        Unit unit;
        in.swiggy.android.facets.a aVar2;
        Unit unit2;
        in.swiggy.android.feature.search.facets.h hVar = (in.swiggy.android.feature.search.facets.h) this.b;
        HashMap map = hVar.c0;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) this.f3003c;
        in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj;
        View view = (View) obj2;
        if (((Boolean) obj3).booleanValue()) {
            com.facebook.appevents.internal.e.P(hVar.i1(), hVar.n2, Boolean.TRUE);
        } else if (dVar != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(dVar.a());
            map.put(eVar.j(), arrayList);
            if (hVar.X) {
                hVar.F = false;
                unit = null;
                in.swiggy.android.facets.a aVar3 = hVar.d2;
                if (aVar3 != null) {
                    aVar3.V0(map, hVar.e1, null, false, hVar.c2);
                    unit2 = Unit.f87273a;
                } else {
                    unit2 = unit;
                }
            } else {
                unit = null;
                if (view == null || (aVar2 = hVar.d2) == null) {
                    unit2 = unit;
                } else {
                    aVar2.A(eVar, view, map, hVar.e1);
                    unit2 = Unit.f87273a;
                }
            }
            if (unit2 == null) {
                if (map.containsKey(eVar.j())) {
                    map.remove(eVar.j());
                }
                hVar.F = false;
                aVar = hVar.d2;
                if (aVar != null) {
                    aVar.V0(map, hVar.e1, null, false, hVar.c2);
                }
            }
        } else {
            if (map.containsKey(eVar.j())) {
                map.remove(eVar.j());
            }
            hVar.F = false;
            aVar = hVar.d2;
            if (aVar != null) {
                aVar.V0(map, hVar.e1, null, false, hVar.c2);
            }
        }
        return Unit.f87273a;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        MediaItem mediaItem = (MediaItem) this.b;
        in.swiggy.android.imOverlay.viewmodels.g gVar = (in.swiggy.android.imOverlay.viewmodels.g) this.f3003c;
        Context context = (Context) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        context.getClass();
        String strValueOf = String.valueOf(in.swiggy.android.widget.instamart.item.kit.transformer.a.f74445a.b(Uri.parse(in.swiggy.android.commons.utils.imageutil.g.s(mediaItem.getId(), context, iIntValue2, iIntValue, false, BusinessLine.Instamart, false, 80))));
        VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
        dagger.a aVar = gVar.f52720g;
        if (aVar == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        Object obj4 = aVar.get();
        obj4.getClass();
        return videoPlayerUtil.providesMediaSource(context, (SharedPreferences) obj4, strValueOf, mediaItem.getId());
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        MediaItem mediaItem = (MediaItem) this.b;
        u uVar = (u) this.f3003c;
        Context context = (Context) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        context.getClass();
        String strValueOf = String.valueOf(in.swiggy.android.widget.instamart.item.kit.transformer.a.f74445a.b(Uri.parse(in.swiggy.android.commons.utils.imageutil.g.s(mediaItem.getId(), context, iIntValue2, iIntValue, false, BusinessLine.Instamart, false, 80))));
        VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
        SharedPreferences sharedPreferences = uVar.t;
        if (sharedPreferences != null) {
            return videoPlayerUtil.providesMediaSource(context, sharedPreferences, strValueOf, mediaItem.getId());
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        String str = (String) this.b;
        in.swiggy.android.mxn.gifting.grid.viewmodel.items.b bVar = (in.swiggy.android.mxn.gifting.grid.viewmodel.items.b) this.f3003c;
        Context context = (Context) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        context.getClass();
        String strValueOf = String.valueOf(in.swiggy.android.widget.instamart.item.kit.transformer.a.f74445a.b(Uri.parse(in.swiggy.android.commons.utils.imageutil.g.s(str, context, iIntValue2, iIntValue, false, BusinessLine.Instamart, false, 80))));
        VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
        SharedPreferences sharedPreferences = bVar.q;
        if (sharedPreferences != null) {
            return videoPlayerUtil.providesMediaSource(context, sharedPreferences, strValueOf, str);
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        y2 y2Var = (y2) this.b;
        z zVar = (z) this.f3003c;
        ((Integer) obj3).getClass();
        ((p) obj).getClass();
        i0 i0Var = (i0) ((m) obj2);
        boolean zG = i0Var.g(y2Var);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            objU = new r(y2Var, 16);
            i0Var.t0(objU);
        }
        q qVarH = androidx.compose.ui.graphics.i0.h(n.b, (Function1) objU);
        float f2 = in.swiggy.android.widget.cart.crouton.compose.d.b;
        in.swiggy.android.widget.cart.crouton.compose.g.c(zVar.f69232a.b, n2.o(qVarH, 28.0f), i0Var, 0);
        return Unit.f87273a;
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        in.swiggy.android.widget.delivery.rating.compose.kit.d dVar = (in.swiggy.android.widget.delivery.rating.compose.kit.d) this.f3003c;
        Function1 function1 = (Function1) this.b;
        m mVar = (m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((a1) obj).getClass();
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
            for (in.swiggy.android.widget.delivery.rating.compose.kit.c cVar : dVar.f70242h) {
                String str = cVar.b;
                boolean z = cVar.f70236c;
                boolean zG = i0Var.g(function1) | i0Var.g(dVar) | i0Var.g(cVar);
                Object objU = i0Var.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.dls.compose.filterchip.dropdown.a(28, function1, dVar, cVar);
                    i0Var.t0(objU);
                }
                in.swiggy.android.widget.instamart.grid.di.a.c(0, i0Var, null, str, (Function1) objU, z);
            }
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }

    private final Object i(Object obj, Object obj2, Object obj3) {
        y yVar = (y) this.b;
        k0 k0Var = (k0) this.f3003c;
        DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
        String str = (String) obj2;
        List list = (List) obj3;
        discoveryFacetsRowType.getClass();
        str.getClass();
        list.getClass();
        yVar.f69998a.invoke(new in.swiggy.android.widget.discovery.facets.compose.kit.g(discoveryFacetsRowType, str, list, k0Var.f69919d.f69847a));
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:80:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x02e9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13, types: [in.swiggy.android.analytics.interfaces.a] */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r34v2, types: [androidx.compose.ui.graphics.b0] */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        Object t0Var;
        float f2;
        boolean z3;
        String str;
        in.swiggy.android.facets.a aVar;
        List list;
        in.swiggy.android.facets.a aVar2;
        int i2 = this.f3002a;
        n nVar = n.b;
        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
        Object objN = null;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        int i3 = 16;
        Object obj4 = this.f3003c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                Function1 function1 = (Function1) obj5;
                d dVar2 = (d) obj4;
                m mVar = (m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Object objU = i0Var.U();
                    if (objU == w0Var) {
                        objU = new g();
                        i0Var.t0(objU);
                    }
                    g gVar = (g) objU;
                    gVar.f2991a.clear();
                    function1.invoke(gVar);
                    gVar.a(dVar2, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                androidx.navigation3.runtime.h hVar = (androidx.navigation3.runtime.h) obj5;
                androidx.navigation3.runtime.g gVar2 = (androidx.navigation3.runtime.g) obj4;
                m mVar2 = (m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    hVar.getDecorate$navigation3_runtime().invoke(gVar2, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar3 = (in.swiggy.address.formV2.statemanagers.buildingPhoto.d) obj5;
                in.swiggy.address.formV2.actionHandler.b bVar = (in.swiggy.address.formV2.actionHandler.b) obj4;
                m mVar3 = (m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((v) obj).getClass();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    com.payu.otpparser.d.c(null, dVar3, bVar, false, i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 3:
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                in.swiggy.android.discovery.b.g((VoiceRecordingState) obj4, (Function1) obj5, (m) obj2, 0);
                return Unit.f87273a;
            case 4:
                Function0 function0 = (Function0) obj5;
                Float f3 = (Float) obj4;
                m mVar4 = (m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    in.swiggy.address.ui.editaddressV2.n.a(function0, f3, i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.address.v5.actionHandler.b bVar2 = (in.swiggy.address.v5.actionHandler.b) obj5;
                in.swiggy.address.v5.ui.permissionCard.d dVar4 = (in.swiggy.address.v5.ui.permissionCard.d) obj4;
                m mVar5 = (m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((b0) obj).getClass();
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    in.swiggy.android.widget.clustercard.di.a.h(bVar2, dVar4, i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 6:
                List list2 = ((in.swiggy.android.accounts.components.data.header.j) obj5).f29349j;
                Haptic haptic = (Haptic) obj4;
                m mVar6 = (m) obj2;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                n nVar2 = n.b;
                q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 18.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, androidx.compose.ui.b.f6890m, mVar6, 0);
                i0 i0Var6 = (i0) mVar6;
                int iHashCode = Long.hashCode(i0Var6.T);
                androidx.compose.runtime.internal.k kVarM = i0Var6.m();
                q qVarD = androidx.compose.ui.j.d(mVar6, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function2 = androidx.compose.ui.node.f.b;
                i0 i0Var7 = (i0) mVar6;
                i0Var7.n0();
                if (i0Var7.S) {
                    i0Var7.l(function2);
                } else {
                    i0Var7.w0();
                }
                androidx.compose.runtime.j.r(mVar6, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar6, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(mVar6, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(mVar6, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(mVar6, qVarD, androidx.compose.ui.node.f.f7794d);
                if (list2.isEmpty()) {
                    z = false;
                    i0Var7.j0(398557018);
                } else {
                    i0Var7.j0(409091345);
                    androidx.camera.core.impl.utils.executor.i.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6, 2, mVar6, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 7));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        in.swiggy.android.accounts.components.ui.header.g.e((in.swiggy.android.accounts.components.data.header.i) it.next(), haptic, mVar6, 0);
                    }
                    z = false;
                }
                i0Var7.s(z);
                i0Var7.s(true);
                return Unit.f87273a;
            case 7:
                in.swiggy.android.accounts.components.data.header.m mVar7 = (in.swiggy.android.accounts.components.data.header.m) obj5;
                Haptic haptic2 = (Haptic) obj4;
                m mVar8 = (m) obj2;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                n nVar3 = n.b;
                q qVarO2 = androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 18.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, androidx.compose.ui.b.f6890m, mVar8, 0);
                i0 i0Var8 = (i0) mVar8;
                int iHashCode2 = Long.hashCode(i0Var8.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var8.m();
                q qVarD2 = androidx.compose.ui.j.d(mVar8, qVarO2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function3 = androidx.compose.ui.node.f.b;
                i0 i0Var9 = (i0) mVar8;
                i0Var9.n0();
                if (i0Var9.S) {
                    i0Var9.l(function3);
                } else {
                    i0Var9.w0();
                }
                androidx.compose.runtime.j.r(mVar8, a0VarA2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar8, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(mVar8, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(mVar8, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(mVar8, qVarD2, androidx.compose.ui.node.f.f7794d);
                androidx.camera.core.impl.utils.executor.i.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6, 2, mVar8, androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 7));
                i0Var9.j0(1378936234);
                Iterator it2 = mVar7.f29358e.iterator();
                while (it2.hasNext()) {
                    in.swiggy.android.accounts.components.ui.header.g.i((in.swiggy.android.accounts.components.data.header.k) it2.next(), haptic2, mVar8, 0);
                }
                i0Var9.s(false);
                i0Var9.s(true);
                return Unit.f87273a;
            case 8:
                List list3 = ((in.swiggy.android.accounts.components.data.header.q) obj5).f29381k;
                Haptic haptic3 = (Haptic) obj4;
                m mVar9 = (m) obj2;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                n nVar4 = n.b;
                q qVarO3 = androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 18.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar, androidx.compose.ui.b.f6890m, mVar9, 0);
                i0 i0Var10 = (i0) mVar9;
                int iHashCode3 = Long.hashCode(i0Var10.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var10.m();
                q qVarD3 = androidx.compose.ui.j.d(mVar9, qVarO3);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function4 = androidx.compose.ui.node.f.b;
                i0 i0Var11 = (i0) mVar9;
                i0Var11.n0();
                if (i0Var11.S) {
                    i0Var11.l(function4);
                } else {
                    i0Var11.w0();
                }
                androidx.compose.runtime.j.r(mVar9, a0VarA3, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar9, kVarM3, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(mVar9, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(mVar9, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(mVar9, qVarD3, androidx.compose.ui.node.f.f7794d);
                if (list3.isEmpty()) {
                    z2 = false;
                    i0Var11.j0(-1342607841);
                } else {
                    i0Var11.j0(-1331715588);
                    androidx.camera.core.impl.utils.executor.i.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6, 2, mVar9, androidx.compose.foundation.layout.k.o(nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 7));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        in.swiggy.android.accounts.components.ui.header.g.j((in.swiggy.android.accounts.components.data.header.p) it3.next(), haptic3, mVar9, 0);
                    }
                    z2 = false;
                }
                i0Var11.s(z2);
                i0Var11.s(true);
                return Unit.f87273a;
            case 9:
                androidx.compose.foundation.shape.f fVar = (androidx.compose.foundation.shape.f) obj5;
                t tVar = (t) obj4;
                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                m mVar10 = (m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((i0) mVar10).g(yVar) ? 4 : 2;
                }
                i0 i0Var12 = (i0) mVar10;
                if (i0Var12.Z(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    androidx.compose.ui.unit.d dVar5 = (androidx.compose.ui.unit.d) i0Var12.k(i1.f8066h);
                    float fV0 = dVar5.v0(yVar.d());
                    float fV1 = dVar5.v0(yVar.c());
                    boolean zD = i0Var12.d(fV0) | i0Var12.d(fV1);
                    Object objU2 = i0Var12.U();
                    if (zD || objU2 == w0Var) {
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0488f * fV0)) << 32) | (((long) Float.floatToRawIntBits(0.0744f * fV1)) & 4294967295L);
                        float fMax = Math.max(fV0 * 0.9472f, fV1 * 1.0208f);
                        long j2 = in.swiggy.android.composer.theme.colors.a.f39002i;
                        t0Var = new t0(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.09f, j2, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2, 14))), null, jFloatToRawIntBits, fMax, 0);
                        i0Var12.t0(t0Var);
                    } else {
                        t0Var = objU2;
                    }
                    n nVar5 = n.b;
                    q qVarC = androidx.compose.foundation.p.c(n2.c(nVar5, 1.0f), (w) t0Var, fVar, 4);
                    androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
                    androidx.compose.foundation.layout.f fVar3 = androidx.compose.foundation.layout.k.f3586a;
                    i2 i2VarA = g2.a(fVar3, fVar2, i0Var12, 48);
                    int iHashCode4 = Long.hashCode(i0Var12.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var12.m();
                    q qVarD4 = androidx.compose.ui.j.d(i0Var12, qVarC);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function5 = androidx.compose.ui.node.f.b;
                    i0Var12.n0();
                    if (i0Var12.S) {
                        i0Var12.l(function5);
                    } else {
                        i0Var12.w0();
                    }
                    Function2 function6 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var12, i2VarA, function6);
                    Function2 function7 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var12, kVarM4, function7);
                    Integer numValueOf = Integer.valueOf(iHashCode4);
                    Function2 function8 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var12, numValueOf, function8);
                    Function1 function9 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var12, function9);
                    Function2 function10 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var12, qVarD4, function10);
                    com.google.android.gms.dynamite.f.p0(i0Var12).getClass();
                    com.google.android.gms.dynamite.f.p0(i0Var12).getClass();
                    in.swiggy.android.widget.list.unserviceable.restaurant.di.b.d(tVar.p, androidx.compose.foundation.layout.k.o(nVar5, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 70.0f, 70.0f, null, null, null, i0Var12, 3456, 112);
                    q qVarO4 = androidx.compose.foundation.layout.k.o(j2.a(nVar5, 1.0f), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                    androidx.compose.ui.f fVar4 = androidx.compose.ui.b.f6887j;
                    i2 i2VarA2 = g2.a(fVar3, fVar4, i0Var12, 0);
                    int iHashCode5 = Long.hashCode(i0Var12.T);
                    androidx.compose.runtime.internal.k kVarM5 = i0Var12.m();
                    q qVarD5 = androidx.compose.ui.j.d(i0Var12, qVarO4);
                    i0Var12.n0();
                    if (i0Var12.S) {
                        i0Var12.l(function5);
                    } else {
                        i0Var12.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var12, i2VarA2, function6);
                    androidx.compose.runtime.j.r(i0Var12, kVarM5, function7);
                    androidx.activity.a.u(iHashCode5, i0Var12, function8, i0Var12, function9);
                    androidx.compose.runtime.j.r(i0Var12, qVarD5, function10);
                    q qVarO5 = androidx.compose.foundation.layout.k.o(j2.a(nVar5, 1.0f).then(new v2(fVar2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    a0 a0VarA4 = androidx.compose.foundation.layout.z.a(dVar, androidx.compose.ui.b.f6890m, i0Var12, 0);
                    int iHashCode6 = Long.hashCode(i0Var12.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var12.m();
                    q qVarD6 = androidx.compose.ui.j.d(i0Var12, qVarO5);
                    i0Var12.n0();
                    if (i0Var12.S) {
                        i0Var12.l(function5);
                    } else {
                        i0Var12.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var12, a0VarA4, function6);
                    androidx.compose.runtime.j.r(i0Var12, kVarM6, function7);
                    androidx.activity.a.u(iHashCode6, i0Var12, function8, i0Var12, function9);
                    androidx.compose.runtime.j.r(i0Var12, qVarD6, function10);
                    i2 i2VarA3 = g2.a(fVar3, fVar2, i0Var12, 48);
                    int iHashCode7 = Long.hashCode(i0Var12.T);
                    androidx.compose.runtime.internal.k kVarM7 = i0Var12.m();
                    q qVarD7 = androidx.compose.ui.j.d(i0Var12, nVar5);
                    i0Var12.n0();
                    if (i0Var12.S) {
                        i0Var12.l(function5);
                    } else {
                        i0Var12.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var12, i2VarA3, function6);
                    androidx.compose.runtime.j.r(i0Var12, kVarM7, function7);
                    androidx.activity.a.u(iHashCode7, i0Var12, function8, i0Var12, function9);
                    androidx.compose.runtime.j.r(i0Var12, qVarD7, function10);
                    x.g(tVar.f29388a, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.SPECIAL_BUTTON_TEXT, null, 1, null, 2, false, null, false, null, null, null, i0Var12, 1597872, 0, 8104);
                    if (tVar.n) {
                        f2 = 4.0f;
                        x0.t(i0Var12, -858116452, nVar5, 4.0f, i0Var12);
                        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_new, i0Var12, 0);
                        q qVarG = n2.g(nVar5, 18.0f);
                        com.google.android.gms.dynamite.f.p0(i0Var12).getClass();
                        androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.foundation.layout.k.o(qVarG, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var12, 56, 120);
                        z3 = false;
                    } else {
                        f2 = 4.0f;
                        z3 = false;
                        i0Var12.j0(-877715427);
                    }
                    i0Var12.s(z3);
                    i0Var12.s(true);
                    x.g(tVar.b, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(nVar5, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.widgetlist.menufooter.di.a.n(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 2, null, 2, false, null, false, null, null, null, i0Var12, 1597872, 0, 8096);
                    i0Var12.s(true);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp, i0Var12, 0), "", androidx.compose.foundation.layout.k.o(new v2(fVar4), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(com.google.android.gms.dynamite.f.b0(i0Var12).T0(), 5), i0Var12, 56, 56);
                    i0Var12.s(true);
                    i0Var12.s(true);
                } else {
                    i0Var12.c0();
                }
                return Unit.f87273a;
            case 10:
                in.swiggy.android.accounts.servicelines.i iVar = (in.swiggy.android.accounts.servicelines.i) obj5;
                Order order = (Order) obj4;
                in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b bVar3 = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b) obj;
                bVar3.getClass();
                iVar.r.invoke(bVar3, (EdmRatingType) obj2, (Integer) obj3);
                in.swiggy.android.tejas.feature.order.history.model.a aVarA = bVar3.a();
                PastOrderCTAEnum pastOrderCTAEnumC = aVarA != null ? aVarA.c() : null;
                if (Intrinsics.e(pastOrderCTAEnumC, PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_RATE_ORDER.INSTANCE)) {
                    objN = "click-rate-order";
                } else if (Intrinsics.e(pastOrderCTAEnumC, PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_RATE_DELIVERY.INSTANCE)) {
                    objN = "click-rate-delivery";
                } else if (Intrinsics.e(pastOrderCTAEnumC, PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_RATE_FOOD.INSTANCE)) {
                    objN = "click-rate-food";
                }
                iVar.c().d(iVar.c().f(9999, CLConstants.LABEL_ACCOUNT, objN, bVar3.b(), in.swiggy.android.accounts.servicelines.i.p(order)));
                return Unit.f87273a;
            case 11:
                String str2 = (String) obj5;
                Function0 function11 = (Function0) obj4;
                m mVar11 = (m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((j2) obj).getClass();
                i0 i0Var13 = (i0) mVar11;
                if (i0Var13.Z(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    Object objU3 = i0Var13.U();
                    if (objU3 == w0Var) {
                        objU3 = androidx.camera.camera2.internal.l.e(i0Var13);
                    }
                    androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU3;
                    boolean zG = i0Var13.g(function11);
                    Object objU4 = i0Var13.U();
                    if (zG || objU4 == w0Var) {
                        objU4 = new in.swiggy.android.accounts.components.ui.screen.d(7, function11);
                        i0Var13.t0(objU4);
                    }
                    q qVarI = androidx.compose.foundation.p.i(n.b, lVar, null, false, str2, null, (Function0) objU4, 20);
                    i0Var13.j0(1043118094);
                    d0 d0Var = (d0) i0Var13.k(e0.f44707a);
                    i0Var13.s(false);
                    d0Var.getClass();
                    q qVarO6 = androidx.compose.foundation.layout.k.o(qVarI, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6883f, false);
                    int iHashCode8 = Long.hashCode(i0Var13.T);
                    androidx.compose.runtime.internal.k kVarM8 = i0Var13.m();
                    q qVarD8 = androidx.compose.ui.j.d(i0Var13, qVarO6);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function12 = androidx.compose.ui.node.f.b;
                    i0Var13.n0();
                    if (i0Var13.S) {
                        i0Var13.l(function12);
                    } else {
                        i0Var13.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var13, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var13, kVarM8, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var13, Integer.valueOf(iHashCode8), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var13, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var13, qVarD8, androidx.compose.ui.node.f.f7794d);
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.commonsui.ui.h.ic_address_book_icon), str2, null, IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var13, 3072, 20);
                    i0Var13.s(true);
                } else {
                    i0Var13.c0();
                }
                return Unit.f87273a;
            case 12:
                String str3 = (String) obj5;
                h1 h1Var = (h1) obj4;
                Function2 function13 = (Function2) obj;
                m mVar12 = (m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                function13.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= ((i0) mVar12).i(function13) ? 4 : 2;
                }
                i0 i0Var14 = (i0) mVar12;
                if (i0Var14.Z(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    q qVarE = n2.e(nVar, 1.0f);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, false);
                    int iHashCode9 = Long.hashCode(i0Var14.T);
                    androidx.compose.runtime.internal.k kVarM9 = i0Var14.m();
                    q qVarD9 = androidx.compose.ui.j.d(i0Var14, qVarE);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function14 = androidx.compose.ui.node.f.b;
                    i0Var14.n0();
                    if (i0Var14.S) {
                        i0Var14.l(function14);
                    } else {
                        i0Var14.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var14, z0VarD2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var14, kVarM9, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var14, Integer.valueOf(iHashCode9), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var14, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var14, qVarD9, androidx.compose.ui.node.f.f7794d);
                    if (((androidx.compose.ui.text.input.y) h1Var.getValue()).f8540a.b.length() != 0 || str3 == null) {
                        i0Var14.j0(-1057712507);
                        function13.invoke(i0Var14, Integer.valueOf(iIntValue8 & 14));
                        i0Var14.s(false);
                    } else {
                        i0Var14.j0(-1058152428);
                        x.g(str3, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var14, 1597872, 0, 8104);
                        i0Var14.s(false);
                    }
                    i0Var14.s(true);
                } else {
                    i0Var14.c0();
                }
                return Unit.f87273a;
            case 13:
                in.swiggy.android.dagger.generated.d dVar6 = (in.swiggy.android.dagger.generated.d) obj5;
                androidx.compose.runtime.internal.f fVar5 = (androidx.compose.runtime.internal.f) obj4;
                SearchRoute searchRoute = (SearchRoute) obj;
                m mVar13 = (m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                searchRoute.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= (iIntValue9 & 8) == 0 ? ((i0) mVar13).g(searchRoute) : ((i0) mVar13).i(searchRoute) ? 4 : 2;
                }
                i0 i0Var15 = (i0) mVar13;
                if (i0Var15.Z(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    boolean zG2 = i0Var15.g(searchRoute.f34591h);
                    Object objU5 = i0Var15.U();
                    if (zG2 || objU5 == w0Var) {
                        objU5 = dVar6.a(searchRoute);
                        i0Var15.t0(objU5);
                    }
                    in.swiggy.android.compose.screen.host.g2 g2Var = (in.swiggy.android.compose.screen.host.g2) objU5;
                    androidx.compose.runtime.j.a(h2.f34992a.a(g2Var.b), androidx.compose.runtime.internal.g.d(-1348556455, new in.swiggy.android.compose.search.navigation.p(g2Var, searchRoute, fVar5), i0Var15), i0Var15, 56);
                } else {
                    i0Var15.c0();
                }
                return Unit.f87273a;
            case 14:
                h1 h1Var2 = (h1) obj4;
                String str4 = (String) obj2;
                List list4 = (List) obj3;
                ((DiscoveryFacetsRowType) obj).getClass();
                str4.getClass();
                list4.getClass();
                if (((Boolean) ((Function0) ((h1) obj5).getValue()).invoke()).booleanValue() && (str = (String) CollectionsKt.firstOrNull(list4)) != null) {
                    ((Function1) h1Var2.getValue()).invoke(new f0(str4, str));
                }
                return Unit.f87273a;
            case 15:
                in.swiggy.android.compose.search.cart.e eVar = (in.swiggy.android.compose.search.cart.e) obj4;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                in.swiggy.dls.componentkit.basecrouton.models.i iVar2 = (in.swiggy.dls.componentkit.basecrouton.models.i) ((h1) obj5).getValue();
                i0 i0Var16 = (i0) ((m) obj2);
                if (iVar2 == null) {
                    i0Var16.j0(-4693426);
                } else {
                    i0Var16.j0(-4693425);
                    in.swiggy.android.compose.cartcrouton.c.j(iVar2, eVar.f36025c, in.swiggy.android.widget.compose.kit.e.j(nVar, "search_food_cart_crouton_container_layout"), i0Var16, 0, 0);
                }
                i0Var16.s(false);
                return Unit.f87273a;
            case 16:
                q qVar = (q) obj5;
                String str5 = (String) obj4;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                i0 i0Var17 = (i0) ((m) obj2);
                boolean zG3 = i0Var17.g(str5);
                Object objU6 = i0Var17.U();
                if (zG3 || objU6 == w0Var) {
                    objU6 = new androidx.compose.material.i1(str5, i3);
                    i0Var17.t0(objU6);
                }
                s.a(qVar, null, null, null, null, null, false, null, (Function1) objU6, i0Var17, 0, 510);
                return Unit.f87273a;
            case 17:
                c2 c2Var = (c2) obj5;
                in.swiggy.android.mndutils.n nVar6 = (in.swiggy.android.mndutils.n) obj4;
                SearchRoute searchRoute2 = (SearchRoute) obj;
                m mVar14 = (m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                searchRoute2.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= (iIntValue10 & 8) == 0 ? ((i0) mVar14).g(searchRoute2) : ((i0) mVar14).i(searchRoute2) ? 4 : 2;
                }
                i0 i0Var18 = (i0) mVar14;
                if (i0Var18.Z(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    r2.b(searchRoute2, c2Var.a(searchRoute2.f34591h, null, new in.swiggy.android.composer.feature.referral.ui.n(10, nVar6, searchRoute2)).f34950c, i0Var18, (iIntValue10 & 14) | 8);
                } else {
                    i0Var18.c0();
                }
                return Unit.f87273a;
            case 18:
                in.swiggy.android.discovery.viewmodels.e eVar2 = (in.swiggy.android.discovery.viewmodels.e) obj5;
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj4;
                in.swiggy.android.tejas.feature.listing.facets.model.d dVar7 = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj;
                View view = (View) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                eVar2.D = eVar3.j();
                HashMap map = eVar2.c0;
                if (zBooleanValue) {
                    com.facebook.appevents.internal.e.P(eVar2.i1(), "collection_facet_tool_tip_shown", Boolean.TRUE);
                } else if (dVar7 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dVar7.a());
                    map.put(eVar3.j(), arrayList);
                    if (eVar2.X) {
                        in.swiggy.android.facets.a aVar3 = eVar2.d2;
                        if (aVar3 != null) {
                            in.swiggy.android.facets.a.Y(aVar3, map, eVar2.e1, eVar2.p0, false, 16);
                            objN = Unit.f87273a;
                        }
                    } else if (view != null && (aVar2 = eVar2.d2) != null) {
                        aVar2.A(eVar3, view, map, eVar2.e1);
                        objN = Unit.f87273a;
                    }
                    if (objN == null) {
                        if (map.containsKey(eVar3.j())) {
                            list = (List) map.get(eVar3.j());
                            map.remove(eVar3.j());
                            if (list != null) {
                                eVar2.Z.put(eVar3.j(), list);
                            }
                        }
                        aVar = eVar2.d2;
                        if (aVar != null) {
                            in.swiggy.android.facets.a.Y(aVar, map, eVar2.e1, eVar2.p0, false, 16);
                        }
                    }
                } else {
                    if (map.containsKey(eVar3.j())) {
                        list = (List) map.get(eVar3.j());
                        map.remove(eVar3.j());
                        if (list != null) {
                            eVar2.Z.put(eVar3.j(), list);
                        }
                    }
                    aVar = eVar2.d2;
                    if (aVar != null) {
                        in.swiggy.android.facets.a.Y(aVar, map, eVar2.e1, eVar2.p0, false, 16);
                    }
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                List list5 = (List) obj4;
                Function1 function15 = (Function1) obj5;
                m mVar15 = (m) obj2;
                ((Integer) obj3).getClass();
                ((p) obj).getClass();
                a0 a0VarA5 = androidx.compose.foundation.layout.z.a(dVar, androidx.compose.ui.b.f6890m, mVar15, 0);
                int iJ = androidx.compose.runtime.t.j(mVar15);
                i0 i0Var19 = (i0) mVar15;
                androidx.compose.runtime.internal.k kVarM10 = i0Var19.m();
                q qVarD10 = androidx.compose.ui.j.d(mVar15, nVar);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function16 = androidx.compose.ui.node.f.b;
                i0Var19.n0();
                if (i0Var19.S) {
                    i0Var19.l(function16);
                } else {
                    i0Var19.w0();
                }
                androidx.compose.runtime.j.r(mVar15, a0VarA5, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar15, kVarM10, androidx.compose.ui.node.f.f7796f);
                Function2 function17 = androidx.compose.ui.node.f.f7800j;
                if (i0Var19.S || !Intrinsics.e(i0Var19.U(), Integer.valueOf(iJ))) {
                    defpackage.w.A(iJ, i0Var19, iJ, function17);
                }
                androidx.compose.runtime.j.r(mVar15, qVarD10, androidx.compose.ui.node.f.f7794d);
                n1.a(mVar15, n2.g(nVar, 20.0f));
                androidx.compose.foundation.layout.c2 c2VarB = androidx.compose.foundation.layout.k.b(16.0f, 2);
                boolean zI = i0Var19.i(list5) | i0Var19.g(function15);
                Object objU7 = i0Var19.U();
                if (zI || objU7 == w0Var) {
                    objU7 = new in.swiggy.android.composer.feature.voiceSearch.ui.a(list5, function15, true ? 1 : 0);
                    i0Var19.t0(objU7);
                }
                s.c(null, null, c2VarB, null, null, null, false, null, (Function1) objU7, mVar15, 384, 507);
                n1.a(mVar15, n2.g(nVar, 20.0f));
                i0Var19.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var19.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var19.s(false);
                androidx.compose.material.l.d(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), wVar.m1(), 1.0f, mVar15, 390, 8);
                i0Var19.s(true);
                return Unit.f87273a;
            case 20:
                t7 t7Var = (t7) obj5;
                HashMap map2 = (HashMap) obj2;
                map2.getClass();
                ((in.swiggy.android.feature.collection.compose.f) obj4).getClass();
                Map mapB = in.swiggy.android.feature.collection.compose.f.b(map2);
                Map mapB2 = in.swiggy.android.feature.collection.compose.f.b((HashMap) obj3);
                j1 j1Var = (j1) t7Var.b;
                boolean z4 = ((j3) t7Var.f35608c).f35100d;
                j1Var.w.getClass();
                j1Var.V3(new in.swiggy.android.widget.compose.kit.j1(in.swiggy.android.compose.screen.host.v.c(mapB), in.swiggy.android.compose.screen.host.v.c(mapB2), (String) obj, z4));
                return Unit.f87273a;
            case 21:
                return a(obj, obj2, obj3);
            case 22:
                MediaItem mediaItem = (MediaItem) obj5;
                Context context = (Context) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                int iIntValue12 = ((Integer) obj3).intValue();
                context.getClass();
                String strValueOf = String.valueOf(in.swiggy.android.widget.instamart.item.kit.transformer.a.f74445a.b(Uri.parse(in.swiggy.android.commons.utils.imageutil.g.s(mediaItem.getId(), context, iIntValue12, iIntValue11, false, BusinessLine.Instamart, false, 80))));
                VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
                SharedPreferences sharedPreferences = ((in.swiggy.android.fragments.quickoverlay.v) obj4).f51510l;
                if (sharedPreferences != null) {
                    return videoPlayerUtil.providesMediaSource(context, sharedPreferences, strValueOf, mediaItem.getId());
                }
                Intrinsics.l("sharedPreferences");
                throw null;
            case 23:
                return b(obj, obj2, obj3);
            case 24:
                return c(obj, obj2, obj3);
            case 25:
                return e(obj, obj2, obj3);
            case 26:
                return f(obj, obj2, obj3);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return g(obj, obj2, obj3);
            case 28:
                return i(obj, obj2, obj3);
            default:
                String str6 = (String) obj5;
                in.swiggy.android.widget.dish.compose.kit.a0 a0Var = (in.swiggy.android.widget.dish.compose.kit.a0) obj4;
                androidx.compose.foundation.layout.y yVar2 = (androidx.compose.foundation.layout.y) obj;
                m mVar16 = (m) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                yVar2.getClass();
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= ((i0) mVar16).g(yVar2) ? 4 : 2;
                }
                i0 i0Var20 = (i0) mVar16;
                if (i0Var20.Z(iIntValue13 & 1, (iIntValue13 & 19) != 18)) {
                    androidx.compose.ui.unit.d dVar8 = (androidx.compose.ui.unit.d) i0Var20.k(i1.f8066h);
                    coil.request.k kVarC = in.swiggy.android.utils.toolargetool.d.C(in.swiggy.android.widget.compose.kit.r.a(dVar8.S(yVar2.d()), dVar8.S(yVar2.c()), 224, a0Var.d0, str6, true, false, false, false), ImageBucket.AGGRESSIVE, i0Var20, 48);
                    androidx.compose.ui.graphics.painter.c cVarM = in.swiggy.android.widget.dish.compose.t.M(i0Var20);
                    androidx.compose.ui.graphics.painter.c cVarM2 = in.swiggy.android.widget.dish.compose.t.M(i0Var20);
                    if (a0Var.f70849k) {
                        i0Var20.j0(-1782525802);
                        objN = in.swiggy.android.widget.dish.compose.t.N();
                    } else {
                        i0Var20.j0(576297400);
                    }
                    i0Var20.s(false);
                    coil.compose.l.b(kVarC, null, androidx.compose.foundation.layout.w.f3660a.b(nVar), cVarM, cVarM2, null, null, null, null, o.f7679a, objN, i0Var20, 36912, 6, 11232);
                } else {
                    i0Var20.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ i(int i2, Object obj, Function1 function1) {
        this.f3002a = i2;
        this.f3003c = obj;
        this.b = function1;
    }

    public /* synthetic */ i(int i2, Object obj, Object obj2) {
        this.f3002a = i2;
        this.b = obj;
        this.f3003c = obj2;
    }
}
