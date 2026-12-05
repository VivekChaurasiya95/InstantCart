package in.swiggy.address.searchLocation.ui.common;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.y2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.p;
import androidx.compose.foundation.text.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.focus.r;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.h0;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.network.interceptors.v;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h {
    public static final void a(final q qVar, final d0 d0Var, final Function0 function0, final boolean z, final String str, final boolean z2, final Function0 function1, final Function1 function2, final boolean z3, final float f2, final float f3, final boolean z4, m mVar, final int i2) {
        i0 i0Var;
        long jK1;
        d0Var.getClass();
        function0.getClass();
        str.getClass();
        function1.getClass();
        function2.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(251207413);
        int i3 = i2 | (i0Var2.g(d0Var) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128) | (i0Var2.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(str) ? 16384 : 8192) | (i0Var2.h(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.i(function1) ? 1048576 : 524288) | (i0Var2.i(function2) ? 8388608 : 4194304) | (i0Var2.h(z3) ? 67108864 : 33554432) | (i0Var2.d(f2) ? 536870912 : 268435456);
        if (i0Var2.Z(i3 & 1, ((306783379 & i3) == 306783378 && (((i0Var2.h(z4) ? ' ' : (char) 16) | (i0Var2.d(f3) ? (char) 4 : (char) 2)) & 19) == 18) ? false : true)) {
            WeakHashMap weakHashMap = y2.v;
            final float fD = z2.h(com.moengage.core.internal.utils.a.q(i0Var2).f3698g, i0Var2).d();
            final boolean zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var2.k(s.f37745a));
            final h1 h1VarW = t.w(function0, i0Var2);
            boolean z5 = (i3 & 112) == 32;
            Object objU = i0Var2.U();
            if (z5 || objU == l.f6605a) {
                objU = t.h(new androidx.compose.foundation.lazy.e(d0Var, 2));
                i0Var2.t0(objU);
            }
            androidx.compose.runtime.y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) ((androidx.compose.runtime.y2) objU).getValue()).booleanValue() ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, "backgroundAlpha", null, i0Var2, 3072, 22);
            float fFloatValue = ((Number) y2VarB.getValue()).floatValue() * 4.0f;
            if (zF) {
                i0Var2.j0(1888160595);
                i0Var2.j0(468356887);
                w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jK1 = wVar.K1();
                i0Var2.s(false);
            } else {
                i0Var2.j0(1888223370);
                i0Var2.s(false);
                jK1 = a0.f7009e;
            }
            u.b(qVar, null, a0.c(((Number) y2VarB.getValue()).floatValue(), jK1, 14), 0L, null, fFloatValue, androidx.compose.runtime.internal.g.d(1993573425, new Function2() { // from class: in.swiggy.address.searchLocation.ui.common.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    m mVar2 = (m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
                        int iHashCode = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                        n nVar = n.b;
                        q qVarD = j.d(i0Var3, nVar);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function3 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function3);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                        q qVarM = k.m(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fD + 26.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                        Function0 function4 = (Function0) h1VarW.getValue();
                        boolean z6 = z;
                        boolean z7 = z2;
                        boolean z8 = zF;
                        h.d(qVarM, z6, z7, function4, z8, i0Var3, 0);
                        h.b(str, function1, function2, k.m(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 5)), null, z3, d0Var, z4, z8, i0Var3, 0);
                        i0Var3.s(true);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var2, 1572870, 26);
            i0Var = i0Var2;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(d0Var, function0, z, str, z2, function1, function2, z3, f2, f3, z4, i2) { // from class: in.swiggy.address.searchLocation.ui.common.b
                public final /* synthetic */ d0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f28700c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f28701d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f28702e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f28703f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function0 f28704g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function1 f28705h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ boolean f28706i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ float f28707j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ float f28708k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ boolean f28709l;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(7);
                    h.a(this.f28699a, this.b, this.f28700c, this.f28701d, this.f28702e, this.f28703f, this.f28704g, this.f28705h, this.f28706i, this.f28707j, this.f28708k, this.f28709l, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final String str, Function0 function0, final Function1 function1, q qVar, String str2, boolean z, final d0 d0Var, final boolean z2, final boolean z3, m mVar, int i2) {
        i0 i0Var;
        String str3;
        long jI0;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(988905469);
        int i3 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | (i0Var2.g(qVar) ? Barcode.FORMAT_PDF417 : 1024) | 24576 | (i0Var2.h(z) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.g(d0Var) ? 1048576 : 524288) | (i0Var2.h(z2) ? 8388608 : 4194304) | (i0Var2.h(z3) ? 67108864 : 33554432);
        if (i0Var2.Z(i3 & 1, (38347923 & i3) != 38347922)) {
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = defpackage.w.d(i0Var2);
            }
            r rVar = (r) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                i0Var2.t0(objU2);
            }
            final kotlinx.coroutines.d0 d0Var2 = (kotlinx.coroutines.d0) objU2;
            j0 j0Var = (j0) i0Var2.k(k0.f44780a);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z4 = (i3 & 458752) == 131072;
            Object objU3 = i0Var2.U();
            if (z4 || objU3 == w0Var) {
                objU3 = new AppBarWithSearchKt$SearchBar$1$1(z, rVar, null);
                i0Var2.t0(objU3);
            }
            androidx.compose.runtime.j.g(i0Var2, boolValueOf, (Function2) objU3);
            b1 b1VarB = b1.b(com.google.android.gms.dynamite.f.r0(i0Var2).r, 0L, 0L, null, null, 0L, 0, 0L, new h0(true), null, 16252927);
            if (z3) {
                i0Var2.j0(1302994512);
                jI0 = com.google.android.gms.dynamite.f.b0(i0Var2).z0();
                i0Var2.s(false);
            } else {
                i0Var2.j0(1303053598);
                jI0 = u.i0(CardThemeColor.COLOR_BORDER_SECONDARY, i0Var2);
                i0Var2.s(false);
            }
            final androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var2, j0Var.f44774d));
            q qVarG = n2.g(n2.e(qVar, 1.0f), 48.0f);
            boolean zI = i0Var2.i(view) | ((i3 & 112) == 32);
            Object objU4 = i0Var2.U();
            if (zI || objU4 == w0Var) {
                objU4 = new in.swiggy.address.formV2.ui.buildingPhoto.f(8, view, function0);
                i0Var2.t0(objU4);
            }
            final long j2 = jI0;
            i0Var = i0Var2;
            androidx.compose.foundation.text.k.b(str, function1, in.swiggy.android.menu.header.s.l(androidx.compose.ui.focus.t.c(v.v(qVarG, (Function0) objU4), rVar), "search_bar"), false, false, b1.b(b1VarB, com.google.android.gms.dynamite.f.b0(i0Var2).M1(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), androidx.compose.foundation.text.h1.f4731e, g1.f4721g, true, 0, 0, null, null, null, new androidx.compose.ui.graphics.b1(com.google.android.gms.dynamite.f.b0(i0Var2).T0()), androidx.compose.runtime.internal.g.d(51119162, new kotlin.jvm.functions.c() { // from class: in.swiggy.address.searchLocation.ui.common.d
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    long jA;
                    Function2 function2;
                    Function2 function3;
                    Function0 function4;
                    Function2 function5;
                    boolean z5;
                    boolean z6;
                    Function2 function6 = (Function2) obj;
                    m mVar2 = (m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    function6.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((i0) mVar2).i(function6) ? 4 : 2;
                    }
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        n nVar = n.b;
                        q qVarG2 = n2.g(n2.e(nVar, 1.0f), 48.0f);
                        long j3 = j2;
                        androidx.compose.foundation.shape.f fVar = fVarB;
                        q qVarA = androidx.compose.ui.draw.n.a(p.f(qVarG2, 1.0f, j3, fVar), fVar);
                        boolean z7 = z3;
                        if (z7) {
                            i0Var3.j0(1880889166);
                            i0Var3.j0(468356887);
                            w wVar = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var3.s(false);
                            jA = wVar.Z();
                            i0Var3.s(false);
                        } else {
                            i0Var3.j0(1880891371);
                            i0Var3.j0(468356887);
                            jA = com.airbnb.lottie.compose.a.a(i0Var3, false, (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                        }
                        q qVarD = p.d(qVarA, jA, androidx.compose.ui.graphics.i0.b);
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                        z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                        q qVarD2 = j.d(i0Var3, qVarD);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function7 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function7);
                        } else {
                            i0Var3.w0();
                        }
                        Function2 function8 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var3, z0VarD, function8);
                        Function2 function9 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var3, kVarM, function9);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function10 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var3, numValueOf, function10);
                        Function1 function11 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var3, function11);
                        Function2 function12 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var3, qVarD2, function12);
                        q qVarM = k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.g(n2.e(nVar, 1.0f), 48.0f));
                        i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
                        int iHashCode2 = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                        q qVarD3 = j.d(i0Var3, qVarM);
                        i0Var3.n0();
                        int i4 = iIntValue;
                        if (i0Var3.S) {
                            i0Var3.l(function7);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, i2VarA, function8);
                        androidx.compose.runtime.j.r(i0Var3, kVarM2, function9);
                        androidx.activity.a.u(iHashCode2, i0Var3, function10, i0Var3, function11);
                        androidx.compose.runtime.j.r(i0Var3, qVarD3, function12);
                        boolean z8 = z2;
                        String str4 = str;
                        if (z8 && str4.length() == 0) {
                            i0Var3.j0(336157482);
                            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.listingkit.e.b;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_search_20dp);
                                in.swiggy.android.listingkit.e.b = bVar;
                            }
                            function5 = function8;
                            function3 = function9;
                            function2 = function12;
                            function4 = function7;
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "Search", null, IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var3, 3120, 20);
                            z5 = false;
                            com.swiggy.gandalf.widgets.v2.h.v(nVar, 12.0f, i0Var3, false);
                        } else {
                            function2 = function12;
                            function3 = function9;
                            function4 = function7;
                            function5 = function8;
                            z5 = false;
                            i0Var3.j0(326107902);
                            i0Var3.s(false);
                        }
                        r1 r1Var = new r1(1.0f, true);
                        z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, z5);
                        int iHashCode3 = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                        q qVarD4 = j.d(i0Var3, r1Var);
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function4);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, z0VarD2, function5);
                        androidx.compose.runtime.j.r(i0Var3, kVarM3, function3);
                        androidx.activity.a.u(iHashCode3, i0Var3, function10, i0Var3, function11);
                        androidx.compose.runtime.j.r(i0Var3, qVarD4, function2);
                        if (str4.length() == 0) {
                            i0Var3.j0(-1756673766);
                            x.g("Search an area or address", TextStyleV2.BODY2_NEUTRAL_MEDIUM, z7 ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6881d), 0, null, 0, false, null, false, null, null, null, i0Var3, 48, 0, 8176);
                            i0Var3 = i0Var3;
                            z6 = false;
                        } else {
                            z6 = false;
                            i0Var3.j0(-1767243464);
                        }
                        i0Var3.s(z6);
                        function6.invoke(i0Var3, Integer.valueOf(i4 & 14));
                        i0Var3.s(true);
                        n1.a(i0Var3, n2.s(nVar, 8.0f));
                        if (!z8 || str4.length() > 0) {
                            i0Var3.j0(337411215);
                            Boolean boolValueOf2 = Boolean.valueOf(str4.length() == 0);
                            final kotlinx.coroutines.d0 d0Var3 = d0Var2;
                            final d0 d0Var4 = d0Var;
                            final Function1 function13 = function1;
                            i0 i0Var4 = i0Var3;
                            androidx.compose.animation.f.b(boolValueOf2, null, null, null, null, null, androidx.compose.runtime.internal.g.d(633219449, new kotlin.jvm.functions.d() { // from class: in.swiggy.address.searchLocation.ui.common.f
                                @Override // kotlin.jvm.functions.d
                                public final Object invoke(Object obj4, Object obj5, Object obj6, Object obj7) {
                                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                    m mVar3 = (m) obj6;
                                    ((Integer) obj7).getClass();
                                    ((androidx.compose.animation.h) obj4).getClass();
                                    if (zBooleanValue) {
                                        i0 i0Var5 = (i0) mVar3;
                                        i0Var5.j0(744288838);
                                        in.swiggy.android.dls.icon.compose.b bVar2 = in.swiggy.android.listingkit.e.b;
                                        if (bVar2 == null) {
                                            bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_search_20dp);
                                            in.swiggy.android.listingkit.e.b = bVar2;
                                        }
                                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, "Search", null, IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var5, 3120, 20);
                                        i0Var5.s(false);
                                    } else {
                                        i0 i0Var6 = (i0) mVar3;
                                        i0Var6.j0(744663380);
                                        final kotlinx.coroutines.d0 d0Var5 = d0Var3;
                                        boolean zI2 = i0Var6.i(d0Var5);
                                        final d0 d0Var6 = d0Var4;
                                        boolean zG = zI2 | i0Var6.g(d0Var6);
                                        final Function1 function14 = function13;
                                        boolean zG2 = zG | i0Var6.g(function14);
                                        Object objU5 = i0Var6.U();
                                        if (zG2 || objU5 == l.f6605a) {
                                            objU5 = new Function0() { // from class: in.swiggy.address.searchLocation.ui.common.g
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    kotlinx.coroutines.n.w(d0Var5, null, null, new AppBarWithSearchKt$SearchBar$3$1$1$2$1$1$1(d0Var6, function14, null), 3);
                                                    return Unit.f87273a;
                                                }
                                            };
                                            i0Var6.t0(objU5);
                                        }
                                        q qVarV = v.v(n.b, (Function0) objU5);
                                        in.swiggy.android.dls.icon.compose.b bVar3 = in.swiggy.android.accounts.utils.b.f29707c;
                                        if (bVar3 == null) {
                                            bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_close_16dp);
                                            in.swiggy.android.accounts.utils.b.f29707c = bVar3;
                                        }
                                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar3, "Search", qVarV, IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var6, 3120, 16);
                                        i0Var6.s(false);
                                    }
                                    return Unit.f87273a;
                                }
                            }, i0Var3), i0Var4, 1572864, 62);
                            i0Var3 = i0Var4;
                        } else {
                            i0Var3.j0(326107902);
                        }
                        i0Var3.s(false);
                        i0Var3.s(true);
                        i0Var3.s(true);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var, 114819072 | (i3 & 14) | ((i3 >> 3) & 112), 196608, 15896);
            str3 = "Search an area or address";
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            str3 = str2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e(str, function0, function1, qVar, str3, z, d0Var, z2, z3, i2);
        }
    }

    public static final void c(q qVar, in.swiggy.address.searchLocation.sources.data.i iVar, in.swiggy.address.searchLocation.actionHandler.a aVar, m mVar, int i2) {
        int i3;
        i0 i0Var;
        String str = iVar.f28590c;
        aVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1145996072);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(iVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? i0Var2.g(aVar) : i0Var2.i(aVar) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
            int iS = dVar.S(160.0f);
            int iS2 = dVar.S(170.0f);
            in.swiggy.address.searchLocation.sources.data.b bVar = iVar.f28594g;
            boolean zG = i0Var2.g(context) | i0Var2.g(str) | i0Var2.e(iS) | i0Var2.e(iS2);
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = in.swiggy.android.menupage.fragment.g.g(iS, iS2, context, str);
                i0Var2.t0(objU);
            }
            coil.request.k kVar = (coil.request.k) objU;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVar);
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
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int i4 = i3;
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = j.d(i0Var2, k0Var);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            coil.compose.j jVarH = coil.compose.b.h(kVar, i0Var2, 0);
            String str2 = iVar.f28591d;
            n nVar = n.b;
            p.a(jVarH, str2, k.o(n2.p(nVar, 160.0f, 170.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7), androidx.compose.ui.b.b, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 3456, 112);
            x.g(iVar.f28592e, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, n2.e(nVar, 1.0f), 1, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var2, 28080, 0, 8128);
            x.g(iVar.f28593f, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.e(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 2, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var2, 28080, 0, 8128);
            i0Var = i0Var2;
            if (bVar == null) {
                i0Var.j0(1116671698);
            } else {
                i0Var.j0(1116671699);
                List list = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
                androidx.compose.runtime.z2 z2Var = s.f37745a;
                ((ThemeType) i0Var.k(z2Var)).getClass();
                in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.f44504c;
                ((ThemeType) i0Var.k(z2Var)).getClass();
                ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
                boolean z = (i4 & 896) == 256 || ((i4 & 512) != 0 && i0Var.i(aVar));
                Object objU2 = i0Var.U();
                if (z || objU2 == w0Var) {
                    objU2 = new in.swiggy.address.searchLocation.ui.j(aVar, 2);
                    i0Var.t0(objU2);
                }
                in.swiggy.android.instamart_widgets.di.b.i(new y(in.swiggy.android.dls.compose.superbutton.n.f44511e, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, "Login to Swiggy", (String) null, hVar, (Function0) objU2, 1280), k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), null, null, null, null, i0Var, 48, 60);
                i0Var = i0Var;
            }
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(qVar, iVar, aVar, i2, 20);
        }
    }

    public static final void d(q qVar, boolean z, boolean z2, Function0 function0, boolean z3, m mVar, int i2) {
        n nVar;
        int i3;
        boolean z4;
        boolean z5;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2022290400);
        int i4 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.h(z2) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z3) ? 16384 : 8192);
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            q qVarG = n2.g(qVar, 30.0f);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarG);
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
            n nVar2 = n.b;
            if (z) {
                i0Var.j0(-1398832184);
                q qVarO = n2.o(nVar2, 30.0f);
                boolean zI = i0Var.i(view) | ((i4 & 7168) == 2048);
                Object objU = i0Var.U();
                if (zI || objU == l.f6605a) {
                    objU = new in.swiggy.address.formV2.ui.buildingPhoto.f(7, view, function0);
                    i0Var.t0(objU);
                }
                q qVarV = v.v(qVarO, (Function0) objU);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                q qVarD2 = j.d(i0Var, qVarV);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
                q qVarA = androidx.compose.foundation.layout.w.f3660a.a(nVar2, androidx.compose.ui.b.f6882e);
                in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                    in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
                }
                in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                int i5 = 48 | (i4 & 57344);
                nVar = nVar2;
                i3 = -1405025178;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, "Back", qVarA, z3 ? IconColor.TEXT_COLOR_HIGHEST_EMPHASIS : null, z3, i0Var, i5, 0);
                z4 = true;
                i0Var.s(true);
                z5 = false;
            } else {
                nVar = nVar2;
                i3 = -1405025178;
                z4 = true;
                z5 = false;
                i0Var.j0(-1405025178);
            }
            i0Var.s(z5);
            n1.a(i0Var, n2.s(nVar, 10.0f));
            boolean z6 = z5;
            x.g("Select Your Location", TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, new r1(1.0f, z4), 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8176);
            i0Var = i0Var;
            if (z2) {
                x0.t(i0Var, -1397900820, nVar, 8.0f, i0Var);
                in.swiggy.android.composer.common.g.a(null, 20.0f, 2.0f, 0L, 0L, 0, i0Var, 432, 57);
                i0Var = i0Var;
            } else {
                i0Var.j0(i3);
            }
            i0Var.s(z6);
            i0Var.s(z4);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(qVar, z, z2, function0, z3, i2);
        }
    }
}
