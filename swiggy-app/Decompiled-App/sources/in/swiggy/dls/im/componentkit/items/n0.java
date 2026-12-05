package in.swiggy.dls.im.componentkit.items;

import android.graphics.drawable.GradientDrawable;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 {
    public final boolean A;
    public final Function0 B;
    public final String C;
    public final Function0 D;
    public final boolean E;
    public final boolean F;
    public final v0 G;
    public final boolean H;
    public final String I;
    public final OpenCollectionVariant J;
    public final String K;
    public final a L;
    public final s0 M;
    public final a0 N;
    public final boolean O;
    public final in.swiggy.android.widget.grid.meals.view.di.a P;
    public final boolean Q;
    public final boolean R;
    public final in.swiggy.dls.im.componentkit.items.productRating.b S;
    public z0 T;
    public final in.swiggy.dls.im.componentkit.models.k U;
    public final k V;
    public final List W;
    public final g0 X;
    public final boolean Y;
    public final boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f83912a;
    public final String a0;
    public final HashMap b;
    public final boolean b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f83913c;
    public final c1 c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GradientDrawable.Orientation f83914d;
    public final boolean d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f83915e;
    public final in.swiggy.dls.im.componentkit.models.j e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f83916f;
    public final in.swiggy.dls.im.componentkit.models.j f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x0 f83917g;
    public final s g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f83918h;
    public final String h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f83919i;
    public final boolean i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f83920j;
    public final w j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f83921k;
    public final b k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f83922l;
    public final k1 l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f83923m;
    public final boolean m0;
    public final List n;
    public final a1 n0;
    public final int o;
    public final String o0;
    public final int p;
    public final float q;
    public final in.swiggy.android.dls.addbutton.g r;
    public final Function1 s;
    public final Function2 t;
    public final Function1 u;
    public final Function1 v;
    public final y0 w;
    public final boolean x;
    public final Function0 y;
    public final String z;

    public n0(in.swiggy.android.dls.imageloading.e eVar, HashMap map, List list, GradientDrawable.Orientation orientation, List list2, String str, x0 x0Var, String str2, String str3, String str4, String str5, String str6, boolean z, ArrayList arrayList, int i2, int i3, float f2, in.swiggy.android.dls.addbutton.g gVar, Function1 function1, Function2 function2, Function1 function3, Function1 function4, y0 y0Var, boolean z2, Function0 function0, String str7, boolean z3, String str8, in.swiggy.android.widget.cart.crouton.compose.p pVar, boolean z4, boolean z5, v0 v0Var, boolean z6, String str9, a aVar, a0 a0Var, boolean z7, boolean z8, boolean z9, in.swiggy.dls.im.componentkit.items.productRating.b bVar, in.swiggy.dls.im.componentkit.models.k kVar, k kVar2, List list3, g0 g0Var, boolean z10, String str10, c1 c1Var, in.swiggy.dls.im.componentkit.models.j jVar, String str11, boolean z11, w wVar, k1 k1Var, boolean z12, a1 a1Var, String str12, int i4, int i5, int i6) {
        this(eVar, (i4 & 2) != 0 ? null : map, (i4 & 4) != 0 ? null : list, (i4 & 8) != 0 ? null : orientation, (i4 & 16) != 0 ? EmptyList.f87280a : list2, str, (i4 & 64) != 0 ? null : x0Var, str2, str3, (i4 & 512) != 0 ? null : str4, str5, str6, z, (i4 & 8192) != 0 ? null : arrayList, i2, (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? 0 : i3, (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? 1.0f : f2, gVar, (i4 & 262144) != 0 ? null : function1, (i4 & 1048576) != 0 ? null : function2, (i4 & 2097152) != 0 ? null : function3, (4194304 & i4) != 0 ? null : function4, y0Var, z2, (i4 & 33554432) != 0 ? null : function0, (i4 & 67108864) != 0 ? null : str7, z3, null, (i4 & 536870912) != 0 ? null : str8, (i4 & 1073741824) != 0 ? null : pVar, z4, (i5 & 1) != 0 ? false : z5, (i5 & 2) != 0 ? null : v0Var, z6, (i5 & 8) != 0 ? null : str9, OpenCollectionVariant.PATHWAYS, null, (i5 & 64) != 0 ? null : aVar, null, a0Var, (i5 & 512) != 0 ? false : z7, x.f84194e, (i5 & Barcode.FORMAT_PDF417) != 0 ? false : z8, (i5 & 4096) != 0 ? false : z9, (i5 & 8192) != 0 ? null : bVar, null, (i5 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : kVar, (i5 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : kVar2, (131072 & i5) != 0 ? null : list3, (i5 & 262144) != 0 ? null : g0Var, false, (i5 & 1048576) != 0 ? false : z10, (i5 & 2097152) != 0 ? null : str10, false, (8388608 & i5) != 0 ? null : c1Var, false, (i5 & 33554432) != 0 ? null : jVar, null, null, (268435456 & i5) != 0 ? null : str11, (i5 & 536870912) != 0 ? false : z11, (i5 & 1073741824) != 0 ? null : wVar, null, (i6 & 1) != 0 ? null : k1Var, (i6 & 2) != 0 ? false : z12, (i6 & 4) != 0 ? null : a1Var, (i6 & 8) != 0 ? null : str12);
    }

    public static n0 a(n0 n0Var, in.swiggy.android.dls.imageloading.e eVar, HashMap map, List list, GradientDrawable.Orientation orientation, ArrayList arrayList, String str, String str2, int i2, in.swiggy.android.dls.addbutton.g gVar, Function1 function1, Function1 function2, String str3, boolean z, Function0 function0, OpenCollectionVariant openCollectionVariant, String str4, s0 s0Var, a0 a0Var, in.swiggy.android.widget.grid.meals.view.di.a aVar, boolean z2, z0 z0Var, in.swiggy.dls.im.componentkit.models.k kVar, List list2, g0 g0Var, boolean z3, String str5, boolean z4, boolean z5, in.swiggy.dls.im.componentkit.models.j jVar, in.swiggy.dls.im.componentkit.models.j jVar2, s sVar, w wVar, b bVar, boolean z6, a1 a1Var, String str6, int i3, int i4, int i5) {
        in.swiggy.android.dls.imageloading.e eVar2 = (i3 & 1) != 0 ? n0Var.f83912a : eVar;
        HashMap map2 = (i3 & 2) != 0 ? n0Var.b : map;
        List list3 = (i3 & 4) != 0 ? n0Var.f83913c : list;
        GradientDrawable.Orientation orientation2 = (i3 & 8) != 0 ? n0Var.f83914d : orientation;
        List list4 = (i3 & 16) != 0 ? n0Var.f83915e : arrayList;
        String str7 = (i3 & 32) != 0 ? n0Var.f83916f : str;
        x0 x0Var = n0Var.f83917g;
        String str8 = n0Var.f83918h;
        String str9 = n0Var.f83919i;
        String str10 = (i3 & 512) != 0 ? n0Var.f83920j : str2;
        String str11 = n0Var.f83921k;
        String str12 = n0Var.f83922l;
        boolean z7 = n0Var.f83923m;
        List list5 = n0Var.n;
        int i6 = (i3 & 16384) != 0 ? n0Var.o : i2;
        int i7 = n0Var.p;
        float f2 = n0Var.q;
        in.swiggy.android.dls.addbutton.g gVar2 = (i3 & 131072) != 0 ? n0Var.r : gVar;
        Function1 function3 = (i3 & 262144) != 0 ? n0Var.s : function1;
        Function2 function4 = n0Var.t;
        Function1 function5 = n0Var.u;
        Function1 function6 = (i3 & 4194304) != 0 ? n0Var.v : function2;
        y0 y0Var = n0Var.w;
        boolean z8 = n0Var.x;
        Function0 function7 = n0Var.y;
        String str13 = (i3 & 67108864) != 0 ? n0Var.z : str3;
        boolean z9 = (i3 & 134217728) != 0 ? n0Var.A : z;
        Function0 function8 = (i3 & 268435456) != 0 ? n0Var.B : function0;
        String str14 = n0Var.C;
        Function0 function9 = n0Var.D;
        boolean z10 = n0Var.E;
        boolean z11 = n0Var.F;
        v0 v0Var = n0Var.G;
        boolean z12 = n0Var.H;
        String str15 = n0Var.I;
        OpenCollectionVariant openCollectionVariant2 = (i4 & 16) != 0 ? n0Var.J : openCollectionVariant;
        String str16 = (i4 & 32) != 0 ? n0Var.K : str4;
        a aVar2 = (i4 & 64) != 0 ? n0Var.L : null;
        s0 s0Var2 = (i4 & 128) != 0 ? n0Var.M : s0Var;
        a0 a0Var2 = (i4 & 256) != 0 ? n0Var.N : a0Var;
        boolean z13 = n0Var.O;
        in.swiggy.android.widget.grid.meals.view.di.a aVar3 = (i4 & 1024) != 0 ? n0Var.P : aVar;
        boolean z14 = n0Var.Q;
        boolean z15 = (i4 & 4096) != 0 ? n0Var.R : z2;
        in.swiggy.dls.im.componentkit.items.productRating.b bVar2 = n0Var.S;
        z0 z0Var2 = (i4 & 16384) != 0 ? n0Var.T : z0Var;
        in.swiggy.dls.im.componentkit.models.k kVar2 = (32768 & i4) != 0 ? n0Var.U : kVar;
        k kVar3 = n0Var.V;
        List list6 = (i4 & 131072) != 0 ? n0Var.W : list2;
        g0 g0Var2 = (i4 & 262144) != 0 ? n0Var.X : g0Var;
        boolean z16 = (524288 & i4) != 0 ? n0Var.Y : z3;
        boolean z17 = n0Var.Z;
        String str17 = (i4 & 2097152) != 0 ? n0Var.a0 : str5;
        boolean z18 = (i4 & 4194304) != 0 ? n0Var.b0 : z4;
        c1 c1Var = n0Var.c0;
        boolean z19 = (i4 & 16777216) != 0 ? n0Var.d0 : z5;
        in.swiggy.dls.im.componentkit.models.j jVar3 = (33554432 & i4) != 0 ? n0Var.e0 : jVar;
        in.swiggy.dls.im.componentkit.models.j jVar4 = (i4 & 67108864) != 0 ? n0Var.f0 : jVar2;
        s sVar2 = (i4 & 134217728) != 0 ? n0Var.g0 : sVar;
        String str18 = n0Var.h0;
        boolean z20 = n0Var.i0;
        w wVar2 = (i4 & 1073741824) != 0 ? n0Var.j0 : wVar;
        b bVar3 = (Integer.MIN_VALUE & i4) != 0 ? n0Var.k0 : bVar;
        k1 k1Var = n0Var.l0;
        boolean z21 = (i5 & 2) != 0 ? n0Var.m0 : z6;
        a1 a1Var2 = (i5 & 4) != 0 ? n0Var.n0 : a1Var;
        String str19 = (i5 & 8) != 0 ? n0Var.o0 : str6;
        eVar2.getClass();
        list4.getClass();
        str7.getClass();
        gVar2.getClass();
        openCollectionVariant2.getClass();
        aVar3.getClass();
        return new n0(eVar2, map2, list3, orientation2, list4, str7, x0Var, str8, str9, str10, str11, str12, z7, list5, i6, i7, f2, gVar2, function3, function4, function5, function6, y0Var, z8, function7, str13, z9, function8, str14, function9, z10, z11, v0Var, z12, str15, openCollectionVariant2, str16, aVar2, s0Var2, a0Var2, z13, aVar3, z14, z15, bVar2, z0Var2, kVar2, kVar3, list6, g0Var2, z16, z17, str17, z18, c1Var, z19, jVar3, jVar4, sVar2, str18, z20, wVar2, bVar3, k1Var, z21, a1Var2, str19);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.e(this.f83912a, n0Var.f83912a) && Intrinsics.e(this.b, n0Var.b) && Intrinsics.e(this.f83913c, n0Var.f83913c) && this.f83914d == n0Var.f83914d && Intrinsics.e(this.f83915e, n0Var.f83915e) && Intrinsics.e(this.f83916f, n0Var.f83916f) && Intrinsics.e(this.f83917g, n0Var.f83917g) && Intrinsics.e(this.f83918h, n0Var.f83918h) && Intrinsics.e(this.f83919i, n0Var.f83919i) && Intrinsics.e(this.f83920j, n0Var.f83920j) && Intrinsics.e(this.f83921k, n0Var.f83921k) && Intrinsics.e(this.f83922l, n0Var.f83922l) && this.f83923m == n0Var.f83923m && Intrinsics.e(this.n, n0Var.n) && this.o == n0Var.o && this.p == n0Var.p && Float.compare(this.q, n0Var.q) == 0 && Intrinsics.e(this.r, n0Var.r) && Intrinsics.e(this.s, n0Var.s) && Intrinsics.e(this.t, n0Var.t) && Intrinsics.e(this.u, n0Var.u) && Intrinsics.e(this.v, n0Var.v) && Intrinsics.e(this.w, n0Var.w) && this.x == n0Var.x && Intrinsics.e(this.y, n0Var.y) && Intrinsics.e(this.z, n0Var.z) && this.A == n0Var.A && Intrinsics.e(this.B, n0Var.B) && Intrinsics.e(this.C, n0Var.C) && Intrinsics.e(this.D, n0Var.D) && this.E == n0Var.E && this.F == n0Var.F && Intrinsics.e(this.G, n0Var.G) && this.H == n0Var.H && Intrinsics.e(this.I, n0Var.I) && this.J == n0Var.J && Intrinsics.e(this.K, n0Var.K) && Intrinsics.e(this.L, n0Var.L) && Intrinsics.e(this.M, n0Var.M) && Intrinsics.e(this.N, n0Var.N) && this.O == n0Var.O && Intrinsics.e(this.P, n0Var.P) && this.Q == n0Var.Q && this.R == n0Var.R && Intrinsics.e(this.S, n0Var.S) && Intrinsics.e(this.T, n0Var.T) && Intrinsics.e(this.U, n0Var.U) && Intrinsics.e(this.V, n0Var.V) && Intrinsics.e(this.W, n0Var.W) && Intrinsics.e(this.X, n0Var.X) && this.Y == n0Var.Y && this.Z == n0Var.Z && Intrinsics.e(this.a0, n0Var.a0) && this.b0 == n0Var.b0 && Intrinsics.e(this.c0, n0Var.c0) && this.d0 == n0Var.d0 && Intrinsics.e(this.e0, n0Var.e0) && Intrinsics.e(this.f0, n0Var.f0) && Intrinsics.e(this.g0, n0Var.g0) && Intrinsics.e(this.h0, n0Var.h0) && this.i0 == n0Var.i0 && Intrinsics.e(this.j0, n0Var.j0) && Intrinsics.e(this.k0, n0Var.k0) && Intrinsics.e(this.l0, n0Var.l0) && this.m0 == n0Var.m0 && Intrinsics.e(this.n0, n0Var.n0) && Intrinsics.e(this.o0, n0Var.o0);
    }

    public final int hashCode() {
        int iHashCode = this.f83912a.hashCode() * 31;
        HashMap map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List list = this.f83913c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        GradientDrawable.Orientation orientation = this.f83914d;
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.d((iHashCode3 + (orientation == null ? 0 : orientation.hashCode())) * 31, 31, this.f83915e), 31, this.f83916f);
        x0 x0Var = this.f83917g;
        int iHashCode4 = (iB + (x0Var == null ? 0 : x0Var.hashCode())) * 31;
        String str = this.f83918h;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f83919i;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f83920j;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f83921k;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f83922l;
        int iC = defpackage.w.c((iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.f83923m);
        List list2 = this.n;
        int iHashCode9 = (this.r.hashCode() + androidx.appcompat.widget.a1.c(this.q, androidx.camera.camera2.internal.l.b(this.p, androidx.camera.camera2.internal.l.b(this.o, (iC + (list2 == null ? 0 : list2.hashCode())) * 31, 31), 31), 31)) * 31;
        Function1 function1 = this.s;
        int iHashCode10 = (iHashCode9 + (function1 == null ? 0 : function1.hashCode())) * 961;
        Function2 function2 = this.t;
        int iHashCode11 = (iHashCode10 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function1 function3 = this.u;
        int iHashCode12 = (iHashCode11 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Function1 function4 = this.v;
        int iHashCode13 = (iHashCode12 + (function4 == null ? 0 : function4.hashCode())) * 31;
        y0 y0Var = this.w;
        int iC2 = defpackage.w.c((iHashCode13 + (y0Var == null ? 0 : y0Var.hashCode())) * 31, 31, this.x);
        Function0 function0 = this.y;
        int iHashCode14 = (iC2 + (function0 == null ? 0 : function0.hashCode())) * 31;
        String str6 = this.z;
        int iC3 = defpackage.w.c((iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.A);
        Function0 function5 = this.B;
        int iHashCode15 = (iC3 + (function5 == null ? 0 : function5.hashCode())) * 31;
        String str7 = this.C;
        int iHashCode16 = (iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Function0 function6 = this.D;
        int iC4 = defpackage.w.c(defpackage.w.c((iHashCode16 + (function6 == null ? 0 : function6.hashCode())) * 31, 31, this.E), 31, this.F);
        v0 v0Var = this.G;
        int iC5 = defpackage.w.c((iC4 + (v0Var == null ? 0 : v0Var.hashCode())) * 31, 31, this.H);
        String str8 = this.I;
        int iHashCode17 = (this.J.hashCode() + ((iC5 + (str8 == null ? 0 : str8.hashCode())) * 31)) * 31;
        String str9 = this.K;
        int iHashCode18 = (iHashCode17 + (str9 == null ? 0 : str9.hashCode())) * 31;
        a aVar = this.L;
        int iHashCode19 = (iHashCode18 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        s0 s0Var = this.M;
        int iHashCode20 = (iHashCode19 + (s0Var == null ? 0 : s0Var.hashCode())) * 31;
        a0 a0Var = this.N;
        int iC6 = defpackage.w.c(defpackage.w.c((this.P.hashCode() + defpackage.w.c((iHashCode20 + (a0Var == null ? 0 : a0Var.hashCode())) * 31, 31, this.O)) * 31, 31, this.Q), 31, this.R);
        in.swiggy.dls.im.componentkit.items.productRating.b bVar = this.S;
        int iHashCode21 = (iC6 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        z0 z0Var = this.T;
        int iHashCode22 = (iHashCode21 + (z0Var == null ? 0 : z0Var.hashCode())) * 31;
        in.swiggy.dls.im.componentkit.models.k kVar = this.U;
        int iHashCode23 = (iHashCode22 + (kVar == null ? 0 : kVar.hashCode())) * 31;
        k kVar2 = this.V;
        int iHashCode24 = (iHashCode23 + (kVar2 == null ? 0 : kVar2.hashCode())) * 31;
        List list3 = this.W;
        int iHashCode25 = (iHashCode24 + (list3 == null ? 0 : list3.hashCode())) * 31;
        g0 g0Var = this.X;
        int iC7 = defpackage.w.c(defpackage.w.c((iHashCode25 + (g0Var == null ? 0 : g0Var.hashCode())) * 31, 31, this.Y), 31, this.Z);
        String str10 = this.a0;
        int iC8 = defpackage.w.c((iC7 + (str10 == null ? 0 : str10.hashCode())) * 31, 31, this.b0);
        c1 c1Var = this.c0;
        int iC9 = defpackage.w.c((iC8 + (c1Var == null ? 0 : c1Var.hashCode())) * 31, 31, this.d0);
        in.swiggy.dls.im.componentkit.models.j jVar = this.e0;
        int iHashCode26 = (iC9 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        in.swiggy.dls.im.componentkit.models.j jVar2 = this.f0;
        int iHashCode27 = (iHashCode26 + (jVar2 == null ? 0 : jVar2.hashCode())) * 31;
        s sVar = this.g0;
        int iHashCode28 = (iHashCode27 + (sVar == null ? 0 : sVar.hashCode())) * 31;
        String str11 = this.h0;
        int iC10 = defpackage.w.c((iHashCode28 + (str11 == null ? 0 : str11.hashCode())) * 31, 31, this.i0);
        w wVar = this.j0;
        int iHashCode29 = (iC10 + (wVar == null ? 0 : wVar.hashCode())) * 31;
        b bVar2 = this.k0;
        int iHashCode30 = (iHashCode29 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        k1 k1Var = this.l0;
        int iC11 = defpackage.w.c((iHashCode30 + (k1Var == null ? 0 : k1Var.hashCode())) * 31, 31, this.m0);
        a1 a1Var = this.n0;
        int iHashCode31 = (iC11 + (a1Var == null ? 0 : a1Var.hashCode())) * 31;
        String str12 = this.o0;
        return iHashCode31 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        z0 z0Var = this.T;
        StringBuilder sb = new StringBuilder("OpenItemDataModel(imageData=");
        sb.append(this.f83912a);
        sb.append(", imageMetaData=");
        sb.append(this.b);
        sb.append(", imageBackgroundColors=");
        sb.append(this.f83913c);
        sb.append(", imageBackgroundOrientation=");
        sb.append(this.f83914d);
        sb.append(", mediaItems=");
        androidx.activity.a.B(sb, this.f83915e, ", title=", this.f83916f, ", siblingItemInfo=");
        sb.append(this.f83917g);
        sb.append(", description=");
        sb.append(this.f83918h);
        sb.append(", discount=");
        androidx.compose.ui.unit.a.z(sb, this.f83919i, ", quantity=", this.f83920j, ", actualPrice=");
        androidx.compose.ui.unit.a.z(sb, this.f83921k, ", finalPrice=", this.f83922l, ", inStock=");
        com.airbnb.lottie.compose.a.z(sb, this.f83923m, ", badge=", this.n, ", dimensionWidth=");
        androidx.camera.camera2.internal.l.B(this.o, this.p, ", dimensionHeight=", ", imageUpscaleFactor=", sb);
        sb.append(this.q);
        sb.append(", addButtonDataModel=");
        sb.append(this.r);
        sb.append(", onItemClick=");
        sb.append(this.s);
        sb.append(", brandOffer=null, playHandpickedLabelShimmer=");
        sb.append(this.t);
        sb.append(", onToolTipTargetsLocked=");
        sb.append(this.u);
        sb.append(", itemVisibilityHandle=");
        sb.append(this.v);
        sb.append(", slaTag=");
        sb.append(this.w);
        sb.append(", isItemLevelTagEnable=");
        sb.append(this.x);
        sb.append(", componentStyles=");
        sb.append(this.y);
        sb.append(", shortDescription=");
        sb.append(this.z);
        sb.append(", isVariationAvailable=");
        sb.append(this.A);
        sb.append(", onArrowClick=");
        sb.append(this.B);
        sb.append(", customiseCtaText=");
        sb.append(this.C);
        sb.append(", onCustomiseClick=");
        sb.append(this.D);
        sb.append(", isRxRequired=");
        com.airbnb.lottie.compose.a.A(sb, this.E, ", isKycRequired=", this.F, ", rxTag=");
        sb.append(this.G);
        sb.append(", isAvailableinSlot=");
        sb.append(this.H);
        sb.append(", slotAvailabilityMessage=");
        sb.append(this.I);
        sb.append(", widgetVariant=");
        sb.append(this.J);
        sb.append(", rankingIcon=");
        sb.append(this.K);
        sb.append(", attributesTagDataModel=");
        sb.append(this.L);
        sb.append(", qaTagDataModel=");
        sb.append(this.M);
        sb.append(", maxSaverPrice=");
        sb.append(this.N);
        sb.append(", isFlashSaleApplicable=");
        sb.append(this.O);
        sb.append(", collectionItemVersion=");
        sb.append(this.P);
        sb.append(", isReorderPage=");
        com.airbnb.lottie.compose.a.A(sb, this.Q, ", isAccessibilityEnabled=", this.R, ", productRating=");
        sb.append(this.S);
        sb.append(", stealDealDataModel=");
        sb.append(z0Var);
        sb.append(", wishlistInfo=");
        sb.append(this.U);
        sb.append(", emiInfoData=");
        sb.append(this.V);
        sb.append(", offerHighlights=");
        sb.append(this.W);
        sb.append(", offerCallOuts=");
        sb.append(this.X);
        sb.append(", isNewBadgesEnabled=");
        com.airbnb.lottie.compose.a.A(sb, this.Y, ", isSuperSaver=", this.Z, ", pricePerUnit=");
        androidx.compose.ui.unit.a.A(sb, this.a0, ", isPPUEnabled=", this.b0, ", itemVegClassifier=");
        sb.append(this.c0);
        sb.append(", isRupeeXStoreDealItemType=");
        sb.append(this.d0);
        sb.append(", quantityAttributesDataModel=");
        sb.append(this.e0);
        sb.append(", variationTagsFlowDataModel=");
        sb.append(this.f0);
        sb.append(", healthTag=");
        sb.append(this.g0);
        sb.append(", quantityLeftText=");
        sb.append(this.h0);
        sb.append(", isDarkTheme=");
        sb.append(this.i0);
        sb.append(", itemPassDataModel=");
        sb.append(this.j0);
        sb.append(", bxGySelectionDataModel=");
        sb.append(this.k0);
        sb.append(", viewSimilarDataModel=");
        sb.append(this.l0);
        sb.append(", isSwitchItem=");
        sb.append(this.m0);
        sb.append(", switchCardStyle=");
        sb.append(this.n0);
        sb.append(", itemId=");
        return androidx.camera.camera2.internal.l.v(sb, this.o0, ")");
    }

    public n0(in.swiggy.android.dls.imageloading.e eVar, HashMap map, List list, GradientDrawable.Orientation orientation, List list2, String str, x0 x0Var, String str2, String str3, String str4, String str5, String str6, boolean z, List list3, int i2, int i3, float f2, in.swiggy.android.dls.addbutton.g gVar, Function1 function1, Function2 function2, Function1 function3, Function1 function4, y0 y0Var, boolean z2, Function0 function0, String str7, boolean z3, Function0 function5, String str8, Function0 function6, boolean z4, boolean z5, v0 v0Var, boolean z6, String str9, OpenCollectionVariant openCollectionVariant, String str10, a aVar, s0 s0Var, a0 a0Var, boolean z7, in.swiggy.android.widget.grid.meals.view.di.a aVar2, boolean z8, boolean z9, in.swiggy.dls.im.componentkit.items.productRating.b bVar, z0 z0Var, in.swiggy.dls.im.componentkit.models.k kVar, k kVar2, List list4, g0 g0Var, boolean z10, boolean z11, String str11, boolean z12, c1 c1Var, boolean z13, in.swiggy.dls.im.componentkit.models.j jVar, in.swiggy.dls.im.componentkit.models.j jVar2, s sVar, String str12, boolean z14, w wVar, b bVar2, k1 k1Var, boolean z15, a1 a1Var, String str13) {
        list2.getClass();
        str.getClass();
        openCollectionVariant.getClass();
        this.f83912a = eVar;
        this.b = map;
        this.f83913c = list;
        this.f83914d = orientation;
        this.f83915e = list2;
        this.f83916f = str;
        this.f83917g = x0Var;
        this.f83918h = str2;
        this.f83919i = str3;
        this.f83920j = str4;
        this.f83921k = str5;
        this.f83922l = str6;
        this.f83923m = z;
        this.n = list3;
        this.o = i2;
        this.p = i3;
        this.q = f2;
        this.r = gVar;
        this.s = function1;
        this.t = function2;
        this.u = function3;
        this.v = function4;
        this.w = y0Var;
        this.x = z2;
        this.y = function0;
        this.z = str7;
        this.A = z3;
        this.B = function5;
        this.C = str8;
        this.D = function6;
        this.E = z4;
        this.F = z5;
        this.G = v0Var;
        this.H = z6;
        this.I = str9;
        this.J = openCollectionVariant;
        this.K = str10;
        this.L = aVar;
        this.M = s0Var;
        this.N = a0Var;
        this.O = z7;
        this.P = aVar2;
        this.Q = z8;
        this.R = z9;
        this.S = bVar;
        this.T = z0Var;
        this.U = kVar;
        this.V = kVar2;
        this.W = list4;
        this.X = g0Var;
        this.Y = z10;
        this.Z = z11;
        this.a0 = str11;
        this.b0 = z12;
        this.c0 = c1Var;
        this.d0 = z13;
        this.e0 = jVar;
        this.f0 = jVar2;
        this.g0 = sVar;
        this.h0 = str12;
        this.i0 = z14;
        this.j0 = wVar;
        this.k0 = bVar2;
        this.l0 = k1Var;
        this.m0 = z15;
        this.n0 = a1Var;
        this.o0 = str13;
    }
}
