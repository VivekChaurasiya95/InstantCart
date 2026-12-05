package in.swiggy.address.v5.ui.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.c0;
import androidx.compose.animation.core.i1;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.y2;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.k1;
import androidx.compose.material.v3;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.address.v5.ui.SnapMode;
import in.swiggy.android.atlas.CameraMoveStartedReason;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class n {
    public static final void a(in.swiggy.address.v5.ui.l lVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.address.v5.ui.l lVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1933048709);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new com.mixpanel.android.sessionreplay.models.a(24);
                i0Var.t0(objU);
            }
            lVar2 = lVar;
            androidx.compose.animation.f.b(lVar2, null, (Function1) objU, null, "Nudge visibility Animation", null, c.f29153a, i0Var, (i3 & 14) | 1597824, 42);
        } else {
            lVar2 = lVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(lVar2, i2, 5);
        }
    }

    public static final void b(in.swiggy.address.ui.addAddress.b bVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        long jA;
        String str;
        boolean z;
        bVar.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1696729522);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(androidx.compose.ui.n.b) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(bVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            ThemeType themeType = (ThemeType) i0Var.k(s.f37745a);
            boolean zF = in.swiggy.android.foodcartcommons.services.c.F(themeType);
            if (zF) {
                i0Var.j0(1530511583);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var.j0(1530512499);
                i0Var.s(false);
                jA = a0.f7009e;
            }
            z2 z2Var = AndroidCompositionLocals_androidKt.b;
            Context contextThemeWrapper = (Context) i0Var.k(z2Var);
            boolean zG = i0Var.g(contextThemeWrapper) | i0Var.e(themeType.ordinal());
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                if (zF) {
                    contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, u.j0(themeType));
                }
                i0Var.t0(contextThemeWrapper);
                objU = contextThemeWrapper;
            }
            Context context = (Context) objU;
            h1 h1VarW = t.w(function0, i0Var);
            boolean zG2 = ((i3 & 112) == 32) | i0Var.g((Function0) h1VarW.getValue()) | i0Var.e(themeType.ordinal()) | i0Var.f(jA);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                in.swiggy.address.ui.addAddress.a aVar = in.swiggy.address.ui.addAddress.a.f28862a;
                boolean zEquals = bVar.equals(aVar);
                in.swiggy.address.ui.addAddress.e eVar = in.swiggy.address.ui.addAddress.e.f28865a;
                in.swiggy.address.ui.addAddress.d dVar = in.swiggy.address.ui.addAddress.d.f28864a;
                String str2 = "Turn on location";
                in.swiggy.address.ui.addAddress.c cVar = in.swiggy.address.ui.addAddress.c.f28863a;
                in.swiggy.address.ui.addAddress.f fVar = in.swiggy.address.ui.addAddress.f.f28866a;
                if (zEquals) {
                    in.swiggy.android.dls.compose.minorActionButton.e eVar2 = new in.swiggy.android.dls.compose.minorActionButton.e(jA);
                    in.swiggy.android.dls.compose.minorActionButton.i iVar = new in.swiggy.android.dls.compose.minorActionButton.i(new in.swiggy.android.dls.icon.compose.b(zF ? in.swiggy.android.address.b.map_gps_location_icon_variant_toing : in.swiggy.android.address.b.map_gps_location_icon), "locate me");
                    if (bVar.equals(aVar)) {
                        str = "Current location";
                    } else if (bVar.equals(cVar)) {
                        str = "Turn on location";
                    } else if (bVar.equals(dVar)) {
                        str = "Grant location permission";
                    } else if (bVar.equals(eVar)) {
                        str = "Turn on precise location";
                    } else {
                        if (!bVar.equals(fVar)) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        str = "Loading...";
                    }
                    objU2 = new in.swiggy.android.dls.compose.minorActionButton.a(eVar2, str, iVar, null, false, (Function0) h1VarW.getValue());
                } else if (bVar.equals(fVar)) {
                    objU2 = null;
                } else {
                    in.swiggy.android.dls.compose.minorActionButton.e eVar3 = new in.swiggy.android.dls.compose.minorActionButton.e(jA);
                    in.swiggy.android.dls.compose.minorActionButton.i iVar2 = new in.swiggy.android.dls.compose.minorActionButton.i(new in.swiggy.android.dls.icon.compose.b(zF ? in.swiggy.android.address.b.toggle_icon_dineout : in.swiggy.android.address.b.toggle_icon), "provide permission");
                    if (bVar.equals(aVar)) {
                        str2 = "Current location";
                    } else if (!bVar.equals(cVar)) {
                        if (bVar.equals(dVar)) {
                            str2 = "Grant location permission";
                        } else if (bVar.equals(eVar)) {
                            str2 = "Turn on precise location";
                        } else {
                            if (!bVar.equals(fVar)) {
                                androidx.work.impl.model.p.j();
                                return;
                            }
                            str2 = "Loading...";
                        }
                    }
                    objU2 = new in.swiggy.android.dls.compose.minorActionButton.a(eVar3, str2, null, iVar2, true, (Function0) h1VarW.getValue());
                }
                i0Var.t0(objU2);
            }
            in.swiggy.android.dls.compose.minorActionButton.a aVar2 = (in.swiggy.android.dls.compose.minorActionButton.a) objU2;
            if (aVar2 == null) {
                i0Var.j0(203287076);
                z = false;
            } else {
                z = false;
                i0Var.j0(203287077);
                androidx.compose.runtime.j.a(z2Var.a(context), androidx.compose.runtime.internal.g.d(-913025087, new androidx.compose.foundation.contextmenu.f(themeType, aVar2), i0Var), i0Var, 56);
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i1(bVar, function0, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:191:0x0596  */
    /* JADX WARN: Code duplicated, block: B:362:0x0599 A[SYNTHETIC] */
    public static final void c(final in.swiggy.koordinates.core.e eVar, final in.swiggy.address.v5.ui.k kVar, final in.swiggy.address.ui.map.data.b bVar, final in.swiggy.address.v5.actionHandler.a aVar, final in.swiggy.address.v5.ui.map.data.a aVar2, final float f2, final float f3, final boolean z, in.swiggy.address.ui.addAddress.b bVar2, final in.swiggy.android.swiggylynx.utils.f fVar, boolean z2, final boolean z3, final in.swiggy.android.dls.compose.tooltip.i iVar, final boolean z4, final boolean z5, final Function1 function1, androidx.compose.runtime.m mVar, final int i2) {
        final in.swiggy.address.ui.addAddress.b bVar3;
        boolean z6;
        c2 c2VarC;
        Object obj;
        Bitmap bitmap;
        boolean z7;
        c2 c2Var;
        h1 h1Var;
        boolean z8;
        Bitmap bitmap2;
        boolean z9;
        w0 w0Var;
        c2 c2Var2;
        in.swiggy.android.atlas.polygon.a aVar3;
        int i3;
        Canvas canvas;
        Drawable background;
        char c2;
        in.swiggy.android.atlas.tower.a aVar4;
        in.swiggy.address.v5.ui.map.data.a aVar5;
        i0 i0Var;
        Float f4;
        Float f5;
        androidx.compose.ui.q qVarC;
        String str;
        in.swiggy.android.dls.icon.compose.b bVar4;
        m0 m0VarW;
        m0 m0VarX;
        float f6;
        in.swiggy.address.v5.actionHandler.a aVar6;
        w0 w0Var2;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
        Float fValueOf = Float.valueOf(0.5f);
        List list = kVar.f29063g;
        in.swiggy.address.ui.map.data.c cVar = kVar.f29064h;
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        eVar.getClass();
        aVar.getClass();
        bVar2.getClass();
        fVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-351915870);
        int i4 = i2 | (i0Var2.i(eVar) ? 4 : 2) | (i0Var2.i(kVar) ? 32 : 16) | (i0Var2.i(bVar) ? 256 : 128) | (i0Var2.i(aVar) ? 2048 : 1024) | (i0Var2.i(aVar2) ? 16384 : 8192);
        boolean zD = i0Var2.d(f2);
        int i5 = Streams.DEFAULT_BUFFER_SIZE;
        int i6 = i4 | (zD ? 131072 : 65536) | (i0Var2.d(f3) ? 1048576 : 524288) | (i0Var2.h(z) ? 8388608 : 4194304) | (i0Var2.g(bVar2) ? 67108864 : 33554432) | (i0Var2.g(fVar) ? 536870912 : 268435456);
        int i7 = (i0Var2.h(z2) ? 4 : 2) | (i0Var2.h(z3) ? 32 : 16) | (i0Var2.g(iVar) ? 256 : 128) | (i0Var2.h(z4) ? 2048 : 1024) | (i0Var2.h(z5) ? 16384 : 8192);
        if (i0Var2.i(function1)) {
            i5 = 131072;
        }
        int i8 = i7 | i5;
        if (i0Var2.Z(i6 & 1, ((i6 & 306783379) == 306783378 && (i8 & 74899) == 74898) ? false : true)) {
            WeakHashMap weakHashMap = y2.v;
            float fD = androidx.compose.foundation.layout.z2.h(com.moengage.core.internal.utils.a.q(i0Var2).f3698g, i0Var2).d();
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            z2 z2Var = s.f37745a;
            ThemeType themeType = (ThemeType) i0Var2.k(z2Var);
            boolean zF = in.swiggy.android.foodcartcommons.services.c.F(themeType);
            boolean zE = in.swiggy.android.foodcartcommons.services.c.E(themeType);
            boolean zG = i0Var2.g(context) | i0Var2.e(themeType.ordinal());
            Object objU = i0Var2.U();
            w0 w0Var3 = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var3) {
                objU = zF ? new ContextThemeWrapper(context, u.j0(themeType)) : context;
                i0Var2.t0(objU);
            }
            Context context2 = (Context) objU;
            boolean zG2 = i0Var2.g(context2) | i0Var2.e(themeType.ordinal());
            Object objU2 = i0Var2.U();
            if (zG2 || objU2 == w0Var3) {
                Pair pair = in.swiggy.android.foodcartcommons.services.c.F(themeType) ? new Pair(Integer.valueOf(in.swiggy.android.address.b.tower_pin_unselected_dineout), Integer.valueOf(in.swiggy.android.address.b.tower_pin_selected_dineout)) : new Pair(Integer.valueOf(in.swiggy.android.address.b.tower_pin_unselected), Integer.valueOf(in.swiggy.android.address.b.tower_pin_selected));
                int iIntValue = ((Number) pair.f87263a).intValue();
                int iIntValue2 = ((Number) pair.b).intValue();
                Drawable drawableQ = com.bumptech.glide.e.q(context2, iIntValue);
                drawableQ.getClass();
                Bitmap bitmapS = com.facebook.appevents.iap.t.S(drawableQ, 0, 0, 7);
                Drawable drawableQ2 = com.bumptech.glide.e.q(context2, iIntValue2);
                drawableQ2.getClass();
                Pair pair2 = new Pair(bitmapS, com.facebook.appevents.iap.t.S(drawableQ2, 0, 0, 7));
                i0Var2.t0(pair2);
                objU2 = pair2;
            }
            Pair pair3 = (Pair) objU2;
            Bitmap bitmap3 = (Bitmap) pair3.f87263a;
            Bitmap bitmap4 = (Bitmap) pair3.b;
            ThemeType themeType2 = (ThemeType) i0Var2.k(z2Var);
            boolean zG3 = i0Var2.g(context) | i0Var2.e(themeType2.ordinal());
            Object objU3 = i0Var2.U();
            if (zG3 || objU3 == w0Var3) {
                objU3 = MapStyleOptions.a(context, in.swiggy.android.foodcartcommons.services.c.E(themeType2) ? in.swiggy.android.address.e.address_map_v5_dark : in.swiggy.android.address.e.address_map_v5);
                i0Var2.t0(objU3);
            }
            MapStyleOptions mapStyleOptions = (MapStyleOptions) objU3;
            mapStyleOptions.getClass();
            boolean zI = i0Var2.i(aVar);
            Object objU4 = i0Var2.U();
            if (zI || objU4 == w0Var3) {
                objU4 = new d(aVar, 2);
                i0Var2.t0(objU4);
            }
            coil3.svg.internal.a.a(false, (Function0) objU4, i0Var2, 0, 1);
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h);
            Object objU5 = i0Var2.U();
            if (objU5 == w0Var3) {
                objU5 = t.p(new androidx.compose.ui.unit.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                i0Var2.t0(objU5);
            }
            h1 h1Var2 = (h1) objU5;
            if (z5) {
                float f7 = ((androidx.compose.ui.unit.g) kotlin.comparisons.b.e(new androidx.compose.ui.unit.g(((androidx.compose.ui.unit.g) h1Var2.getValue()).f8729a), new androidx.compose.ui.unit.g(200.0f))).f8729a;
                c2VarC = androidx.compose.foundation.layout.k.c(12.0f, f7 - 200.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7, 4);
            } else {
                c2VarC = androidx.compose.foundation.layout.k.c(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            }
            boolean zI2 = i0Var2.i(kVar) | i0Var2.i(view);
            Object objU6 = i0Var2.U();
            if (zI2 || objU6 == w0Var3) {
                objU6 = new MapScreenKt$MapLocation$3$1(kVar, view, null);
                i0Var2.t0(objU6);
            }
            int i9 = i6 >> 3;
            androidx.compose.runtime.j.g(i0Var2, kVar, (Function2) objU6);
            Object objU7 = i0Var2.U();
            if (objU7 == w0Var3) {
                objU7 = t.p(cVar != null ? cVar.f28924a : null);
                i0Var2.t0(objU7);
            }
            h1 h1Var3 = (h1) objU7;
            String str2 = cVar != null ? cVar.f28924a : null;
            boolean zI3 = i0Var2.i(kVar) | i0Var2.i(view);
            Object objU8 = i0Var2.U();
            if (zI3 || objU8 == w0Var3) {
                obj = null;
                objU8 = new MapScreenKt$MapLocation$4$1(kVar, view, h1Var3, null);
                i0Var2.t0(objU8);
            } else {
                obj = null;
            }
            androidx.compose.runtime.j.g(i0Var2, str2, (Function2) objU8);
            Object objU9 = i0Var2.U();
            if (objU9 == w0Var3) {
                objU9 = t.p(obj);
                i0Var2.t0(objU9);
            }
            h1 h1Var4 = (h1) objU9;
            in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) h1Var4.getValue();
            if (eVar2 != null) {
                if (cVar != null) {
                    in.swiggy.koordinates.core.e eVar3 = cVar.f28925c;
                    c2Var = c2VarC;
                    h1Var = h1Var4;
                    bitmap = bitmap4;
                    z7 = zF;
                    LatLng latLng = new LatLng(eVar2.f85061a, eVar2.b);
                    LatLng latLng2 = new LatLng(eVar3.f85061a, eVar3.b);
                    float[] fArr = {-1.0f};
                    Location.distanceBetween(latLng.f21233a, latLng.b, latLng2.f21233a, latLng2.b, fArr);
                    boolean z10 = fArr[0] > 2.0f;
                    z8 = z10;
                } else {
                    bitmap = bitmap4;
                    z7 = zF;
                    c2Var = c2VarC;
                    h1Var = h1Var4;
                }
                z8 = z10;
            } else {
                bitmap = bitmap4;
                z7 = zF;
                c2Var = c2VarC;
                h1Var = h1Var4;
                z8 = false;
            }
            String str3 = (z8 || cVar == null) ? null : cVar.f28924a;
            k0 k0Var = n2.f3607c;
            i0Var2.j0(468356887);
            z2 z2Var2 = in.swiggy.android.dls.compose.theme.i0.b;
            w wVar = (w) i0Var2.k(z2Var2);
            i0Var2.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(k0Var, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            boolean zG4 = i0Var2.g(kVar);
            Object objU10 = i0Var2.U();
            w0 w0Var4 = w0Var3;
            if (zG4 || objU10 == w0Var4) {
                objU10 = t.h(new com.moengage.richnotification.internal.builder.e(kVar, 24));
                i0Var2.t0(objU10);
            }
            androidx.compose.runtime.y2 y2Var = (androidx.compose.runtime.y2) objU10;
            i0Var2.j0(468356887);
            w wVar2 = (w) i0Var2.k(z2Var2);
            i0Var2.s(false);
            long jG = wVar2.g();
            boolean z11 = z7;
            boolean zH = i0Var2.h(((Boolean) y2Var.getValue()).booleanValue()) | i0Var2.g(bVar) | i0Var2.h(z11) | i0Var2.f(jG);
            Object objU11 = i0Var2.U();
            if (zH || objU11 == w0Var4) {
                if (bVar != null) {
                    List list2 = bVar.f28923a;
                    boolean zBooleanValue = ((Boolean) y2Var.getValue()).booleanValue();
                    int i10 = in.swiggy.android.foodcartcommons.services.c.F(themeType) ? in.swiggy.android.address.b.polygon_square_map_selection_dineout : in.swiggy.android.address.b.polygon_square_color_primary;
                    View viewInflate = LayoutInflater.from(context2).inflate(in.swiggy.android.address.d.polygon_layout_v2, (ViewGroup) null, false);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        in.swiggy.address.ui.map.data.a aVar7 = (in.swiggy.address.ui.map.data.a) it.next();
                        ArrayList arrayList2 = aVar7.f28920a;
                        Iterator it2 = it;
                        c2 c2Var3 = c2Var;
                        ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
                        for (Iterator it3 = arrayList2.iterator(); it3.hasNext(); it3 = it3) {
                            in.swiggy.koordinates.core.e eVar4 = (in.swiggy.koordinates.core.e) it3.next();
                            eVar4.getClass();
                            arrayList3.add(new LatLng(eVar4.f85061a, eVar4.b));
                            z8 = z8;
                            w0Var4 = w0Var4;
                            bitmap3 = bitmap3;
                        }
                        Bitmap bitmap5 = bitmap3;
                        boolean z12 = z8;
                        w0 w0Var5 = w0Var4;
                        com.google.android.gms.maps.model.d dVar2 = new com.google.android.gms.maps.model.d();
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            dVar2.b((LatLng) it4.next());
                        }
                        LatLngBounds latLngBoundsA = dVar2.a();
                        viewInflate.getClass();
                        String str4 = aVar7.b;
                        View viewFindViewById = viewInflate.findViewById(in.swiggy.android.address.c.polygon_marker_icon);
                        int i11 = i10;
                        if (viewFindViewById != null) {
                            viewFindViewById.setBackgroundResource(i11);
                        }
                        TextView textView = (TextView) viewInflate.findViewById(in.swiggy.android.address.c.name);
                        if (zBooleanValue) {
                            if (textView != null) {
                                textView.setText(str4);
                            }
                            if (textView != null) {
                                i3 = 0;
                                textView.setVisibility(0);
                            }
                            viewInflate.measure(i3, i3);
                            viewInflate.layout(i3, i3, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            canvas = new Canvas(bitmapCreateBitmap);
                            canvas.drawColor(-1, PorterDuff.Mode.SRC_IN);
                            background = viewInflate.getBackground();
                            if (background != null) {
                                background.draw(canvas);
                            }
                            viewInflate.draw(canvas);
                            arrayList.add(new in.swiggy.android.atlas.polygon.b(arrayList3, latLngBoundsA, bitmapCreateBitmap));
                            i10 = i11;
                            it = it2;
                            c2Var = c2Var3;
                            z8 = z12;
                            w0Var4 = w0Var5;
                            bitmap3 = bitmap5;
                        } else {
                            if (textView != null) {
                                textView.setText("");
                            }
                            if (textView != null) {
                                textView.setVisibility(8);
                            }
                        }
                        i3 = 0;
                        viewInflate.measure(i3, i3);
                        viewInflate.layout(i3, i3, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        canvas = new Canvas(bitmapCreateBitmap2);
                        canvas.drawColor(-1, PorterDuff.Mode.SRC_IN);
                        background = viewInflate.getBackground();
                        if (background != null) {
                            background.draw(canvas);
                        }
                        viewInflate.draw(canvas);
                        arrayList.add(new in.swiggy.android.atlas.polygon.b(arrayList3, latLngBoundsA, bitmapCreateBitmap2));
                        i10 = i11;
                        it = it2;
                        c2Var = c2Var3;
                        z8 = z12;
                        w0Var4 = w0Var5;
                        bitmap3 = bitmap5;
                    }
                    bitmap2 = bitmap3;
                    z9 = z8;
                    w0Var = w0Var4;
                    c2Var2 = c2Var;
                    Integer num = bVar.b;
                    a0 a0Var = new a0(jG);
                    if (!z11) {
                        a0Var = null;
                    }
                    a0 a0Var2 = new a0(a0.c(0.12f, jG, 14));
                    if (!z11) {
                        a0Var2 = null;
                    }
                    aVar3 = new in.swiggy.android.atlas.polygon.a(arrayList, num, a0Var, a0Var2);
                } else {
                    bitmap2 = bitmap3;
                    z9 = z8;
                    w0Var = w0Var4;
                    c2Var2 = c2Var;
                    aVar3 = null;
                }
                i0Var2.t0(aVar3);
                objU11 = aVar3;
            } else {
                bitmap2 = bitmap3;
                gVar = gVar;
                z9 = z8;
                w0Var = w0Var4;
                c2Var2 = c2Var;
            }
            in.swiggy.android.atlas.polygon.a aVar8 = (in.swiggy.android.atlas.polygon.a) objU11;
            Bitmap bitmap6 = bitmap2;
            Bitmap bitmap7 = bitmap;
            boolean zG5 = i0Var2.g(list) | i0Var2.g(str3) | i0Var2.g(bitmap6) | i0Var2.g(bitmap7);
            Object objU12 = i0Var2.U();
            w0 w0Var6 = w0Var;
            if (zG5 || objU12 == w0Var6) {
                if (list.isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    List list3 = list;
                    c2 = '\n';
                    ArrayList arrayList4 = new ArrayList(b0.q(list3, 10));
                    for (Iterator it5 = list3.iterator(); it5.hasNext(); it5 = it5) {
                        in.swiggy.address.ui.map.data.c cVar2 = (in.swiggy.address.ui.map.data.c) it5.next();
                        String str5 = cVar2.f28924a;
                        in.swiggy.koordinates.core.e eVar5 = cVar2.f28925c;
                        arrayList4.add(new in.swiggy.android.atlas.tower.b(new LatLng(eVar5.f85061a, eVar5.b), str5));
                    }
                    aVar4 = new in.swiggy.android.atlas.tower.a(arrayList4, str3, bitmap7, bitmap6);
                } else {
                    c2 = '\n';
                    aVar4 = null;
                }
                i0Var2.t0(aVar4);
                objU12 = aVar4;
            } else {
                c2 = '\n';
            }
            in.swiggy.android.atlas.tower.a aVar9 = (in.swiggy.android.atlas.tower.a) objU12;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarH = com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(nVar));
            LatLng latLng3 = new LatLng(eVar.f85061a, eVar.b);
            in.swiggy.koordinates.core.e eVar6 = aVar2.b;
            char c3 = c2;
            LatLng latLng4 = new LatLng(eVar6.f85061a, eVar6.b);
            final in.swiggy.address.v5.actionHandler.a aVar10 = aVar;
            boolean zI4 = i0Var2.i(aVar10);
            Object objU13 = i0Var2.U();
            if (zI4 || objU13 == w0Var6) {
                aVar5 = aVar2;
                i0Var = i0Var2;
                MapScreenKt$MapLocation$5$1$1 mapScreenKt$MapLocation$5$1$1 = new MapScreenKt$MapLocation$5$1$1(1, aVar, in.swiggy.address.v5.actionHandler.a.class, "onTowerSelected", "onTowerSelected(Ljava/lang/String;)V", 0);
                aVar10 = aVar;
                i0Var.t0(mapScreenKt$MapLocation$5$1$1);
                objU13 = mapScreenKt$MapLocation$5$1$1;
            } else {
                aVar5 = aVar2;
                i0Var = i0Var2;
            }
            boolean z13 = aVar5.f29155a;
            in.swiggy.android.atlas.map.a aVar11 = aVar5.f29157d;
            Function1 function2 = (Function1) ((kotlin.reflect.f) objU13);
            boolean zI5 = i0Var.i(aVar10);
            Object objU14 = i0Var.U();
            if (zI5 || objU14 == w0Var6) {
                final int i12 = 0;
                objU14 = new Function2() { // from class: in.swiggy.address.v5.ui.map.l
                    /* JADX WARN: Code duplicated, block: B:103:0x0323  */
                    /* JADX WARN: Code duplicated, block: B:104:0x0326  */
                    /* JADX WARN: Code duplicated, block: B:107:0x032c  */
                    /* JADX WARN: Code duplicated, block: B:109:0x0338  */
                    /* JADX WARN: Code duplicated, block: B:114:0x034d  */
                    /* JADX WARN: Code duplicated, block: B:119:0x0358  */
                    /* JADX WARN: Code duplicated, block: B:44:0x0160  */
                    /* JADX WARN: Code duplicated, block: B:45:0x0163  */
                    /* JADX WARN: Code duplicated, block: B:50:0x017b  */
                    /* JADX WARN: Code duplicated, block: B:99:0x0316  */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        boolean z14;
                        in.swiggy.address.v5.ui.l lVar;
                        boolean z15;
                        in.swiggy.address.v5.ui.g gVar2;
                        boolean z16;
                        in.swiggy.address.v5.ui.k kVar2;
                        boolean z17;
                        boolean z18;
                        u1 u1Var;
                        boolean zBooleanValue2;
                        in.swiggy.address.ui.map.data.a aVar12;
                        LatLng latLng5;
                        Object next;
                        in.swiggy.address.ui.map.data.c cVar3;
                        String str6;
                        Object objC;
                        List list4;
                        int i13 = i12;
                        in.swiggy.address.v5.actionHandler.a aVar13 = aVar10;
                        int i14 = 1;
                        switch (i13) {
                            case 0:
                                CameraPosition cameraPosition = (CameraPosition) obj2;
                                CameraMoveStartedReason cameraMoveStartedReason = (CameraMoveStartedReason) obj3;
                                cameraPosition.getClass();
                                cameraMoveStartedReason.getClass();
                                float f8 = cameraPosition.b;
                                LatLng latLng6 = cameraPosition.f21201a;
                                double d2 = latLng6.f21233a;
                                double d3 = latLng6.b;
                                in.swiggy.koordinates.core.e eVar7 = new in.swiggy.koordinates.core.e(d2, d3);
                                aVar13.getClass();
                                in.swiggy.address.v5.e eVar8 = aVar13.f28941a;
                                in.swiggy.address.v5.a aVar14 = eVar8.A;
                                if (cameraMoveStartedReason == CameraMoveStartedReason.GESTURE) {
                                    in.swiggy.koordinates.core.e eVar9 = eVar8.N3().s;
                                    eVar9.getClass();
                                    LatLng latLng7 = new LatLng(eVar9.f85061a, eVar9.b);
                                    LatLng latLng8 = new LatLng(d2, d3);
                                    float[] fArr2 = {-1.0f};
                                    Location.distanceBetween(latLng7.f21233a, latLng7.b, latLng8.f21233a, latLng8.b, fArr2);
                                    if (fArr2[0] > 2.0f) {
                                        Boolean bool = eVar8.f28991k;
                                        if (bool != null) {
                                            zBooleanValue2 = bool.booleanValue();
                                        } else {
                                            Object value = eVar8.f28990j.f87960a.getValue();
                                            in.swiggy.address.v5.ui.m mVar2 = value instanceof in.swiggy.address.v5.ui.m ? (in.swiggy.address.v5.ui.m) value : null;
                                            List list5 = mVar2 != null ? mVar2.f29074g.f29063g : null;
                                            zBooleanValue2 = list5 == null || list5.isEmpty();
                                        }
                                        eVar8.N3().a();
                                        eVar8.W3();
                                        SnapMode snapMode = eVar8.N3().w.f29074g.f29066j ? SnapMode.SELECT_FROM_MAP : SnapMode.ENTER_POI;
                                        b bVarN3 = eVar8.N3();
                                        snapMode.getClass();
                                        bVarN3.w = in.swiggy.address.v5.ui.m.a(bVarN3.w, null, null, snapMode, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, false, null, 4087);
                                        q0 q0Var = eVar8.f28989i;
                                        in.swiggy.address.v5.ui.m mVarK = eVar8.N3().k(eVar7, false);
                                        q0Var.getClass();
                                        q0Var.l(null, mVarK);
                                        b.n(eVar8.N3(), new in.swiggy.koordinates.core.e(d2, d3), false, eVar8.A, zBooleanValue2, null, new in.swiggy.address.v5.b(eVar8, d2, d3, false), 112);
                                        eVar8.f28991k = null;
                                        b bVarN4 = eVar8.N3();
                                        aVar14.getClass();
                                        bVarN4.r = f8;
                                        in.swiggy.address.v5.ui.m mVarA = in.swiggy.address.v5.ui.m.a(bVarN4.w, null, null, null, null, f8, null, false, null, 4063);
                                        bVarN4.w = mVarA;
                                        aVar14.invoke(mVarA);
                                    } else {
                                        b bVarN5 = eVar8.N3();
                                        aVar14.getClass();
                                        bVarN5.r = f8;
                                        u1 u1Var2 = bVarN5.x;
                                        if (u1Var2 != null) {
                                            z14 = true;
                                            boolean z19 = u1Var2.a();
                                            if (f8 < bVarN5.n.f28978h) {
                                                lVar = in.swiggy.address.v5.ui.p.f29201a;
                                            } else {
                                                lVar = in.swiggy.address.v5.ui.i.f29056a;
                                            }
                                            if (lVar instanceof in.swiggy.address.v5.ui.p) {
                                                z15 = false;
                                                gVar2 = new in.swiggy.address.v5.ui.g(false);
                                                z16 = true;
                                            } else {
                                                z15 = false;
                                                z16 = true;
                                                gVar2 = new in.swiggy.address.v5.ui.g(true);
                                            }
                                            in.swiggy.address.v5.ui.l lVar2 = lVar;
                                            in.swiggy.address.v5.ui.g gVar3 = gVar2;
                                            in.swiggy.address.v5.ui.m mVar3 = bVarN5.w;
                                            kVar2 = mVar3.f29074g;
                                            if (kVar2.f29059c || !z19) {
                                                z17 = z15;
                                            } else {
                                                z17 = z16;
                                            }
                                            if (kVar2.f29060d || !z19) {
                                                z18 = z15;
                                            } else {
                                                z18 = z16;
                                            }
                                            in.swiggy.address.v5.ui.m mVarA2 = in.swiggy.address.v5.ui.m.a(mVar3, null, null, null, null, f8, in.swiggy.address.v5.ui.k.a(kVar2, null, null, z17, z18, lVar2, gVar3, null, null, false, false, false, 1987), false, null, 3999);
                                            bVarN5.w = mVarA2;
                                            aVar14.invoke(mVarA2);
                                            eVar8.f28991k = null;
                                        } else {
                                            z14 = true;
                                        }
                                        u1 u1Var3 = bVarN5.y;
                                        if ((u1Var3 == null || u1Var3.a() != z14) && ((u1Var = bVarN5.z) == null || u1Var.a() != z14)) {
                                        }
                                        if (f8 < bVarN5.n.f28978h) {
                                            lVar = in.swiggy.address.v5.ui.p.f29201a;
                                        } else {
                                            lVar = in.swiggy.address.v5.ui.i.f29056a;
                                        }
                                        if (lVar instanceof in.swiggy.address.v5.ui.p) {
                                            z15 = false;
                                            gVar2 = new in.swiggy.address.v5.ui.g(false);
                                            z16 = true;
                                        } else {
                                            z15 = false;
                                            z16 = true;
                                            gVar2 = new in.swiggy.address.v5.ui.g(true);
                                        }
                                        in.swiggy.address.v5.ui.l lVar3 = lVar;
                                        in.swiggy.address.v5.ui.g gVar4 = gVar2;
                                        in.swiggy.address.v5.ui.m mVar4 = bVarN5.w;
                                        kVar2 = mVar4.f29074g;
                                        if (kVar2.f29059c) {
                                            z17 = z15;
                                        } else {
                                            z17 = z15;
                                        }
                                        if (kVar2.f29060d) {
                                            z18 = z15;
                                        } else {
                                            z18 = z15;
                                        }
                                        in.swiggy.address.v5.ui.m mVarA3 = in.swiggy.address.v5.ui.m.a(mVar4, null, null, null, null, f8, in.swiggy.address.v5.ui.k.a(kVar2, null, null, z17, z18, lVar3, gVar4, null, null, false, false, false, 1987), false, null, 3999);
                                        bVarN5.w = mVarA3;
                                        aVar14.invoke(mVarA3);
                                        eVar8.f28991k = null;
                                    }
                                }
                                break;
                            default:
                                Integer num2 = (Integer) obj2;
                                int iIntValue3 = num2.intValue();
                                LatLng latLng9 = (LatLng) obj3;
                                latLng9.getClass();
                                aVar13.getClass();
                                in.swiggy.address.v5.e eVar10 = aVar13.f28941a;
                                eVar10.getClass();
                                if (eVar10.f28990j.f87960a.getValue() instanceof in.swiggy.address.v5.ui.m) {
                                    eVar10.W3();
                                    b bVarN6 = eVar10.N3();
                                    in.swiggy.address.v5.a aVar15 = eVar10.A;
                                    aVar15.getClass();
                                    in.swiggy.address.v5.ui.m mVar5 = bVarN6.w;
                                    in.swiggy.address.ui.map.data.b bVar5 = mVar5.f29070c;
                                    if (bVar5 != null) {
                                        List list6 = bVar5.f28923a;
                                        in.swiggy.address.ui.map.data.b bVar6 = new in.swiggy.address.ui.map.data.b(list6, num2);
                                        in.swiggy.address.v5.ui.map.data.a aVarA = in.swiggy.address.v5.ui.map.data.a.a(mVar5.f29072e, null);
                                        in.swiggy.address.v5.ui.k kVar3 = bVarN6.w.f29074g;
                                        in.swiggy.address.ui.map.data.a aVar16 = (in.swiggy.address.ui.map.data.a) CollectionsKt.W(iIntValue3, list6);
                                        if (aVar16 == null || (list4 = aVar16.f28921c) == null) {
                                            list4 = EmptyList.f87280a;
                                        }
                                        List list7 = list4;
                                        in.swiggy.address.ui.map.data.a aVar17 = (in.swiggy.address.ui.map.data.a) CollectionsKt.W(iIntValue3, list6);
                                        bVarN6.w = in.swiggy.address.v5.ui.m.a(mVar5, null, bVar6, null, aVarA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.address.v5.ui.k.a(kVar3, null, null, false, false, null, null, list7, null, aVar17 != null ? aVar17.f28922d : false, false, false, 1727), false, null, 4011);
                                    }
                                    in.swiggy.address.ui.map.data.b bVar7 = bVarN6.w.f29070c;
                                    if (bVar7 != null) {
                                        List list8 = bVar7.f28923a;
                                        Integer num3 = bVar7.b;
                                        aVar12 = (in.swiggy.address.ui.map.data.a) CollectionsKt.W(num3 != null ? num3.intValue() : -1, list8);
                                    } else {
                                        aVar12 = null;
                                    }
                                    if (aVar12 != null) {
                                        Iterator it6 = aVar12.f28921c.iterator();
                                        if (it6.hasNext()) {
                                            next = it6.next();
                                            if (it6.hasNext()) {
                                                in.swiggy.koordinates.core.e eVarO = b.o(aVar12);
                                                in.swiggy.koordinates.core.e eVar11 = ((in.swiggy.address.ui.map.data.c) next).f28925c;
                                                LatLng latLng10 = new LatLng(eVarO.f85061a, eVarO.b);
                                                LatLng latLng11 = new LatLng(eVar11.f85061a, eVar11.b);
                                                float[] fArr3 = {-1.0f};
                                                Location.distanceBetween(latLng10.f21233a, latLng10.b, latLng11.f21233a, latLng11.b, fArr3);
                                                float f9 = fArr3[0];
                                                while (true) {
                                                    Object next2 = it6.next();
                                                    in.swiggy.koordinates.core.e eVarO2 = b.o(aVar12);
                                                    in.swiggy.koordinates.core.e eVar12 = ((in.swiggy.address.ui.map.data.c) next2).f28925c;
                                                    LatLng latLng12 = new LatLng(eVarO2.f85061a, eVarO2.b);
                                                    LatLng latLng13 = new LatLng(eVar12.f85061a, eVar12.b);
                                                    float[] fArr4 = new float[i14];
                                                    fArr4[0] = -1.0f;
                                                    latLng5 = latLng9;
                                                    Location.distanceBetween(latLng12.f21233a, latLng12.b, latLng13.f21233a, latLng13.b, fArr4);
                                                    float f10 = fArr4[0];
                                                    if (Float.compare(f9, f10) > 0) {
                                                        next = next2;
                                                        f9 = f10;
                                                    }
                                                    if (it6.hasNext()) {
                                                        latLng9 = latLng5;
                                                        i14 = 1;
                                                    }
                                                }
                                            }
                                            cVar3 = (in.swiggy.address.ui.map.data.c) next;
                                            if (cVar3 != null) {
                                                str6 = cVar3.f28924a;
                                            } else {
                                                str6 = null;
                                            }
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            if (str6 != null || (objC = kotlinx.serialization.json.m.c(str6)) == null) {
                                                objC = kotlinx.serialization.json.w.INSTANCE;
                                            }
                                            objC.getClass();
                                            bVarN6.f29144e.d(bVarN6.f29144e.s("pin-selection-screen", "click-poi-location", bVarN6.d(p0.c()), 9999, com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap), bVarN6.f29151l));
                                        } else {
                                            next = null;
                                        }
                                        latLng5 = latLng9;
                                        cVar3 = (in.swiggy.address.ui.map.data.c) next;
                                        if (cVar3 != null) {
                                            str6 = cVar3.f28924a;
                                        } else {
                                            str6 = null;
                                        }
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                        if (str6 != null) {
                                            objC = kotlinx.serialization.json.w.INSTANCE;
                                        } else {
                                            objC = kotlinx.serialization.json.w.INSTANCE;
                                        }
                                        objC.getClass();
                                        bVarN6.f29144e.d(bVarN6.f29144e.s("pin-selection-screen", "click-poi-location", bVarN6.d(p0.c()), 9999, com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap2), bVarN6.f29151l));
                                    } else {
                                        latLng5 = latLng9;
                                    }
                                    aVar15.invoke(bVarN6.w);
                                    LatLng latLng14 = latLng5;
                                    in.swiggy.address.v5.e.U3(eVar10, latLng14.f21233a, latLng14.b, false);
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU14);
            }
            Function2 function3 = (Function2) objU14;
            boolean zI6 = i0Var.i(aVar10);
            Object objU15 = i0Var.U();
            if (zI6 || objU15 == w0Var6) {
                objU15 = new androidx.compose.foundation.contextmenu.f(17, aVar10, h1Var);
                i0Var.t0(objU15);
            }
            Function2 function4 = (Function2) objU15;
            boolean zI7 = i0Var.i(aVar10);
            Object objU16 = i0Var.U();
            if (zI7 || objU16 == w0Var6) {
                final int i13 = 1;
                objU16 = new Function2() { // from class: in.swiggy.address.v5.ui.map.l
                    /* JADX WARN: Code duplicated, block: B:103:0x0323  */
                    /* JADX WARN: Code duplicated, block: B:104:0x0326  */
                    /* JADX WARN: Code duplicated, block: B:107:0x032c  */
                    /* JADX WARN: Code duplicated, block: B:109:0x0338  */
                    /* JADX WARN: Code duplicated, block: B:114:0x034d  */
                    /* JADX WARN: Code duplicated, block: B:119:0x0358  */
                    /* JADX WARN: Code duplicated, block: B:44:0x0160  */
                    /* JADX WARN: Code duplicated, block: B:45:0x0163  */
                    /* JADX WARN: Code duplicated, block: B:50:0x017b  */
                    /* JADX WARN: Code duplicated, block: B:99:0x0316  */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        boolean z14;
                        in.swiggy.address.v5.ui.l lVar;
                        boolean z15;
                        in.swiggy.address.v5.ui.g gVar2;
                        boolean z16;
                        in.swiggy.address.v5.ui.k kVar2;
                        boolean z17;
                        boolean z18;
                        u1 u1Var;
                        boolean zBooleanValue2;
                        in.swiggy.address.ui.map.data.a aVar12;
                        LatLng latLng5;
                        Object next;
                        in.swiggy.address.ui.map.data.c cVar3;
                        String str6;
                        Object objC;
                        List list4;
                        int i14 = i13;
                        in.swiggy.address.v5.actionHandler.a aVar13 = aVar10;
                        int i15 = 1;
                        switch (i14) {
                            case 0:
                                CameraPosition cameraPosition = (CameraPosition) obj2;
                                CameraMoveStartedReason cameraMoveStartedReason = (CameraMoveStartedReason) obj3;
                                cameraPosition.getClass();
                                cameraMoveStartedReason.getClass();
                                float f8 = cameraPosition.b;
                                LatLng latLng6 = cameraPosition.f21201a;
                                double d2 = latLng6.f21233a;
                                double d3 = latLng6.b;
                                in.swiggy.koordinates.core.e eVar7 = new in.swiggy.koordinates.core.e(d2, d3);
                                aVar13.getClass();
                                in.swiggy.address.v5.e eVar8 = aVar13.f28941a;
                                in.swiggy.address.v5.a aVar14 = eVar8.A;
                                if (cameraMoveStartedReason == CameraMoveStartedReason.GESTURE) {
                                    in.swiggy.koordinates.core.e eVar9 = eVar8.N3().s;
                                    eVar9.getClass();
                                    LatLng latLng7 = new LatLng(eVar9.f85061a, eVar9.b);
                                    LatLng latLng8 = new LatLng(d2, d3);
                                    float[] fArr2 = {-1.0f};
                                    Location.distanceBetween(latLng7.f21233a, latLng7.b, latLng8.f21233a, latLng8.b, fArr2);
                                    if (fArr2[0] > 2.0f) {
                                        Boolean bool = eVar8.f28991k;
                                        if (bool != null) {
                                            zBooleanValue2 = bool.booleanValue();
                                        } else {
                                            Object value = eVar8.f28990j.f87960a.getValue();
                                            in.swiggy.address.v5.ui.m mVar2 = value instanceof in.swiggy.address.v5.ui.m ? (in.swiggy.address.v5.ui.m) value : null;
                                            List list5 = mVar2 != null ? mVar2.f29074g.f29063g : null;
                                            zBooleanValue2 = list5 == null || list5.isEmpty();
                                        }
                                        eVar8.N3().a();
                                        eVar8.W3();
                                        SnapMode snapMode = eVar8.N3().w.f29074g.f29066j ? SnapMode.SELECT_FROM_MAP : SnapMode.ENTER_POI;
                                        b bVarN3 = eVar8.N3();
                                        snapMode.getClass();
                                        bVarN3.w = in.swiggy.address.v5.ui.m.a(bVarN3.w, null, null, snapMode, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, false, null, 4087);
                                        q0 q0Var = eVar8.f28989i;
                                        in.swiggy.address.v5.ui.m mVarK = eVar8.N3().k(eVar7, false);
                                        q0Var.getClass();
                                        q0Var.l(null, mVarK);
                                        b.n(eVar8.N3(), new in.swiggy.koordinates.core.e(d2, d3), false, eVar8.A, zBooleanValue2, null, new in.swiggy.address.v5.b(eVar8, d2, d3, false), 112);
                                        eVar8.f28991k = null;
                                        b bVarN4 = eVar8.N3();
                                        aVar14.getClass();
                                        bVarN4.r = f8;
                                        in.swiggy.address.v5.ui.m mVarA = in.swiggy.address.v5.ui.m.a(bVarN4.w, null, null, null, null, f8, null, false, null, 4063);
                                        bVarN4.w = mVarA;
                                        aVar14.invoke(mVarA);
                                    } else {
                                        b bVarN5 = eVar8.N3();
                                        aVar14.getClass();
                                        bVarN5.r = f8;
                                        u1 u1Var2 = bVarN5.x;
                                        if (u1Var2 != null) {
                                            z14 = true;
                                            boolean z19 = u1Var2.a();
                                            if (f8 < bVarN5.n.f28978h) {
                                                lVar = in.swiggy.address.v5.ui.p.f29201a;
                                            } else {
                                                lVar = in.swiggy.address.v5.ui.i.f29056a;
                                            }
                                            if (lVar instanceof in.swiggy.address.v5.ui.p) {
                                                z15 = false;
                                                gVar2 = new in.swiggy.address.v5.ui.g(false);
                                                z16 = true;
                                            } else {
                                                z15 = false;
                                                z16 = true;
                                                gVar2 = new in.swiggy.address.v5.ui.g(true);
                                            }
                                            in.swiggy.address.v5.ui.l lVar3 = lVar;
                                            in.swiggy.address.v5.ui.g gVar4 = gVar2;
                                            in.swiggy.address.v5.ui.m mVar4 = bVarN5.w;
                                            kVar2 = mVar4.f29074g;
                                            if (kVar2.f29059c || !z19) {
                                                z17 = z15;
                                            } else {
                                                z17 = z16;
                                            }
                                            if (kVar2.f29060d || !z19) {
                                                z18 = z15;
                                            } else {
                                                z18 = z16;
                                            }
                                            in.swiggy.address.v5.ui.m mVarA3 = in.swiggy.address.v5.ui.m.a(mVar4, null, null, null, null, f8, in.swiggy.address.v5.ui.k.a(kVar2, null, null, z17, z18, lVar3, gVar4, null, null, false, false, false, 1987), false, null, 3999);
                                            bVarN5.w = mVarA3;
                                            aVar14.invoke(mVarA3);
                                            eVar8.f28991k = null;
                                        } else {
                                            z14 = true;
                                        }
                                        u1 u1Var3 = bVarN5.y;
                                        if ((u1Var3 == null || u1Var3.a() != z14) && ((u1Var = bVarN5.z) == null || u1Var.a() != z14)) {
                                        }
                                        if (f8 < bVarN5.n.f28978h) {
                                            lVar = in.swiggy.address.v5.ui.p.f29201a;
                                        } else {
                                            lVar = in.swiggy.address.v5.ui.i.f29056a;
                                        }
                                        if (lVar instanceof in.swiggy.address.v5.ui.p) {
                                            z15 = false;
                                            gVar2 = new in.swiggy.address.v5.ui.g(false);
                                            z16 = true;
                                        } else {
                                            z15 = false;
                                            z16 = true;
                                            gVar2 = new in.swiggy.address.v5.ui.g(true);
                                        }
                                        in.swiggy.address.v5.ui.l lVar4 = lVar;
                                        in.swiggy.address.v5.ui.g gVar5 = gVar2;
                                        in.swiggy.address.v5.ui.m mVar5 = bVarN5.w;
                                        kVar2 = mVar5.f29074g;
                                        if (kVar2.f29059c) {
                                            z17 = z15;
                                        } else {
                                            z17 = z15;
                                        }
                                        if (kVar2.f29060d) {
                                            z18 = z15;
                                        } else {
                                            z18 = z15;
                                        }
                                        in.swiggy.address.v5.ui.m mVarA4 = in.swiggy.address.v5.ui.m.a(mVar5, null, null, null, null, f8, in.swiggy.address.v5.ui.k.a(kVar2, null, null, z17, z18, lVar4, gVar5, null, null, false, false, false, 1987), false, null, 3999);
                                        bVarN5.w = mVarA4;
                                        aVar14.invoke(mVarA4);
                                        eVar8.f28991k = null;
                                    }
                                }
                                break;
                            default:
                                Integer num2 = (Integer) obj2;
                                int iIntValue3 = num2.intValue();
                                LatLng latLng9 = (LatLng) obj3;
                                latLng9.getClass();
                                aVar13.getClass();
                                in.swiggy.address.v5.e eVar10 = aVar13.f28941a;
                                eVar10.getClass();
                                if (eVar10.f28990j.f87960a.getValue() instanceof in.swiggy.address.v5.ui.m) {
                                    eVar10.W3();
                                    b bVarN6 = eVar10.N3();
                                    in.swiggy.address.v5.a aVar15 = eVar10.A;
                                    aVar15.getClass();
                                    in.swiggy.address.v5.ui.m mVar6 = bVarN6.w;
                                    in.swiggy.address.ui.map.data.b bVar5 = mVar6.f29070c;
                                    if (bVar5 != null) {
                                        List list6 = bVar5.f28923a;
                                        in.swiggy.address.ui.map.data.b bVar6 = new in.swiggy.address.ui.map.data.b(list6, num2);
                                        in.swiggy.address.v5.ui.map.data.a aVarA = in.swiggy.address.v5.ui.map.data.a.a(mVar6.f29072e, null);
                                        in.swiggy.address.v5.ui.k kVar3 = bVarN6.w.f29074g;
                                        in.swiggy.address.ui.map.data.a aVar16 = (in.swiggy.address.ui.map.data.a) CollectionsKt.W(iIntValue3, list6);
                                        if (aVar16 == null || (list4 = aVar16.f28921c) == null) {
                                            list4 = EmptyList.f87280a;
                                        }
                                        List list7 = list4;
                                        in.swiggy.address.ui.map.data.a aVar17 = (in.swiggy.address.ui.map.data.a) CollectionsKt.W(iIntValue3, list6);
                                        bVarN6.w = in.swiggy.address.v5.ui.m.a(mVar6, null, bVar6, null, aVarA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.address.v5.ui.k.a(kVar3, null, null, false, false, null, null, list7, null, aVar17 != null ? aVar17.f28922d : false, false, false, 1727), false, null, 4011);
                                    }
                                    in.swiggy.address.ui.map.data.b bVar7 = bVarN6.w.f29070c;
                                    if (bVar7 != null) {
                                        List list8 = bVar7.f28923a;
                                        Integer num3 = bVar7.b;
                                        aVar12 = (in.swiggy.address.ui.map.data.a) CollectionsKt.W(num3 != null ? num3.intValue() : -1, list8);
                                    } else {
                                        aVar12 = null;
                                    }
                                    if (aVar12 != null) {
                                        Iterator it6 = aVar12.f28921c.iterator();
                                        if (it6.hasNext()) {
                                            next = it6.next();
                                            if (it6.hasNext()) {
                                                in.swiggy.koordinates.core.e eVarO = b.o(aVar12);
                                                in.swiggy.koordinates.core.e eVar11 = ((in.swiggy.address.ui.map.data.c) next).f28925c;
                                                LatLng latLng10 = new LatLng(eVarO.f85061a, eVarO.b);
                                                LatLng latLng11 = new LatLng(eVar11.f85061a, eVar11.b);
                                                float[] fArr3 = {-1.0f};
                                                Location.distanceBetween(latLng10.f21233a, latLng10.b, latLng11.f21233a, latLng11.b, fArr3);
                                                float f9 = fArr3[0];
                                                while (true) {
                                                    Object next2 = it6.next();
                                                    in.swiggy.koordinates.core.e eVarO2 = b.o(aVar12);
                                                    in.swiggy.koordinates.core.e eVar12 = ((in.swiggy.address.ui.map.data.c) next2).f28925c;
                                                    LatLng latLng12 = new LatLng(eVarO2.f85061a, eVarO2.b);
                                                    LatLng latLng13 = new LatLng(eVar12.f85061a, eVar12.b);
                                                    float[] fArr4 = new float[i15];
                                                    fArr4[0] = -1.0f;
                                                    latLng5 = latLng9;
                                                    Location.distanceBetween(latLng12.f21233a, latLng12.b, latLng13.f21233a, latLng13.b, fArr4);
                                                    float f10 = fArr4[0];
                                                    if (Float.compare(f9, f10) > 0) {
                                                        next = next2;
                                                        f9 = f10;
                                                    }
                                                    if (it6.hasNext()) {
                                                        latLng9 = latLng5;
                                                        i15 = 1;
                                                    }
                                                }
                                            }
                                            cVar3 = (in.swiggy.address.ui.map.data.c) next;
                                            if (cVar3 != null) {
                                                str6 = cVar3.f28924a;
                                            } else {
                                                str6 = null;
                                            }
                                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                            if (str6 != null || (objC = kotlinx.serialization.json.m.c(str6)) == null) {
                                                objC = kotlinx.serialization.json.w.INSTANCE;
                                            }
                                            objC.getClass();
                                            bVarN6.f29144e.d(bVarN6.f29144e.s("pin-selection-screen", "click-poi-location", bVarN6.d(p0.c()), 9999, com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap2), bVarN6.f29151l));
                                        } else {
                                            next = null;
                                        }
                                        latLng5 = latLng9;
                                        cVar3 = (in.swiggy.address.ui.map.data.c) next;
                                        if (cVar3 != null) {
                                            str6 = cVar3.f28924a;
                                        } else {
                                            str6 = null;
                                        }
                                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                        if (str6 != null) {
                                            objC = kotlinx.serialization.json.w.INSTANCE;
                                        } else {
                                            objC = kotlinx.serialization.json.w.INSTANCE;
                                        }
                                        objC.getClass();
                                        bVarN6.f29144e.d(bVarN6.f29144e.s("pin-selection-screen", "click-poi-location", bVarN6.d(p0.c()), 9999, com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap3), bVarN6.f29151l));
                                    } else {
                                        latLng5 = latLng9;
                                    }
                                    aVar15.invoke(bVarN6.w);
                                    LatLng latLng14 = latLng5;
                                    in.swiggy.address.v5.e.U3(eVar10, latLng14.f21233a, latLng14.b, false);
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU16);
            }
            int i14 = i6 >> 12;
            int i15 = i8 << 18;
            i0 i0Var3 = i0Var;
            c2 c2Var4 = c2Var2;
            in.swiggy.android.atlas.g.a(latLng3, f2, latLng4, aVar8, aVar9, function2, qVarH, function3, function4, (Function2) objU16, z13, aVar11, f3, z, c2Var4, mapStyleOptions, z2, z3, function1, i0Var3, (i14 & 112) | 36864, (i14 & 8064) | (3670016 & i15) | (i15 & 29360128) | ((i8 << 9) & 234881024));
            i0Var2 = i0Var3;
            androidx.compose.ui.q qVarJ = androidx.compose.foundation.layout.k.j(n2.f3607c, c2Var4);
            z0 z0VarD2 = r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function5);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, androidx.compose.ui.node.f.f7794d);
            final boolean z14 = z9;
            in.swiggy.android.notificationkit.processors.b.a(z5 != 0 ? f0.f(androidx.compose.ui.n.b, new androidx.compose.foundation.contextmenu.b(c3)) : n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -26.0f, 1, nVar), null, nVar, iVar, iVar != null, null, androidx.compose.runtime.internal.g.d(1005432912, new kotlin.jvm.functions.d() { // from class: in.swiggy.address.v5.ui.map.m
                /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    int i16;
                    String str6;
                    androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj3;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj4;
                    int iIntValue3 = ((Integer) obj5).intValue();
                    ((v) obj2).getClass();
                    qVar.getClass();
                    if ((iIntValue3 & 48) == 0) {
                        iIntValue3 |= ((i0) mVar2).g(qVar) ? 32 : 16;
                    }
                    i0 i0Var4 = (i0) mVar2;
                    if (!i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                        i0Var4.c0();
                    } else if (z5) {
                        i0Var4.j0(-249964247);
                        in.swiggy.address.ui.map.data.c cVar3 = kVar.f29064h;
                        boolean z15 = (cVar3 == null || z14) ? false : true;
                        if (cVar3 == null || (str6 = cVar3.b) == null) {
                            str6 = "";
                        }
                        n.d((iIntValue3 >> 3) & 14, i0Var4, qVar, str6, z15);
                        i0Var4.s(false);
                    } else {
                        i0Var4.j0(-249612087);
                        androidx.compose.ui.q qVarP = n2.p(qVar, 48.0f, 67.0f);
                        ThemeType themeType3 = (ThemeType) i0Var4.k(s.f37745a);
                        themeType3.getClass();
                        int i17 = in.swiggy.address.v5.utils.c.f29211a[themeType3.ordinal()];
                        if (i17 == 1) {
                            i16 = in.swiggy.android.address.b.map_large_pin_im;
                        } else if (i17 == 2) {
                            i16 = in.swiggy.android.address.b.map_large_pin_toing;
                        } else if (i17 == 3) {
                            i16 = in.swiggy.android.address.b.map_large_pin_pop;
                        } else if (i17 == 4 || i17 == 5) {
                            i16 = in.swiggy.android.address.b.map_large_pin_toing;
                        } else {
                            i16 = in.swiggy.android.address.b.map_large_pin_swiggy;
                        }
                        androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i16, i0Var4, 0), "Location Icon", qVarP, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 56, 120);
                        i0Var4.s(false);
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var2, 1573248 | ((i8 << 3) & 7168), 34);
            i0Var2.u();
            if (in.swiggy.android.foodcartcommons.services.c.F(themeType)) {
                i0Var2.j0(-473270359);
                i0Var2.j0(468356887);
                w wVar3 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                qVarC = androidx.compose.foundation.p.d(nVar, wVar3.Q1(), androidx.compose.ui.graphics.i0.b);
                i0Var2.v();
                f5 = fValueOf2;
                f4 = fValueOf3;
            } else {
                i0Var2.j0(-473177142);
                i0Var2.v();
                f4 = r19;
                f5 = r16;
                qVarC = androidx.compose.foundation.p.c(nVar, com.moengage.pushbase.a.X(new Pair[]{x.I0(f4, a0.a(androidx.compose.ui.graphics.i0.b(Color.parseColor("#F3F5F6")))), x.I0(Float.valueOf(0.55f), a0.a(androidx.compose.ui.graphics.i0.b(Color.parseColor("#F3F5F6")))), x.I0(f5, a0.a(androidx.compose.ui.graphics.i0.b(Color.parseColor("#00F0F0F5"))))}), null, 6);
            }
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
            androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.q qVarThen = wVar4.a(nVar, gVar2).then(qVarC);
            z0 z0VarD3 = r.d(gVar2, false);
            int iHashCode3 = Long.hashCode(t.k(i0Var2));
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarThen);
            Function0 function0B = androidx.compose.ui.node.f.b();
            i0Var2.n0();
            if (i0Var2.H()) {
                i0Var2.l(function0B);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD3, androidx.compose.ui.node.f.d());
            androidx.compose.runtime.j.r(i0Var2, kVarM3, androidx.compose.ui.node.f.f());
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.c());
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.a());
            androidx.compose.runtime.j.r(i0Var2, qVarD4, androidx.compose.ui.node.f.e());
            androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(12.0f, true, new c0(25));
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f + fD, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5);
            i2 i2VarA = g2.a(hVar, fVar2, i0Var2, 54);
            int iHashCode4 = Long.hashCode(t.k(i0Var2));
            androidx.compose.runtime.internal.k kVarD = i0Var2.D();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarO);
            Function0 function0B2 = androidx.compose.ui.node.f.b();
            i0Var2.n0();
            if (i0Var2.H()) {
                i0Var2.l(function0B2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.d());
            androidx.compose.runtime.j.r(i0Var2, kVarD, androidx.compose.ui.node.f.f());
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.c());
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.a());
            androidx.compose.runtime.j.r(i0Var2, qVarD5, androidx.compose.ui.node.f.e());
            boolean zI8 = i0Var2.i(aVar10);
            Object objU17 = i0Var2.U();
            if (zI8 || objU17 == w0Var6) {
                objU17 = new d(aVar10, 3);
                i0Var2.t0(objU17);
            }
            in.swiggy.android.restaurantlistingpage.repeatitems.e.a(0, i0Var2, null, (Function0) objU17);
            androidx.compose.ui.q qVarH2 = com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(n2.g(nVar, 40.0f)));
            int i16 = i8 & 14;
            boolean zI9 = (i16 == 4) | i0Var2.i(aVar10);
            Object objU18 = i0Var2.U();
            if (zI9 || objU18 == w0Var6) {
                objU18 = new androidx.compose.foundation.contextmenu.j(z2, aVar10, 5);
                i0Var2.t0(objU18);
            }
            Function0 function6 = (Function0) objU18;
            boolean z15 = fVar instanceof in.swiggy.address.v5.ui.n;
            in.swiggy.address.v5.ui.o oVar = in.swiggy.address.v5.ui.o.f29200a;
            if (z15) {
                str = ((in.swiggy.address.v5.ui.n) fVar).f29199a;
            } else {
                if (!Intrinsics.e(fVar, oVar)) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "Search an area or address";
            }
            String str6 = str;
            if (z15) {
                bVar4 = in.swiggy.android.accounts.utils.b.f29707c;
                if (bVar4 == null) {
                    bVar4 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_close_16dp);
                    in.swiggy.android.accounts.utils.b.f29707c = bVar4;
                }
            } else {
                if (!Intrinsics.e(fVar, oVar)) {
                    throw new NoWhenBranchMatchedException();
                }
                bVar4 = in.swiggy.android.listingkit.e.b;
                if (bVar4 == null) {
                    bVar4 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_search_20dp);
                    in.swiggy.android.listingkit.e.b = bVar4;
                }
            }
            com.facebook.appevents.ml.g.b(qVarH2, function6, str6, bVar4, i0Var2, 0, 0);
            i0Var2.u();
            i0Var2.u();
            if (zE) {
                i0Var2.j0(-471125159);
                int i17 = a0.f7016l;
                a0 a0VarA = a0.a(com.google.android.material.shape.e.v());
                i0Var2.j0(468356887);
                w wVar5 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                m0VarW = com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarA, a0.a(a0.c(0.8f, wVar5.Q1(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                i0Var2.v();
            } else {
                i0Var2.j0(-470864480);
                i0Var2.v();
                int i18 = a0.f7016l;
                m0VarW = com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0.a(com.google.android.material.shape.e.v()), a0.a(a0.c(0.8f, androidx.compose.ui.graphics.i0.b(Color.parseColor("#E9EFF2")), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            }
            androidx.compose.ui.q qVarC2 = androidx.compose.foundation.p.c(nVar, m0VarW, null, 6);
            androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6885h;
            androidx.compose.ui.q qVarA = wVar4.a(nVar, gVar3);
            if (zE) {
                i0Var2.j0(-470428031);
                int i19 = a0.f7016l;
                Pair pair4 = new Pair(f4, a0.a(com.google.android.material.shape.e.v()));
                Pair pair5 = new Pair(Float.valueOf(0.2f), a0.a(com.google.android.material.shape.e.v()));
                i0Var2.j0(468356887);
                z2 z2Var3 = in.swiggy.android.dls.compose.theme.i0.b;
                w wVar6 = (w) i0Var2.k(z2Var3);
                i0Var2.s(false);
                Pair pair6 = new Pair(fValueOf, a0.a(a0.c(0.4f, wVar6.Q1(), 14)));
                i0Var2.j0(468356887);
                w wVar7 = (w) i0Var2.k(z2Var3);
                i0Var2.s(false);
                m0VarX = com.moengage.pushbase.a.X(new Pair[]{pair4, pair5, pair6, new Pair(f5, a0.a(a0.c(0.5f, wVar7.Q1(), 14)))});
                i0Var2.v();
            } else {
                i0Var2.j0(-470017002);
                i0Var2.v();
                m0VarX = com.moengage.pushbase.a.X(new Pair[]{new Pair(f4, a0.a(androidx.compose.ui.graphics.i0.b(Color.parseColor("#00E8EBEF")))), new Pair(Float.valueOf(0.2f), a0.a(androidx.compose.ui.graphics.i0.b(Color.parseColor("#00E8EBEF")))), new Pair(r20, a0.a(androidx.compose.ui.graphics.i0.b(Color.parseColor("#66D9E6F3")))), new Pair(f5, a0.a(androidx.compose.ui.graphics.i0.b(Color.parseColor("#80D9E6F3"))))});
            }
            androidx.compose.ui.q qVarC3 = androidx.compose.foundation.p.c(qVarA, m0VarX, null, 6);
            if (z5) {
                i0Var2.j0(-1262073334);
                i0Var2.v();
                f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                i0Var2.j0(-1262072434);
                i0Var2.j0(1043118094);
                d0 d0Var = (d0) i0Var2.k(e0.f44707a);
                i0Var2.s(false);
                d0Var.getClass();
                i0Var2.v();
                f6 = 16.0f;
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(qVarC3, f6);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int iHashCode5 = Long.hashCode(t.k(i0Var2));
            androidx.compose.runtime.internal.k kVarD2 = i0Var2.D();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarK);
            Function0 function0B3 = androidx.compose.ui.node.f.b();
            i0Var2.n0();
            if (i0Var2.H()) {
                i0Var2.l(function0B3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, androidx.compose.ui.node.f.d());
            androidx.compose.runtime.j.r(i0Var2, kVarD2, androidx.compose.ui.node.f.f());
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode5), androidx.compose.ui.node.f.c());
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.a());
            androidx.compose.runtime.j.r(i0Var2, qVarD6, androidx.compose.ui.node.f.e());
            z0 z0VarD4 = r.d(gVar2, false);
            int iHashCode6 = Long.hashCode(t.k(i0Var2));
            androidx.compose.runtime.internal.k kVarD3 = i0Var2.D();
            androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var2, nVar);
            Function0 function0B4 = androidx.compose.ui.node.f.b();
            i0Var2.n0();
            if (i0Var2.H()) {
                i0Var2.l(function0B4);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD4, androidx.compose.ui.node.f.d());
            androidx.compose.runtime.j.r(i0Var2, kVarD3, androidx.compose.ui.node.f.f());
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode6), androidx.compose.ui.node.f.c());
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.a());
            androidx.compose.runtime.j.r(i0Var2, qVarD7, androidx.compose.ui.node.f.e());
            r.a(n2.g(n2.e(nVar, 1.0f), 200.0f).then(z5 ? qVarC2 : nVar), i0Var2, 0);
            if (z4) {
                aVar6 = aVar;
                bVar3 = bVar2;
                z6 = z2;
                w0Var2 = w0Var6;
                i0Var2.j0(-1808735458);
            } else {
                i0Var2.j0(-1791792005);
                androidx.compose.ui.q qVarA2 = wVar4.a(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7), gVar3);
                z0 z0VarD5 = r.d(gVar2, false);
                int iHashCode7 = Long.hashCode(t.k(i0Var2));
                androidx.compose.runtime.internal.k kVarD4 = i0Var2.D();
                androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var2, qVarA2);
                Function0 function0B5 = androidx.compose.ui.node.f.b();
                i0Var2.n0();
                if (i0Var2.H()) {
                    i0Var2.l(function0B5);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD5, androidx.compose.ui.node.f.d());
                androidx.compose.runtime.j.r(i0Var2, kVarD4, androidx.compose.ui.node.f.f());
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode7), androidx.compose.ui.node.f.c());
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.a());
                androidx.compose.runtime.j.r(i0Var2, qVarD8, androidx.compose.ui.node.f.e());
                aVar6 = aVar;
                boolean zI10 = i0Var2.i(aVar6) | (i16 == 4) | i0Var2.i(context);
                Object objU19 = i0Var2.U();
                w0Var2 = w0Var6;
                if (zI10 || objU19 == w0Var2) {
                    z6 = z2;
                    objU19 = new j(z6, aVar6, context, 0);
                    i0Var2.t0(objU19);
                } else {
                    z6 = z2;
                }
                bVar3 = bVar2;
                b(bVar3, (Function0) objU19, i0Var2, ((i6 >> 21) & 112) | 6);
                i0Var2.u();
            }
            i0Var2.v();
            i0Var2.u();
            androidx.compose.ui.q qVarK2 = z5 ? nVar : androidx.compose.foundation.layout.z2.k(nVar);
            boolean zG6 = i0Var2.g(dVar);
            Object objU20 = i0Var2.U();
            if (zG6 || objU20 == w0Var2) {
                objU20 = new i(dVar, h1Var2, 0);
                i0Var2.t0(objU20);
            }
            c.c(f0.h(qVarK2, (Function1) objU20), kVar, aVar6, z5, i0Var2, (i6 & 112) | (i9 & 896) | ((i8 >> 3) & 7168));
            i0Var2.u();
            i0Var2.u();
        } else {
            bVar3 = bVar2;
            z6 = z2;
            i0Var2.c0();
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            final boolean z16 = z6;
            y1VarW.e(new Function2(kVar, bVar, aVar, aVar2, f2, f3, z, bVar3, fVar, z16, z3, iVar, z4, z5, function1, i2) { // from class: in.swiggy.address.v5.ui.map.k
                public final /* synthetic */ in.swiggy.address.v5.ui.k b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.address.ui.map.data.b f29176c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.address.v5.actionHandler.a f29177d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.address.v5.ui.map.data.a f29178e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ float f29179f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ float f29180g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ boolean f29181h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.address.ui.addAddress.b f29182i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.swiggylynx.utils.f f29183j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ boolean f29184k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ boolean f29185l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.dls.compose.tooltip.i f29186m;
                public final /* synthetic */ boolean n;
                public final /* synthetic */ boolean o;
                public final /* synthetic */ Function1 p;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    n.c(this.f29175a, this.b, this.f29176c, this.f29177d, this.f29178e, this.f29179f, this.f29180g, this.f29181h, this.f29182i, this.f29183j, this.f29184k, this.f29185l, this.f29186m, this.n, this.o, this.p, (androidx.compose.runtime.m) obj2, iT);
                    return Unit.f87273a;
                }
            });
        }
    }

    public static final void d(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str, boolean z) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1330102098);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(str) ? 256 : 128;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.runtime.y2 y2VarA = androidx.compose.animation.core.e.a(z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 8.0f, androidx.compose.animation.core.c.i(10, 0, null, 6), null, i0Var, 48, 12);
            androidx.compose.runtime.y2 y2VarB = androidx.compose.animation.core.e.b(z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f, androidx.compose.animation.core.c.i(180, 0, null, 6), "Marker shadow alpha", null, i0Var, 3120, 20);
            androidx.compose.runtime.y2 y2VarA2 = androidx.compose.animation.core.e.a(z ? 19.0f : 14.0f, androidx.compose.animation.core.c.i(180, 0, null, 6), "Marker stem length", i0Var, 432, 8);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            z0 z0VarD2 = r.d(gVar, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            androidx.compose.ui.q qVarA = n2.a(nVar, 26.0f, 26.0f);
            androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.n.a(qVarA, fVar);
            long jG = com.google.android.gms.dynamite.f.b0(i0Var).g();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.d(qVarA2, jG, u0Var));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarM);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            e((i4 >> 3) & 126, i0Var, str, z);
            i0Var.s(true);
            r.a(androidx.compose.foundation.p.d(n2.o(androidx.compose.ui.draw.n.a(nVar, fVar), ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a), com.google.android.gms.dynamite.f.b0(i0Var).C1(), u0Var), i0Var, 0);
            i0Var.s(true);
            r.a(androidx.compose.foundation.p.d(n2.g(n2.s(androidx.compose.ui.draw.n.a(nVar, u0Var), 4.0f), ((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a), com.google.android.gms.dynamite.f.b0(i0Var).g(), u0Var), i0Var, 0);
            k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.address.b.map_marker_tip, i0Var, 0), "Map Marker Tip", y.j(n2.p(nVar, 12.108f, 5.189f), ((Number) y2VarB.getValue()).floatValue()), com.google.android.gms.dynamite.f.b0(i0Var).g(), i0Var, 56, 0);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p(qVar, z, str, i2);
        }
    }

    public static final void e(int i2, androidx.compose.runtime.m mVar, String str, boolean z) {
        int i3;
        boolean z2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1082647025);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.animation.f0 f0VarE = androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, null, 6), 2);
            w1 w1VarI = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, null, 6);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            z2 = z;
            androidx.compose.animation.o.d(z2, null, f0VarE.a(androidx.compose.animation.c0.b(w1VarI, eVar, 12)), androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(180, 0, null, 6), 2).a(androidx.compose.animation.c0.k(androidx.compose.animation.core.c.i(180, 0, null, 6), eVar, 12)), null, androidx.compose.runtime.internal.g.d(617826329, new v3(str, i4), i0Var), i0Var, (i3 & 14) | 200064, 18);
        } else {
            z2 = z;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o(z2, str, i2);
        }
    }
}
