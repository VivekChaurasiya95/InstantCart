package in.swiggy.android.widget.menu.header.compose;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.material.z1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.b1;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.instamart.item.component.l0;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderBackgroundKind;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderBadgePosition;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderChinTokenType;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderFasterOutletVariant;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderGradientDirection;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderPresentation;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderSlaStyle;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderSocialMarkerIcon;
import in.swiggy.android.widget.menu.header.compose.kit.MenuHeaderToolbarContentTone;
import in.swiggy.android.widget.menu.header.compose.kit.e1;
import in.swiggy.android.widget.menu.header.compose.kit.f1;
import in.swiggy.android.widget.menu.header.compose.kit.j1;
import in.swiggy.android.widget.menu.header.compose.kit.k1;
import in.swiggy.android.widget.menu.header.compose.kit.l1;
import in.swiggy.android.widget.menu.header.compose.kit.m1;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h0 {
    public static final float A;
    public static final float B;
    public static final float C;
    public static final float D;
    public static final float E;
    public static final float F;
    public static final float G;
    public static final float H;
    public static final float I;
    public static final float J;
    public static final float K;
    public static final float L;
    public static final float M;
    public static final float N;
    public static final float O;
    public static final float P;
    public static final float Q;
    public static final float R;
    public static final float S;
    public static final float T;
    public static final float U;
    public static final float V;
    public static final float W;
    public static final float X;
    public static final float Y;
    public static final float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f75457a;
    public static final float a0;
    public static final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f75458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f75459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f75460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f75461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f75462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f75463h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f75464i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f75465j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f75466k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f75467l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f75468m;
    public static final float n;
    public static final float o;
    public static final float p;
    public static final float q;
    public static final float r;
    public static final float s;
    public static final float t;
    public static final float u;
    public static final float v;
    public static final float w;
    public static final float x;
    public static final float y;
    public static final float z;

    static {
        Float fValueOf = Float.valueOf(20.0f);
        f75457a = kotlin.collections.a0.j(Float.valueOf(-40.0f), fValueOf, Float.valueOf(-26.4f), fValueOf, Float.valueOf(-13.2f), fValueOf, Float.valueOf(6.6f), Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        b = kotlin.collections.a0.j(new androidx.compose.animation.core.s(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f), new androidx.compose.animation.core.s(0.25f, 0.1f, 0.25f, 1.0f), new androidx.compose.animation.core.s(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f), new androidx.compose.animation.core.s(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f), new androidx.compose.animation.core.s(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f), new androidx.compose.animation.core.s(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f), new androidx.compose.animation.core.s(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f), new androidx.compose.animation.core.s(0.65f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.35f, 1.0f));
        f75458c = 25.0f;
        f75459d = 44.0f;
        f75460e = 8.0f;
        f75461f = 4.0f;
        f75462g = 2.0f;
        f75463h = 16.5f;
        f75464i = 14.0f;
        f75465j = 5.0f;
        f75466k = 24.0f;
        f75467l = 16.0f;
        f75468m = 3.0f;
        n = 12.0f;
        o = 20.0f;
        p = 14.0f;
        q = 10.0f;
        r = 4.0f;
        s = 14.0f;
        t = 20.0f;
        u = 16.0f;
        v = 8.0f;
        w = 72.0f;
        x = 56.0f;
        y = 36.0f;
        z = 36.0f;
        A = 8.0f;
        B = 12.0f;
        C = 49.0f;
        D = 6.0f;
        E = 4.0f;
        F = 4.0f;
        G = 50.0f;
        H = 34.0f;
        I = 100.0f;
        J = 32.0f;
        K = 40.0f;
        L = 18.0f;
        M = 77.0f;
        N = 61.0f;
        O = 16.0f;
        P = 240.0f;
        Q = 148.0f;
        R = 192.0f;
        S = 12.0f;
        T = 5.0f;
        U = 6.0f;
        V = 1.0f;
        W = 20.0f;
        X = 5.0f;
        Y = 1.5f;
        Z = 34.0f;
        a0 = 16.0f;
    }

    public static final void A(String str, androidx.compose.runtime.m mVar, int i2) {
        y1 y1VarW;
        in.swiggy.android.composer.feature.appUpdate.a aVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1470341234);
        int i3 = (i0Var.g(str) ? 32 : 16) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            if (StringsKt.T(str)) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    aVar = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 28);
                }
            } else {
                int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(460.0f);
                coil.compose.l.a(d0(iS, iS, str), null, androidx.compose.foundation.layout.w.f3660a.b(androidx.compose.ui.n.b), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 1572912, 952);
            }
            y1VarW.f6839d = aVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            aVar = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 29);
            y1VarW.f6839d = aVar;
        }
    }

    public static final void B(MenuHeaderBadgePosition menuHeaderBadgePosition, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        menuHeaderBadgePosition.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1324194333);
        int i3 = i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            in.swiggy.android.widget.dynamic.widget.compose.kit.c cVar = (in.swiggy.android.widget.dynamic.widget.compose.kit.c) ((Map) i0Var.k(in.swiggy.android.widget.menu.header.compose.kit.d.f75498a)).get(menuHeaderBadgePosition);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            in.swiggy.android.widget.dynamic.widget.compose.e.c(cVar, nVar, null, i0Var, 48, 4);
            qVar = nVar;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.e0(menuHeaderBadgePosition, qVar, i2, 21);
        }
    }

    public static final void C(m1 m1Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.q qVar2;
        int i3;
        Object menuHeaderRendererKt$MenuHeaderContent$4$1;
        int i4;
        androidx.compose.runtime.i0 i0Var2;
        m1 m1Var2;
        g1 g1Var;
        g1 g1Var2;
        float f2;
        androidx.compose.ui.graphics.w b1Var;
        long jA;
        m1 m1Var3;
        in.swiggy.android.widget.menu.header.compose.kit.g gVar;
        boolean z2;
        androidx.compose.ui.q qVarB;
        boolean z3;
        int i5;
        y2 y2Var;
        long jF;
        androidx.compose.runtime.i0 i0Var3;
        int i6;
        in.swiggy.android.widget.menu.header.compose.kit.g gVar2;
        m1 m1Var4;
        int i7;
        boolean z4;
        boolean z5;
        in.swiggy.android.widget.menu.header.compose.kit.g gVar3;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        m1 m1Var5 = m1Var;
        in.swiggy.android.widget.compose.kit.y yVar2 = yVar;
        androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
        m1Var5.getClass();
        String str = m1Var5.K;
        String str2 = m1Var5.f75574e;
        MenuHeaderToolbarContentTone menuHeaderToolbarContentTone = m1Var5.P;
        String str3 = m1Var5.b;
        String str4 = m1Var5.f75572c;
        boolean z10 = m1Var5.f75573d;
        boolean z11 = m1Var5.N;
        boolean z12 = m1Var5.J;
        yVar2.getClass();
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
        i0Var4.l0(-315630881);
        int i8 = (i0Var4.g(m1Var5) ? 4 : 2) | i2 | (i0Var4.g(yVar2) ? 32 : 16) | 384;
        if (i0Var4.Z(i8 & 1, (i8 & 147) != 146)) {
            MenuHeaderPresentation menuHeaderPresentation = m1Var5.p;
            MenuHeaderPresentation menuHeaderPresentation2 = MenuHeaderPresentation.LegacyV4;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (menuHeaderPresentation == menuHeaderPresentation2) {
                i0Var4.j0(-1275967610);
                androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var4, 0);
                int iHashCode = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarE);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function0);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(i0Var4, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var4, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var4, qVarD, androidx.compose.ui.node.f.f7794d);
                int i9 = i8 & 112;
                v(m1Var5, yVar2, null, i0Var4, i8 & 126);
                in.swiggy.android.widget.menu.header.compose.kit.j0 j0Var = m1Var5.H;
                if (j0Var == null) {
                    i0Var4.j0(1676052266);
                    z8 = false;
                } else {
                    i0Var4.j0(1676052267);
                    boolean z13 = i9 == 32;
                    Object objU = i0Var4.U();
                    if (z13 || objU == w0Var) {
                        objU = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar2, 12);
                        i0Var4.t0(objU);
                    }
                    z8 = false;
                    D(j0Var, (Function0) objU, i0Var4, 0);
                }
                i0Var4.s(z8);
                j1 j1Var = m1Var5.I;
                if (j1Var == null) {
                    i0Var4.j0(1676284828);
                    i0Var4.s(z8);
                    z9 = z8;
                } else {
                    i0Var4.j0(1676284829);
                    boolean z14 = i9 == 32;
                    Object objU2 = i0Var4.U();
                    if (z14 || objU2 == w0Var) {
                        objU2 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar2, 26);
                        i0Var4.t0(objU2);
                    }
                    z9 = false;
                    E(j1Var, (Function0) objU2, i0Var4, 0);
                    i0Var4.s(false);
                }
                i0Var4.s(true);
                i0Var4.s(z9);
                y1 y1VarW = i0Var4.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.e0(m1Var5, yVar2, i2, 24);
                    return;
                }
                return;
            }
            i0Var4.j0(-1286952925);
            i0Var4.s(false);
            y2 y2Var2 = (y2) i0Var4.k(in.swiggy.android.widget.menu.header.compose.kit.b0.f75488a);
            float fI0 = i0((View) i0Var4.k(AndroidCompositionLocals_androidKt.f7936f), (androidx.compose.ui.unit.d) i0Var4.k(i1.f8066h));
            boolean zH = i0Var4.h(z12);
            Object objU3 = i0Var4.U();
            if (zH || objU3 == w0Var) {
                i3 = 0;
                objU3 = androidx.compose.runtime.j.p(0);
                i0Var4.t0(objU3);
            } else {
                i3 = 0;
            }
            g1 g1Var3 = (g1) objU3;
            boolean zH2 = i0Var4.h(z12);
            Object objU4 = i0Var4.U();
            if (zH2 || objU4 == w0Var) {
                objU4 = androidx.compose.runtime.j.p(i3);
                i0Var4.t0(objU4);
            }
            g1 g1Var4 = (g1) objU4;
            boolean zH3 = i0Var4.h(z10);
            Object objU5 = i0Var4.U();
            if (zH3 || objU5 == w0Var) {
                objU5 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var4.t0(objU5);
            }
            h1 h1Var = (h1) objU5;
            Boolean boolValueOf = Boolean.valueOf(z10);
            int i10 = i8 & 14;
            boolean zG = i0Var4.g(h1Var) | (i10 == 4);
            Object objU6 = i0Var4.U();
            if (zG || objU6 == w0Var) {
                objU6 = new MenuHeaderRendererKt$MenuHeaderContent$3$1(m1Var5, h1Var, null);
                i0Var4.t0(objU6);
            }
            androidx.compose.runtime.j.g(i0Var4, boolValueOf, (Function2) objU6);
            Boolean boolValueOf2 = Boolean.valueOf(z12);
            Integer numValueOf = Integer.valueOf(((s2) g1Var3).i());
            Integer numValueOf2 = Integer.valueOf(((s2) g1Var4).i());
            boolean zG2 = (i10 == 4) | i0Var4.g(g1Var3) | i0Var4.g(g1Var4);
            int i11 = i8 & 112;
            boolean z15 = zG2 | (i11 == 32);
            Object objU7 = i0Var4.U();
            if (z15 || objU7 == w0Var) {
                i4 = i11;
                i0Var2 = i0Var4;
                m1Var2 = m1Var;
                g1Var = g1Var3;
                g1Var2 = g1Var4;
                menuHeaderRendererKt$MenuHeaderContent$4$1 = new MenuHeaderRendererKt$MenuHeaderContent$4$1(m1Var2, yVar, g1Var, g1Var2, null);
                i0Var2.t0(menuHeaderRendererKt$MenuHeaderContent$4$1);
            } else {
                i4 = i11;
                g1Var = g1Var3;
                i0Var2 = i0Var4;
                menuHeaderRendererKt$MenuHeaderContent$4$1 = objU7;
                m1Var2 = m1Var;
                g1Var2 = g1Var4;
            }
            androidx.compose.runtime.j.h(boolValueOf2, numValueOf, numValueOf2, (Function2) menuHeaderRendererKt$MenuHeaderContent$4$1, i0Var2);
            int i12 = androidx.compose.ui.graphics.a0.f7016l;
            long jK0 = androidx.compose.ui.graphics.a0.f7014j;
            long j2 = in.swiggy.android.dls.compose.theme.a.v;
            in.swiggy.android.widget.menu.header.compose.kit.i0 i0Var5 = m1Var2.t;
            in.swiggy.android.widget.menu.header.compose.kit.h0 h0Var = i0Var5 instanceof in.swiggy.android.widget.menu.header.compose.kit.h0 ? (in.swiggy.android.widget.menu.header.compose.kit.h0) i0Var5 : null;
            if (h0Var == null || !h0Var.f75529a || StringsKt.T(h0Var.b)) {
                h0Var = null;
            }
            boolean zH4 = i0Var2.h(z12) | i0Var2.g(str3) | i0Var2.g(h0Var) | i0Var2.f(j2);
            Object objU8 = i0Var2.U();
            if (zH4 || objU8 == w0Var) {
                if (!z12 && h0Var == null) {
                    jK0 = (z10 && StringsKt.T(str4)) ? j2 : k0(jK0, str3);
                }
                objU8 = com.google.android.gms.internal.ads.a.c(jK0, i0Var2);
            }
            long jQ0 = ((androidx.compose.ui.graphics.a0) objU8).f7017a;
            if (h0Var != null) {
                i0Var2.j0(-1272911847);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jQ0 = wVar.Q0();
                i0Var2.s(false);
            } else {
                i0Var2.j0(-1272864541);
                i0Var2.s(false);
            }
            float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (z10 && StringsKt.T(str4) && h0Var == null) {
                i0Var2.j0(-1272649091);
                long j3 = in.swiggy.android.dls.compose.theme.a.J0;
                f2 = 0.3f;
                long jK = androidx.compose.ui.graphics.i0.k(0.2727f, j2, j3);
                long j4 = in.swiggy.android.dls.compose.theme.a.c0;
                long jK2 = androidx.compose.ui.graphics.i0.k(0.45f, jK, androidx.compose.ui.graphics.i0.k(0.3333f, j4, in.swiggy.android.dls.compose.theme.a.d0));
                long jK3 = androidx.compose.ui.graphics.i0.k(0.5f, androidx.compose.ui.graphics.i0.k(0.2f, j2, j3), j4);
                long jK4 = androidx.compose.ui.graphics.i0.k(0.25f, in.swiggy.android.dls.compose.theme.a.w0, j2);
                i0Var2.j0(468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
                i0Var2.s(false);
                long jK5 = androidx.compose.ui.graphics.i0.k(0.1f, jK4, wVar2.B());
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
                i0Var2.s(false);
                long jK6 = androidx.compose.ui.graphics.i0.k(0.45f, jK5, wVar3.B());
                Pair pair = new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new androidx.compose.ui.graphics.a0(jK2));
                Pair pair2 = new Pair(Float.valueOf(0.12f), new androidx.compose.ui.graphics.a0(jK2));
                Pair pair3 = new Pair(Float.valueOf(0.3f), new androidx.compose.ui.graphics.a0(jK3));
                Pair pair4 = new Pair(Float.valueOf(0.72f), new androidx.compose.ui.graphics.a0(jK5));
                Pair pair5 = new Pair(Float.valueOf(0.9f), new androidx.compose.ui.graphics.a0(jK6));
                Float fValueOf = Float.valueOf(1.0f);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
                i0Var2.s(false);
                b1Var = com.moengage.pushbase.a.X(new Pair[]{pair, pair2, pair3, pair4, pair5, new Pair(fValueOf, new androidx.compose.ui.graphics.a0(wVar4.B()))});
                i0Var2.s(false);
            } else {
                f2 = 0.3f;
                i0Var2.j0(-1271159665);
                i0Var2.s(false);
                b1Var = new b1(jQ0);
            }
            int i13 = g0.f75448a[menuHeaderToolbarContentTone.ordinal()];
            if (i13 == 1) {
                i0Var2.j0(1621568592);
                i0Var2.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var2, false, (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else if (i13 == 2) {
                i0Var2.j0(1621571282);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jA = wVar5.B();
                i0Var2.s(false);
            } else {
                if (i13 != 3) {
                    throw defpackage.w.y(1621565777, i0Var2, false);
                }
                i0Var2.j0(1621575071);
                i0Var2.j0(468356887);
                jA = com.swiggy.gandalf.widgets.v2.h.f(i0Var2, false, (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), 0.75f, 14);
                i0Var2.s(false);
            }
            long j5 = jA;
            boolean z16 = menuHeaderToolbarContentTone == MenuHeaderToolbarContentTone.Light;
            if (z11) {
                m1Var3 = m1Var;
                gVar = m1Var3.U;
            } else {
                m1Var3 = m1Var;
                gVar = m1Var3.F;
            }
            in.swiggy.android.widget.menu.header.compose.kit.g gVar4 = gVar;
            androidx.compose.ui.q qVarB0 = b0(z12, i0Var2);
            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
            g1 g1Var5 = g1Var;
            boolean zG3 = i0Var2.g(g1Var5);
            Object objU9 = i0Var2.U();
            if (zG3 || objU9 == w0Var) {
                objU9 = new in.swiggy.android.compose.mrocart.r(g1Var5, 7);
                i0Var2.t0(objU9);
            }
            androidx.compose.ui.q qVarThen = androidx.compose.ui.layout.f0.h(qVarE2, (Function1) objU9).then(qVarB0);
            if (StringsKt.T(m1Var3.M)) {
                qVarB = nVar;
                z2 = false;
            } else {
                z2 = false;
                qVarB = androidx.compose.ui.semantics.r.b(nVar, false, new in.swiggy.android.widget.faq.compose.a(m1Var3, 29));
            }
            androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(qVarThen.then(qVarB), b1Var, null, 6);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, z2);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            Integer numValueOf3 = Integer.valueOf(iHashCode2);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf3, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
            A((z12 || h0Var != null) ? "" : str4, i0Var2, 6);
            if (z12 || h0Var != 0) {
                z3 = false;
                i0Var2.j0(-1463158595);
            } else {
                i0Var2.j0(-1446097900);
                p(m1Var3.O, i0Var2, 6);
                z3 = false;
            }
            i0Var2.s(z3);
            if (!((Boolean) h1Var.getValue()).booleanValue() || StringsKt.T(str2)) {
                i5 = i10;
                g1Var2 = g1Var2;
                y2Var = r19;
                i0Var2.j0(-1463158595);
                i0Var2.s(false);
            } else {
                i0Var2.j0(-1445923990);
                str2.getClass();
                com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str2), null, i0Var2, 0, 62);
                com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var2, 958);
                com.airbnb.lottie.j value = lVarG.getValue();
                androidx.compose.ui.q qVarL = com.facebook.appevents.codeless.i.L(n2.g(n2.e(nVar, 1.0f), P), 0.5f);
                i5 = i10;
                y2Var = y2Var2;
                boolean zG4 = (i5 == 4) | i0Var2.g(y2Var);
                Object objU10 = i0Var2.U();
                if (zG4 || objU10 == w0Var) {
                    objU10 = new r(m1Var3, y2Var, 1);
                    i0Var2.t0(objU10);
                }
                androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarL, (Function1) objU10);
                boolean zG5 = i0Var2.g(fVarA);
                Object objU11 = i0Var2.U();
                if (zG5 || objU11 == w0Var) {
                    objU11 = new in.swiggy.address.ui.editaddressV2.a(fVarA, 20);
                    i0Var2.t0(objU11);
                }
                com.airbnb.lottie.compose.c.c(value, (Function0) objU11, qVarH, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7681d, false, false, null, null, false, i0Var2, 0, 48, 129016);
                i0Var2.s(false);
            }
            in.swiggy.android.widget.menu.header.compose.kit.h1 h1Var2 = m1Var3.f75575f;
            if (h1Var2 == null || !h1Var2.f75536h) {
                h1Var2 = null;
            }
            if (h1Var2 == null) {
                i0Var2.j0(-1444772961);
                i0Var2.s(false);
                i0Var3 = i0Var2;
                i6 = 4;
                gVar2 = null;
                m1Var4 = m1Var3;
            } else {
                i0Var2.j0(-1444772960);
                if (h1Var2.f75540l) {
                    i0Var2.j0(-1989820171);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    jF = androidx.compose.ui.graphics.a0.c(0.5f, wVar6.Q1(), 14);
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(-1989702092);
                    i0Var2.j0(468356887);
                    jF = com.swiggy.gandalf.widgets.v2.h.f(i0Var2, false, (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), f2, 14);
                    i0Var2.s(false);
                }
                i0Var3 = i0Var2;
                i6 = 4;
                gVar2 = null;
                m1Var4 = m1Var;
                M(h1Var2, jF, androidx.compose.foundation.layout.k.o(com.facebook.appevents.codeless.i.L(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.b), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fI0 + (h1Var2.f75539k ? Z : a0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var3, 0);
                i0Var3.s(false);
            }
            androidx.compose.ui.q qVarThen2 = n2.e(nVar, 1.0f).then(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fI0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
            int i14 = m1Var4.a0;
            float f4 = i14 > 0 ? i14 : 0.0f;
            if (!z11 && gVar4 == null) {
                f3 = 16.0f;
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarThen2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 5);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
            int iHashCode3 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarO);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function1);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var3, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var3, function4, i0Var3, function5);
            androidx.compose.runtime.j.r(i0Var3, qVarD3, function6);
            y2 y2Var3 = y2Var;
            boolean zG6 = (i5 == i6) | i0Var3.g(y2Var3);
            Object objU12 = i0Var3.U();
            if (zG6 || objU12 == w0Var) {
                i7 = 2;
                objU12 = new r(m1Var4, y2Var3, 2);
                i0Var3.t0(objU12);
            } else {
                i7 = 2;
            }
            int i15 = i8 & 126;
            androidx.compose.runtime.i0 i0Var6 = i0Var3;
            m1 m1Var6 = m1Var4;
            s(m1Var6, yVar, j5, z16, androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU12), i0Var6, i15);
            yVar2 = yVar;
            i0Var = i0Var6;
            m1Var5 = m1Var6;
            if (h0Var == 0) {
                i0Var.j0(530087316);
            } else {
                i0Var.j0(530087317);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.ui.graphics.painter.b bVar = new androidx.compose.ui.graphics.painter.b(wVar7.Q0());
                coil.compose.l.b(c0((Context) i0Var.k(AndroidCompositionLocals_androidKt.b), h0Var.b), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, k0.menu_header_group_order_ftue), n2.g(n2.e(nVar, 1.0f), 120.0f), bVar, bVar, null, null, null, androidx.compose.ui.b.f6881d, androidx.compose.ui.layout.o.b, null, i0Var, 805343616, 6, 14816);
            }
            i0Var.s(false);
            if (z12 == 0 || StringsKt.T(str)) {
                z4 = false;
                i0Var.j0(509772583);
            } else {
                i0Var.j0(530848119);
                String str5 = m1Var5.K;
                boolean z17 = m1Var5.L;
                int i16 = i4;
                boolean z18 = i16 == 32;
                Object objU13 = i0Var.U();
                if (z18 || objU13 == w0Var) {
                    objU13 = new e0(yVar2, 1);
                    i0Var.t0(objU13);
                }
                Function0 function7 = (Function0) objU13;
                boolean z19 = i16 == 32;
                Object objU14 = i0Var.U();
                if (z19 || objU14 == w0Var) {
                    objU14 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar2, 14);
                    i0Var.t0(objU14);
                }
                Function0 function8 = (Function0) objU14;
                boolean zG7 = i0Var.g(y2Var3);
                Object objU15 = i0Var.U();
                if (zG7 || objU15 == w0Var) {
                    objU15 = new defpackage.r(y2Var3, 29);
                    i0Var.t0(objU15);
                }
                c(str5, z17, function7, function8, androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU15), i0Var, 0);
                z4 = false;
            }
            i0Var.s(z4);
            if (StringsKt.T(str)) {
                i0Var.j0(531408413);
                n1.a(i0Var, n2.g(nVar, g0(m1Var5)));
            } else {
                i0Var.j0(509772583);
            }
            i0Var.s(z4);
            g1 g1Var6 = g1Var2;
            boolean zG8 = i0Var.g(g1Var6);
            Object objU16 = i0Var.U();
            if (zG8 || objU16 == w0Var) {
                objU16 = new in.swiggy.android.compose.mrocart.r(g1Var6, 5);
                i0Var.t0(objU16);
            }
            Q(m1Var5, yVar2, (Function1) objU16, i0Var, i15);
            if (gVar4 == null) {
                i0Var.j0(531746591);
                z5 = false;
                i0Var.s(false);
                gVar3 = gVar4;
            } else {
                z5 = false;
                i0Var.j0(531746592);
                if (z11) {
                    i0Var.j0(67542055);
                    gVar3 = gVar4;
                    Y(gVar3, i0Var, 0);
                    i0Var.s(false);
                } else {
                    gVar3 = gVar4;
                    i0Var.j0(67615308);
                    g(gVar3, i0Var, 0);
                    i0Var.s(false);
                }
                i0Var.s(false);
            }
            i0Var.s(true);
            in.swiggy.android.widget.menu.header.compose.kit.g gVar5 = (gVar3 == null || z11) ? gVar2 : gVar3;
            if (gVar5 == null) {
                i0Var.j0(-1440928899);
            } else {
                i0Var.j0(-1440928898);
                f(gVar5, i0Var, 6);
            }
            i0Var.s(z5);
            if (z12 || z11 || (gVar3 == null && !m1Var5.f75576g)) {
                z6 = false;
                z7 = true;
                i0Var.j0(-1463158595);
            } else {
                i0Var.j0(-1440708240);
                z6 = false;
                q(androidx.compose.ui.b.f6884g, false, i0Var, 54, i7);
                z7 = true;
                q(androidx.compose.ui.b.f6886i, true, i0Var, 438, 0);
            }
            i0Var.s(z6);
            i0Var.s(z7);
            qVar2 = nVar;
        } else {
            i0Var = i0Var4;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new in.swiggy.android.feature.landing.service.b(m1Var5, yVar2, qVar2, i2, 27);
        }
    }

    public static final void D(in.swiggy.android.widget.menu.header.compose.kit.j0 j0Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.widget.menu.header.compose.kit.j0 j0Var2 = j0Var;
        String str = j0Var2.b;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-166783063);
        int i3 = i2 | (i0Var.g(j0Var2) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(in.swiggy.android.widget.compose.kit.e.e(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b), 16.0f, 14.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), fVarB), new androidx.compose.ui.semantics.k(0), function0), 16.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            z2 z2Var = AndroidCompositionLocals_androidKt.b;
            coil.compose.l.a(c0((Context) i0Var.k(z2Var), j0Var2.f75550c), null, androidx.compose.ui.draw.n.a(n2.o(nVar, 40.0f), androidx.compose.foundation.shape.g.f4514a), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 1572912, 952);
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, new r1(1.0f, true));
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            j0Var2 = j0Var;
            com.facebook.internal.x.g(j0Var2.f75549a, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0Var = i0Var;
            if (StringsKt.T(str)) {
                i0Var.j0(1371945395);
            } else {
                i0Var.j0(1395852719);
                com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
                i0Var = i0Var;
            }
            i0Var.s(false);
            i0Var.s(true);
            coil.compose.l.a(c0((Context) i0Var.k(z2Var), j0Var2.f75551d), j0Var2.f75549a, n2.o(nVar, 16.0f), null, null, null, null, i0Var, 384, 1016);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.e0(j0Var2, function0, i2, 23);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static final void E(j1 j1Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.n nVar;
        ?? r2;
        androidx.compose.runtime.i0 i0Var2;
        function0 = function0;
        String str = j1Var.f75554c;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(2034857013);
        int i3 = i2 | (i0Var3.g(j1Var) ? 4 : 2) | (i0Var3.i(function0) ? 32 : 16);
        if (i0Var3.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            i0Var3.j0(468356887);
            v1 v1Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(v1Var);
            i0Var3.s(false);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b), 16.0f);
            i0Var3.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(v1Var);
            i0Var3.s(false);
            androidx.compose.ui.q qVarK2 = androidx.compose.foundation.layout.k.k(androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.f(qVarK, 1.0f, wVar2.X1(), fVarB), fVarB), 16.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarK2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function1);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
            if (!j1Var.f75555d || StringsKt.T(str)) {
                androidx.compose.runtime.i0 i0Var4 = i0Var3;
                nVar = nVar2;
                r2 = 0;
                i0Var4.j0(2005164643);
                i0Var4.s(false);
                i0Var2 = i0Var4;
            } else {
                i0Var3.j0(2030154239);
                r2 = 0;
                nVar = nVar2;
                com.facebook.internal.x.g(str, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8104);
                androidx.compose.runtime.i0 i0Var5 = i0Var3;
                com.swiggy.gandalf.widgets.v2.h.D(nVar, 10.0f, i0Var5, false);
                i0Var2 = i0Var5;
            }
            androidx.compose.runtime.i0 i0Var6 = i0Var2;
            com.facebook.internal.x.g(j1Var.f75553a, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var6, 1597872, 0, 8104);
            String str2 = j1Var.b;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            com.facebook.internal.x.g(str2, textStyleV2, textColor, null, 3, null, 2, false, null, false, null, null, null, i0Var6, 1597872, 0, 8104);
            n1.a(i0Var2, n2.g(nVar, 8.0f));
            com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, k0.menu_header_ai_generated_summary), TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor, null, 1, null, 2, false, null, false, null, null, null, i0Var6, 1597872, 0, 8104);
            String str3 = j1Var.f75556e;
            if (str3 == null || StringsKt.T(str3)) {
                i0Var2.j0(2005164643);
            } else {
                i0Var2.j0(2031406639);
                com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, k0.menu_header_read_top_reviews), TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, in.swiggy.android.widget.compose.kit.e.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), new androidx.compose.ui.semantics.k(r2), function0), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
            }
            i0Var2.s(r2);
            i0Var2.s(true);
            i0Var = i0Var2;
        } else {
            androidx.compose.runtime.i0 i0Var7 = i0Var3;
            i0Var7.c0();
            i0Var = i0Var7;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.e0(j1Var, function0, i2, 22);
        }
    }

    public static final void F(long j2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(641991944);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = n2.o(nVar, 16.0f);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new in.swiggy.android.widget.meals.compose.factory.f(13);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarO, false, (Function1) objU);
            boolean zI = ((i3 & 112) == 32) | i0Var.i(view);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(20, view, function0);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarB, (Function0) objU2);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.dovoucher.di.a.b;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_kebab_16dp);
                in.swiggy.android.dovoucher.di.a.b = bVar;
            }
            in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, "More options", n2.o(nVar, 16.0f), androidx.compose.ui.graphics.a0.d(j2, wVar.Q1()) ? IconColor.COLOR_BACKGROUND_PRIMARY : IconColor.TEXT_COLOR_HIGH_EMPHASIS, false, i0Var, 432, 16);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.deal.and.offer.compose.o(function0, j2, i2, 2);
        }
    }

    public static final void G(final m1 m1Var, final in.swiggy.android.widget.compose.kit.y yVar, final long j2, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        boolean z2;
        boolean z3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(23269829);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(m1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.f(j2) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean zG = i0Var.g(m1Var.f75571a);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, androidx.compose.ui.n.b);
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
            boolean zG2 = i0Var.g(h1Var);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.track.v4.ui.orderinfo.widgets.a(9, h1Var);
                i0Var.t0(objU2);
            }
            F(j2, (Function0) objU2, i0Var, (i3 >> 6) & 14);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var.j0(-1007742739);
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                long jS = (((long) dVar.S(16.0f)) << 32) | (((long) dVar.S(-19.5f)) & 4294967295L);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6880c;
                boolean zG3 = i0Var.g(h1Var);
                Object objU3 = i0Var.U();
                if (zG3 || objU3 == w0Var) {
                    objU3 = new in.swiggy.android.track.v4.ui.orderinfo.widgets.a(10, h1Var);
                    i0Var.t0(objU3);
                }
                z2 = true;
                androidx.compose.ui.window.f.b(gVar, jS, (Function0) objU3, new androidx.compose.ui.window.v(16, true, true, true), androidx.compose.runtime.internal.g.d(-60276697, new in.swiggy.android.feature.landing.service.b(28, m1Var, h1Var, yVar), i0Var), i0Var, 27654, 0);
                z3 = false;
            } else {
                z2 = true;
                z3 = false;
                i0Var.j0(-1068529213);
            }
            i0Var.s(z3);
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    h0.G(m1Var, yVar, j2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void H(int i2, int i3, androidx.compose.runtime.m mVar, String str, Function0 function0) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1350986371);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.g(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), 40.0f);
            int i5 = i4 & 14;
            boolean z2 = i5 == 4;
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new p(str, 0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, in.swiggy.android.widget.compose.kit.e.e(androidx.compose.ui.semantics.r.b(qVarG, false, (Function1) objU), new androidx.compose.ui.semantics.k(0), function0));
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i2, i0Var, (i4 >> 3) & 14);
            androidx.compose.ui.q qVarO = n2.o(nVar, 16.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.p.a(cVarA0, null, qVarO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar.Q1(), 5), i0Var, 440, 56);
            com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 1, null, 2, false, null, false, null, null, null, i0Var, i5 | 1597872, 0, 8104);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.screen.e(str, i2, function0, i3);
        }
    }

    public static final void I(boolean z2, boolean z3, boolean z4, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        boolean z5;
        boolean z6;
        boolean z7;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2131853916);
        int i3 = i2 | (i0Var.h(z2) ? 4 : 2) | (i0Var.h(z3) ? 32 : 16) | (i0Var.h(z4) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function1) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            IntrinsicSize intrinsicSize = IntrinsicSize.Max;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(16.0f, n2.t(n1.i(nVar, intrinsicSize), 112.0f, 280.0f), i0Var, 468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jD1 = wVar.d1();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarI, jD1, u0Var);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (z3) {
                i0Var.j0(622481760);
                H(z2 ? j0.ic_menu_header_overflow_heart_selected : j0.ic_menu_header_overflow_heart_unselected, (i3 >> 3) & 896, i0Var, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, z2 ? k0.menu_header_unfavourite : k0.menu_header_favourite), function0);
                z5 = false;
            } else {
                z5 = false;
                i0Var.j0(559705520);
            }
            i0Var.s(z5);
            if (z3 && z4) {
                i0Var.j0(623009473);
                androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), 1.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                z6 = false;
                i0Var.s(false);
                n1.a(i0Var, androidx.compose.foundation.p.d(qVarG, wVar2.Y0(), u0Var));
            } else {
                z6 = false;
                i0Var.j0(559705520);
            }
            i0Var.s(z6);
            if (z4) {
                i0Var.j0(623362408);
                H(j0.ic_menu_header_overflow_share, (i3 >> 6) & 896, i0Var, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, k0.menu_header_share), function1);
                z7 = false;
            } else {
                z7 = false;
                i0Var.j0(559705520);
            }
            i0Var.s(z7);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.searchLocation.ui.common.c(z2, z3, z4, function0, function1, i2);
        }
    }

    public static final void J(in.swiggy.android.widget.menu.header.compose.kit.g1 g1Var, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(30916298);
        int i3 = i2 | (i0Var.g(g1Var) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            kotlinx.coroutines.flow.e0 e0Var = g1Var.f75527c;
            String str = g1Var.f75526a;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(e0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            List listJ = kotlin.collections.a0.j(str, ((f1) y2VarCollectAsStateWithLifecycle.getValue()).b);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listJ) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
            String strB0 = CollectionsKt.b0(arrayList, ", ", null, null, null, 62);
            androidx.compose.ui.q qVarE = in.swiggy.android.widget.compose.kit.e.e(qVar, new androidx.compose.ui.semantics.k(0), function0);
            boolean zG = i0Var.g(strB0);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new p(strB0, 1);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.semantics.r.b(qVarE, true, (Function1) objU), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            L(g1Var, i0Var, i3 & 14);
            float f2 = A;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            n1.a(i0Var, n2.s(nVar, f2));
            r1 r1Var = new r1(1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, r1Var);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.meals.compose.factory.f(23);
                i0Var.t0(objU2);
            }
            com.facebook.internal.x.g(str, textStyleV2, textColor, androidx.compose.ui.semantics.r.a(nVar, (Function1) objU2), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            i0Var = i0Var;
            if (StringsKt.T(((f1) y2VarCollectAsStateWithLifecycle.getValue()).f75521a)) {
                i0Var.j0(-674739810);
            } else {
                x0.D(i0Var, -534726047, nVar, 2.0f, i0Var);
                String str2 = ((f1) y2VarCollectAsStateWithLifecycle.getValue()).f75521a;
                TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                TextColor textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                Object objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new in.swiggy.android.widget.meals.compose.factory.f(24);
                    i0Var.t0(objU3);
                }
                com.facebook.internal.x.g(str2, textStyleV3, textColor2, androidx.compose.ui.semantics.r.a(nVar, (Function1) objU3), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var = i0Var;
            }
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(g1Var, function0, qVar, i2, 26);
        }
    }

    public static final void K(final List list, final in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        List list2;
        Object menuHeaderRendererKt$OfferCarousel$2$1;
        boolean z2;
        androidx.compose.foundation.lazy.d0 d0Var;
        androidx.compose.foundation.lazy.d0 d0Var2;
        boolean z3;
        h1 h1Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(151828765);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.i(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(yVar) ? 32 : 16;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            final int size = list.size();
            boolean z4 = size > 1;
            int i4 = z4 ? Integer.MAX_VALUE : size;
            int i5 = z4 ? 1073741823 - (1073741823 % size) : 0;
            androidx.compose.foundation.lazy.d0 d0VarA = androidx.compose.foundation.lazy.g0.a(i5, 0, i0Var2, 2);
            h1 h1VarA = androidx.compose.foundation.interaction.e.a(d0VarA.f3761g, i0Var2);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var2.t0(objU);
            }
            h1 h1Var2 = (h1) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.j.p(0);
                i0Var2.t0(objU2);
            }
            final g1 g1Var = (g1) objU2;
            final androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            final int i6 = i4;
            final in.swiggy.android.widget.compose.kit.z0 z0VarD = in.swiggy.android.widget.clustercard.di.a.D(d0VarA, i6, z4, i0Var2, 0);
            boolean zG = i0Var2.g(d0VarA);
            Object objU3 = i0Var2.U();
            if (zG || objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.h(new androidx.compose.foundation.lazy.e(d0VarA, 23));
                i0Var2.t0(objU3);
            }
            y2 y2Var = (y2) objU3;
            boolean zH = i0Var2.h(z4) | i0Var2.e(size);
            Object objU4 = i0Var2.U();
            if (zH || objU4 == w0Var) {
                objU4 = androidx.compose.runtime.t.h(new in.swiggy.android.widget.grid.compose.f1(z4, size, y2Var, 1));
                i0Var2.t0(objU4);
            }
            y2 y2Var2 = (y2) objU4;
            Integer numValueOf = Integer.valueOf(((Number) y2Var2.getValue()).intValue());
            Integer numValueOf2 = Integer.valueOf(list.size());
            boolean zG2 = ((i3 & 112) == 32) | i0Var2.g(y2Var2);
            Object objU5 = i0Var2.U();
            if (zG2 || objU5 == w0Var) {
                objU5 = new MenuHeaderRendererKt$OfferCarousel$1$1(yVar, y2Var2, null);
                i0Var2.t0(objU5);
            }
            androidx.compose.runtime.j.i(numValueOf, numValueOf2, (Function2) objU5, i0Var2);
            Boolean boolValueOf = Boolean.valueOf(z4);
            Integer numValueOf3 = Integer.valueOf(size);
            boolean zH2 = i0Var2.h(z4) | i0Var2.g(d0VarA) | i0Var2.e(size) | i0Var2.e(i5);
            Object objU6 = i0Var2.U();
            if (zH2 || objU6 == w0Var) {
                boolean z5 = z4;
                menuHeaderRendererKt$OfferCarousel$2$1 = new MenuHeaderRendererKt$OfferCarousel$2$1(z5, d0VarA, size, i5, null);
                z2 = z5;
                d0Var = d0VarA;
                i0Var2.t0(menuHeaderRendererKt$OfferCarousel$2$1);
            } else {
                d0Var = d0VarA;
                menuHeaderRendererKt$OfferCarousel$2$1 = objU6;
                z2 = z4;
            }
            androidx.compose.runtime.j.h(list, boolValueOf, numValueOf3, (Function2) menuHeaderRendererKt$OfferCarousel$2$1, i0Var2);
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            Boolean bool = (Boolean) h1Var2.getValue();
            bool.getClass();
            Boolean bool2 = (Boolean) h1VarA.getValue();
            bool2.getClass();
            Object[] objArr = {d0Var, list, boolValueOf2, bool, bool2};
            boolean zH3 = i0Var2.h(z2) | i0Var2.g(h1VarA) | i0Var2.g(d0Var) | i0Var2.g(y2Var);
            Object objU7 = i0Var2.U();
            if (zH3 || objU7 == w0Var) {
                d0Var2 = d0Var;
                z3 = z2;
                MenuHeaderRendererKt$OfferCarousel$3$1 menuHeaderRendererKt$OfferCarousel$3$1 = new MenuHeaderRendererKt$OfferCarousel$3$1(z3, d0Var2, h1Var2, h1VarA, y2Var, null);
                h1Var = h1Var2;
                i0Var2.t0(menuHeaderRendererKt$OfferCarousel$3$1);
                objU7 = menuHeaderRendererKt$OfferCarousel$3$1;
            } else {
                d0Var2 = d0Var;
                z3 = z2;
                h1Var = h1Var2;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU7, i0Var2);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, B, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            Object objU8 = i0Var2.U();
            if (objU8 == w0Var) {
                objU8 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(2, h1Var);
                i0Var2.t0(objU8);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.layout.j1.b(qVarO, (Function1) objU8);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf4 = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf4, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarE);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            androidx.compose.ui.q qVarB2 = androidx.compose.ui.draw.n.b(new r1(1.0f, true));
            final boolean z6 = z3;
            final androidx.compose.foundation.lazy.d0 d0Var3 = d0Var2;
            list2 = list;
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-289354387, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.menu.header.compose.z
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.foundation.layout.y yVar2 = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar2.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar2) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        final float fD = yVar2.d();
                        androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarE2 = n2.e(nVar2, 1.0f);
                        Object objU9 = i0Var3.U();
                        g1 g1Var2 = g1Var;
                        w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (objU9 == w0Var2) {
                            objU9 = new in.swiggy.android.compose.mrocart.r(g1Var2, 3);
                            i0Var3.t0(objU9);
                        }
                        androidx.compose.ui.q qVarH = androidx.compose.ui.layout.f0.h(qVarE2, (Function1) objU9);
                        final int i7 = i6;
                        boolean zE = i0Var3.e(i7);
                        final boolean z7 = z6;
                        boolean zH4 = zE | i0Var3.h(z7);
                        final int i8 = size;
                        boolean zE2 = zH4 | i0Var3.e(i8);
                        final List list3 = list;
                        boolean zI = zE2 | i0Var3.i(list3);
                        final in.swiggy.android.widget.compose.kit.y yVar3 = yVar;
                        boolean zG3 = zI | i0Var3.g(yVar3) | i0Var3.d(fD);
                        Object objU10 = i0Var3.U();
                        if (zG3 || objU10 == w0Var2) {
                            objU10 = new Function1() { // from class: in.swiggy.android.widget.menu.header.compose.l
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj4;
                                    lVar.getClass();
                                    in.swiggy.android.widget.meals.compose.factory.f fVar = new in.swiggy.android.widget.meals.compose.factory.f(18);
                                    final boolean z8 = z7;
                                    final int i9 = i8;
                                    final List list4 = list3;
                                    final in.swiggy.android.widget.compose.kit.y yVar4 = yVar3;
                                    final float f2 = fD;
                                    androidx.compose.foundation.lazy.l.o(lVar, i7, fVar, new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.d() { // from class: in.swiggy.android.widget.menu.header.compose.o
                                        @Override // kotlin.jvm.functions.d
                                        public final Object invoke(Object obj5, Object obj6, Object obj7, Object obj8) {
                                            int iIntValue2 = ((Integer) obj6).intValue();
                                            androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj7;
                                            int iIntValue3 = ((Integer) obj8).intValue();
                                            ((androidx.compose.foundation.lazy.d) obj5).getClass();
                                            if ((iIntValue3 & 48) == 0) {
                                                iIntValue3 |= ((androidx.compose.runtime.i0) mVar3).e(iIntValue2) ? 32 : 16;
                                            }
                                            androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar3;
                                            if (i0Var4.Z(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                                if (z8) {
                                                    iIntValue2 %= i9;
                                                }
                                                in.swiggy.android.widget.menu.header.compose.kit.g1 g1Var3 = (in.swiggy.android.widget.menu.header.compose.kit.g1) list4.get(iIntValue2);
                                                in.swiggy.android.widget.compose.kit.y yVar5 = yVar4;
                                                boolean zG4 = i0Var4.g(yVar5) | i0Var4.e(iIntValue2);
                                                Object objU11 = i0Var4.U();
                                                if (zG4 || objU11 == androidx.compose.runtime.l.f6605a) {
                                                    objU11 = new in.swiggy.android.commonapp.search.compose.suggestion.l(yVar5, iIntValue2, 1);
                                                    i0Var4.t0(objU11);
                                                }
                                                h0.J(g1Var3, (Function0) objU11, n2.s(androidx.compose.ui.n.b, f2), i0Var4, 0);
                                            } else {
                                                i0Var4.c0();
                                            }
                                            return Unit.f87273a;
                                        }
                                    }, true, 1510061593), 4);
                                    return Unit.f87273a;
                                }
                            };
                            i0Var3.t0(objU10);
                        }
                        androidx.compose.foundation.lazy.s.c(qVarH, d0Var3, null, null, null, z0VarD, true, null, (Function1) objU10, i0Var3, 12582918, 316);
                        androidx.compose.ui.q qVarG = n2.g(n2.s(androidx.compose.foundation.layout.w.f3660a.a(nVar2, androidx.compose.ui.b.f6883f), h0.C), dVar.n0(((s2) g1Var2).i()));
                        androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(androidx.compose.ui.graphics.a0.f7014j, i0Var3, 468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var3.s(false);
                        androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(qVarG, com.moengage.pushbase.a.z(kotlin.collections.a0.j(a0VarM, new androidx.compose.ui.graphics.a0(wVar.Q1())), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var3, 0);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2);
            i0Var = i0Var2;
            androidx.compose.foundation.layout.z2.a(qVarB2, null, false, fVarD, i0Var, 3072, 6);
            U(list2.size(), ((Number) y2Var2.getValue()).intValue(), i0Var, 0);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            list2 = list;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(list2, yVar, i2, 4);
        }
    }

    public static final void L(final in.swiggy.android.widget.menu.header.compose.kit.g1 g1Var, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        y1 y1VarW;
        Function2 function2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1682595070);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(g1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        final int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(z);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(j0.ic_offer_icon, i0Var, 0);
            boolean zT = StringsKt.T(g1Var.b);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            float f2 = y;
            if (zT) {
                i0Var.j0(-373314830);
                androidx.compose.foundation.p.a(cVarA0, null, n2.o(nVar, f2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.q
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = i4;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i5) {
                                case 0:
                                    h0.L(g1Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    h0.L(g1Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                i0Var.j0(-514062332);
                i0Var.s(false);
                coil.compose.l.b(d0(iS, iS, g1Var.b), null, n2.o(nVar, f2), null, cVarA0, null, null, null, null, androidx.compose.ui.layout.o.b, null, i0Var, 33200, 6, 15336);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function2 = new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i5;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i6) {
                        case 0:
                            h0.L(g1Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            h0.L(g1Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v6 */
    public static final void M(in.swiggy.android.widget.menu.header.compose.kit.h1 h1Var, long j2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.n nVar;
        String str;
        String str2;
        ?? r4;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3;
        androidx.compose.ui.q qVar2;
        String str3 = h1Var.f75530a;
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
        i0Var4.l0(1182928585);
        int i3 = i2 | (i0Var4.g(h1Var) ? 4 : 2) | (i0Var4.f(j2) ? 32 : 16) | (i0Var4.g(qVar) ? 256 : 128);
        if (i0Var4.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(S);
            String str4 = h1Var.b;
            boolean zG = i0Var4.g(str3) | i0Var4.g(str4);
            Object objU = i0Var4.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (zG || objU == obj) {
                objU = androidx.compose.animation.core.c.a(10.0f);
                i0Var4.t0(objU);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
            boolean zI = i0Var4.i(bVar);
            Object objU2 = i0Var4.U();
            if (zI || objU2 == obj) {
                objU2 = new MenuHeaderRendererKt$OrderabilityBanner$1$1(bVar, null);
                i0Var4.t0(objU2);
            }
            androidx.compose.runtime.j.i(str3, str4, (Function2) objU2, i0Var4);
            androidx.compose.ui.q qVarT = n2.t(n1.i(qVar, IntrinsicSize.Min), Q, R);
            boolean zI2 = i0Var4.i(bVar);
            Object objU3 = i0Var4.U();
            if (zI2 || objU3 == obj) {
                objU3 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 11);
                i0Var4.t0(objU3);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarT, (Function1) objU3);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var4, 48);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarH);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD, function5);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar2, 1.0f), W);
            boolean z2 = (i3 & 112) == 32;
            Object objU4 = i0Var4.U();
            if (z2 || objU4 == obj) {
                objU4 = new in.swiggy.android.widget.grid.open.item.v4.compose.o(j2, 5);
                i0Var4.t0(objU4);
            }
            androidx.compose.foundation.layout.r.a(androidx.compose.ui.draw.h.b(qVarG, (Function1) objU4), i0Var4, 0);
            androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(n2.e(nVar2, 1.0f), fVarB), com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(k0(com.google.android.gms.dynamite.f.b0(i0Var4).Q1(), h1Var.f75531c)), new androidx.compose.ui.graphics.a0(k0(com.google.android.gms.dynamite.f.b0(i0Var4).Q1(), h1Var.f75532d))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
            long jC = androidx.compose.ui.graphics.a0.c(0.2f, com.google.android.gms.dynamite.f.b0(i0Var4).Q1(), 14);
            float f2 = T;
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarC, f2, jC, fVarB);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarF);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var4, function4, i0Var4, function1);
            androidx.compose.runtime.j.r(i0Var4, qVarD2, function5);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar2, 1.0f), 12.0f, 4.0f, 12.0f, StringsKt.T(str3) ? 4.0f : 8.0f);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var4, 48);
            int iHashCode3 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var4.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarN);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var4, function4, i0Var4, function1);
            androidx.compose.runtime.j.r(i0Var4, qVarD3, function5);
            if (StringsKt.T(str3)) {
                androidx.compose.runtime.i0 i0Var5 = i0Var4;
                nVar = nVar2;
                str = str4;
                str2 = str3;
                r4 = 0;
                i0Var5.j0(-199857488);
                i0Var2 = i0Var5;
            } else {
                i0Var4.j0(-169319946);
                nVar = nVar2;
                str2 = str3;
                r4 = 0;
                str = str4;
                com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var4, 1600944, 0, 8096);
                i0Var2 = i0Var4;
            }
            i0Var2.s(r4);
            if (StringsKt.T(str)) {
                i0Var2.j0(-199857488);
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(-168440600);
                String upperCase = str.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                TextStyleV2 textStyleV2 = !StringsKt.T(str2) ? TextStyleV2.HEADER1_NEUTRAL_BLACK : TextStyleV2.HEADER2_NEUTRAL_BLACK;
                TextColor textColor = TextColor.COLOR_BACKGROUND_PRIMARY;
                int i4 = !StringsKt.T(str2) ? 1 : 2;
                if (StringsKt.T(str2)) {
                    i0Var2.j0(-167440912);
                    i0Var2.s(r4);
                    qVar2 = nVar;
                } else {
                    i0Var2.j0(-167787120);
                    Object objU5 = i0Var2.U();
                    if (objU5 == obj) {
                        objU5 = new in.swiggy.android.widget.meals.compose.factory.f(25);
                        i0Var2.t0(objU5);
                    }
                    androidx.compose.ui.q qVarH2 = androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU5);
                    i0Var2.s(r4);
                    qVar2 = qVarH2;
                }
                androidx.compose.runtime.i0 i0Var6 = i0Var2;
                com.facebook.internal.x.g(upperCase, textStyleV2, textColor, qVar2, i4, null, 2, false, null, false, null, null, null, i0Var6, 1573248, 0, 8096);
                i0Var3 = i0Var6;
            }
            i0Var3.s(r4);
            i0Var3.s(true);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.f(androidx.compose.foundation.layout.k.k(androidx.compose.foundation.layout.w.f3660a.b(nVar), f2), V, androidx.compose.ui.graphics.a0.c(0.4f, com.google.android.gms.dynamite.f.b0(i0Var3).Q1(), 14), androidx.compose.foundation.shape.g.b(U)), i0Var3, r4);
            i0Var3.s(true);
            i0Var3.s(true);
            i0Var = i0Var3;
        } else {
            androidx.compose.runtime.i0 i0Var7 = i0Var4;
            i0Var7.c0();
            i0Var = i0Var7;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.b(h1Var, j2, qVar, i2, 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0226  */
    /* JADX WARN: Code duplicated, block: B:62:0x022a  */
    /* JADX WARN: Code duplicated, block: B:65:0x024e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0251  */
    /* JADX WARN: Code duplicated, block: B:68:0x0255  */
    /* JADX WARN: Code duplicated, block: B:69:0x0258  */
    public static final void N(final m1 m1Var, final boolean z2, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final m1 m1Var2;
        final boolean z3;
        float f2;
        Function0 function0;
        boolean z4;
        TextStyleV2 textStyleV2;
        TextColor textColor;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-525377236);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(m1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z2) ? 32 : 16;
        }
        final int i4 = 1;
        final int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            in.swiggy.android.widget.menu.header.compose.kit.h1 h1Var = m1Var.f75575f;
            if (h1Var == null) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.b0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i5;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i6) {
                                case 0:
                                    h0.N(m1Var, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                case 1:
                                    h0.N(m1Var, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                case 2:
                                    h0.N(m1Var, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    h0.N(m1Var, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            String str = h1Var.f75533e;
            String str2 = h1Var.f75535g;
            String str3 = h1Var.f75534f;
            if (!h1Var.f75537i || StringsKt.T(str) || (m1Var.t instanceof in.swiggy.android.widget.menu.header.compose.kit.f0)) {
                y1 y1VarW2 = i0Var.w();
                if (y1VarW2 != null) {
                    y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.b0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i4;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i6) {
                                case 0:
                                    h0.N(m1Var, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                case 1:
                                    h0.N(m1Var, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                case 2:
                                    h0.N(m1Var, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    h0.N(m1Var, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            boolean z5 = m1Var.N;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z5) {
                i0Var.j0(-652040352);
                androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                String str4 = h1Var.f75531c;
                i0Var.j0(468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                androidx.compose.ui.graphics.a0 a0Var = new androidx.compose.ui.graphics.a0(k0(wVar.Q1(), str4));
                String str5 = h1Var.f75532d;
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.c(qVarE, f0(kotlin.collections.a0.j(a0Var, new androidx.compose.ui.graphics.a0(k0(wVar2.Q1(), str5))), MenuHeaderGradientDirection.LeftToRight, EmptyList.f87280a), null, 6), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_MEDIUM, j0(str3, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS), androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 1, new r1(1.0f, true)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 0, null, 0, false, null, false, null, null, null, i0Var, 48, 0, 8176);
                if (StringsKt.T(str2)) {
                    i0Var.j0(-1707082208);
                } else {
                    i0Var.j0(-1613801720);
                    coil.compose.l.a(c0((Context) i0Var.k(AndroidCompositionLocals_androidKt.b), str2), null, n2.p(nVar, w, x), null, null, androidx.compose.ui.layout.o.f7684g, null, i0Var, 1573296, 952);
                }
                i0Var.s(false);
                i0Var.s(true);
                i0Var.s(false);
                y1 y1VarW3 = i0Var.w();
                if (y1VarW3 != null) {
                    final int i6 = 2;
                    y1VarW3.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.b0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = i6;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i7) {
                                case 0:
                                    h0.N(m1Var, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                case 1:
                                    h0.N(m1Var, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                case 2:
                                    h0.N(m1Var, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    h0.N(m1Var, z2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var.j0(-744106570);
            i0Var.s(false);
            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
            boolean z6 = h1Var.f75536h;
            float f3 = 20.0f;
            if (!z2) {
                if (!z6) {
                    f2 = 12.0f;
                }
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(qVarE2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO2);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                z4 = h1Var.f75538j;
                if (z4) {
                    textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                } else {
                    textStyleV2 = TextStyleV2.BODY1_NEUTRAL_MEDIUM;
                }
                if (z4) {
                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                } else {
                    textColor = TextColor.COLOR_NEGATIVE;
                }
                com.facebook.internal.x.g(str, textStyleV2, j0(str3, textColor), androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 0, null, 0, false, null, false, null, null, null, i0Var, 3072, 0, 8176);
                i0Var = i0Var;
                n1.a(i0Var, n2.g(nVar, 12.0f));
                j(i0Var, 0);
                i0Var.s(true);
                m1Var2 = m1Var;
                z3 = z2;
            } else if (z6) {
                f3 = 32.0f;
            }
            f2 = f3;
            androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(qVarE2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO3);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
            z4 = h1Var.f75538j;
            if (z4) {
                textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            } else {
                textStyleV2 = TextStyleV2.BODY1_NEUTRAL_MEDIUM;
            }
            if (z4) {
                textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            } else {
                textColor = TextColor.COLOR_NEGATIVE;
            }
            com.facebook.internal.x.g(str, textStyleV2, j0(str3, textColor), androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 0, null, 0, false, null, false, null, null, null, i0Var, 3072, 0, 8176);
            i0Var = i0Var;
            n1.a(i0Var, n2.g(nVar, 12.0f));
            j(i0Var, 0);
            i0Var.s(true);
            m1Var2 = m1Var;
            z3 = z2;
        } else {
            m1Var2 = m1Var;
            z3 = z2;
            i0Var.c0();
        }
        y1 y1VarW4 = i0Var.w();
        if (y1VarW4 != null) {
            final int i7 = 3;
            y1VarW4.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = i7;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i8) {
                        case 0:
                            h0.N(m1Var2, z3, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        case 1:
                            h0.N(m1Var2, z3, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        case 2:
                            h0.N(m1Var2, z3, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            h0.N(m1Var2, z3, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void O(in.swiggy.android.widget.menu.header.compose.kit.i1 i1Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.n nVar;
        androidx.compose.foundation.layout.w wVar;
        boolean z2;
        boolean z3;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6885h;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1316614902);
        int i3 = i2 | (i0Var.g(i1Var) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean z4 = i1Var.b;
            String str = i1Var.f75542a;
            boolean z5 = i1Var.f75545e;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            if (!z4 || StringsKt.T(str)) {
                nVar = nVar2;
                wVar = wVar2;
                z2 = false;
                z3 = z5;
                i0Var.j0(1591883596);
            } else {
                i0Var.j0(1633367827);
                com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62);
                com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, i0Var, 1022);
                com.airbnb.lottie.j value = lVarG.getValue();
                androidx.compose.ui.q qVarE = in.swiggy.android.widget.compose.kit.e.e(n2.e(wVar2.a(nVar2, gVar), 1.0f), new androidx.compose.ui.semantics.k(0), function0);
                boolean zG = i0Var.g(fVarA);
                Object objU = i0Var.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.address.ui.editaddressV2.a(fVarA, 19);
                    i0Var.t0(objU);
                }
                z3 = z5;
                nVar = nVar2;
                wVar = wVar2;
                z2 = false;
                com.airbnb.lottie.compose.c.c(value, (Function0) objU, qVarE, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7681d, false, false, null, null, false, i0Var, 0, 48, 129016);
                i0Var = i0Var;
            }
            i0Var.s(z2);
            if (!i1Var.f75543c || StringsKt.T(i1Var.f75544d)) {
                i0Var.j0(1591883596);
            } else {
                i0Var.j0(1633999142);
                androidx.compose.ui.n nVar3 = nVar;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.e(androidx.compose.foundation.layout.k.o(wVar.a(nVar3, gVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 30.0f, 7), new androidx.compose.ui.semantics.k(z2 ? 1 : 0), function0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(z3 ? in.swiggy.dls.componentkit.f.pocket_hero_white : in.swiggy.dls.componentkit.f.pocket_hero_black, i0Var, z2 ? 1 : 0), null, n2.g(nVar3, 18.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                n1.a(i0Var, n2.s(nVar3, 8.0f));
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                com.facebook.internal.x.g(i1Var.f75544d, TextStyleV2.BODY2_NEUTRAL_BOLD, z3 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var2, 48, 0, 8184);
                n1.a(i0Var2, n2.s(nVar3, 8.0f));
                in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.dodineoutwidgets.di.a.f46551d;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_info_16dp);
                    in.swiggy.android.dodineoutwidgets.di.a.f46551d = bVar;
                }
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(nVar3, 16.0f), z3 ? IconColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE : IconColor.TEXT_COLOR_HIGH_EMPHASIS, false, i0Var2, 432, 16);
                i0Var = i0Var2;
                i0Var.s(true);
                z2 = false;
            }
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.e0(i1Var, function0, i2, 25);
        }
    }

    public static final void P(m1 m1Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        m1 m1Var2;
        Function1 function1;
        Function2 function2;
        Function2 function3;
        androidx.compose.ui.n nVar;
        androidx.compose.foundation.layout.f fVar;
        String str;
        Function0 function0;
        boolean z2;
        boolean z3;
        androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1216758091);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(m1Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        int i4 = 16;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z4 = m1Var.S;
            String str2 = m1Var.T;
            String str3 = m1Var.o;
            String str4 = m1Var.n;
            if (!z4 || (StringsKt.T(str4) && StringsKt.T(str3))) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new k(m1Var, qVar, i2, 0);
                    return;
                }
                return;
            }
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.meals.compose.factory.f(i4);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVar, (Function1) objU);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.o, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function9);
            boolean zT = StringsKt.T(str4);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.f fVar3 = androidx.compose.foundation.layout.k.f3586a;
            if (zT) {
                function1 = function8;
                function2 = function7;
                function3 = function9;
                nVar = nVar2;
                fVar = fVar3;
                str = str2;
                function0 = function4;
                z2 = false;
                i0Var.j0(282657315);
            } else {
                i0Var.j0(411672774);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(nVar2, f75466k), androidx.compose.foundation.shape.g.b(f75467l)), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, e0(str4)), androidx.compose.ui.graphics.i0.b), 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                i2 i2VarA = g2.a(fVar3, fVar2, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function4);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function5);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function6);
                androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function9);
                str = str2;
                function1 = function8;
                function2 = function7;
                nVar = nVar2;
                function3 = function9;
                fVar = fVar3;
                function0 = function4;
                z2 = false;
                com.facebook.internal.x.g(m1Var.n, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.COLOR_BACKGROUND_PRIMARY, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                i0Var = i0Var;
                n1.a(i0Var, n2.s(nVar, 1.0f));
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0), null, n2.o(nVar, n), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(true);
            }
            i0Var.s(z2);
            if (StringsKt.T(str3)) {
                z3 = true;
                m1Var2 = m1Var;
                i0Var.j0(282657315);
            } else {
                i0Var.j0(412776343);
                n1.a(i0Var, n2.g(nVar, f75468m));
                i2 i2VarA2 = g2.a(fVar, fVar2, i0Var, 48);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, function5);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function6);
                Function2 function10 = function2;
                Function1 function11 = function1;
                androidx.activity.a.u(iHashCode3, i0Var, function10, i0Var, function11);
                Function2 function12 = function3;
                androidx.compose.runtime.j.r(i0Var, qVarD3, function12);
                if (StringsKt.T(str)) {
                    i0Var.j0(1602375929);
                } else {
                    i0Var.j0(1732674230);
                    androidx.compose.ui.q qVarP = n2.p(nVar, o, p);
                    i0Var.j0(468356887);
                    m0 m0VarZ = com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(com.swiggy.gandalf.widgets.v2.h.f(i0Var, z2, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), 0.07f, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7014j)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    float f2 = r;
                    androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(qVarP, m0VarZ, androidx.compose.foundation.shape.g.d(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 6), 4);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, z2);
                    int iHashCode4 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarC);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, function5);
                    androidx.compose.runtime.j.r(i0Var, kVarM4, function6);
                    androidx.activity.a.u(iHashCode4, i0Var, function10, i0Var, function11);
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function12);
                    androidx.compose.ui.n nVar3 = nVar;
                    coil.compose.l.a(c0((Context) i0Var.k(AndroidCompositionLocals_androidKt.b), str), null, n2.o(androidx.compose.foundation.layout.k.o(nVar3, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), q), null, null, androidx.compose.ui.layout.o.f7684g, null, i0Var, 1573296, 952);
                    i0Var.s(true);
                    n1.a(i0Var, n2.s(nVar3, 4.0f));
                }
                i0Var.s(z2);
                m1Var2 = m1Var;
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                com.facebook.internal.x.g(m1Var2.o, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8104);
                i0Var = i0Var2;
                z3 = true;
                i0Var.s(true);
            }
            i0Var.s(z2);
            i0Var.s(z3);
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            m1Var2 = m1Var;
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new k(m1Var2, qVar2, i2, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    public static final void Q(m1 m1Var, in.swiggy.android.widget.compose.kit.y yVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        m1 m1Var2;
        in.swiggy.android.widget.compose.kit.y yVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-840619263);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(m1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            boolean z2 = (i3 & 896) == 256;
            Object objU = i0Var.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == obj) {
                objU = new in.swiggy.android.mvvm.lifecycle.b(10, function1);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.layout.f0.h(qVarE, (Function1) objU);
            boolean z3 = m1Var.N;
            List list = m1Var.C;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(z3 ? 0.0f : 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarH);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.d(qVarM, wVar.Q1(), fVarB), fVarB);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            in.swiggy.android.widget.menu.header.compose.kit.i0 i0Var2 = m1Var.t;
            in.swiggy.android.widget.menu.header.compose.kit.f0 f0Var = i0Var2 instanceof in.swiggy.android.widget.menu.header.compose.kit.f0 ? (in.swiggy.android.widget.menu.header.compose.kit.f0) i0Var2 : null;
            if (f0Var == null) {
                i0Var.j0(-1822488394);
            } else {
                i0Var.j0(-1822488393);
                a(f0Var, yVar, i0Var, i3 & 112);
            }
            ?? r3 = 0;
            i0Var.s(false);
            int i4 = i3 & 14;
            z(m1Var, i0Var, i4);
            N(m1Var, false, i0Var, i4 | 48);
            k1 k1Var = m1Var.V;
            if (k1Var == null) {
                i0Var.j0(-1822217268);
            } else {
                i0Var.j0(-1822217267);
                V(k1Var, yVar, i0Var, i3 & 112);
                r3 = 0;
            }
            i0Var.s(r3);
            int i5 = i3;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m1Var.N ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 16.0f, 5);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, r3);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            int i6 = i5 & 112;
            m1Var2 = m1Var;
            yVar2 = yVar;
            R(m1Var2, yVar2, i0Var, i5 & 126);
            in.swiggy.android.widget.menu.header.compose.kit.e0 e0Var = m1Var2.G;
            if (e0Var == null) {
                i0Var.j0(-1585209178);
            } else {
                x0.D(i0Var, -1585209177, nVar, 8.0f, i0Var);
                boolean z4 = i6 == 32;
                Object objU2 = i0Var.U();
                if (z4 || objU2 == obj) {
                    objU2 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar2, 20);
                    i0Var.t0(objU2);
                }
                l(e0Var, (Function0) objU2, androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), i0Var, 384);
            }
            i0Var.s(false);
            l1 l1Var = m1Var2.D;
            if (l1Var == null) {
                i0Var.j0(-1584821864);
            } else {
                i0Var.j0(-1584821863);
                a0(l1Var, i0Var, 0);
            }
            i0Var.s(false);
            in.swiggy.android.widget.menu.header.compose.kit.d0 d0Var = m1Var2.E;
            if (d0Var == null) {
                i0Var.j0(-1584692377);
            } else {
                i0Var.j0(-1584692376);
                k(d0Var, yVar2, i0Var, i6);
            }
            i0Var.s(false);
            if (r17.isEmpty()) {
                i0Var.j0(-1675902219);
            } else {
                i0Var.j0(-1584476058);
                n1.a(i0Var, n2.g(nVar, f75463h));
                j(i0Var, 0);
                K(list, yVar2, i0Var, i6);
            }
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            m1Var2 = m1Var;
            yVar2 = yVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t(m1Var2, yVar2, function1, i2, 0);
        }
    }

    public static final void R(m1 m1Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.widget.compose.kit.y yVar2;
        int i3;
        boolean z2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(960089116);
        int i4 = (i2 & 6) == 0 ? i2 | (i0Var.g(m1Var) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(yVar) ? 32 : 16;
        }
        int i5 = i4;
        if (i0Var.Z(i5 & 1, (i5 & 19) != 18)) {
            String str = m1Var.n;
            String str2 = m1Var.o;
            if (!StringsKt.T(str) && !StringsKt.T(str2)) {
                i0Var.j0(-772313915);
                str = str + " " + in.swiggy.android.widget.instamart.grid.di.a.z(k0.menu_header_enclosing_brackets, new Object[]{str2}, i0Var);
                i0Var.s(false);
            } else if (StringsKt.T(str)) {
                i0Var.j0(-772308409);
                i0Var.s(false);
                str = str2;
            } else {
                i0Var.j0(-772309310);
                i0Var.s(false);
            }
            List listJ = kotlin.collections.a0.j(m1Var.f75578i, str, m1Var.f75579j, m1Var.f75580k);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listJ) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
            String strB0 = CollectionsKt.b0(arrayList, " ", null, null, null, 62);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            boolean zG = i0Var.g(strB0);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new p(strB0, 5);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarO, false, (Function1) objU);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            List list = m1Var.A;
            boolean z3 = m1Var.B;
            in.swiggy.android.widget.menu.header.compose.kit.h1 h1Var = m1Var.f75575f;
            String str3 = h1Var != null ? h1Var.f75533e : null;
            if (str3 == null) {
                str3 = "";
            }
            boolean zT = StringsKt.T(str3);
            int i6 = i5 & 112;
            boolean z4 = i6 == 32;
            Object objU2 = i0Var.U();
            if (z4 || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 29);
                i0Var.t0(objU2);
            }
            b(list, z3, zT, (Function0) objU2, i0Var, 0);
            androidx.compose.ui.q qVarL = com.swiggy.gandalf.widgets.v2.h.l(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarL);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD2, function5, 1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, r1VarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            B(MenuHeaderBadgePosition.ABOVE_RX_NAME, null, i0Var, 6);
            int i7 = i5 & 14;
            int i8 = i7 | 48;
            S(m1Var, i0Var, i8);
            n1.a(i0Var, n2.g(nVar, f75462g));
            if (m1Var.D == null) {
                i0Var.j0(-39638626);
                boolean z5 = i6 == 32;
                Object objU3 = i0Var.U();
                if (z5 || objU3 == w0Var) {
                    yVar2 = yVar;
                    z2 = false;
                    objU3 = new e0(yVar2, 0);
                    i0Var.t0(objU3);
                } else {
                    yVar2 = yVar;
                    z2 = false;
                }
                i(m1Var, (Function0) objU3, i0Var, i7);
            } else {
                yVar2 = yVar;
                z2 = false;
                i0Var.j0(-157801450);
            }
            i0Var.s(z2);
            i3 = 1;
            i0Var.s(true);
            n1.a(i0Var, n2.s(nVar, 12.0f));
            P(m1Var, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f75465j, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, i8);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            yVar2 = yVar;
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(m1Var, yVar2, i2, i3);
        }
    }

    public static final void S(m1 m1Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        y1 y1VarW;
        n nVar;
        TextStyleV2 textStyleV2I0;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1556851460);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(m1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(true) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            if (StringsKt.T(m1Var.f75578i)) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    nVar = new n(m1Var, i2, 0);
                }
            } else {
                String str = m1Var.f75578i;
                int i4 = g0.f75451e[m1Var.Y.ordinal()];
                if (i4 == 1) {
                    textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.HEADER3);
                } else {
                    if (i4 != 2) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    textStyleV2I0 = TextStyleV2.HEADER2_NEUTRAL_BLACK;
                }
                TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                int i5 = m1Var.X;
                androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
                if (((Map) i0Var.k(in.swiggy.android.widget.menu.header.compose.kit.d.f75498a)).containsKey(MenuHeaderBadgePosition.TOP_RIGHT_CORNER)) {
                    qVarE = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 90.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                }
                androidx.compose.ui.q qVar = qVarE;
                i0Var.j0(1190777130);
                Object objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.meals.compose.factory.f(17);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(nVar2, (Function1) objU);
                i0Var.s(false);
                com.facebook.internal.x.g(str, textStyleV2I0, textColor, qVar.then(qVarA), i5, null, 2, false, null, false, null, null, null, i0Var, 1573248, 0, 8096);
            }
            y1VarW.f6839d = nVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            nVar = new n(m1Var, i2, 1);
            y1VarW.f6839d = nVar;
        }
    }

    public static final void T(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str) {
        y1 y1VarW;
        in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b bVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-2071682792);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            if (StringsKt.T(str)) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    bVar = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar, i2, 12);
                }
            } else {
                int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(48.0f);
                coil.compose.l.a(d0(iS, iS, str), null, n2.o(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -1.0f, 1, qVar), 48.0f), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
            }
            y1VarW.f6839d = bVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            bVar = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str, qVar, i2, 13);
            y1VarW.f6839d = bVar;
        }
    }

    public static final void U(int i2, final int i3, androidx.compose.runtime.m mVar, final int i4) {
        final int i5;
        int i6;
        long jW1;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-108670661);
        int iD = 2;
        int i7 = i4 | (i0Var.e(i2) ? 4 : 2) | (i0Var.e(i3) ? 32 : 16);
        if (i0Var.Z(i7 & 1, (i7 & 19) != 18)) {
            if (i2 <= 1) {
                iD = -1;
            } else if (i2 == 2) {
                iD = kotlin.ranges.r.d(i3, 0, 1);
            } else if (i3 <= 0) {
                iD = 0;
            } else if (i3 < i2 - 1) {
                iD = 1;
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.o(nVar, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, 6);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            int i8 = iD;
            com.facebook.internal.x.g((i3 + 1) + RemoteSettings.FORWARD_SLASH_STRING + i2, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.COLOR_PRIMARY, null, 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8168);
            i0Var = i0Var;
            n1.a(i0Var, n2.g(nVar, 2.0f));
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            i0Var.j0(1135864952);
            i5 = i2;
            int i9 = i5 <= 3 ? i5 : 3;
            int i10 = 0;
            while (i10 < i9) {
                int i11 = i8;
                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.o(nVar, i10 == i11 ? D : E), androidx.compose.foundation.shape.g.f4514a);
                if (i10 == i11) {
                    i0Var.j0(-620321341);
                    i0Var.j0(468356887);
                    i6 = 0;
                    jW1 = com.airbnb.lottie.compose.a.D(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                } else {
                    i6 = 0;
                    i0Var.j0(-620226109);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jW1 = wVar.w1();
                    i0Var.s(false);
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarA, jW1, androidx.compose.ui.graphics.i0.b), i0Var, i6);
                i10++;
                i8 = i11;
            }
            a1.x(i0Var, false, true, true);
        } else {
            i5 = i2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(i5, i3, i4) { // from class: in.swiggy.android.widget.menu.header.compose.m

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f75624a;
                public final /* synthetic */ int b;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    h0.U(this.f75624a, this.b, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void V(final k1 k1Var, final in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final in.swiggy.android.widget.compose.kit.y yVar2;
        final int i4;
        androidx.compose.ui.n nVar;
        float f2;
        char c2;
        boolean z2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1860482377);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(k1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        int i5 = i3;
        final int i6 = 1;
        final int i7 = 0;
        if (i0Var.Z(i5 & 1, (i5 & 19) != 18)) {
            String str = k1Var.f75559a;
            String str2 = k1Var.f75560c;
            String str3 = k1Var.f75562e;
            MenuHeaderSocialMarkerIcon menuHeaderSocialMarkerIcon = k1Var.b;
            if (StringsKt.T(str)) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i8 = i7;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i8) {
                                case 0:
                                    h0.V(k1Var, yVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                case 1:
                                    h0.V(k1Var, yVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    h0.V(k1Var, yVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            if (((in.swiggy.android.widget.menu.header.compose.kit.a) ((y2) i0Var.k(in.swiggy.android.widget.menu.header.compose.kit.b.f75487a)).getValue()).f75476a) {
                y1 y1VarW2 = i0Var.w();
                if (y1VarW2 != null) {
                    y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i8 = i6;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i8) {
                                case 0:
                                    h0.V(k1Var, yVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                case 1:
                                    h0.V(k1Var, yVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    h0.V(k1Var, yVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            boolean z3 = menuHeaderSocialMarkerIcon == MenuHeaderSocialMarkerIcon.EarnBenefit;
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jR0 = wVar.r0();
            if (z3 && !StringsKt.T(str3)) {
                jR0 = k0(jR0, str3);
            }
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(n2.e(nVar2, 1.0f), jR0, androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            if (z3) {
                i0Var.j0(1012585517);
                X(k1Var.f75563f, i0Var, 6);
            } else {
                i0Var.j0(916885107);
            }
            i0Var.s(false);
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(n2.e(nVar2, 1.0f), 16.0f, 12.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarL);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            if (!z3 || StringsKt.T(str2)) {
                nVar = nVar2;
                f2 = 1.0f;
                c2 = 36631;
                z2 = false;
                i0Var.j0(-1553822353);
                i0Var.s(false);
            } else {
                i0Var.j0(-1457764017);
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                float f3 = t;
                int iS = dVar.S(f3);
                nVar = nVar2;
                f2 = 1.0f;
                c2 = 36631;
                z2 = false;
                coil.compose.l.a(d0(iS, iS, str2), null, n2.o(nVar2, f3), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1573296, 952);
                com.swiggy.gandalf.widgets.v2.h.v(nVar, v, i0Var, false);
            }
            com.facebook.internal.x.g(k1Var.f75559a, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, z3 ? new r1(f2, z2) : nVar, 0, null, 2, false, null, false, null, null, null, i0Var, 1573296, 0, 8112);
            i0Var = i0Var;
            n1.a(i0Var, n2.s(nVar, 4.0f));
            int i8 = g0.f75449c[menuHeaderSocialMarkerIcon.ordinal()];
            float f4 = s;
            if (i8 != 1) {
                i4 = 2;
                if (i8 == 2) {
                    yVar2 = yVar;
                    i0Var.j0(-1456316720);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(j0.ic_menu_header_rating_star, i0Var, 0);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                    i0Var.s(false);
                    androidx.compose.foundation.p.a(cVarA0, null, n2.o(nVar, f4), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar2.j(), 5), i0Var, 440, 56);
                    i0Var.s(false);
                } else {
                    if (i8 != 3) {
                        throw defpackage.w.y(784291910, i0Var, false);
                    }
                    i0Var.j0(784318091);
                    String str4 = k1Var.f75561d;
                    boolean z4 = !StringsKt.T(k1Var.f75564g);
                    boolean z5 = (i5 & 112) == 32;
                    Object objU = i0Var.U();
                    if (z5 || objU == androidx.compose.runtime.l.f6605a) {
                        yVar2 = yVar;
                        objU = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar2, 13);
                        i0Var.t0(objU);
                    } else {
                        yVar2 = yVar;
                    }
                    W(str4, z4, (Function0) objU, i0Var, 0);
                    i0Var.s(false);
                }
            } else {
                yVar2 = yVar;
                i4 = 2;
                i0Var.j0(-1456704220);
                androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(j0.ic_menu_header_overflow_heart_selected, i0Var, 0);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                androidx.compose.foundation.p.a(cVarA1, null, n2.o(nVar, f4), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar3.j(), 5), i0Var, 440, 56);
                i0Var.s(false);
            }
            i0Var.s(true);
            i0Var.s(true);
        } else {
            yVar2 = yVar;
            i4 = 2;
            i0Var.c0();
        }
        y1 y1VarW3 = i0Var.w();
        if (y1VarW3 != null) {
            y1VarW3.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i9 = i4;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i9) {
                        case 0:
                            h0.V(k1Var, yVar2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        case 1:
                            h0.V(k1Var, yVar2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            h0.V(k1Var, yVar2, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void W(final String str, final boolean z2, final Function0 function0, androidx.compose.runtime.m mVar, final int i2) {
        String strA;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-791456264);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.h(z2) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (!i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.c0();
        } else {
            if (StringsKt.T(str)) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i4 = 0;
                    y1VarW.f6839d = new Function2(str, z2, function0, i2, i4) { // from class: in.swiggy.android.widget.menu.header.compose.j

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f75470a;
                        public final /* synthetic */ String b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ boolean f75471c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ Function0 f75472d;

                        {
                            this.f75470a = i4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = this.f75470a;
                            Function0 function1 = this.f75472d;
                            boolean z3 = this.f75471c;
                            String str2 = this.b;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    h0.W(str2, z3, function1, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    h0.W(str2, z3, function1, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            float f2 = u;
            int iS = dVar.S(f2);
            String strD0 = d0(iS, iS, str);
            if (z2) {
                i0Var.j0(1097265319);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, k0.menu_header_social_marker_info_content_description);
                i0Var.s(false);
            } else {
                i0Var.j0(1097367278);
                i0Var.s(false);
                strA = null;
            }
            androidx.compose.ui.q qVarE = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = n2.o(qVarE, f2);
            if (z2) {
                qVarE = in.swiggy.android.widget.compose.kit.e.e(qVarE, new androidx.compose.ui.semantics.k(0), function0);
            }
            coil.compose.l.a(strD0, strA, qVarO.then(qVarE), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572864, 952);
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i5 = 1;
            y1VarW2.f6839d = new Function2(str, z2, function0, i2, i5) { // from class: in.swiggy.android.widget.menu.header.compose.j

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f75470a;
                public final /* synthetic */ String b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f75471c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function0 f75472d;

                {
                    this.f75470a = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f75470a;
                    Function0 function1 = this.f75472d;
                    boolean z3 = this.f75471c;
                    String str2 = this.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            h0.W(str2, z3, function1, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            h0.W(str2, z3, function1, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void X(String str, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        y1 y1VarW;
        in.swiggy.android.composer.feature.appUpdate.a aVar;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(265199489);
        int i3 = (i0Var2.g(str) ? 32 : 16) | i2;
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            if (StringsKt.T(str)) {
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                } else {
                    aVar = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 26);
                }
            } else {
                com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(c0((Context) i0Var2.k(AndroidCompositionLocals_androidKt.b), str)), null, i0Var2, 0, 62);
                com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var2, 958);
                com.airbnb.lottie.j value = lVarG.getValue();
                androidx.compose.ui.q qVarB = androidx.compose.foundation.layout.w.f3660a.b(androidx.compose.ui.n.b);
                Object objU = i0Var2.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = new in.swiggy.android.widget.meals.compose.factory.f(15);
                    i0Var2.t0(objU);
                }
                androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarB, (Function1) objU);
                boolean zG = i0Var2.g(fVarA);
                Object objU2 = i0Var2.U();
                if (zG || objU2 == w0Var) {
                    objU2 = new in.swiggy.address.ui.editaddressV2.a(fVarA, 16);
                    i0Var2.t0(objU2);
                }
                i0Var = i0Var2;
                com.airbnb.lottie.compose.c.c(value, (Function0) objU2, qVarA, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7679a, false, false, null, null, false, i0Var, 0, 48, 129016);
            }
            y1VarW.f6839d = aVar;
        }
        i0Var = i0Var2;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            aVar = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 27);
            y1VarW.f6839d = aVar;
        }
    }

    public static final void Y(in.swiggy.android.widget.menu.header.compose.kit.g gVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1039310415);
        int i4 = (i0Var.g(gVar) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b), 16.0f, 12.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            j(i0Var, 0);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            i0Var.j0(-610914713);
            Iterator it = gVar.f75522a.iterator();
            while (it.hasNext()) {
                h(context, (in.swiggy.android.widget.menu.header.compose.kit.f) it.next(), i0Var, 0);
            }
            i3 = 0;
            a1.x(i0Var, false, true, true);
        } else {
            i3 = 0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i(gVar, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x008e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00be  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:68:0x0115  */
    /* JADX WARN: Code duplicated, block: B:69:0x0119  */
    /* JADX WARN: Code duplicated, block: B:72:0x0143  */
    /* JADX WARN: Code duplicated, block: B:75:0x0151  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void Z(final String str, final Function0 function0, androidx.compose.ui.q qVar, float f2, androidx.compose.ui.g gVar, String str2, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        androidx.compose.ui.q qVar2;
        int i4;
        float f3;
        int i5;
        String str3;
        int i6;
        int i7;
        boolean z2;
        final androidx.compose.ui.g gVar2;
        final androidx.compose.ui.q qVar3;
        final float f4;
        final String str4;
        y1 y1VarW;
        View view;
        boolean z3;
        Object objU;
        boolean z4;
        boolean z5;
        Object objU2;
        Function0 function1;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(465418106);
        int i8 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        int i9 = i3 & 4;
        if (i9 != 0) {
            i4 = i8 | 384;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i4 = i8 | (i0Var.g(qVar2) ? 256 : 128);
        }
        int i10 = i3 & 8;
        if (i10 == 0) {
            if ((i2 & 3072) == 0) {
                f3 = f2;
                i4 |= i0Var.d(f3) ? Barcode.FORMAT_PDF417 : 1024;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                i7 = i4 | 196608;
                str3 = str2;
            } else {
                str3 = str2;
                if (i0Var.g(str3)) {
                    i6 = 131072;
                } else {
                    i6 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i7 = i4 | i6;
            }
            if ((599187 & i7) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var.Z(i7 & 1, z2)) {
                if (i9 != 0) {
                    qVar2 = androidx.compose.ui.n.b;
                }
                if (i10 != 0) {
                    f3 = 28.0f;
                }
                if (i5 != 0) {
                    str3 = null;
                }
                view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.g(n2.s(qVar2, f3), 36.0f), androidx.compose.foundation.shape.g.f4514a);
                if ((i7 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objU = i0Var.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (z3 || objU == w0Var) {
                    objU = new p(str, 3);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarA, false, (Function1) objU);
                boolean zI = i0Var.i(view);
                if ((i7 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | zI;
                objU2 = i0Var.U();
                if (z5 || objU2 == w0Var) {
                    objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(21, view, function0);
                    i0Var.t0(objU2);
                }
                androidx.compose.ui.q qVarF = in.swiggy.android.widget.compose.kit.e.f(qVarB, null, str3, (Function0) objU2);
                gVar2 = gVar;
                z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarF);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                defpackage.w.B(6, fVar, i0Var, true);
            } else {
                gVar2 = gVar;
                i0Var.c0();
            }
            qVar3 = qVar2;
            f4 = f3;
            str4 = str3;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.x
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        h0.Z(str, function0, qVar3, f4, gVar2, str4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 3072;
        f3 = f2;
        i5 = i3 & 32;
        if (i5 != 0) {
            i7 = i4 | 196608;
            str3 = str2;
        } else {
            str3 = str2;
            if (i0Var.g(str3)) {
                i6 = 131072;
            } else {
                i6 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i7 = i4 | i6;
        }
        if ((599187 & i7) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var.Z(i7 & 1, z2)) {
            if (i9 != 0) {
                qVar2 = androidx.compose.ui.n.b;
            }
            if (i10 != 0) {
                f3 = 28.0f;
            }
            if (i5 != 0) {
                str3 = null;
            }
            view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.n.a(n2.g(n2.s(qVar2, f3), 36.0f), androidx.compose.foundation.shape.g.f4514a);
            if ((i7 & 14) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            objU = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (z3) {
                objU = new p(str, 3);
                i0Var.t0(objU);
            } else {
                objU = new p(str, 3);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarA2, false, (Function1) objU);
            boolean zI2 = i0Var.i(view);
            if ((i7 & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | zI2;
            objU2 = i0Var.U();
            if (z5) {
                objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(21, view, function0);
                i0Var.t0(objU2);
            } else {
                objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(21, view, function0);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarF2 = in.swiggy.android.widget.compose.kit.e.f(qVarB2, null, str3, (Function0) objU2);
            gVar2 = gVar;
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarF2);
            androidx.compose.ui.node.g.N0.getClass();
            function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            defpackage.w.B(6, fVar, i0Var, true);
        } else {
            gVar2 = gVar;
            i0Var.c0();
        }
        qVar3 = qVar2;
        f4 = f3;
        str4 = str3;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    h0.Z(str, function0, qVar3, f4, gVar2, str4, fVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void a(in.swiggy.android.widget.menu.header.compose.kit.f0 f0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.widget.menu.header.compose.kit.f0 f0Var2;
        int i4;
        int i5;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1060245020);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(f0Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        int i6 = i3;
        if (i0Var.Z(i6 & 1, (i6 & 19) != 18)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(n2.e(nVar, 1.0f), com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.5f, com.google.android.gms.dynamite.f.b0(i0Var).Q0(), 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.google.android.gms.dynamite.f.b0(i0Var).Q0(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar, 1.0f), 16.0f, 10.0f, 12.0f, 10.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            String str = f0Var.f75520a;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            TextColor textColor = TextColor.COLOR_RAIN;
            com.facebook.internal.x.g(str, textStyleV2, textColor, new r1(1.0f, true), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            i0Var = i0Var;
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, k0.menu_header_group_order_invite);
            int i7 = j0.ic_menu_header_group_order;
            androidx.compose.ui.graphics.a0 a0Var = new androidx.compose.ui.graphics.a0(com.google.android.gms.dynamite.f.b0(i0Var).o0());
            long jQ0 = com.google.android.gms.dynamite.f.b0(i0Var).Q0();
            int i8 = i6 & 112;
            boolean zI = i0Var.i(view) | (i8 == 32);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new in.swiggy.android.widget.grid.restaurant.collection.item.compose.a(view, yVar, 1);
                i0Var.t0(objU);
            }
            o(strA, i7, a0Var, jQ0, textColor, (Function0) objU, i0Var, 24576, 0);
            n1.a(i0Var, n2.s(nVar, 4.0f));
            if (f0Var.b) {
                i0Var.j0(1815102961);
                boolean zI2 = i0Var.i(view) | (i8 == 32);
                Object objU2 = i0Var.U();
                if (zI2 || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.grid.restaurant.collection.item.compose.a(view, yVar, 2);
                    i0Var.t0(objU2);
                }
                n((Function0) objU2, i0Var, 0);
                i0Var.s(false);
                f0Var2 = f0Var;
                i5 = 0;
                i4 = 3;
            } else {
                i0Var.j0(1815390827);
                String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, k0.menu_header_group_order_leave);
                int i9 = j0.ic_menu_header_group_order_leave;
                long jR0 = com.google.android.gms.dynamite.f.b0(i0Var).r0();
                TextColor textColor2 = TextColor.COLOR_NEGATIVE;
                boolean zI3 = (i8 == 32) | i0Var.i(view);
                Object objU3 = i0Var.U();
                if (zI3 || objU3 == w0Var) {
                    i4 = 3;
                    objU3 = new in.swiggy.android.widget.grid.restaurant.collection.item.compose.a(view, yVar, 3);
                    i0Var.t0(objU3);
                } else {
                    i4 = 3;
                }
                f0Var2 = f0Var;
                i5 = 0;
                o(strA2, i9, null, jR0, textColor2, (Function0) objU3, i0Var, 24576, 4);
                i0Var.s(false);
            }
            i0Var.s(true);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.g(n2.e(nVar, 1.0f), 1.0f), androidx.compose.ui.graphics.a0.c(0.1f, com.google.android.gms.dynamite.f.b0(i0Var).o0(), 14), androidx.compose.ui.graphics.i0.b), i0Var, i5);
            i0Var.s(true);
        } else {
            f0Var2 = f0Var;
            i4 = 3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(f0Var2, yVar, i2, i4);
        }
    }

    public static final void a0(l1 l1Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.e eVar;
        Function2 function2;
        Function1 function1;
        Function2 function3;
        int i3;
        androidx.compose.runtime.i0 i0Var;
        Function0 function0;
        boolean z2;
        l1 l1Var2 = l1Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-824585445);
        int i4 = i2 | (i0Var2.g(l1Var2) ? 4 : 2);
        if (i0Var2.Z(i4 & 1, (i4 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            boolean z3 = (i4 & 14) == 4;
            Object objU = i0Var2.U();
            if (z3 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new a0(l1Var2, 0);
                i0Var2.t0(objU);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarO, (Function1) objU);
            androidx.compose.ui.e eVar2 = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar2, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function9);
            androidx.compose.ui.q qVarG = n2.g(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), 1.0f);
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, wVar.w1(), androidx.compose.ui.graphics.i0.b), i0Var2, 0);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function5);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var2, function7, i0Var2, function8);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function9);
            if (StringsKt.T(l1Var2.f75567a)) {
                eVar = eVar2;
                function2 = function6;
                function1 = function8;
                function3 = function5;
                i3 = 0;
                i0Var = i0Var2;
                function0 = function4;
                i0Var.j0(1353887713);
                i0Var.s(false);
            } else {
                i0Var2.j0(1455928398);
                int iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(20.0f);
                eVar = eVar2;
                function3 = function5;
                function2 = function6;
                function1 = function8;
                i0Var = i0Var2;
                function0 = function4;
                coil.compose.l.a(d0(iS, iS, l1Var2.f75567a), null, n2.o(nVar, 20.0f), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1573296, 952);
                i3 = 0;
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 8.0f, i0Var, false);
            }
            r1 r1Var = new r1(1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, i3);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, r1Var);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function2);
            androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
            l1Var2 = l1Var;
            i0Var2 = i0Var;
            com.facebook.internal.x.g(l1Var2.b, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8104);
            if (StringsKt.T(l1Var2.f75568c)) {
                z2 = false;
                i0Var2.j0(-1830540361);
            } else {
                x0.D(i0Var2, -1727508296, nVar, 4.0f, i0Var2);
                com.facebook.internal.x.g(l1Var2.f75568c, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 2, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8104);
                z2 = false;
            }
            i0Var2.s(z2);
            a1.x(i0Var2, true, true, true);
        } else {
            i0Var2.c0();
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.j0(l1Var2, i2, 11);
        }
    }

    public static final void b(final List list, final boolean z2, final boolean z3, final Function0 function0, androidx.compose.runtime.m mVar, final int i2) {
        Function0 function1;
        y1 y1VarW;
        Function2 function2;
        int i3;
        float f2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1961526728);
        int i4 = 2;
        int i5 = i2 | (i0Var.i(list) ? 4 : 2) | (i0Var.h(z2) ? 32 : 16) | (i0Var.h(z3) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i5 & 1, (i5 & 1171) != 1170)) {
            if (!list.isEmpty() || z3) {
                function1 = function0;
                Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                char c2 = 0;
                androidx.compose.ui.q qVarE = in.swiggy.android.widget.compose.kit.e.e(n2.e(nVar, 1.0f), new androidx.compose.ui.semantics.k(0), function1);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 54);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function3 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function3);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                int i6 = 154365166;
                if (z2) {
                    i0Var.j0(273784544);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        in.swiggy.android.widget.menu.header.compose.kit.e eVar = (in.swiggy.android.widget.menu.header.compose.kit.e) it.next();
                        int i7 = g0.f75450d[eVar.f75504c.ordinal()];
                        if (i7 == 1) {
                            f2 = f75458c;
                        } else {
                            if (i7 != i4) {
                                androidx.work.impl.model.p.j();
                                return;
                            }
                            f2 = f75459d;
                        }
                        coil.compose.l.a(c0(context, eVar.f75503a), eVar.b, androidx.compose.foundation.layout.k.o(n2.g(nVar, f2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f75460e, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572864, 952);
                        i6 = i6;
                        c2 = 0;
                        i4 = 2;
                    }
                    i3 = i6;
                } else {
                    i3 = 154365166;
                    i0Var.j0(154365166);
                }
                i0Var.s(false);
                n1.a(i0Var, new r1(1.0f, true));
                if (z3) {
                    i0Var.j0(274710452);
                    B(MenuHeaderBadgePosition.TOP_RIGHT_CORNER, null, i0Var, 6);
                } else {
                    i0Var.j0(i3);
                }
                i0Var.s(false);
                i0Var.s(true);
            } else {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i8 = 0;
                function2 = new Function2(list, z2, z3, function0, i2, i8) { // from class: in.swiggy.android.widget.menu.header.compose.e

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f75397a;
                    public final /* synthetic */ List b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ boolean f75398c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ boolean f75399d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ Function0 f75400e;

                    {
                        this.f75397a = i8;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.f75397a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(1);
                                h0.b(this.b, this.f75398c, this.f75399d, this.f75400e, (androidx.compose.runtime.m) obj, iT);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iT2 = androidx.compose.runtime.j.t(1);
                                h0.b(this.b, this.f75398c, this.f75399d, this.f75400e, (androidx.compose.runtime.m) obj, iT2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        function1 = function0;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i9 = 1;
            final Function0 function4 = function1;
            function2 = new Function2(list, z2, z3, function4, i2, i9) { // from class: in.swiggy.android.widget.menu.header.compose.e

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f75397a;
                public final /* synthetic */ List b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f75398c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f75399d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f75400e;

                {
                    this.f75397a = i9;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f75397a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(1);
                            h0.b(this.b, this.f75398c, this.f75399d, this.f75400e, (androidx.compose.runtime.m) obj, iT);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(1);
                            h0.b(this.b, this.f75398c, this.f75399d, this.f75400e, (androidx.compose.runtime.m) obj, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final androidx.compose.ui.q b0(boolean z2, androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.j0(363345981);
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        if (!z2) {
            i0Var.s(false);
            return nVar;
        }
        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(j0.ic_menu_header_white_arc, i0Var, 0);
        i0Var.j0(468356887);
        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
        i0Var.s(false);
        androidx.compose.ui.graphics.q qVar = new androidx.compose.ui.graphics.q(wVar.Q1(), 5);
        boolean zI = i0Var.i(cVarA0) | i0Var.g(qVar);
        Object objU = i0Var.U();
        if (zI || objU == androidx.compose.runtime.l.f6605a) {
            objU = new in.swiggy.android.widget.animated.carousel.compose.factory.a(18, cVarA0, qVar);
            i0Var.t0(objU);
        }
        androidx.compose.ui.q qVarB = androidx.compose.ui.draw.h.b(nVar, (Function1) objU);
        i0Var.s(false);
        return qVarB;
    }

    public static final void c(String str, boolean z2, Function0 function0, Function0 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(513878157);
        int i3 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.h(z2) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128) | (i0Var2.i(function1) ? 2048 : 1024) | (i0Var2.g(qVar) ? 16384 : 8192);
        if (i0Var2.Z(i3 & 1, (i3 & 9363) != 9362)) {
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var2.t0(objU);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zI = ((i3 & 112) == 32) | i0Var2.i(bVar) | ((i3 & 7168) == 2048);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new MenuHeaderRendererKt$BrandPagesAffordance$1$1(z2, bVar, function1, null);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var2, boolValueOf, (Function2) objU2);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.e(n2.e(qVar, 1.0f), new androidx.compose.ui.semantics.k(0), function0), 32.0f, 16.0f, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function7);
            com.facebook.internal.x.g(str, TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 2, null, 2, false, null, false, null, null, null, i0Var2, (i3 & 14) | 1597872, 0, 8104);
            i0Var = i0Var2;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), ((Number) bVar.d()).floatValue() + 48.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.b, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            if (z2) {
                i0Var.j0(1067103145);
                d(i0Var, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(1067160185);
                e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6, 2, i0Var, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                i0Var.s(false);
            }
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.filter.badge.compose.f(str, z2, function0, function1, qVar, i2, 1);
        }
    }

    public static final String c0(Context context, String str) {
        BusinessLine businessLine = BusinessLine.Food;
        context.getClass();
        str.getClass();
        businessLine.getClass();
        return kotlin.text.x.x(str, "http", false) ? str : in.swiggy.android.commons.utils.imageutil.g.j(context, str, -1, -1, false, false, false, businessLine, false, false, 1536);
    }

    public static final void d(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(131590270);
        if (i0Var2.Z(i2 & 1, i2 != 0)) {
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/drag_finger.lottie"), null, i0Var2, 6, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), true, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, i0Var2, 956);
            com.airbnb.lottie.j value = lVarG.getValue();
            androidx.compose.ui.q qVarO = n2.o(androidx.compose.ui.n.b, 80.0f);
            boolean zG = i0Var2.g(fVarA);
            Object objU = i0Var2.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.address.ui.editaddressV2.a(fVarA, 15);
                i0Var2.t0(objU);
            }
            i0Var = i0Var2;
            com.airbnb.lottie.compose.c.c(value, (Function0) objU, qVarO, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.b, false, false, null, null, false, i0Var, 384, 48, 129016);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.a(i2, 8);
        }
    }

    public static final String d0(int i2, int i3, String str) {
        return in.swiggy.android.widget.compose.kit.r.a(i2, i3, 232, null, str, false, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    public static final void e(float f2, int i2, int i3, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        int i4;
        float f3;
        boolean z2;
        androidx.compose.runtime.i0 i0Var;
        float f4;
        y1 y1VarW;
        float f5;
        com.airbnb.lottie.compose.f fVarA;
        boolean zG;
        Object objU;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-404372845);
        if ((i2 & 6) == 0) {
            i4 = i2 | (i0Var2.g(qVar) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 == 0) {
            if ((i2 & 48) == 0) {
                f3 = f2;
                i4 |= i0Var2.d(f3) ? 32 : 16;
            }
            if ((i4 & 19) != 18) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var2.Z(i4 & 1, z2)) {
                if (i5 != 0) {
                    f5 = 32.0f;
                } else {
                    f5 = f3;
                }
                com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/pull_down_arrow.lottie"), null, i0Var2, 6, 62);
                fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), true, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var2, 956);
                com.airbnb.lottie.j value = lVarG.getValue();
                androidx.compose.ui.q qVarO = n2.o(qVar, f5);
                zG = i0Var2.g(fVarA);
                objU = i0Var2.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.address.ui.editaddressV2.a(fVarA, 21);
                    i0Var2.t0(objU);
                }
                i0Var = i0Var2;
                com.airbnb.lottie.compose.c.c(value, (Function0) objU, qVarO, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.b, false, false, null, null, false, i0Var, 0, 48, 129016);
                f4 = f5;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                f4 = f3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new d0(qVar, f4, i2, i3, 0);
            }
        }
        i4 |= 48;
        f3 = f2;
        if ((i4 & 19) != 18) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var2.Z(i4 & 1, z2)) {
            if (i5 != 0) {
                f5 = 32.0f;
            } else {
                f5 = f3;
            }
            com.airbnb.lottie.compose.l lVarG2 = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/pull_down_arrow.lottie"), null, i0Var2, 6, 62);
            fVarA = com.airbnb.lottie.compose.b.a(lVarG2.getValue(), true, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var2, 956);
            com.airbnb.lottie.j value2 = lVarG2.getValue();
            androidx.compose.ui.q qVarO2 = n2.o(qVar, f5);
            zG = i0Var2.g(fVarA);
            objU = i0Var2.U();
            if (zG) {
                objU = new in.swiggy.address.ui.editaddressV2.a(fVarA, 21);
                i0Var2.t0(objU);
            } else {
                objU = new in.swiggy.address.ui.editaddressV2.a(fVarA, 21);
                i0Var2.t0(objU);
            }
            i0Var = i0Var2;
            com.airbnb.lottie.compose.c.c(value2, (Function0) objU, qVarO2, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.b, false, false, null, null, false, i0Var, 0, 48, 129016);
            f4 = f5;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            f4 = f3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d0(qVar, f4, i2, i3, 0);
        }
    }

    public static final int e0(String str) {
        Float fG = kotlin.text.w.g(str);
        float fFloatValue = fG != null ? fG.floatValue() : -1.0f;
        if (fFloatValue == -1.0f) {
            return StringsKt.K(str, "NEW", false) ? in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4 : in.swiggy.dls.componentkit.d.dls_ck_dish_rating_fallback_color;
        }
        int i2 = in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_0_3;
        if (3.0f > fFloatValue || fFloatValue >= 4.0f) {
            return fFloatValue >= 4.0f ? in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_4_5 : i2;
        }
        return in.swiggy.dls.componentkit.d.dls_ck_dish_rating_text_color_3_4;
    }

    public static final void f(in.swiggy.android.widget.menu.header.compose.kit.g gVar, androidx.compose.runtime.m mVar, int i2) {
        y1 y1VarW;
        i iVar;
        String str = gVar.b;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(267473754);
        int i3 = (i0Var.g(gVar) ? 32 : 16) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            if (StringsKt.T(str)) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    iVar = new i(gVar, i2, 1);
                }
            } else {
                coil.compose.l.a(c0((Context) i0Var.k(AndroidCompositionLocals_androidKt.b), str), null, n2.j(n2.n(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6886i), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, O, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), M), N), null, null, androidx.compose.ui.layout.o.f7684g, null, i0Var, 1572912, 952);
            }
            y1VarW.f6839d = iVar;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            iVar = new i(gVar, i2, 2);
            y1VarW.f6839d = iVar;
        }
    }

    public static final m0 f0(List list, MenuHeaderGradientDirection menuHeaderGradientDirection, List list2) {
        List list3 = list2.size() == list.size() ? list2 : null;
        if (list3 != null) {
            List list4 = list3;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list4, 10));
            int i2 = 0;
            for (Object obj : list4) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                arrayList.add(new Pair(Float.valueOf(((Number) obj).floatValue()), list.get(i2)));
                i2 = i3;
            }
            Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
            if (pairArr != null) {
                switch (g0.f75454h[menuHeaderGradientDirection.ordinal()]) {
                    case 1:
                        return com.moengage.pushbase.a.X((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                    case 2:
                        Pair[] pairArrH0 = h0(pairArr);
                        return com.moengage.pushbase.a.X((Pair[]) Arrays.copyOf(pairArrH0, pairArrH0.length));
                    case 3:
                        return com.moengage.pushbase.a.A((Pair[]) Arrays.copyOf(pairArr, pairArr.length), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    case 4:
                        Pair[] pairArrH1 = h0(pairArr);
                        return com.moengage.pushbase.a.A((Pair[]) Arrays.copyOf(pairArrH1, pairArrH1.length), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    case 5:
                        return com.moengage.pushbase.a.G((Pair[]) Arrays.copyOf(pairArr, pairArr.length), 0L, 0L, 14);
                    case 6:
                        Pair[] pairArrH2 = h0(pairArr);
                        return com.moengage.pushbase.a.G((Pair[]) Arrays.copyOf(pairArrH2, pairArrH2.length), 0L, 0L, 14);
                    case 7:
                        return com.moengage.pushbase.a.G((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), 8);
                    case 8:
                        Pair[] pairArrH3 = h0(pairArr);
                        return com.moengage.pushbase.a.G((Pair[]) Arrays.copyOf(pairArrH3, pairArrH3.length), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), 8);
                    default:
                        androidx.work.impl.model.p.j();
                        return null;
                }
            }
        }
        switch (g0.f75454h[menuHeaderGradientDirection.ordinal()]) {
            case 1:
                return com.moengage.pushbase.a.W(list, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            case 2:
                return com.moengage.pushbase.a.W(CollectionsKt.n0(list), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            case 3:
                return com.moengage.pushbase.a.z(list, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            case 4:
                return com.moengage.pushbase.a.z(CollectionsKt.n0(list), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            case 5:
                return new m0(0, 0L, 9187343241974906880L, null, list);
            case 6:
                return new m0(0, 0L, 9187343241974906880L, null, CollectionsKt.n0(list));
            case 7:
                return new m0(0, (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), null, list);
            case 8:
                return new m0(0, (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), null, CollectionsKt.n0(list));
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
    }

    public static final void g(in.swiggy.android.widget.menu.header.compose.kit.g gVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1559055194);
        int i3 = (i0Var.g(gVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            float f2 = StringsKt.T(gVar.b) ? J : I;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.e(nVar, 1.0f), G);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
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
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(n2.e(nVar, 1.0f), androidx.compose.ui.b.f6882e), H, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            i0Var.j0(-1907261288);
            Iterator it = gVar.f75522a.iterator();
            while (it.hasNext()) {
                h(context, (in.swiggy.android.widget.menu.header.compose.kit.f) it.next(), i0Var, 0);
            }
            a1.x(i0Var, false, true, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i(gVar, i2, 3);
        }
    }

    public static final float g0(m1 m1Var) {
        if (m1Var.N) {
            return 40.0f;
        }
        in.swiggy.android.widget.menu.header.compose.kit.h1 h1Var = m1Var.f75575f;
        if (h1Var == null) {
            return 12.0f;
        }
        if (!h1Var.f75536h) {
            h1Var = null;
        }
        if (h1Var == null) {
            return 12.0f;
        }
        String str = h1Var.f75530a;
        boolean z2 = h1Var.f75539k;
        if (z2 && !StringsKt.T(str)) {
            return 54.0f;
        }
        if (z2) {
            return 46.0f;
        }
        return !StringsKt.T(str) ? 48.0f : 40.0f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:349:0x0568  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c9  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v3 int, still in use, count: 4, list:
  (r6v3 int) from 0x0071: SWITCH (r6v3 int)
 case -1389883399: goto B:91:0x0185
 case -1389883398: goto B:87:0x0173
 case -1389883397: goto B:83:0x0161
 case -1389883396: goto B:79:0x014f
 case -1389883395: goto B:75:0x013d
 default: goto B:28:0x0074 A[RegionRef:SW:27]
  (r6v3 int) from 0x0074: SWITCH (r6v3 int)
 case -1031179656: goto B:71:0x012b
 case -1031179655: goto B:67:0x0119
 case -1031179654: goto B:63:0x0107
 case -1031179653: goto B:59:0x00f5
 default: goto B:29:0x0077 A[RegionRef:SW:28]
  (r6v3 int) from 0x0077: SWITCH (r6v3 int)
 case -634748624: goto B:55:0x00e3
 case -634748623: goto B:51:0x00d1
 default: goto B:30:0x007a A[RegionRef:SW:29]
  (r6v3 int) from 0x007a: SWITCH (r6v3 int)
 case 281771298: goto B:47:0x00bf
 case 281771299: goto B:44:0x00b5
 case 281771300: goto B:40:0x00a3
 case 281771301: goto B:36:0x0091
 case 281771302: goto B:32:0x007f
 default: goto B:349:0x0568 A[RegionRef:SW:30]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void h(final Context context, final in.swiggy.android.widget.menu.header.compose.kit.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        final Context context2;
        TextStyleV2 textStyleV2I0;
        androidx.compose.ui.text.style.k kVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1233283264);
        int i3 = (i0Var.i(context) ? 4 : 2) | i2 | (i0Var.g(fVar) ? 32 : 16);
        final int i4 = 1;
        final int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            MenuHeaderChinTokenType menuHeaderChinTokenType = fVar.b;
            String str = fVar.f75516a;
            int i6 = g0.f75453g[menuHeaderChinTokenType.ordinal()];
            if (i6 == 1) {
                i0Var.j0(-1591307475);
                if (StringsKt.T(str)) {
                    i0Var.s(false);
                    y1 y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2(context, fVar, i2, i5) { // from class: in.swiggy.android.widget.menu.header.compose.c0

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final /* synthetic */ int f75388a;
                            public final /* synthetic */ Context b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final /* synthetic */ in.swiggy.android.widget.menu.header.compose.kit.f f75389c;

                            {
                                this.f75388a = i5;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i7 = this.f75388a;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                ((Integer) obj2).getClass();
                                switch (i7) {
                                    case 0:
                                        h0.h(this.b, this.f75389c, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                    case 1:
                                        h0.h(this.b, this.f75389c, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                    default:
                                        h0.h(this.b, this.f75389c, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        return;
                    }
                    return;
                }
                context2 = context;
                coil.compose.l.a(c0(context2, str), null, n2.g(n2.s(androidx.compose.ui.n.b, K), L), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1573296, 952);
                i0Var.s(false);
            } else {
                if (i6 != 2) {
                    throw defpackage.w.y(225761072, i0Var, false);
                }
                i0Var.j0(-1590699596);
                if (StringsKt.T(str)) {
                    i0Var.s(false);
                    y1 y1VarW2 = i0Var.w();
                    if (y1VarW2 != null) {
                        y1VarW2.f6839d = new Function2(context, fVar, i2, i4) { // from class: in.swiggy.android.widget.menu.header.compose.c0

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final /* synthetic */ int f75388a;
                            public final /* synthetic */ Context b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final /* synthetic */ in.swiggy.android.widget.menu.header.compose.kit.f f75389c;

                            {
                                this.f75388a = i4;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i7 = this.f75388a;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                ((Integer) obj2).getClass();
                                switch (i7) {
                                    case 0:
                                        h0.h(this.b, this.f75389c, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                    case 1:
                                        h0.h(this.b, this.f75389c, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                    default:
                                        h0.h(this.b, this.f75389c, mVar2, androidx.compose.runtime.j.t(1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        return;
                    }
                    return;
                }
                String str2 = fVar.f75516a;
                String str3 = fVar.f75518d;
                switch (str3) {
                    case "V2CaptionNeutralBlack":
                        textStyleV2I0 = TextStyleV2.CAPTION_NEUTRAL_BLACK;
                        break;
                    case "V2OverlineNeutralBlack":
                        textStyleV2I0 = TextStyleV2.OVERLINE_NEUTRAL_BLACK;
                        break;
                    case "V2Body1NeutralBlack":
                        textStyleV2I0 = TextStyleV2.BODY1_NEUTRAL_BLACK;
                        break;
                    case "V2CaptionNeutralBold":
                        textStyleV2I0 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                        break;
                    case "DlsHeader5Black":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.HEADER5_BLACK);
                        break;
                    case "V2HeroNeutralBlack":
                        textStyleV2I0 = TextStyleV2.HERO_NEUTRAL_BLACK;
                        break;
                    case "DlsBody3Regular":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BODY3_REGULAR);
                        break;
                    case "V2OverlineNeutralBold":
                        textStyleV2I0 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                        break;
                    case "V2Subheading2NeutralMedium":
                        textStyleV2I0 = TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM;
                        break;
                    case "V2Body2NeutralRegular":
                        textStyleV2I0 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                        break;
                    case "V2Subheading2NeutralBlack":
                        textStyleV2I0 = TextStyleV2.SUBHEADING2_NEUTRAL_BLACK;
                        break;
                    case "DlsSubHeader1Bold":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.SUBHEADER1_BOLD);
                        break;
                    case "DlsDiscountInactive":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_INACTIVE);
                        break;
                    case "V2Subheading1NeutralBlack":
                        textStyleV2I0 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
                        break;
                    case "V2OverlineTightBoldNeutral":
                        textStyleV2I0 = TextStyleV2.OVERLINE_TIGHT_NEUTRAL_BOLD;
                        break;
                    case "V2HeaderH2BiggerBlack":
                        textStyleV2I0 = TextStyleV2.HEADER_H2_BIGGER;
                        break;
                    case "V2Subheading1NeutralMedium":
                        textStyleV2I0 = TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM;
                        break;
                    case "DlsSubHeader1Regular":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.SUBHEADER1_REGULAR);
                        break;
                    case "DlsBody1Regular":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BODY1_REGULAR);
                        break;
                    case "V2HeaderH3BiggerBlack":
                        textStyleV2I0 = TextStyleV2.HEADER_H3_BIGGER;
                        break;
                    case "V2OverlineSmallNeutralBoldSpaced":
                        textStyleV2I0 = TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD_SPACED;
                        break;
                    case "V2HeroNeutralBold":
                        textStyleV2I0 = TextStyleV2.HERO_NEUTRAL_BOLD;
                        break;
                    case "V2HeaderH4BiggerBlack":
                        textStyleV2I0 = TextStyleV2.HEADER_H4_BIGGER;
                        break;
                    case "V2Body3NeutralMedium":
                        textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                        break;
                    case "V2CaptionNeutralMedium":
                        textStyleV2I0 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                        break;
                    case "DlsCaptiontext":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.CAPTION_TEXT);
                        break;
                    case "V2Body2NeutralMedium":
                        textStyleV2I0 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                        break;
                    case "DlsBody1Medium":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BODY1_MEDIUM);
                        break;
                    case "DlsHeader3Medium":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.HEADER3_MEDIUM);
                        break;
                    case "V2OverlineSmallNeutralMedium":
                        textStyleV2I0 = TextStyleV2.OVERLINE_SMALL_NEUTRAL_MEDIUM;
                        break;
                    case "V2Body3NeutralRegular":
                        textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                        break;
                    case "V2OverlineSmallNeutralBlack":
                        textStyleV2I0 = TextStyleV2.OVERLINE_SMALL_NEUTRAL_BLACK;
                        break;
                    case "V2OverlineSmallNeutralBold":
                        textStyleV2I0 = TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD;
                        break;
                    case "V2Header2NeutralBlack":
                        textStyleV2I0 = TextStyleV2.HEADER2_NEUTRAL_BLACK;
                        break;
                    case "DlsTagtext":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.TAG_TEXT);
                        break;
                    case "DlsDiscountSubtext":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_SUBTEXT);
                        break;
                    case "V2Body1NeutralMedium":
                        textStyleV2I0 = TextStyleV2.BODY1_NEUTRAL_MEDIUM;
                        break;
                    case "V2Body1NeutralBold":
                        textStyleV2I0 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                        break;
                    case "DlsDiscountOneTitleLarge":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_ONE_TITLE_LARGE);
                        break;
                    case "DlsDiscountOneTitleSmall":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_ONE_TITLE_SMALL);
                        break;
                    case "V2Subheading2NeutralBold":
                        textStyleV2I0 = TextStyleV2.SUBHEADING2_NEUTRAL_BOLD;
                        break;
                    case "V2OverlineNeutralRegular":
                        textStyleV2I0 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                        break;
                    case "DlsDiscountOneSubtextLarge":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_ONE_SUBTEXT_LARGE);
                        break;
                    case "DlsDiscountOneSubtextSmall":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_ONE_SUBTEXT_SMALL);
                        break;
                    case "V2Body2NeutralBold":
                        textStyleV2I0 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                        break;
                    case "V2Header1NeutralBlack":
                        textStyleV2I0 = TextStyleV2.HEADER1_NEUTRAL_BLACK;
                        break;
                    case "V2Body3NeutralBold":
                        textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                        break;
                    case "V2OverlineNeutralBoldSpaced":
                        textStyleV2I0 = TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED;
                        break;
                    case "V2Header1NeutralBold":
                        textStyleV2I0 = TextStyleV2.HEADER1_NEUTRAL_BOLD;
                        break;
                    case "DlsBody2Medium":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BODY2_MEDIUM);
                        break;
                    case "DlsBody2Regular":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BODY2_REGULAR);
                        break;
                    case "V2Header2NeutralBold":
                        textStyleV2I0 = TextStyleV2.HEADER2_NEUTRAL_BOLD;
                        break;
                    case "DlsBody1Bold":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BODY1_BOLD);
                        break;
                    case "DlsBody2Bold":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BODY2_BOLD);
                        break;
                    case "DlsBody3Bold":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BODY3_BOLD);
                        break;
                    case "V2Body1NeutralRegular":
                        textStyleV2I0 = TextStyleV2.BODY1_NEUTRAL_REGULAR;
                        break;
                    case "DlsHeader3Regular":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.HEADER3_REGULAR);
                        break;
                    case "V2Body3NeutralBlack":
                        textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                        break;
                    case "DlsDiscountBody1":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_BODY1);
                        break;
                    case "V2OverlineSmallNeutralRegular":
                        textStyleV2I0 = TextStyleV2.OVERLINE_SMALL_NEUTRAL_REGULAR;
                        break;
                    case "DlsDiscountMain":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_MAIN);
                        break;
                    case "DlsBody3Medium":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BODY3_MEDIUM);
                        break;
                    case "DlsAC1":
                        textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.ALL_CAPS1);
                        break;
                    case "V2OverlineNeutralMedium":
                        textStyleV2I0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                        break;
                    default:
                        switch (str3) {
                            case -1389883399:
                                if (!str3.equals("DlsHeader1")) {
                                    textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                } else {
                                    textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.HEADER1);
                                }
                                break;
                            case -1389883398:
                                if (!str3.equals("DlsHeader2")) {
                                    textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                } else {
                                    textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.HEADER2);
                                }
                                break;
                            case -1389883397:
                                if (!str3.equals("DlsHeader3")) {
                                    textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                } else {
                                    textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.HEADER3);
                                }
                                break;
                            case -1389883396:
                                if (!str3.equals("DlsHeader4")) {
                                    textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                } else {
                                    textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.HEADER4);
                                }
                                break;
                            case -1389883395:
                                if (!str3.equals("DlsHeader5")) {
                                    textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                } else {
                                    textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.HEADER5);
                                }
                                break;
                            default:
                                switch (str3) {
                                    case -1031179656:
                                        if (!str3.equals("DlsDiscountHeader1")) {
                                            textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                        } else {
                                            textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_HEADER1);
                                        }
                                        break;
                                    case -1031179655:
                                        if (!str3.equals("DlsDiscountHeader2")) {
                                            textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                        } else {
                                            textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_HEADER2);
                                        }
                                        break;
                                    case -1031179654:
                                        if (!str3.equals("DlsDiscountHeader3")) {
                                            textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                        } else {
                                            textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_HEADER3);
                                        }
                                        break;
                                    case -1031179653:
                                        if (!str3.equals("DlsDiscountHeader4")) {
                                            textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                        } else {
                                            textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_HEADER4);
                                        }
                                        break;
                                    default:
                                        switch (str3) {
                                            case -634748624:
                                                if (!str3.equals("DlsDiscountSubHeader1")) {
                                                    textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                                } else {
                                                    textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_SUBHEADER1);
                                                }
                                                break;
                                            case -634748623:
                                                if (!str3.equals("DlsDiscountSubHeader2")) {
                                                    textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                                } else {
                                                    textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_SUBHEADER2);
                                                }
                                                break;
                                            default:
                                                switch (str3) {
                                                    case 281771298:
                                                        if (!str3.equals("DlsButtonBT1")) {
                                                            textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                                        } else {
                                                            textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BUTTON2);
                                                        }
                                                        break;
                                                    case 281771299:
                                                        if (!str3.equals("DlsButtonBT2")) {
                                                            textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                                        } else {
                                                            textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BUTTON2);
                                                        }
                                                        break;
                                                    case 281771300:
                                                        if (!str3.equals("DlsButtonBT3")) {
                                                            textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                                        } else {
                                                            textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BUTTON3);
                                                        }
                                                        break;
                                                    case 281771301:
                                                        if (!str3.equals("DlsButtonBT4")) {
                                                            textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                                        } else {
                                                            textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BUTTON4);
                                                        }
                                                        break;
                                                    case 281771302:
                                                        if (!str3.equals("DlsButtonBT5")) {
                                                            textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                                        } else {
                                                            textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.BUTTON5);
                                                        }
                                                        break;
                                                    default:
                                                        textStyleV2I0 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                }
                TextColor textColorJ0 = j0(fVar.f75517c, TextColor.COLOR_NEGATIVE_SUB);
                int i7 = g0.f75452f[fVar.f75519e.ordinal()];
                if (i7 == 1) {
                    kVar = androidx.compose.ui.text.style.k.b;
                } else if (i7 == 2) {
                    kVar = androidx.compose.ui.text.style.k.f8661d;
                } else {
                    if (i7 != 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    kVar = androidx.compose.ui.text.style.k.f8660c;
                }
                com.facebook.internal.x.g(str2, textStyleV2I0, textColorJ0, null, 1, null, 2, false, null, false, null, null, kVar, i0Var, 1597440, 0, 4008);
                i0Var = i0Var;
                i0Var.s(false);
                context2 = context;
            }
        } else {
            context2 = context;
            i0Var.c0();
        }
        y1 y1VarW3 = i0Var.w();
        if (y1VarW3 != null) {
            final int i8 = 2;
            y1VarW3.f6839d = new Function2(context2, fVar, i2, i8) { // from class: in.swiggy.android.widget.menu.header.compose.c0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f75388a;
                public final /* synthetic */ Context b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.menu.header.compose.kit.f f75389c;

                {
                    this.f75388a = i8;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i9 = this.f75388a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i9) {
                        case 0:
                            h0.h(this.b, this.f75389c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        case 1:
                            h0.h(this.b, this.f75389c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            h0.h(this.b, this.f75389c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final Pair[] h0(Pair[] pairArr) {
        int length = pairArr.length;
        Object[] objArr = pairArr;
        if (length != 0) {
            Object objNewInstance = Array.newInstance(Pair[].class.getComponentType(), pairArr.length);
            objNewInstance.getClass();
            Object[] objArr2 = (Object[]) objNewInstance;
            int length2 = pairArr.length - 1;
            if (length2 >= 0) {
                int i2 = 0;
                while (true) {
                    objArr2[length2 - i2] = pairArr[i2];
                    if (i2 == length2) {
                        break;
                    }
                    i2++;
                }
            }
            objArr = objArr2;
        }
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Pair pair = (Pair) obj;
            arrayList.add(new Pair(Float.valueOf(1.0f - ((Number) pair.f87263a).floatValue()), new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) pair.b).f7017a)));
        }
        return (Pair[]) arrayList.toArray(new Pair[0]);
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0317  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v3, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r10v4, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v6, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r16v2, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    public static final void i(m1 m1Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        ?? r3;
        ?? r10;
        Function2 function2;
        boolean z2;
        String str;
        Function2 function3;
        w0 w0Var;
        Function2 function4;
        androidx.compose.ui.f fVar;
        androidx.compose.foundation.layout.f fVar2;
        Function0 function1;
        Function2 function5;
        Function1 function6;
        ?? r1;
        int i4;
        ?? r11;
        boolean z3;
        ?? r12;
        androidx.compose.ui.q qVarB;
        Object obj;
        Object obj2;
        MenuHeaderSlaStyle menuHeaderSlaStyle;
        long jE;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1910208481);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(m1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str2 = m1Var.f75579j;
            boolean z4 = m1Var.f75582m;
            String str3 = m1Var.f75580k;
            in.swiggy.android.widget.menu.header.compose.kit.c0 c0Var = m1Var.Q;
            if (StringsKt.T(str2) && StringsKt.T(str3)) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new f(m1Var, function0, i2, 0);
                    return;
                }
                return;
            }
            String str4 = c0Var.b;
            MenuHeaderSlaStyle menuHeaderSlaStyle2 = c0Var.f75496a;
            MenuHeaderSlaStyle menuHeaderSlaStyle3 = MenuHeaderSlaStyle.OneBlackExpress;
            TextColor textColorJ0 = j0(str4, menuHeaderSlaStyle2 == menuHeaderSlaStyle3 ? TextColor.COLOR_SECONDARY_ONE_BLCK : TextColor.TEXT_COLOR_LOW_EMPHASIS);
            TextStyleV2 textStyleV2 = menuHeaderSlaStyle2 == MenuHeaderSlaStyle.Regular ? TextStyleV2.BODY2_NEUTRAL_MEDIUM : TextStyleV2.BODY2_NEUTRAL_BOLD;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar4 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar4, fVar3, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function7);
            } else {
                i0Var.w0();
            }
            Function2 function8 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function9);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function10 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function10);
            Function1 function11 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function12);
            boolean zT = StringsKt.T(str2);
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zT) {
                function2 = function8;
                z2 = z4;
                str = str3;
                function3 = function9;
                w0Var = w0Var2;
                function4 = function10;
                fVar = fVar3;
                fVar2 = fVar4;
                function1 = function7;
                function5 = function12;
                function6 = function11;
                r1 = 0;
                i4 = 1627145439;
                i0Var.j0(1627145439);
                r11 = i0Var;
            } else {
                i0Var.j0(1750458107);
                String str5 = m1Var.f75579j;
                Object objU = i0Var.U();
                if (objU == w0Var2) {
                    in.swiggy.android.widget.meals.compose.factory.f fVar5 = new in.swiggy.android.widget.meals.compose.factory.f(12);
                    i0Var.t0(fVar5);
                    obj2 = fVar5;
                } else {
                    obj2 = objU;
                }
                str = str3;
                z2 = z4;
                function3 = function9;
                fVar2 = fVar4;
                function1 = function7;
                function5 = function12;
                function6 = function11;
                w0Var = w0Var2;
                function4 = function10;
                function2 = function8;
                fVar = fVar3;
                r1 = 0;
                r1 = 0;
                com.facebook.internal.x.g(str5, textStyleV2, textColorJ0, androidx.compose.ui.semantics.r.a(nVar, (Function1) obj2), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                boolean zT2 = StringsKt.T("");
                float f2 = f75464i;
                if (zT2) {
                    nVar = nVar;
                    if (m1Var.f75581l) {
                        menuHeaderSlaStyle = menuHeaderSlaStyle3;
                    } else {
                        menuHeaderSlaStyle = menuHeaderSlaStyle3;
                        if (menuHeaderSlaStyle2 != menuHeaderSlaStyle) {
                            i4 = 1627145439;
                            i0Var2.j0(1627145439);
                        }
                        i0Var2.s(false);
                        r11 = i0Var2;
                    }
                    i4 = 1627145439;
                    i0Var2.j0(1751661496);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(j0.ic_menu_header_one_blck_express, i0Var2, 0);
                    if (menuHeaderSlaStyle2 == menuHeaderSlaStyle) {
                        i0Var2.j0(1752023483);
                        jE = androidx.compose.ui.text.android.k.e(TextColor.COLOR_SECONDARY_ONE_BLCK, i0Var2);
                        i0Var2.s(false);
                    } else {
                        i0Var2.j0(1752128728);
                        jE = androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, i0Var2);
                        i0Var2.s(false);
                    }
                    androidx.compose.foundation.p.a(cVarA0, null, n2.o(androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(jE, 5), i0Var2, 440, 56);
                    i0Var2.s(false);
                    r11 = i0Var2;
                } else {
                    i0Var2.j0(1751041992);
                    nVar = nVar;
                    coil.compose.l.a(c0((Context) i0Var2.k(AndroidCompositionLocals_androidKt.b), ""), null, n2.o(androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f2), null, null, null, null, i0Var2, 432, 1016);
                    i0Var2.s(false);
                    i4 = 1627145439;
                    r11 = i0Var2;
                }
            }
            r11.s(r1);
            if (StringsKt.T(str2) || StringsKt.T(str)) {
                r11.j0(i4);
                r11.s(r1);
            } else {
                x0.t(r11, 1752516755, nVar, 8.0f, r11);
                androidx.compose.ui.q qVarG = n2.g(n2.s(nVar, 1.5f), 12.0f);
                r11.j0(468356887);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, com.swiggy.gandalf.widgets.v2.h.f(r11, r1, (in.swiggy.android.dls.compose.theme.w) r11.k(in.swiggy.android.dls.compose.theme.i0.b), 0.1f, 14), androidx.compose.ui.graphics.i0.b), r11, r1);
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 8.0f, r11, r1);
            }
            if (StringsKt.T(str)) {
                z3 = true;
                r11.j0(i4);
                r12 = r11;
            } else {
                r11.j0(1753175412);
                String strM = defpackage.w.m(in.swiggy.android.widget.instamart.grid.di.a.A(r11, k0.menu_header_outlet_content_description_prefix), " ", str);
                androidx.compose.ui.n nVar2 = nVar;
                androidx.compose.ui.q qVarThen = androidx.compose.foundation.layout.k.o(nVar, StringsKt.T(str2) ? 8.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14).then(z2 ? in.swiggy.android.widget.compose.kit.e.f(nVar2, new androidx.compose.ui.semantics.k(r1), in.swiggy.android.widget.instamart.grid.di.a.A(r11, k0.menu_header_click_action_change_outlet), function0) : nVar2);
                i2 i2VarA2 = g2.a(fVar2, fVar, r11, 48);
                int iHashCode2 = Long.hashCode(r11.T);
                androidx.compose.runtime.internal.k kVarM2 = r11.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(r11, qVarThen);
                r11.n0();
                if (r11.S) {
                    r11.l(function1);
                } else {
                    r11.w0();
                }
                androidx.compose.runtime.j.r(r11, i2VarA2, function2);
                androidx.compose.runtime.j.r(r11, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, r11, function4, r11, function6);
                androidx.compose.runtime.j.r(r11, qVarD2, function5);
                String str6 = m1Var.f75580k;
                TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                if (z2) {
                    r11.j0(689479520);
                    boolean zG = r11.g(strM);
                    Object objU2 = r11.U();
                    if (zG) {
                        in.swiggy.android.header_widget.c cVar = new in.swiggy.android.header_widget.c(strM, 26);
                        r11.t0(cVar);
                        obj = cVar;
                    } else {
                        obj = objU2;
                        if (objU2 == w0Var) {
                            in.swiggy.android.header_widget.c cVar2 = new in.swiggy.android.header_widget.c(strM, 26);
                            r11.t0(cVar2);
                            obj = cVar2;
                        }
                    }
                    qVarB = androidx.compose.ui.semantics.r.b(nVar2, r1, (Function1) obj);
                    r11.s(r1);
                } else {
                    r11.j0(689679904);
                    r11.s(r1);
                    qVarB = nVar2;
                }
                ?? r16 = r11;
                com.facebook.internal.x.g(str6, textStyleV3, textColor, qVarB, 1, null, 2, false, null, false, null, null, null, r16, 1597872, 0, 8096);
                ?? r13 = r16;
                if (z2) {
                    r13.j0(689850094);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(j0.ic_menu_header_outlet_selector, r13, r1), null, n2.g(n2.s(androidx.compose.foundation.layout.k.o(nVar2, 2.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 10.0f), 7.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, r13, 440, 120);
                } else {
                    r13.j0(561644200);
                }
                r13.s(r1);
                z3 = true;
                r13.s(true);
                r12 = r13;
            }
            r12.s(r1);
            r12.s(z3);
            r3 = z3;
            r10 = r12;
        } else {
            function0 = function0;
            r3 = 1;
            i0Var.c0();
            r10 = i0Var;
        }
        y1 y1VarW2 = r10.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new f(m1Var, function0, i2, r3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    public static final float i0(View view, androidx.compose.ui.unit.d dVar) {
        Integer numValueOf;
        int dimensionPixelSize;
        androidx.core.graphics.c cVarG;
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        k2 k2VarA = p0.a(view);
        if (k2VarA == null || (cVarG = k2VarA.f9964a.g(1)) == null) {
            int identifier = view.getResources().getIdentifier("status_bar_height", "dimen", "android");
            numValueOf = identifier != 0 ? Integer.valueOf(identifier) : null;
            if (numValueOf != null) {
                Resources resources = view.getResources();
                resources.getClass();
                dimensionPixelSize = resources.getDimensionPixelSize(numValueOf.intValue());
            } else {
                dimensionPixelSize = 0;
            }
        } else {
            int i2 = cVarG.b;
            Integer numValueOf2 = Integer.valueOf(i2);
            if (i2 <= 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                dimensionPixelSize = numValueOf2.intValue();
            } else {
                int identifier2 = view.getResources().getIdentifier("status_bar_height", "dimen", "android");
                if (identifier2 != 0) {
                }
                if (numValueOf != null) {
                    Resources resources2 = view.getResources();
                    resources2.getClass();
                    dimensionPixelSize = resources2.getDimensionPixelSize(numValueOf.intValue());
                } else {
                    dimensionPixelSize = 0;
                }
            }
        }
        return dVar.n0(dimensionPixelSize);
    }

    public static final void j(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1822528384);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            androidx.compose.ui.q qVarG = n2.g(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(androidx.compose.ui.n.b, 1.0f)), 1.0f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(com.swiggy.gandalf.widgets.v2.h.f(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var), 0.15f, 14), i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(qVarG, com.moengage.pushbase.a.z(kotlin.collections.a0.j(a0VarM, new androidx.compose.ui.graphics.a0(wVar.Q1())), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), androidx.compose.foundation.shape.g.b(F), 4), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.a(i2, 9);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0136, code lost:
    
        if (r1.equals("primary_one_blck_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x013c, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_PRIMARY_ONE_BLCK_SUB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0150, code lost:
    
        if (r1.equals("violet2") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x015a, code lost:
    
        if (r1.equals("violet1") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if (r1.equals("color_highlight") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x017e, code lost:
    
        if (r1.equals("negative_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0184, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_NEGATIVE_SUB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0198, code lost:
    
        if (r1.equals("primary_one_blck") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01a2, code lost:
    
        if (r1.equals("positive_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01a8, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_POSITIVE_SUB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x01af, code lost:
    
        if (r1.equals("text_color_button_tertiary") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01b9, code lost:
    
        if (r1.equals("rain_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01bf, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_RAIN_SUB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01c6, code lost:
    
        if (r1.equals("color_secondary_one_blck") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x01d0, code lost:
    
        if (r1.equals("noteworthy") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x01da, code lost:
    
        if (r1.equals("rain") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x01e0, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_RAIN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x01f4, code lost:
    
        if (r1.equals("primary") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x01fe, code lost:
    
        if (r1.equals("color_primary_one_blck") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0204, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_PRIMARY_ONE_BLCK;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x020b, code lost:
    
        if (r1.equals("warning_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0222, code lost:
    
        if (r1.equals("button_text_tertiary") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0228, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.TEXT_COLOR_BUTTON_TERTIARY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x022f, code lost:
    
        if (r1.equals("text_color_button_secondary") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0235, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.TEXT_COLOR_BUTTON_SECONDARY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x023c, code lost:
    
        if (r1.equals("highlight") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0242, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_HIGHLIGHT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0256, code lost:
    
        if (r1.equals("color_primary") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x025c, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_PRIMARY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0263, code lost:
    
        if (r1.equals("primary_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x026d, code lost:
    
        if (r1.equals("color_warning_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0273, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_WARNING_SUB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x027a, code lost:
    
        if (r1.equals("color_highlight_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0280, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_HIGHLIGHT_SUB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0294, code lost:
    
        if (r1.equals("secondary_one_blck") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x029a, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_SECONDARY_ONE_BLCK;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x02a1, code lost:
    
        if (r1.equals("text_color_button_primary") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x02a7, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.TEXT_COLOR_BUTTON_PRIMARY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x02ae, code lost:
    
        if (r1.equals("color_primary_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x02b4, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_PRIMARY_SUB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
    
        if (r1.equals("color_rain_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x02df, code lost:
    
        if (r1.equals("color_noteworthy") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x02e4, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_NOTEWORTHY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x02eb, code lost:
    
        if (r1.equals("color_negative") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x02f0, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_NEGATIVE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x030f, code lost:
    
        if (r1.equals("color_positive") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0059, code lost:
    
        if (r1.equals("divider") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0314, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_POSITIVE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
    
        if (r1.equals("text_color_button_disabled") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0087, code lost:
    
        if (r1.equals("highlight_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0091, code lost:
    
        if (r1.equals("secondary_one_blck_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x009b, code lost:
    
        if (r1.equals("color_rain") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a5, code lost:
    
        if (r1.equals("color_negative_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00af, code lost:
    
        if (r1.equals("divider_color") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b5, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.DIVIDER_COLOR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00bc, code lost:
    
        if (r1.equals("warning") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c6, code lost:
    
        if (r1.equals("color_positive_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d0, code lost:
    
        if (r1.equals("button_text_primary") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00e7, code lost:
    
        if (r1.equals("color_primary_one_blck_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00f1, code lost:
    
        if (r1.equals("negative") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00fb, code lost:
    
        if (r1.equals("button_text_disabled") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0101, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.TEXT_COLOR_BUTTON_DISABLED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0108, code lost:
    
        if (r1.equals("color_secondary_one_blck_sub") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x010e, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_SECONDARY_ONE_BLCK_SUB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0115, code lost:
    
        if (r1.equals("button_text_secondary") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x011f, code lost:
    
        if (r1.equals("positive") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0129, code lost:
    
        if (r1.equals("color_warning") == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x012f, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.COLOR_WARNING;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final TextColor j0(String str, TextColor textColor) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strX = StringsKt.X(lowerCase, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
        switch (strX.hashCode()) {
            case -2121738173:
                if (strX.equals("background_tertiary")) {
                    return TextColor.COLOR_BACKGROUND_TERTIARY;
                }
                return textColor;
            case -1940112555:
                break;
            case -1932040918:
                if (strX.equals("text_color_disabled")) {
                    return TextColor.TEXT_COLOR_DISABLED;
                }
                return textColor;
            case -1901610884:
                if (strX.equals("text_color_high_emphasis_inverse")) {
                    return TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                }
                return textColor;
            case -1766806127:
                break;
            case -1755209095:
                break;
            case -1510113490:
                if (strX.equals("text_color_med_emphasis_inverse")) {
                    return TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
                }
                return textColor;
            case -1399308201:
                if (strX.equals("rating_medium")) {
                    return TextColor.RATING_MEDIUM;
                }
                return textColor;
            case -1277454784:
                if (strX.equals("ffffff")) {
                    return TextColor.COLOR_BACKGROUND_PRIMARY;
                }
                return textColor;
            case -1254114393:
                break;
            case -1239713245:
                break;
            case -1238799658:
                break;
            case -1104656971:
                if (strX.equals("text_color_low_emphasis")) {
                    return TextColor.TEXT_COLOR_LOW_EMPHASIS;
                }
                return textColor;
            case -890906535:
                break;
            case -867565503:
                break;
            case -867227005:
                break;
            case -817114842:
                break;
            case -747140547:
                if (strX.equals("text_color_med_emphasis")) {
                    return TextColor.TEXT_COLOR_MED_EMPHASIS;
                }
                return textColor;
            case -681210700:
                break;
            case -633841323:
                break;
            case -569773865:
                break;
            case -519910380:
                if (strX.equals("rating_excellent")) {
                    return TextColor.RATING_EXCELLENT;
                }
                return textColor;
            case -480678115:
                break;
            case -368209052:
                break;
            case -314765822:
                break;
            case -108027997:
                if (strX.equals("background_secondary")) {
                    return TextColor.COLOR_BACKGROUND_SECONDARY;
                }
                return textColor;
            case 3492756:
                break;
            case 58386461:
                break;
            case 89000242:
                break;
            case 116018965:
                break;
            case 216604753:
                break;
            case 226484986:
                break;
            case 282922504:
                break;
            case 327907414:
                if (strX.equals("text_color_highest_emphasis_inverse")) {
                    return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                }
                return textColor;
            case 395892534:
                break;
            case 405287066:
                if (strX.equals("rating_none")) {
                    return TextColor.RATING_NONE;
                }
                return textColor;
            case 440278299:
                if (strX.equals("text_color_disabled_inverse")) {
                    return TextColor.TEXT_COLOR_DISABLED_INVERSE;
                }
                return textColor;
            case 463141778:
                break;
            case 463141779:
                break;
            case 496955787:
                if (strX.equals("text_color_high_emphasis")) {
                    return TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                }
                return textColor;
            case 541308809:
                break;
            case 622097088:
                break;
            case 747805177:
                break;
            case 758225295:
                break;
            case 806292915:
                break;
            case 875963137:
                break;
            case 921111605:
                break;
            case 951725797:
                break;
            case 1052568068:
                if (strX.equals("rating_very_good")) {
                    return TextColor.RATING_VERY_GOOD;
                }
                return textColor;
            case 1090224349:
                break;
            case 1117877846:
                break;
            case 1124446108:
                break;
            case 1131491005:
                break;
            case 1287285394:
                break;
            case 1289616112:
                break;
            case 1532558679:
                break;
            case 1540685877:
                break;
            case 1574388390:
                if (strX.equals("text_color_low_emphasis_inverse")) {
                    return TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE;
                }
                return textColor;
            case 1662341755:
                break;
            case 1664023778:
                if (strX.equals("background_primary_inverse")) {
                    return TextColor.COLOR_BACKGROUND_PRIMARY_INVERSE;
                }
                return textColor;
            case 1674318617:
                break;
            case 1723068529:
                break;
            case 1770335077:
                if (strX.equals("text_color_highest_emphasis")) {
                    return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
                return textColor;
            case 1871444977:
                if (strX.equals("background_primary")) {
                    return TextColor.COLOR_BACKGROUND_PRIMARY;
                }
                return textColor;
            case 1892685528:
                break;
            case 2091281842:
                if (strX.equals("rating_low")) {
                    return TextColor.RATING_LOW;
                }
                return textColor;
            default:
                return textColor;
        }
    }

    public static final void k(in.swiggy.android.widget.menu.header.compose.kit.d0 d0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z2;
        androidx.compose.ui.q qVarE;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-52061911);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(d0Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(20.0f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            int i4 = i3;
            androidx.compose.ui.q qVarG = n2.g(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, wVar.w1(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, 4.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            String str = d0Var.b;
            String str2 = d0Var.f75499a;
            boolean z3 = d0Var.f75501d;
            if (StringsKt.T(str)) {
                str = null;
            }
            String strD0 = str != null ? d0(iS, iS, str) : null;
            String str3 = z3 ? str2 : null;
            androidx.compose.ui.q qVarO3 = n2.o(nVar, 20.0f);
            if (z3) {
                i0Var.j0(681586665);
                androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(0);
                boolean z4 = (i4 & 112) == 32;
                Object objU = i0Var.U();
                if (z4 || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 28);
                    i0Var.t0(objU);
                }
                qVarE = in.swiggy.android.widget.compose.kit.e.e(nVar, kVar, (Function0) objU);
                z2 = false;
                i0Var.s(false);
            } else {
                z2 = false;
                i0Var.j0(681923263);
                i0Var.s(false);
                qVarE = nVar;
            }
            androidx.compose.ui.q qVarThen = qVarO3.then(qVarE);
            androidx.compose.ui.layout.n nVar2 = androidx.compose.ui.layout.o.b;
            coil.compose.l.a(strD0, str3, qVarThen, null, null, nVar2, null, i0Var, 1572864, 952);
            n1.a(i0Var, n2.s(nVar, 8.0f));
            boolean z5 = z2;
            com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, new r1(1.0f, true), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var = i0Var;
            String str4 = d0Var.f75500c;
            if (StringsKt.T(str4)) {
                str4 = null;
            }
            if (str4 == null) {
                i0Var.j0(682510464);
            } else {
                x0.t(i0Var, 682510465, nVar, 4.0f, i0Var);
                coil.compose.l.a(c0(context, str4), null, n2.g(nVar, 11.0f), null, null, nVar2, null, i0Var, 1573296, 952);
            }
            i0Var.s(z5);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(d0Var, yVar, i2, 5);
        }
    }

    public static final long k0(long j2, String str) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            if (!kotlin.text.x.x(str, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)) {
                str = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str);
            }
            failure = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str)));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object a0Var = new androidx.compose.ui.graphics.a0(j2);
        if (failure instanceof Result.Failure) {
            failure = a0Var;
        }
        return ((androidx.compose.ui.graphics.a0) failure).f7017a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [boolean, int] */
    public static final void l(in.swiggy.android.widget.menu.header.compose.kit.e0 e0Var, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.animation.core.b bVar;
        androidx.compose.animation.core.b bVar2;
        h1 h1Var;
        String strA;
        androidx.compose.ui.n nVar;
        boolean z2;
        ?? r5;
        androidx.compose.runtime.i0 i0Var2;
        boolean z3;
        long jE;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(931398327);
        int i3 = i2 | (i0Var3.g(e0Var) ? 4 : 2) | (i0Var3.i(function0) ? 32 : 16);
        if (i0Var3.Z(i3 & 1, (i3 & 147) != 146)) {
            View view = (View) i0Var3.k(AndroidCompositionLocals_androidKt.f7936f);
            Object obj = e0Var.f75506c;
            MenuHeaderFasterOutletVariant menuHeaderFasterOutletVariant = e0Var.f75507d;
            String str = e0Var.f75505a;
            boolean z4 = e0Var.f75508e;
            long j2 = e0Var.f75509f;
            boolean zG = i0Var3.g(obj) | i0Var3.e(menuHeaderFasterOutletVariant.ordinal());
            Object objU = i0Var3.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var3.t0(objU);
            }
            androidx.compose.animation.core.b bVar3 = (androidx.compose.animation.core.b) objU;
            boolean zG2 = i0Var3.g(obj);
            Object objU2 = i0Var3.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var3.t0(objU2);
            }
            androidx.compose.animation.core.b bVar4 = (androidx.compose.animation.core.b) objU2;
            Object[] objArr = {obj};
            Object objU3 = i0Var3.U();
            if (objU3 == w0Var) {
                objU3 = new l0(12);
                i0Var3.t0(objU3);
            }
            h1 h1Var2 = (h1) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU3, i0Var3, 48);
            boolean zG3 = i0Var3.g(obj) | i0Var3.f(j2);
            Object objU4 = i0Var3.U();
            if (zG3 || objU4 == w0Var) {
                objU4 = com.airbnb.lottie.compose.a.c(menuHeaderFasterOutletVariant == MenuHeaderFasterOutletVariant.AutomaticTransition && SystemClock.elapsedRealtime() >= j2, i0Var3);
            }
            h1 h1Var3 = (h1) objU4;
            String str2 = e0Var.f75506c;
            Long lValueOf = Long.valueOf(j2);
            boolean zG4 = ((i3 & 14) == 4) | i0Var3.g(h1Var2) | i0Var3.i(bVar3) | i0Var3.i(view) | i0Var3.g(h1Var3) | i0Var3.i(bVar4);
            Object objU5 = i0Var3.U();
            if (zG4 || objU5 == w0Var) {
                bVar = bVar3;
                bVar2 = bVar4;
                h1Var = h1Var3;
                Object menuHeaderRendererKt$FasterOutletNudge$1$1 = new MenuHeaderRendererKt$FasterOutletNudge$1$1(e0Var, bVar, bVar2, h1Var2, view, h1Var, null);
                i0Var3.t0(menuHeaderRendererKt$FasterOutletNudge$1$1);
                objU5 = menuHeaderRendererKt$FasterOutletNudge$1$1;
            } else {
                bVar = bVar3;
                bVar2 = bVar4;
                h1Var = h1Var3;
            }
            androidx.compose.runtime.j.h(str2, menuHeaderFasterOutletVariant, lValueOf, (Function2) objU5, i0Var3);
            boolean z5 = menuHeaderFasterOutletVariant == MenuHeaderFasterOutletVariant.AutomaticTransition;
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var3.j0(1803064455);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, z4 ? k0.menu_header_switch_outlet_above : k0.menu_header_switch_outlet_below);
                i0Var3.s(false);
            } else {
                i0Var3.j0(1803290414);
                i0Var3.s(false);
                strA = e0Var.b;
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(qVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (!z5 || z4) ? 0.0f : 12.0f, 7);
            boolean zI = i0Var3.i(bVar);
            Object objU6 = i0Var3.U();
            if (zI || objU6 == w0Var) {
                objU6 = new in.swiggy.android.compose.search.result.overlays.g(bVar, 12);
                i0Var3.t0(objU6);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarO, (Function1) objU6);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarH);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function1);
            } else {
                i0Var3.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function6);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            String str3 = strA;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            if (z5) {
                i0Var3.j0(-1649260863);
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.draw.h.d(n2.o(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -4.0f, 1, wVar.a(nVar2, androidx.compose.ui.b.b)), 12.0f), 45.0f);
                i0Var3.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var3.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarD2, wVar2.r0(), u0Var), i0Var3, 0);
                i0Var3.s(false);
            } else {
                i0Var3.j0(-1648952971);
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.draw.h.d(n2.o(n1.g(wVar.a(nVar2, androidx.compose.ui.b.f6884g), 36.0f, 5.0f), 12.0f), 45.0f);
                i0Var3.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var3.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarD3, wVar3.r0(), u0Var), i0Var3, 0);
                i0Var3.s(false);
            }
            androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(z5 ? 16.0f : 8.0f, n2.e(nVar2, 1.0f), i0Var3, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var3.s(false);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(n2.i(z5 ? 44.0f : 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.d(qVarI, wVar4.r0(), u0Var).then(z5 ? nVar2 : in.swiggy.android.widget.compose.kit.e.e(nVar2, new androidx.compose.ui.semantics.k(0), function0))), 8.0f, 8.0f, 14.0f, 8.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
            int iHashCode2 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarN);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function1);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var3, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var3, function4, i0Var3, function5);
            androidx.compose.runtime.j.r(i0Var3, qVarD4, function6);
            if (StringsKt.T(str) || ((Boolean) h1Var.getValue()).booleanValue()) {
                nVar = nVar2;
                androidx.compose.runtime.i0 i0Var4 = i0Var3;
                z2 = true;
                r5 = 0;
                i0Var4.j0(-2010452715);
                i0Var4.s(false);
                i0Var2 = i0Var4;
            } else {
                i0Var3.j0(-1896694123);
                String upperCase = str.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                boolean zH = i0Var3.h(z5);
                Object objU7 = i0Var3.U();
                if (zH || objU7 == w0Var) {
                    objU7 = com.facebook.appevents.c.I0(z5 ? TextStyle.DISCOUNT_SUBHEADER1 : TextStyle.DISCOUNT_HEADER4);
                    i0Var3.t0(objU7);
                }
                TextStyleV2 textStyleV2 = (TextStyleV2) objU7;
                TextColor textColor = TextColor.COLOR_BACKGROUND_PRIMARY;
                nVar = nVar2;
                androidx.compose.ui.q qVarE = androidx.compose.ui.draw.n.e(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(nVar2, z5 ? 4.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), androidx.compose.foundation.shape.g.b(6.0f)), 2.0f, androidx.compose.foundation.shape.g.b(6.0f), false, 0L, 0L, 28);
                if (z5) {
                    i0Var3.j0(-1895763689);
                    jE = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var3, i0.menu_header_faster_outlet_auto_transition_title);
                    z3 = false;
                    i0Var3.s(false);
                } else {
                    z3 = false;
                    i0Var3.j0(-1895633861);
                    jE = androidx.compose.ui.text.android.k.e(TextColor.COLOR_POSITIVE, i0Var3);
                    i0Var3.s(false);
                }
                z2 = true;
                boolean z6 = z3;
                com.facebook.internal.x.g(upperCase, textStyleV2, textColor, androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.d(qVarE, jE, u0Var), z5 ? 4.0f : 6.0f), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597824, 0, 8096);
                androidx.compose.runtime.i0 i0Var5 = i0Var3;
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 8.0f, i0Var5, z6);
                i0Var2 = i0Var5;
                r5 = z6;
            }
            if (StringsKt.T(str3)) {
                i0Var2.j0(-1894801449);
                n1.a(i0Var2, j2.a(nVar, 1.0f));
                i0Var2.s(r5);
            } else {
                i0Var2.j0(-1895212292);
                TextStyleV2 textStyleV3 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                TextColor textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                androidx.compose.ui.q qVarA = j2.a(nVar, 1.0f);
                androidx.compose.animation.core.b bVar5 = bVar2;
                boolean zI2 = i0Var2.i(bVar5);
                Object objU8 = i0Var2.U();
                if (zI2 || objU8 == w0Var) {
                    objU8 = new in.swiggy.android.compose.search.result.overlays.g(bVar5, 13);
                    i0Var2.t0(objU8);
                }
                com.facebook.internal.x.g(str3, textStyleV3, textColor2, androidx.compose.ui.graphics.i0.h(qVarA, (Function1) objU8), 2, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8096);
                i0Var2.s(r5);
            }
            if (z5) {
                i0Var2.j0(-2010452715);
            } else {
                i0Var2.j0(-1894586588);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(j0.inverted_triangle_outlet, i0Var2, r5), null, androidx.compose.ui.draw.h.d(n2.p(nVar, 8.0f, 10.0f), 270.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_HIGH_EMPHASIS, i0Var2), 5), i0Var2, 440, 56);
            }
            i0Var2.s(r5);
            i0Var2.s(z2);
            i0Var2.s(z2);
            i0Var = i0Var2;
        } else {
            androidx.compose.runtime.i0 i0Var6 = i0Var3;
            i0Var6.c0();
            i0Var = i0Var6;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(e0Var, function0, qVar, i2, 29);
        }
    }

    public static final void m(int i2, long j2, androidx.compose.runtime.m mVar, Function0 function0, boolean z2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1228528405);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.f(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, k0.menu_header_group_order_content_description);
            long j3 = z2 ? in.swiggy.android.dls.compose.theme.a.v0 : androidx.compose.ui.graphics.a0.f7014j;
            long jC = z2 ? in.swiggy.android.dls.compose.theme.a.u0 : androidx.compose.ui.graphics.a0.c(0.75f, j2, 14);
            androidx.compose.ui.q qVarO = n2.o(androidx.compose.ui.n.b, 35.0f);
            androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(qVarO, fVar), j3, androidx.compose.ui.graphics.i0.b), 1.0f, jC, fVar);
            boolean zG = i0Var.g(strA);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new p(strA, 4);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarF, false, (Function1) objU);
            boolean zI = ((i3 & 896) == 256) | i0Var.i(view);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(22, view, function0);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarB, (Function0) objU2);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(j0.ic_menu_header_group_order, i0Var, 0), null, androidx.compose.foundation.layout.k.k(n2.f3607c, 10.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(j2, 5), i0Var, 440, 56);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new z1(j2, z2, function0, i2);
        }
    }

    public static final void n(Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1592999601);
        int i3 = (i0Var.i(function0) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, k0.menu_header_group_order_delete_content_description);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(18.0f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(nVar, fVarB);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, wVar.r0(), androidx.compose.ui.graphics.i0.b);
            boolean zG = i0Var.g(strA);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.header_widget.c(strA, 28);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(in.swiggy.android.widget.compose.kit.e.c(androidx.compose.ui.semantics.r.b(qVarD, false, (Function1) objU), function0), 12.0f, 6.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(j0.ic_menu_header_group_order_delete, i0Var, 0), null, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.f(function0, i2, 10);
        }
    }

    public static final void o(String str, int i2, androidx.compose.ui.graphics.a0 a0Var, long j2, TextColor textColor, Function0 function0, androidx.compose.runtime.m mVar, int i3, int i4) {
        androidx.compose.ui.graphics.a0 a0Var2;
        int i5;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2099319869);
        int i6 = i3 | (i0Var.g(str) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16);
        int i7 = i4 & 4;
        if (i7 != 0) {
            i5 = i6 | 384;
            a0Var2 = a0Var;
        } else {
            a0Var2 = a0Var;
            i5 = i6 | (i0Var.g(a0Var2) ? 256 : 128);
        }
        int i8 = i5 | (i0Var.f(j2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i8 & 1, (74899 & i8) != 74898)) {
            if (i7 != 0) {
                a0Var2 = null;
            }
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(18.0f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(in.swiggy.android.widget.compose.kit.e.e(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(nVar, fVarB), j2, androidx.compose.ui.graphics.i0.b), new androidx.compose.ui.semantics.k(0), function0), 8.0f, 6.0f);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(2.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i2, i0Var, (i8 >> 3) & 14), null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0Var2 != null ? new androidx.compose.ui.graphics.q(a0Var2.f7017a, 5) : null, i0Var, 440, 56);
            com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_BOLD, textColor, null, 1, null, 0, false, null, false, null, null, null, i0Var, (i8 & 14) | 25008, 0, 8168);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.ui.graphics.a0 a0Var3 = a0Var2;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.v(str, i2, a0Var3, j2, textColor, function0, i3, i4);
        }
    }

    public static final void p(in.swiggy.android.widget.menu.header.compose.kit.c cVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1012848773);
        int i3 = (i0Var.g(cVar) ? 32 : 16) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jB = wVar.B();
            List list = cVar.f75492d;
            String str = cVar.b;
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
            int i4 = 0;
            for (Object obj : list2) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                arrayList.add(new androidx.compose.ui.graphics.a0((!cVar.f75495g || i4 >= 2) ? k0(androidx.compose.ui.graphics.a0.f7014j, (String) obj) : androidx.compose.ui.graphics.a0.f7014j));
                i4 = i5;
            }
            int size = arrayList.size();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            if (size >= 2) {
                i0Var.j0(1609921605);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(wVar2.b(nVar), f0(arrayList, cVar.f75494f, cVar.f75493e), null, 6), i0Var, 0);
                i0Var.s(false);
            } else {
                boolean zT = StringsKt.T(str);
                u0 u0Var = androidx.compose.ui.graphics.i0.b;
                if (zT) {
                    if (cVar.f75490a == MenuHeaderBackgroundKind.Toing) {
                        i0Var.j0(1609949307);
                        androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(wVar2.b(nVar), androidx.compose.ui.graphics.a0.c(0.3f, jB, 14), u0Var), i0Var, 0);
                    } else {
                        i0Var.j0(-1780224057);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.j0(1609934641);
                    androidx.compose.ui.q qVarB = wVar2.b(nVar);
                    long jK0 = k0(androidx.compose.ui.graphics.a0.f7014j, str);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarB, androidx.compose.ui.graphics.a0.c(kotlin.ranges.r.c(cVar.f75491c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * androidx.compose.ui.graphics.a0.e(jK0), jK0, 14), u0Var), i0Var, 0);
                    i0Var.s(false);
                }
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.j0(cVar, i2, 10);
        }
    }

    public static final void q(androidx.compose.ui.g gVar, boolean z2, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(445712323);
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 = i2 | 384;
        } else if ((i2 & 384) == 0) {
            i4 = (i0Var.h(z2) ? 256 : 128) | i2;
        } else {
            i4 = i2;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            if (i5 != 0) {
                z2 = false;
            }
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(j0.ic_menu_header_white_arc, i0Var, 0);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.graphics.q qVar = new androidx.compose.ui.graphics.q(wVar.Q1(), 5);
            androidx.compose.ui.q qVarO = n2.o(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, gVar), 48.0f);
            boolean z3 = (i4 & 896) == 256;
            Object objU = i0Var.U();
            if (z3 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.k(z2, 9);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.ui.graphics.i0.h(qVarO, (Function1) objU), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var, 56, 56);
        } else {
            i0Var.c0();
        }
        boolean z4 = z2;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.activity.compose.j(gVar, z4, i2, i3, 2);
        }
    }

    public static final void r(boolean z2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1396830997);
        int i3 = (i0Var.h(z2) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.q qVarO = n2.o(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z2 ? 10.0f : 0.0f, 1, qVar), 14.0f);
            androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVarO, fVar);
            long j2 = in.swiggy.android.dls.compose.theme.a.v0;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, j2, u0Var);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.n.a(n2.o(androidx.compose.ui.n.b, 6.0f), fVar);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarA2, wVar.Q1(), u0Var), i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.result.loading.c(z2, qVar, i2, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f6  */
    public static final void s(final m1 m1Var, final in.swiggy.android.widget.compose.kit.y yVar, final long j2, final boolean z2, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        boolean z3;
        int i4;
        w0 w0Var;
        boolean z4;
        w0 w0Var2;
        androidx.compose.ui.g gVar;
        boolean z5;
        boolean z6;
        w0 w0Var3;
        boolean z7;
        w0 w0Var4;
        boolean z8;
        Object objU;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1440613133);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(m1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(yVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.f(j2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.h(z2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.g(qVar) ? 16384 : 8192;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 9363) != 9362)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, k0.menu_header_brand_pages_reveal_content_description);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.g(n2.e(qVar, 1.0f), 50.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, k0.menu_header_go_back_content_description);
            String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, k0.menu_header_click_action_go_back);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6881d;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = wVar.a(nVar, gVar2);
            int i5 = i3 & 112;
            int i6 = i3;
            boolean z9 = i5 == 32;
            Object objU2 = i0Var2.U();
            w0 w0Var5 = androidx.compose.runtime.l.f6605a;
            if (z9 || objU2 == w0Var5) {
                objU2 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 21);
                i0Var2.t0(objU2);
            }
            Z(strA2, (Function0) objU2, qVarA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, gVar2, strA3, androidx.compose.runtime.internal.g.d(1922598510, new in.swiggy.android.discovery.gifting.d(j2, 3, (byte) 0), i0Var2), i0Var2, 1597440, 8);
            i0Var = i0Var2;
            String str = m1Var.f75577h;
            in.swiggy.android.widget.menu.header.compose.kit.i0 i0Var3 = m1Var.t;
            in.swiggy.android.widget.menu.header.compose.kit.h1 h1Var = m1Var.f75575f;
            androidx.compose.ui.g gVar3 = androidx.compose.ui.b.b;
            T(0, i0Var, wVar.a(nVar, gVar3), str);
            if (h1Var == null || !h1Var.f75536h) {
                z3 = false;
                i0Var.j0(894097033);
            } else {
                i0Var.j0(945414340);
                z3 = false;
                r(h1Var.f75539k, wVar.a(nVar, androidx.compose.ui.b.f6882e), i0Var, 0);
            }
            i0Var.s(z3);
            if (m1Var.J && StringsKt.T(m1Var.K)) {
                i0Var.j0(945707290);
                androidx.compose.ui.q qVarG = n1.g(wVar.a(nVar, gVar3), 36.0f, 14.0f);
                boolean zG = i0Var.g(strA);
                Object objU3 = i0Var.U();
                if (zG) {
                    w0Var = w0Var5;
                } else {
                    w0Var = w0Var5;
                    if (objU3 == w0Var) {
                    }
                    androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarG, false, (Function1) objU3);
                    androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(0);
                    i4 = i5;
                    if (i4 == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objU = i0Var.U();
                    if (z8 || objU == w0Var) {
                        objU = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 22);
                        i0Var.t0(objU);
                    }
                    androidx.compose.ui.q qVarE = in.swiggy.android.widget.compose.kit.e.e(qVarB, kVar, (Function0) objU);
                    z4 = false;
                    e(20.0f, 48, 0, i0Var, qVarE);
                }
                objU3 = new p(strA, 2);
                i0Var.t0(objU3);
                androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarG, false, (Function1) objU3);
                androidx.compose.ui.semantics.k kVar2 = new androidx.compose.ui.semantics.k(0);
                i4 = i5;
                if (i4 == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objU = i0Var.U();
                if (z8) {
                    objU = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 22);
                    i0Var.t0(objU);
                } else {
                    objU = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 22);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarE2 = in.swiggy.android.widget.compose.kit.e.e(qVarB2, kVar2, (Function0) objU);
                z4 = false;
                e(20.0f, 48, 0, i0Var, qVarE2);
            } else {
                i4 = i5;
                w0Var = w0Var5;
                z4 = false;
                i0Var.j0(894097033);
            }
            i0Var.s(z4);
            androidx.compose.ui.g gVar4 = androidx.compose.ui.b.f6883f;
            androidx.compose.ui.q qVarA2 = wVar.a(nVar, gVar4);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            if (m1Var.u) {
                i0Var.j0(-1141949440);
                String strA4 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, k0.menu_header_favourite);
                boolean z10 = i4 == 32;
                Object objU4 = i0Var.U();
                if (z10 || objU4 == w0Var) {
                    objU4 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 23);
                    i0Var.t0(objU4);
                }
                w0Var2 = w0Var;
                z6 = true;
                gVar = gVar4;
                Z(strA4, (Function0) objU4, null, 44.0f, gVar2, null, androidx.compose.runtime.internal.g.d(1009001645, new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var4.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                            b.a(m1Var.v, j2, z2, null, i0Var4, 0);
                        } else {
                            i0Var4.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, 1600512, 36);
                i0Var = i0Var;
                z5 = false;
            } else {
                w0Var2 = w0Var;
                gVar = gVar4;
                z5 = false;
                z6 = true;
                i0Var.j0(-1194665467);
            }
            i0Var.s(z5);
            if (m1Var.w) {
                i0Var.j0(-1141293294);
                String strA5 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, k0.menu_header_share);
                String strA6 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, k0.menu_header_share);
                boolean z11 = i4 == 32 ? z6 : false;
                Object objU5 = i0Var.U();
                if (z11) {
                    w0Var4 = w0Var2;
                } else {
                    w0Var4 = w0Var2;
                    if (objU5 == w0Var4) {
                    }
                    w0 w0Var6 = w0Var4;
                    androidx.compose.ui.g gVar5 = gVar;
                    w0Var3 = w0Var6;
                    androidx.compose.runtime.i0 i0Var4 = i0Var;
                    z7 = false;
                    Z(strA5, (Function0) objU5, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, gVar5, strA6, androidx.compose.runtime.internal.g.d(-714113948, new in.swiggy.android.discovery.gifting.d(j2, 4, (byte) 0), i0Var), i0Var4, 1597440, 12);
                    i0Var = i0Var4;
                }
                objU5 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 24);
                i0Var.t0(objU5);
                w0 w0Var7 = w0Var4;
                androidx.compose.ui.g gVar6 = gVar;
                w0Var3 = w0Var7;
                androidx.compose.runtime.i0 i0Var5 = i0Var;
                z7 = false;
                Z(strA5, (Function0) objU5, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, gVar6, strA6, androidx.compose.runtime.internal.g.d(-714113948, new in.swiggy.android.discovery.gifting.d(j2, 4, (byte) 0), i0Var), i0Var5, 1597440, 12);
                i0Var = i0Var5;
            } else {
                w0Var3 = w0Var2;
                z7 = false;
                i0Var.j0(-1194665467);
            }
            i0Var.s(z7);
            boolean z12 = i0Var3 instanceof in.swiggy.android.widget.menu.header.compose.kit.h0;
            if (z12) {
                i0Var.j0(-1140688639);
                boolean z13 = i4 == 32 ? z6 : z7;
                Object objU6 = i0Var.U();
                if (z13 || objU6 == w0Var3) {
                    objU6 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 25);
                    i0Var.t0(objU6);
                }
                m((i6 >> 6) & 126, j2, i0Var, (Function0) objU6, z2);
            } else {
                i0Var.j0(-1194665467);
            }
            i0Var.s(z7);
            if (m1Var.x) {
                i0Var.j0(-1140389241);
                if (z12) {
                    x0.t(i0Var, -1140319770, nVar, 12.0f, i0Var);
                } else {
                    i0Var.j0(-1194665467);
                }
                i0Var.s(z7);
                G(m1Var, yVar, j2, i0Var, i6 & 1022);
            } else {
                i0Var.j0(-1194665467);
            }
            i0Var.s(z7);
            i0Var.s(z6);
            i0Var.s(z6);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.header.compose.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    h0.s(m1Var, yVar, j2, z2, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public static final void t(m1 m1Var, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        m1 m1Var2;
        androidx.compose.runtime.i0 i0Var;
        Function2 function2;
        Object obj;
        String str;
        String str2;
        Function2 function3;
        androidx.compose.ui.f fVar;
        androidx.compose.foundation.layout.f fVar2;
        Function0 function1;
        Function2 function4;
        Function2 function5;
        Function1 function6;
        boolean z2;
        androidx.compose.ui.n nVar;
        androidx.compose.runtime.i0 i0Var2;
        float f2;
        androidx.compose.ui.n nVar2;
        androidx.compose.runtime.i0 i0Var3;
        ?? r1;
        Object obj2;
        androidx.compose.runtime.i0 i0Var4;
        androidx.compose.runtime.i0 i0Var5;
        boolean z3;
        androidx.compose.runtime.i0 i0Var6;
        Object obj3;
        androidx.compose.ui.q qVarF;
        androidx.compose.ui.q qVarA;
        androidx.compose.runtime.i0 i0Var7;
        long jE;
        androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar;
        i0Var8.l0(-1512062600);
        if ((i2 & 6) == 0) {
            i3 = (i0Var8.g(m1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var8.i(function0) ? 32 : 16;
        }
        if (i0Var8.Z(i3 & 1, (i3 & 19) != 18)) {
            String str3 = m1Var.f75579j;
            boolean z4 = m1Var.f75582m;
            in.swiggy.android.widget.menu.header.compose.kit.c0 c0Var = m1Var.Q;
            String str4 = m1Var.f75580k;
            String str5 = m1Var.R;
            if (StringsKt.T(str3) && StringsKt.T(str5) && StringsKt.T(str4)) {
                y1 y1VarW = i0Var8.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new f(m1Var, function0, i2, 2);
                    return;
                }
                return;
            }
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar3, 1.0f);
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar4 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar4, fVar3, i0Var8, 48);
            int iHashCode = Long.hashCode(i0Var8.T);
            androidx.compose.runtime.internal.k kVarM = i0Var8.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var8, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            i0Var8.n0();
            if (i0Var8.S) {
                i0Var8.l(function7);
            } else {
                i0Var8.w0();
            }
            Function2 function8 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var8, i2VarA, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var8, kVarM, function9);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function10 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var8, numValueOf, function10);
            Function1 function11 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var8, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var8, qVarD, function12);
            boolean zT = StringsKt.T(str3);
            Object obj4 = androidx.compose.runtime.l.f6605a;
            if (zT) {
                function2 = function9;
                z4 = z4;
                obj = obj4;
                str = str4;
                str2 = str5;
                function3 = function8;
                fVar = fVar3;
                fVar2 = fVar4;
                function1 = function7;
                function4 = function10;
                function5 = function12;
                function6 = function11;
                z2 = false;
                nVar = nVar3;
                i0Var8.j0(1754187526);
                i0Var2 = i0Var8;
            } else {
                i0Var8.j0(1829794883);
                String str6 = m1Var.f75579j;
                MenuHeaderSlaStyle menuHeaderSlaStyle = c0Var.f75496a;
                str = str4;
                MenuHeaderSlaStyle menuHeaderSlaStyle2 = c0Var.f75496a;
                TextStyleV2 textStyleV2 = menuHeaderSlaStyle == MenuHeaderSlaStyle.Regular ? TextStyleV2.BODY2_NEUTRAL_MEDIUM : TextStyleV2.BODY2_NEUTRAL_BOLD;
                String str7 = c0Var.b;
                TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                TextColor textColorJ0 = j0(str7, textColor);
                TextStyleV2 textStyleV3 = textStyleV2;
                Object objU = i0Var8.U();
                if (objU == obj4) {
                    objU = new in.swiggy.android.widget.meals.compose.factory.f(19);
                    i0Var8.t0(objU);
                }
                str2 = str5;
                function1 = function7;
                function5 = function12;
                function6 = function11;
                function4 = function10;
                obj = obj4;
                function3 = function8;
                function2 = function9;
                fVar = fVar3;
                fVar2 = fVar4;
                com.facebook.internal.x.g(str6, textStyleV3, textColorJ0, androidx.compose.ui.semantics.r.a(nVar3, (Function1) objU), 1, null, 2, false, null, false, null, null, null, i0Var8, 1597440, 0, 8096);
                if (m1Var.f75581l || menuHeaderSlaStyle2 == MenuHeaderSlaStyle.OneBlackExpress) {
                    z2 = false;
                    i0Var8.j0(1830659039);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(j0.ic_menu_header_one_blck_express, i0Var8, 0);
                    if (menuHeaderSlaStyle2 == MenuHeaderSlaStyle.OneBlackExpress) {
                        i0Var8.j0(1831021026);
                        jE = androidx.compose.ui.text.android.k.e(TextColor.COLOR_SECONDARY_ONE_BLCK, i0Var8);
                        i0Var8.s(false);
                    } else {
                        i0Var8.j0(1831126271);
                        jE = androidx.compose.ui.text.android.k.e(textColor, i0Var8);
                        i0Var8.s(false);
                    }
                    nVar = nVar3;
                    androidx.compose.runtime.i0 i0Var9 = i0Var8;
                    androidx.compose.foundation.p.a(cVarA0, null, n2.o(androidx.compose.foundation.layout.k.o(nVar3, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), f75464i), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(jE, 5), i0Var9, 440, 56);
                    i0Var9.s(false);
                    i0Var2 = i0Var9;
                } else {
                    i0Var8.j0(1754187526);
                    z2 = false;
                    i0Var8.s(false);
                    i0Var2 = i0Var8;
                    nVar = nVar3;
                }
            }
            i0Var2.s(z2);
            if (StringsKt.T(str3) || StringsKt.T(str2)) {
                f2 = 6.0f;
                boolean z5 = z2;
                nVar2 = nVar;
                i0Var2.j0(1754187526);
                i0Var2.s(z5);
                r1 = z5;
                i0Var3 = i0Var2;
            } else {
                x0.t(i0Var2, 1831513957, nVar, 6.0f, i0Var2);
                f2 = 6.0f;
                androidx.compose.runtime.i0 i0Var10 = i0Var2;
                nVar2 = nVar;
                boolean z6 = z2;
                com.facebook.internal.x.g("•", TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var10, 25014, 0, 8168);
                androidx.compose.runtime.i0 i0Var11 = i0Var10;
                com.swiggy.gandalf.widgets.v2.h.v(nVar2, 6.0f, i0Var11, z6);
                r1 = z6;
                i0Var3 = i0Var11;
            }
            if (StringsKt.T(str2)) {
                obj2 = obj;
                i0Var3.j0(1754187526);
                i0Var4 = i0Var3;
            } else {
                i0Var3.j0(1831986335);
                String str8 = m1Var.R;
                TextStyleV2 textStyleV4 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                TextColor textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                Object objU2 = i0Var3.U();
                Object obj5 = obj;
                if (objU2 == obj5) {
                    objU2 = new in.swiggy.android.widget.meals.compose.factory.f(20);
                    i0Var3.t0(objU2);
                }
                androidx.compose.runtime.i0 i0Var12 = i0Var3;
                obj2 = obj5;
                com.facebook.internal.x.g(str8, textStyleV4, textColor2, androidx.compose.ui.semantics.r.a(nVar2, (Function1) objU2), 1, null, 2, false, null, false, null, null, null, i0Var12, 1597872, 0, 8096);
                i0Var4 = i0Var12;
            }
            i0Var4.s(r1);
            if ((StringsKt.T(str3) && StringsKt.T(str2)) || StringsKt.T(str)) {
                i0Var4.j0(1754187526);
                i0Var4.s(r1);
                i0Var5 = i0Var4;
            } else {
                x0.t(i0Var4, 1832520837, nVar2, f2, i0Var4);
                androidx.compose.runtime.i0 i0Var13 = i0Var4;
                com.facebook.internal.x.g("•", TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, null, 0, false, null, false, null, null, null, i0Var13, 25014, 0, 8168);
                androidx.compose.runtime.i0 i0Var14 = i0Var13;
                com.swiggy.gandalf.widgets.v2.h.v(nVar2, f2, i0Var14, r1);
                i0Var5 = i0Var14;
            }
            if (StringsKt.T(str)) {
                z3 = true;
                m1Var2 = m1Var;
                i0Var5.j0(1754187526);
                i0Var6 = i0Var5;
            } else {
                i0Var5.j0(1833040025);
                String strM = defpackage.w.m(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var5, k0.menu_header_outlet_content_description_prefix), " ", str);
                String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var5, k0.menu_header_click_action_change_outlet);
                androidx.compose.ui.q qVarA2 = j2.a(nVar2, 1.0f);
                if (z4) {
                    i0Var5.j0(1833413668);
                    boolean zG = i0Var5.g(strM);
                    Object objU3 = i0Var5.U();
                    obj3 = obj2;
                    if (zG || objU3 == obj3) {
                        objU3 = new in.swiggy.android.header_widget.c(strM, 29);
                        i0Var5.t0(objU3);
                    }
                    qVarF = in.swiggy.android.widget.compose.kit.e.f(androidx.compose.ui.semantics.r.b(nVar2, r1, (Function1) objU3), new androidx.compose.ui.semantics.k(r1), strA, function0);
                    i0Var5.s(r1);
                } else {
                    obj3 = obj2;
                    i0Var5.j0(1833946310);
                    i0Var5.s(r1);
                    qVarF = nVar2;
                }
                androidx.compose.ui.q qVarThen = qVarA2.then(qVarF);
                i2 i2VarA2 = g2.a(fVar2, fVar, i0Var5, 48);
                int iHashCode2 = Long.hashCode(i0Var5.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var5.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var5, qVarThen);
                i0Var5.n0();
                if (i0Var5.S) {
                    i0Var5.l(function1);
                } else {
                    i0Var5.w0();
                }
                androidx.compose.runtime.j.r(i0Var5, i2VarA2, function3);
                androidx.compose.runtime.j.r(i0Var5, kVarM2, function2);
                androidx.activity.a.u(iHashCode2, i0Var5, function4, i0Var5, function6);
                androidx.compose.runtime.j.r(i0Var5, qVarD2, function5);
                m1Var2 = m1Var;
                String str9 = m1Var2.f75580k;
                TextStyleV2 textStyleV5 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                TextColor textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
                }
                r1 r1Var = new r1(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, r1);
                if (z4) {
                    i0Var5.j0(-742700795);
                    i0Var5.s(r1);
                    qVarA = nVar2;
                } else {
                    i0Var5.j0(-742972293);
                    Object objU4 = i0Var5.U();
                    if (objU4 == obj3) {
                        objU4 = new in.swiggy.android.widget.meals.compose.factory.f(21);
                        i0Var5.t0(objU4);
                    }
                    qVarA = androidx.compose.ui.semantics.r.a(nVar2, (Function1) objU4);
                    i0Var5.s(r1);
                }
                androidx.compose.runtime.i0 i0Var15 = i0Var5;
                com.facebook.internal.x.g(str9, textStyleV5, textColor3, r1Var.then(qVarA), 1, null, 2, false, null, false, null, null, null, i0Var15, 1597872, 0, 8096);
                if (z4) {
                    i0Var15.j0(-742530605);
                    androidx.compose.runtime.i0 i0Var16 = i0Var15;
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(j0.ic_menu_header_outlet_selector, i0Var15, r1), null, n2.g(n2.s(androidx.compose.foundation.layout.k.o(nVar2, 2.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 10.0f), 7.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var16, 440, 120);
                    i0Var7 = i0Var16;
                } else {
                    androidx.compose.runtime.i0 i0Var17 = i0Var15;
                    i0Var17.j0(-823376435);
                    i0Var7 = i0Var17;
                }
                i0Var7.s(r1);
                z3 = true;
                i0Var7.s(true);
                i0Var6 = i0Var7;
            }
            i0Var6.s(r1);
            i0Var6.s(z3);
            i0Var = i0Var6;
        } else {
            m1Var2 = m1Var;
            i0Var8.c0();
            i0Var = i0Var8;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new f(m1Var2, function0, i2, 3);
        }
    }

    public static final void u(e1 e1Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-932362495);
        int i3 = (i0Var.g(e1Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.foundation.layout.z2.a(n2.e(androidx.compose.ui.n.b, 1.0f), null, false, androidx.compose.runtime.internal.g.d(1605873771, new in.swiggy.android.dogallery.ui.gallery.tab.a(e1Var, 21), i0Var), i0Var, 3078, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.j0(e1Var, i2, 9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r4v11, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r4v12, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r4v13, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r4v15, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r4v9, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r5v35, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r6v25, types: [androidx.compose.runtime.m] */
    public static final void v(m1 m1Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        m1 m1Var2;
        in.swiggy.android.widget.compose.kit.y yVar2;
        androidx.compose.ui.q qVar2;
        ?? r4;
        Object menuHeaderRendererKt$LegacyV4MenuHeaderContent$2$1;
        g1 g1Var;
        g1 g1Var2;
        in.swiggy.android.widget.menu.header.compose.kit.h0 h0Var;
        long jA;
        g1 g1Var3;
        m0 m0VarZ;
        Object obj;
        boolean z2;
        Function2 function2;
        g1 g1Var4;
        androidx.compose.ui.n nVar;
        Function1 function1;
        Function2 function3;
        Function2 function4;
        Function0 function0;
        Function2 function5;
        w0 w0Var;
        int i4;
        ?? r15;
        in.swiggy.android.widget.menu.header.compose.kit.h1 h1Var;
        float f2;
        ?? r5;
        int i5;
        long jF;
        androidx.compose.ui.n nVar2;
        float f3;
        int i6;
        androidx.compose.ui.n nVar3;
        w0 w0Var2;
        y2 y2Var;
        ?? r6;
        int i7;
        w0 w0Var3;
        androidx.compose.ui.n nVar4;
        int i8;
        ?? r7;
        int i9;
        Object obj2;
        Object obj3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1550505656);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(m1Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        int i10 = i3 | 384;
        if (i0Var.Z(i10 & 1, (i10 & 147) != 146)) {
            y2 y2Var2 = (y2) i0Var.k(in.swiggy.android.widget.menu.header.compose.kit.b0.f75488a);
            float fI0 = i0((View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f), (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h));
            String str = m1Var.f75572c;
            String str2 = m1Var.f75574e;
            MenuHeaderToolbarContentTone menuHeaderToolbarContentTone = m1Var.P;
            boolean z3 = m1Var.f75573d;
            boolean z4 = m1Var.J;
            boolean zT = StringsKt.T(str);
            in.swiggy.android.widget.menu.header.compose.kit.i0 i0Var2 = m1Var.t;
            in.swiggy.android.widget.menu.header.compose.kit.h0 h0Var2 = i0Var2 instanceof in.swiggy.android.widget.menu.header.compose.kit.h0 ? (in.swiggy.android.widget.menu.header.compose.kit.h0) i0Var2 : null;
            if (h0Var2 == null || !h0Var2.f75529a || StringsKt.T(h0Var2.b)) {
                h0Var2 = null;
            }
            boolean zH = i0Var.h(z3);
            Object objU = i0Var.U();
            w0 w0Var4 = androidx.compose.runtime.l.f6605a;
            Object obj4 = objU;
            if (zH || objU == w0Var4) {
                h1 h1VarP = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(h1VarP);
                obj4 = h1VarP;
            }
            h1 h1Var2 = (h1) obj4;
            boolean zH2 = i0Var.h(z4);
            Object objU2 = i0Var.U();
            Object obj5 = objU2;
            if (zH2 || objU2 == w0Var4) {
                g1 g1VarP = androidx.compose.runtime.j.p(0);
                i0Var.t0(g1VarP);
                obj5 = g1VarP;
            }
            g1 g1Var5 = (g1) obj5;
            boolean zH3 = i0Var.h(z4);
            Object objU3 = i0Var.U();
            Object obj6 = objU3;
            if (zH3 || objU3 == w0Var4) {
                g1 g1VarP2 = androidx.compose.runtime.j.p(0);
                i0Var.t0(g1VarP2);
                obj6 = g1VarP2;
            }
            g1 g1Var6 = (g1) obj6;
            Boolean boolValueOf = Boolean.valueOf(z3);
            int i11 = i10 & 14;
            boolean zG = i0Var.g(h1Var2) | (i11 == 4);
            Object objU4 = i0Var.U();
            Object obj7 = objU4;
            if (zG || objU4 == w0Var4) {
                MenuHeaderRendererKt$LegacyV4MenuHeaderContent$1$1 menuHeaderRendererKt$LegacyV4MenuHeaderContent$1$1 = new MenuHeaderRendererKt$LegacyV4MenuHeaderContent$1$1(m1Var, h1Var2, null);
                i0Var.t0(menuHeaderRendererKt$LegacyV4MenuHeaderContent$1$1);
                obj7 = menuHeaderRendererKt$LegacyV4MenuHeaderContent$1$1;
            }
            androidx.compose.runtime.j.g(i0Var, boolValueOf, (Function2) obj7);
            Boolean boolValueOf2 = Boolean.valueOf(z4);
            Integer numValueOf = Integer.valueOf(((s2) g1Var5).i());
            Integer numValueOf2 = Integer.valueOf(((s2) g1Var6).i());
            in.swiggy.android.widget.menu.header.compose.kit.h0 h0Var3 = h0Var2;
            boolean zG2 = (i11 == 4) | i0Var.g(g1Var5) | i0Var.g(g1Var6);
            int i12 = i10 & 112;
            boolean z5 = zG2 | (i12 == 32);
            Object objU5 = i0Var.U();
            if (z5 || objU5 == w0Var4) {
                g1Var = g1Var5;
                g1Var2 = g1Var6;
                h0Var = h0Var3;
                menuHeaderRendererKt$LegacyV4MenuHeaderContent$2$1 = new MenuHeaderRendererKt$LegacyV4MenuHeaderContent$2$1(m1Var, yVar, g1Var, g1Var2, null);
                i0Var.t0(menuHeaderRendererKt$LegacyV4MenuHeaderContent$2$1);
            } else {
                g1Var = g1Var5;
                g1Var2 = g1Var6;
                h0Var = h0Var3;
                menuHeaderRendererKt$LegacyV4MenuHeaderContent$2$1 = objU5;
            }
            androidx.compose.runtime.j.h(boolValueOf2, numValueOf, numValueOf2, (Function2) menuHeaderRendererKt$LegacyV4MenuHeaderContent$2$1, i0Var);
            int i13 = g0.f75448a[menuHeaderToolbarContentTone.ordinal()];
            if (i13 == 1) {
                i0Var.j0(-317661015);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else if (i13 == 2) {
                i0Var.j0(-317658325);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jA = wVar.B();
                i0Var.s(false);
            } else {
                if (i13 != 3) {
                    throw defpackage.w.y(-317663830, i0Var, false);
                }
                i0Var.j0(-317654536);
                i0Var.j0(468356887);
                jA = com.swiggy.gandalf.widgets.v2.h.f(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), 0.75f, 14);
                i0Var.s(false);
            }
            boolean z6 = menuHeaderToolbarContentTone == MenuHeaderToolbarContentTone.Light;
            if (h0Var != null) {
                i0Var.j0(-1257001630);
                i0Var.j0(468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                g1Var3 = g1Var;
                androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(wVar2.Q0(), i0Var, 468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                m0VarZ = com.moengage.pushbase.a.z(kotlin.collections.a0.j(a0VarM, new androidx.compose.ui.graphics.a0(wVar3.Q0())), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                i0Var.s(false);
            } else {
                g1Var3 = g1Var;
                if (z3 && zT) {
                    i0Var.j0(-1256839531);
                    i0Var.s(false);
                    long j2 = in.swiggy.android.dls.compose.theme.a.v;
                    m0VarZ = com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j2), new androidx.compose.ui.graphics.a0(j2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                } else {
                    i0Var.j0(-1256590446);
                    i0Var.j0(468356887);
                    z2 z2Var2 = in.swiggy.android.dls.compose.theme.i0.b;
                    androidx.compose.ui.graphics.a0 a0VarM2 = com.swiggy.gandalf.widgets.v2.h.m(com.swiggy.gandalf.widgets.v2.h.f(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var2), 0.12f, 14), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var2);
                    i0Var.s(false);
                    m0VarZ = com.moengage.pushbase.a.z(kotlin.collections.a0.j(a0VarM2, new androidx.compose.ui.graphics.a0(wVar4.r0())), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    i0Var.s(false);
                }
            }
            androidx.compose.ui.q qVarB0 = b0(z4, i0Var);
            androidx.compose.ui.n nVar5 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar5, 1.0f);
            g1 g1Var7 = g1Var3;
            boolean zG3 = i0Var.g(g1Var7);
            Object objU6 = i0Var.U();
            if (zG3 || objU6 == w0Var4) {
                in.swiggy.android.compose.mrocart.r rVar = new in.swiggy.android.compose.mrocart.r(g1Var7, 4);
                i0Var.t0(rVar);
                obj = rVar;
            } else {
                obj = objU6;
            }
            androidx.compose.ui.q qVarThen = androidx.compose.ui.draw.n.a(androidx.compose.ui.layout.f0.h(qVarE, (Function1) obj).then(qVarB0).then(StringsKt.T(m1Var.M) ? nVar5 : androidx.compose.ui.semantics.r.b(nVar5, false, new in.swiggy.android.widget.faq.compose.a(m1Var, 29))), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 44.0f, 44.0f, 3)).then(z4 != 0 ? nVar5 : androidx.compose.foundation.p.c(nVar5, m0VarZ, null, 6));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function6 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            Function2 function7 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function8);
            Integer numValueOf3 = Integer.valueOf(iHashCode);
            Function2 function9 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf3, function9);
            Function1 function10 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function10);
            in.swiggy.android.widget.menu.header.compose.kit.h0 h0Var4 = h0Var;
            Function2 function11 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function11);
            String str3 = m1Var.f75572c;
            if (h0Var4 != null || z4) {
                str3 = null;
            }
            if (str3 == null) {
                str3 = "";
            }
            A(str3, i0Var, 6);
            if (h0Var4 != null || z4) {
                z2 = false;
                i0Var.j0(320427908);
            } else {
                i0Var.j0(357460539);
                p(m1Var.O, i0Var, 6);
                z2 = false;
            }
            i0Var.s(z2);
            if (!((Boolean) h1Var2.getValue()).booleanValue() || StringsKt.T(str2)) {
                function2 = function8;
                g1Var4 = g1Var2;
                nVar = nVar5;
                function1 = function10;
                function3 = function9;
                function4 = function11;
                androidx.compose.runtime.i0 i0Var3 = i0Var;
                function0 = function6;
                function5 = function7;
                w0Var = w0Var4;
                i4 = i12;
                r15 = 0;
                h1Var = null;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                i0Var3.j0(320427908);
                r5 = i0Var3;
            } else {
                i0Var.j0(357619724);
                com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str2), null, i0Var, 0, 62);
                com.airbnb.lottie.j value = lVarG.getValue();
                g1 g1Var8 = g1Var2;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(value, false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var, 958);
                com.airbnb.lottie.j value2 = lVarG.getValue();
                androidx.compose.ui.q qVarG = n2.g(n2.e(nVar5, 1.0f), P);
                boolean zG4 = i0Var.g(fVarA);
                Object objU7 = i0Var.U();
                Object obj8 = objU7;
                if (zG4 || objU7 == w0Var4) {
                    in.swiggy.address.ui.editaddressV2.a aVar = new in.swiggy.address.ui.editaddressV2.a(fVarA, 18);
                    i0Var.t0(aVar);
                    obj8 = aVar;
                }
                i4 = i12;
                function3 = function9;
                function1 = function10;
                function2 = function8;
                g1Var4 = g1Var8;
                nVar = nVar5;
                function4 = function11;
                function0 = function6;
                function5 = function7;
                w0Var = w0Var4;
                h1Var = null;
                com.airbnb.lottie.compose.c.c(value2, (Function0) obj8, qVarG, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7681d, false, false, null, null, false, i0Var, 384, 48, 129016);
                r5 = i0Var;
                r15 = 0;
            }
            r5.s(r15);
            in.swiggy.android.widget.menu.header.compose.kit.h1 h1Var3 = m1Var.f75575f;
            in.swiggy.android.widget.menu.header.compose.kit.h1 h1Var4 = (h1Var3 == null || !h1Var3.f75536h) ? h1Var : h1Var3;
            if (h1Var4 == null) {
                r5.j0(358314278);
                r5.s(r15);
                nVar2 = nVar;
                i5 = 468356887;
                f3 = 1.0f;
            } else {
                r5.j0(358314279);
                if (h1Var4.f75540l) {
                    r5.j0(-640370820);
                    i5 = 468356887;
                    r5.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) r5.k(in.swiggy.android.dls.compose.theme.i0.b);
                    r5.s(r15);
                    jF = androidx.compose.ui.graphics.a0.c(0.5f, wVar5.Q1(), 14);
                    r5.s(r15);
                } else {
                    i5 = 468356887;
                    r5.j0(-640252741);
                    r5.j0(468356887);
                    jF = com.swiggy.gandalf.widgets.v2.h.f(r5, r15, (in.swiggy.android.dls.compose.theme.w) r5.k(in.swiggy.android.dls.compose.theme.i0.b), 0.3f, 14);
                    r5.s(r15);
                }
                nVar2 = nVar;
                f3 = 1.0f;
                M(h1Var4, jF, androidx.compose.foundation.layout.k.o(com.facebook.appevents.codeless.i.L(androidx.compose.foundation.layout.w.f3660a.a(nVar2, androidx.compose.ui.b.b), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fI0 + (h1Var4.f75539k ? Z : a0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), r5, 0);
                r5.s(r15);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar2, f3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fI0 + f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 18.0f, 5);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, r5, r15);
            int iHashCode2 = Long.hashCode(r5.T);
            androidx.compose.runtime.internal.k kVarM2 = r5.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(r5, qVarO);
            r5.n0();
            if (r5.S) {
                r5.l(function0);
            } else {
                r5.w0();
            }
            androidx.compose.runtime.j.r(r5, a0VarA, function5);
            androidx.compose.runtime.j.r(r5, kVarM2, function2);
            androidx.activity.a.u(iHashCode2, r5, function3, r5, function1);
            androidx.compose.runtime.j.r(r5, qVarD2, function4);
            int i14 = (r5.g(y2Var2) ? 1 : 0) | (i11 == 4 ? 1 : r15);
            Object objU8 = r5.U();
            w0 w0Var5 = w0Var;
            Object obj9 = objU8;
            if (i14 != 0 || objU8 == w0Var5) {
                r rVar2 = new r(m1Var, y2Var2, r15);
                r5.t0(rVar2);
                obj9 = rVar2;
            }
            int i15 = i10 & 126;
            ?? r8 = r5;
            s(m1Var, yVar, jA, z6, androidx.compose.ui.graphics.i0.h(nVar2, (Function1) obj9), r8, i15);
            ?? r9 = r8;
            if (h0Var4 == null) {
                r9.j0(594969371);
                r9.s(r15);
                i6 = i15;
                nVar3 = nVar2;
                y2Var = y2Var2;
                w0Var2 = w0Var5;
                r6 = r9;
            } else {
                r9.j0(594969372);
                r9.j0(i5);
                in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) r9.k(in.swiggy.android.dls.compose.theme.i0.b);
                r9.s(r15);
                androidx.compose.ui.graphics.painter.b bVar = new androidx.compose.ui.graphics.painter.b(wVar6.Q0());
                i6 = i15;
                nVar3 = nVar2;
                w0Var2 = w0Var5;
                y2Var = y2Var2;
                coil.compose.l.b(c0((Context) r9.k(AndroidCompositionLocals_androidKt.b), h0Var4.b), in.swiggy.android.widget.instamart.grid.di.a.A(r9, k0.menu_header_group_order_ftue), n2.g(n2.e(nVar2, f3), 120.0f), bVar, bVar, null, null, null, androidx.compose.ui.b.f6881d, androidx.compose.ui.layout.o.b, null, r9, 805343616, 6, 14816);
                ?? r10 = r9;
                r10.s(r15);
                r6 = r10;
            }
            m1Var2 = m1Var;
            if (!z4 || StringsKt.T(m1Var2.K)) {
                yVar2 = yVar;
                i7 = i4;
                w0Var3 = w0Var2;
                nVar4 = nVar3;
                i8 = 32;
                r6.j0(596246603);
                n1.a(r6, n2.g(nVar4, g0(m1Var2)));
                r6.s(r15);
                r7 = r6;
            } else {
                r6.j0(595730174);
                String str4 = m1Var2.K;
                boolean z7 = m1Var2.L;
                i7 = i4;
                i8 = 32;
                ?? r13 = i7 == 32 ? 1 : r15;
                Object objU9 = r6.U();
                w0Var3 = w0Var2;
                if (r13 != 0 || objU9 == w0Var3) {
                    yVar2 = yVar;
                    in.swiggy.android.widget.im.cross.sell.compose.a aVar2 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar2, 17);
                    r6.t0(aVar2);
                    obj3 = aVar2;
                } else {
                    yVar2 = yVar;
                    obj3 = objU9;
                }
                Function0 function12 = (Function0) obj3;
                ?? r14 = i7 == 32 ? 1 : r15;
                Object objU10 = r6.U();
                Object obj10 = objU10;
                if (r14 != 0 || objU10 == w0Var3) {
                    in.swiggy.android.widget.im.cross.sell.compose.a aVar3 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar2, 18);
                    r6.t0(aVar3);
                    obj10 = aVar3;
                }
                Function0 function13 = (Function0) obj10;
                y2 y2Var3 = y2Var;
                boolean zG5 = r6.g(y2Var3);
                Object objU11 = r6.U();
                Object obj11 = objU11;
                if (zG5 || objU11 == w0Var3) {
                    s sVar = new s(y2Var3, r15);
                    r6.t0(sVar);
                    obj11 = sVar;
                }
                nVar4 = nVar3;
                ?? r11 = r6;
                c(str4, z7, function12, function13, androidx.compose.ui.graphics.i0.h(nVar4, (Function1) obj11), r11, 0);
                ?? r12 = r11;
                r12.s(r15);
                r7 = r12;
            }
            g1 g1Var9 = g1Var4;
            boolean zG6 = r7.g(g1Var9);
            Object objU12 = r7.U();
            if (zG6 || objU12 == w0Var3) {
                i9 = 6;
                in.swiggy.android.compose.mrocart.r rVar3 = new in.swiggy.android.compose.mrocart.r(g1Var9, 6);
                r7.t0(rVar3);
                obj2 = rVar3;
            } else {
                i9 = 6;
                obj2 = objU12;
            }
            x(m1Var2, yVar2, (Function1) obj2, r7, i6);
            r7.s(true);
            in.swiggy.android.widget.menu.header.compose.kit.i1 i1Var = m1Var2.W;
            if (i1Var == null) {
                r7.j0(361531334);
            } else {
                r7.j0(361531335);
                ?? r3 = i7 == i8 ? 1 : r15;
                Object objU13 = r7.U();
                Object obj12 = objU13;
                if (r3 != 0 || objU13 == w0Var3) {
                    in.swiggy.android.widget.im.cross.sell.compose.a aVar4 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar2, 19);
                    r7.t0(aVar4);
                    obj12 = aVar4;
                }
                O(i1Var, (Function0) obj12, r7, i9);
            }
            r7.s(r15);
            r7.s(true);
            qVar2 = nVar4;
            r4 = r7;
        } else {
            m1Var2 = m1Var;
            yVar2 = yVar;
            androidx.compose.runtime.i0 i0Var4 = i0Var;
            i0Var4.c0();
            qVar2 = qVar;
            r4 = i0Var4;
        }
        y1 y1VarW = r4.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(m1Var2, yVar2, qVar2, i2, 9);
        }
    }

    public static final void w(m1 m1Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        m1 m1Var2;
        k kVar;
        y1 y1VarW;
        androidx.compose.ui.n nVar;
        String str;
        boolean z2;
        boolean z3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1342460932);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(m1Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z4 = m1Var.S;
            String str2 = m1Var.o;
            String str3 = m1Var.n;
            if (!z4 || (StringsKt.T(str3) && StringsKt.T(str2))) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    kVar = new k(m1Var, qVar, i2, 2);
                }
            } else {
                Object objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.meals.compose.factory.f(22);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVar, (Function1) objU);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.o, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                Function2 function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
                Function2 function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function4 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
                Function1 function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function1);
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function5);
                boolean zT = StringsKt.T(str3);
                androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                if (zT) {
                    nVar = nVar2;
                    str = str2;
                    z2 = false;
                    z3 = true;
                    i0Var.j0(141127356);
                    i0Var.s(false);
                } else {
                    i0Var.j0(222794314);
                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(9.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(nVar2, f75466k), androidx.compose.foundation.shape.g.b(f75467l)), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, e0(str3)), androidx.compose.ui.graphics.i0.b));
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar2);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                    androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_star, i0Var, 0), null, n2.o(nVar2, n), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                    n1.a(i0Var, n2.s(nVar2, 2.0f));
                    str = str2;
                    z2 = false;
                    nVar = nVar2;
                    z3 = true;
                    com.facebook.internal.x.g(m1Var.n, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.COLOR_BACKGROUND_PRIMARY, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                    i0Var = i0Var;
                    a1.x(i0Var, true, true, false);
                }
                if (StringsKt.T(str)) {
                    m1Var2 = m1Var;
                    i0Var.j0(141127356);
                } else {
                    x0.D(i0Var, 223942337, nVar, 2.0f, i0Var);
                    m1Var2 = m1Var;
                    androidx.compose.runtime.i0 i0Var2 = i0Var;
                    com.facebook.internal.x.g(m1Var2.o, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8104);
                    i0Var = i0Var2;
                }
                i0Var.s(z2);
                i0Var.s(z3);
                qVar2 = qVar;
            }
            y1VarW.f6839d = kVar;
        }
        qVar2 = qVar;
        m1Var2 = m1Var;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            kVar = new k(m1Var2, qVar2, i2, 3);
            y1VarW.f6839d = kVar;
        }
    }

    public static final void x(m1 m1Var, in.swiggy.android.widget.compose.kit.y yVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1515230362);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(m1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(22.0f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            boolean z2 = (i3 & 896) == 256;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new in.swiggy.android.mvvm.lifecycle.b(11, function1);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.n.e(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.layout.f0.h(qVarE, (Function1) objU)), 2.0f, fVarB, false, 0L, 0L, 28), fVarB);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            in.swiggy.android.widget.menu.header.compose.kit.i0 i0Var2 = m1Var.t;
            e1 e1Var = m1Var.s;
            in.swiggy.android.widget.menu.header.compose.kit.f0 f0Var = i0Var2 instanceof in.swiggy.android.widget.menu.header.compose.kit.f0 ? (in.swiggy.android.widget.menu.header.compose.kit.f0) i0Var2 : null;
            if (f0Var == null) {
                i0Var.j0(-1032117635);
            } else {
                i0Var.j0(-1032117634);
                a(f0Var, yVar, i0Var, i3 & 112);
            }
            i0Var.s(false);
            int i4 = i3 & 14;
            z(m1Var, i0Var, i4);
            N(m1Var, true, i0Var, i4 | 48);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, e1Var == null ? 18.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5);
            int i5 = i3;
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            int i6 = i5 & 112;
            y(m1Var, yVar, i0Var, i5 & 126);
            in.swiggy.android.widget.menu.header.compose.kit.e0 e0Var = m1Var.G;
            if (e0Var == null) {
                i0Var.j0(-720933011);
            } else {
                x0.D(i0Var, -720933010, nVar, 8.0f, i0Var);
                boolean z3 = i6 == 32;
                Object objU2 = i0Var.U();
                if (z3 || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 27);
                    i0Var.t0(objU2);
                }
                l(e0Var, (Function0) objU2, androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), i0Var, 384);
            }
            i0Var.s(false);
            l1 l1Var = m1Var.D;
            if (l1Var == null) {
                i0Var.j0(-720545697);
            } else {
                i0Var.j0(-720545696);
                a0(l1Var, i0Var, 0);
            }
            i0Var.s(false);
            in.swiggy.android.widget.menu.header.compose.kit.d0 d0Var = m1Var.E;
            if (d0Var == null) {
                i0Var.j0(-720416210);
            } else {
                i0Var.j0(-720416209);
                k(d0Var, yVar, i0Var, i6);
            }
            i0Var.s(false);
            i0Var.s(true);
            if (e1Var == null) {
                i0Var.j0(-1030730757);
            } else {
                x0.D(i0Var, -1030730756, nVar, 9.0f, i0Var);
                u(e1Var, i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t(m1Var, yVar, function1, i2, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x030a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:46:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x0145  */
    /* JADX WARN: Code duplicated, block: B:55:0x017b  */
    /* JADX WARN: Code duplicated, block: B:56:0x017f  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0225  */
    /* JADX WARN: Code duplicated, block: B:76:0x0229  */
    /* JADX WARN: Code duplicated, block: B:79:0x0256  */
    /* JADX WARN: Code duplicated, block: B:80:0x025a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0288  */
    /* JADX WARN: Code duplicated, block: B:84:0x028a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0291  */
    /* JADX WARN: Code duplicated, block: B:90:0x0296  */
    /* JADX WARN: Code duplicated, block: B:91:0x0299  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ae  */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00c5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static final void y(m1 m1Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        m1 m1Var2;
        ?? r1;
        androidx.compose.runtime.i0 i0Var;
        String str;
        String str2;
        String str3;
        ArrayList arrayList;
        String strB0;
        androidx.compose.ui.n nVar;
        boolean zG;
        Object objU;
        w0 w0Var;
        Function0 function0;
        in.swiggy.android.widget.menu.header.compose.kit.h1 h1Var;
        String str4;
        int i3;
        boolean z2;
        Object objU2;
        boolean z3;
        Object objU3;
        w0 w0Var2;
        boolean z4;
        androidx.compose.ui.n nVar2;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-575641565);
        int i4 = (i2 & 6) == 0 ? i2 | (i0Var3.g(m1Var) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var3.g(yVar) ? 32 : 16;
        }
        int i5 = i4;
        if (i0Var3.Z(i5 & 1, (i5 & 19) != 18)) {
            String str5 = m1Var.n;
            boolean z5 = m1Var.r;
            String str6 = m1Var.q;
            String str7 = m1Var.o;
            if (StringsKt.T(str5) || StringsKt.T(str7)) {
                if (StringsKt.T(str5)) {
                    i0Var3.j0(859260142);
                    i0Var3.s(false);
                    str = str7;
                } else {
                    i0Var3.j0(859259241);
                    i0Var3.s(false);
                }
                String str8 = m1Var.f75578i;
                String str9 = m1Var.f75579j;
                String str10 = m1Var.R;
                String str11 = m1Var.f75580k;
                if (z5 || StringsKt.T(str6)) {
                    str2 = null;
                } else {
                    str2 = str6;
                }
                if (str2 == null) {
                    i0Var3.j0(867527289);
                    i0Var3.s(false);
                    str3 = null;
                } else {
                    i0Var3.j0(867527290);
                    String str12 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, k0.menu_header_serves_prefix) + " " + str2;
                    i0Var3.s(false);
                    str3 = str12;
                }
                ArrayList arrayListS = CollectionsKt.S(kotlin.collections.a0.j(str8, str, str9, str10, str11, str3));
                arrayList = new ArrayList();
                for (Object obj : arrayListS) {
                    if (!StringsKt.T((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                strB0 = CollectionsKt.b0(arrayList, " ", null, null, null, 62);
                nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f));
                zG = i0Var3.g(strB0);
                objU = i0Var3.U();
                w0Var = androidx.compose.runtime.l.f6605a;
                if (zG || objU == w0Var) {
                    objU = new in.swiggy.android.header_widget.c(strB0, 27);
                    i0Var3.t0(objU);
                }
                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarM, false, (Function1) objU);
                androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                int iHashCode = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarB);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                Function2 function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var3, a0VarA, function2);
                Function2 function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var3, kVarM, function3);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function4 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var3, numValueOf, function4);
                Function1 function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var3, function1);
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var3, qVarD, function5);
                List list = m1Var.A;
                boolean z6 = m1Var.B;
                h1Var = m1Var.f75575f;
                if (h1Var != null) {
                    str4 = h1Var.f75533e;
                } else {
                    str4 = null;
                }
                if (str4 == null) {
                    str4 = "";
                }
                boolean zT = StringsKt.T(str4);
                i3 = i5 & 112;
                if (i3 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objU2 = i0Var3.U();
                if (z2 || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 15);
                    i0Var3.t0(objU2);
                }
                b(list, z6, zT, (Function0) objU2, i0Var3, 0);
                androidx.compose.ui.q qVarL = com.swiggy.gandalf.widgets.v2.h.l(nVar, 4.0f, i0Var3, nVar, 1.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var3, 48);
                int iHashCode2 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarL);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var3, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var3, function4, i0Var3, function1);
                r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var3, qVarD2, function5, 1.0f, true);
                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
                int iHashCode3 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var3, r1VarH);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function0);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, a0VarA2, function2);
                androidx.compose.runtime.j.r(i0Var3, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var3, function4, i0Var3, function1);
                androidx.compose.runtime.j.r(i0Var3, qVarD3, function5);
                B(MenuHeaderBadgePosition.ABOVE_RX_NAME, null, i0Var3, 6);
                int i6 = 14;
                int i7 = i5 & 14;
                int i8 = i7 | 48;
                S(m1Var, i0Var3, i8);
                n1.a(i0Var3, n2.g(nVar, f75461f));
                if (i3 == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objU3 = i0Var3.U();
                if (z3) {
                    w0Var2 = w0Var;
                } else {
                    w0Var2 = w0Var;
                    if (objU3 == w0Var2) {
                    }
                    t(m1Var, (Function0) objU3, i0Var3, i7);
                    if (z5 || StringsKt.T(str6)) {
                        z4 = false;
                        nVar2 = nVar;
                        i0Var3.j0(-1292900145);
                        i0Var2 = i0Var3;
                    } else {
                        x0.D(i0Var3, -1218606134, nVar, 8.0f, i0Var3);
                        String str13 = m1Var.q;
                        TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                        TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                        androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                        Object objU4 = i0Var3.U();
                        if (objU4 == w0Var2) {
                            objU4 = new in.swiggy.android.widget.meals.compose.factory.f(i6);
                            i0Var3.t0(objU4);
                        }
                        z4 = false;
                        nVar2 = nVar;
                        com.facebook.internal.x.g(str13, textStyleV2, textColor, androidx.compose.ui.semantics.r.a(qVarE, (Function1) objU4), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8096);
                        i0Var2 = i0Var3;
                    }
                    i0Var2.s(z4);
                    i0Var2.s(true);
                    n1.a(i0Var2, n2.s(nVar2, 12.0f));
                    m1Var2 = m1Var;
                    w(m1Var2, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var2, i8);
                    i0Var2.s(true);
                    i0Var2.s(true);
                    r1 = z4;
                    i0Var = i0Var2;
                }
                objU3 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 16);
                i0Var3.t0(objU3);
                t(m1Var, (Function0) objU3, i0Var3, i7);
                if (z5) {
                    z4 = false;
                    nVar2 = nVar;
                    i0Var3.j0(-1292900145);
                    i0Var2 = i0Var3;
                } else {
                    z4 = false;
                    nVar2 = nVar;
                    i0Var3.j0(-1292900145);
                    i0Var2 = i0Var3;
                }
                i0Var2.s(z4);
                i0Var2.s(true);
                n1.a(i0Var2, n2.s(nVar2, 12.0f));
                m1Var2 = m1Var;
                w(m1Var2, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var2, i8);
                i0Var2.s(true);
                i0Var2.s(true);
                r1 = z4;
                i0Var = i0Var2;
            } else {
                i0Var3.j0(859254636);
                str5 = str5 + " " + in.swiggy.android.widget.instamart.grid.di.a.z(k0.menu_header_enclosing_brackets, new Object[]{str7}, i0Var3);
                i0Var3.s(false);
            }
            str = str5;
            String str14 = m1Var.f75578i;
            String str15 = m1Var.f75579j;
            String str16 = m1Var.R;
            String str17 = m1Var.f75580k;
            if (z5) {
                str2 = null;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                i0Var3.j0(867527289);
                i0Var3.s(false);
                str3 = null;
            } else {
                i0Var3.j0(867527290);
                String str18 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, k0.menu_header_serves_prefix) + " " + str2;
                i0Var3.s(false);
                str3 = str18;
            }
            ArrayList arrayListS2 = CollectionsKt.S(kotlin.collections.a0.j(str14, str, str15, str16, str17, str3));
            arrayList = new ArrayList();
            while (r3.hasNext()) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
            strB0 = CollectionsKt.b0(arrayList, " ", null, null, null, 62);
            nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarM2 = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f));
            zG = i0Var3.g(strB0);
            objU = i0Var3.U();
            w0Var = androidx.compose.runtime.l.f6605a;
            if (zG) {
                objU = new in.swiggy.android.header_widget.c(strB0, 27);
                i0Var3.t0(objU);
            } else {
                objU = new in.swiggy.android.header_widget.c(strB0, 27);
                i0Var3.t0(objU);
            }
            androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarM2, false, (Function1) objU);
            androidx.compose.ui.e eVar2 = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar2, eVar2, i0Var3, 0);
            int iHashCode4 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarB2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, a0VarA3, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM4, function7);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf2, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD4, function10);
            List list2 = m1Var.A;
            boolean z7 = m1Var.B;
            h1Var = m1Var.f75575f;
            if (h1Var != null) {
                str4 = h1Var.f75533e;
            } else {
                str4 = null;
            }
            if (str4 == null) {
                str4 = "";
            }
            boolean zT2 = StringsKt.T(str4);
            i3 = i5 & 112;
            if (i3 == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objU2 = i0Var3.U();
            if (z2) {
                objU2 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 15);
                i0Var3.t0(objU2);
            } else {
                objU2 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 15);
                i0Var3.t0(objU2);
            }
            b(list2, z7, zT2, (Function0) objU2, i0Var3, 0);
            androidx.compose.ui.q qVarL2 = com.swiggy.gandalf.widgets.v2.h.l(nVar, 4.0f, i0Var3, nVar, 1.0f);
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var3, 48);
            int iHashCode5 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var3.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var3, qVarL2);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA2, function6);
            androidx.compose.runtime.j.r(i0Var3, kVarM5, function7);
            androidx.activity.a.u(iHashCode5, i0Var3, function8, i0Var3, function9);
            r1 r1VarH2 = com.swiggy.gandalf.widgets.v2.h.h(i0Var3, qVarD5, function10, 1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA4 = androidx.compose.foundation.layout.z.a(dVar2, eVar2, i0Var3, 0);
            int iHashCode6 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM6 = i0Var3.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var3, r1VarH2);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA4, function6);
            androidx.compose.runtime.j.r(i0Var3, kVarM6, function7);
            androidx.activity.a.u(iHashCode6, i0Var3, function8, i0Var3, function9);
            androidx.compose.runtime.j.r(i0Var3, qVarD6, function10);
            B(MenuHeaderBadgePosition.ABOVE_RX_NAME, null, i0Var3, 6);
            int i9 = 14;
            int i10 = i5 & 14;
            int i11 = i10 | 48;
            S(m1Var, i0Var3, i11);
            n1.a(i0Var3, n2.g(nVar, f75461f));
            if (i3 == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            objU3 = i0Var3.U();
            if (z3) {
                w0Var2 = w0Var;
                if (objU3 == w0Var2) {
                }
                t(m1Var, (Function0) objU3, i0Var3, i10);
                if (z5) {
                    z4 = false;
                    nVar2 = nVar;
                    i0Var3.j0(-1292900145);
                    i0Var2 = i0Var3;
                } else {
                    z4 = false;
                    nVar2 = nVar;
                    i0Var3.j0(-1292900145);
                    i0Var2 = i0Var3;
                }
                i0Var2.s(z4);
                i0Var2.s(true);
                n1.a(i0Var2, n2.s(nVar2, 12.0f));
                m1Var2 = m1Var;
                w(m1Var2, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var2, i11);
                i0Var2.s(true);
                i0Var2.s(true);
                r1 = z4;
                i0Var = i0Var2;
            } else {
                w0Var2 = w0Var;
            }
            objU3 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 16);
            i0Var3.t0(objU3);
            t(m1Var, (Function0) objU3, i0Var3, i10);
            if (z5) {
                z4 = false;
                nVar2 = nVar;
                i0Var3.j0(-1292900145);
                i0Var2 = i0Var3;
            } else {
                z4 = false;
                nVar2 = nVar;
                i0Var3.j0(-1292900145);
                i0Var2 = i0Var3;
            }
            i0Var2.s(z4);
            i0Var2.s(true);
            n1.a(i0Var2, n2.s(nVar2, 12.0f));
            m1Var2 = m1Var;
            w(m1Var2, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var2, i11);
            i0Var2.s(true);
            i0Var2.s(true);
            r1 = z4;
            i0Var = i0Var2;
        } else {
            m1Var2 = m1Var;
            r1 = 0;
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(m1Var2, yVar, i2, r1);
        }
    }

    public static final void z(m1 m1Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        m1 m1Var2;
        n nVar;
        y1 y1VarW;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1503023203);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(m1Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            in.swiggy.android.widget.menu.header.compose.kit.a aVar = (in.swiggy.android.widget.menu.header.compose.kit.a) ((y2) i0Var.k(in.swiggy.android.widget.menu.header.compose.kit.b.f75487a)).getValue();
            boolean z2 = m1Var.p == MenuHeaderPresentation.Modern && ((m1Var.t instanceof in.swiggy.android.widget.menu.header.compose.kit.f0) || aVar.f75483i);
            if (!aVar.f75476a || z2) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    nVar = new n(m1Var, i2, 2);
                }
            } else {
                androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                com.facebook.internal.x.g(aVar.f75477c, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.COLOR_PRIMARY, androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
                androidx.compose.ui.q qVarG = n2.g(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, com.swiggy.gandalf.widgets.v2.h.l(nVar2, 8.0f, i0Var, nVar2, 1.0f)), 1.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, wVar.S(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
                i0Var.s(true);
                m1Var2 = m1Var;
            }
            y1VarW.f6839d = nVar;
        }
        m1Var2 = m1Var;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            nVar = new n(m1Var2, i2, 3);
            y1VarW.f6839d = nVar;
        }
    }
}
