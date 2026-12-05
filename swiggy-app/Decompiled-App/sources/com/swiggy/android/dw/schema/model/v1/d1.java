package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.properties.b5;
import com.swiggy.android.dw.schema.properties.b7;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.j7;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.m7;
import com.swiggy.android.dw.schema.properties.s1;
import com.swiggy.android.dw.schema.properties.x2;
import com.swiggy.android.dw.schema.properties.x6;
import com.swiggy.android.dw.schema.properties.y6;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class d1 extends f1 {

    @NotNull
    public static final c1 Companion = new c1();
    public static final Lazy[] H;
    public final m7 A;
    public final m7 B;
    public final m7 C;
    public final boolean D;
    public final float E;
    public final boolean F;
    public final b5 G;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f25863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f25864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f25865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e5 f25866j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e5 f25867k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.swiggy.android.dw.schema.properties.b1 f25868l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f25869m;
    public final float n;
    public final com.swiggy.android.dw.schema.properties.b0 o;
    public final com.swiggy.android.dw.schema.properties.m0 p;
    public final com.swiggy.android.dw.schema.properties.y0 q;
    public final com.swiggy.android.dw.schema.properties.c r;
    public final List s;
    public final Map t;
    public final List u;
    public final j7 v;
    public final x2 w;
    public final int x;
    public final y6 y;
    public final int z;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        H = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(13)), null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(14)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(15)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(16)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(17)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(18)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(19)), null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(20))};
    }

    public d1(int i2, String str, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, s1 s1Var, float f8, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.properties.m0 m0Var, com.swiggy.android.dw.schema.properties.y0 y0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, Map map, List list2, j7 j7Var, x2 x2Var, m2 m2Var, y6 y6Var, b7 b7Var, m7 m7Var, m7 m7Var2, m7 m7Var3, boolean z2, float f9, boolean z3, b5 b5Var) {
        int i3;
        if (1 != (i2 & 1)) {
            a2.a(new int[]{i2, 0}, new int[]{1, 0}, b1.f25854a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f25859c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25859c = f2;
        }
        if ((i2 & 4) == 0) {
            this.f25860d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25860d = f3;
        }
        if ((i2 & 8) == 0) {
            this.f25861e = -2.0f;
        } else {
            this.f25861e = f4;
        }
        if ((i2 & 16) == 0) {
            this.f25862f = -2.0f;
        } else {
            this.f25862f = f5;
        }
        if ((i2 & 32) == 0) {
            this.f25863g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25863g = f6;
        }
        if ((i2 & 64) == 0) {
            this.f25864h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25864h = f7;
        }
        if ((i2 & 128) == 0) {
            this.f25865i = true;
        } else {
            this.f25865i = z;
        }
        if ((i2 & 256) == 0) {
            this.f25866j = com.swiggy.android.dw.schema.utils.a.f26300c;
        } else {
            this.f25866j = e5Var;
        }
        if ((i2 & 512) == 0) {
            this.f25867k = com.swiggy.android.dw.schema.utils.a.f26301d;
        } else {
            this.f25867k = e5Var2;
        }
        this.f25868l = (i2 & 1024) == 0 ? com.swiggy.android.dw.schema.utils.a.f26302e : b1Var;
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.f25869m = 0;
        } else {
            this.f25869m = s1Var.f26253a;
        }
        this.n = (i2 & 4096) == 0 ? 1.0f : f8;
        if ((i2 & 8192) == 0) {
            b8 b8Var2 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.o = null;
        } else {
            this.o = b0Var;
        }
        if ((i2 & 16384) == 0) {
            b8 b8Var3 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.p = null;
        } else {
            this.p = m0Var;
        }
        if ((32768 & i2) == 0) {
            b8 b8Var4 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.q = null;
        } else {
            this.q = y0Var;
        }
        if ((65536 & i2) == 0) {
            b8 b8Var5 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.r = null;
        } else {
            this.r = cVar;
        }
        this.s = (131072 & i2) == 0 ? EmptyList.f87280a : list;
        this.t = (262144 & i2) == 0 ? com.swiggy.android.dw.schema.utils.a.f26303f : map;
        this.u = (524288 & i2) == 0 ? EmptyList.f87280a : list2;
        if ((1048576 & i2) == 0) {
            this.v = null;
        } else {
            this.v = j7Var;
        }
        if ((2097152 & i2) == 0) {
            this.w = null;
        } else {
            this.w = x2Var;
        }
        if ((4194304 & i2) == 0) {
            m2.Companion.getClass();
            i3 = 2;
        } else {
            i3 = m2Var.f26221a;
        }
        this.x = i3;
        this.y = (8388608 & i2) == 0 ? x6.INSTANCE : y6Var;
        if ((16777216 & i2) == 0) {
            b7.Companion.getClass();
            this.z = 1;
        } else {
            this.z = b7Var.f26138a;
        }
        this.A = (33554432 & i2) == 0 ? new m7() : m7Var;
        this.B = (67108864 & i2) == 0 ? new m7() : m7Var2;
        this.C = (134217728 & i2) == 0 ? new m7() : m7Var3;
        if ((268435456 & i2) == 0) {
            this.D = true;
        } else {
            this.D = z2;
        }
        if ((536870912 & i2) == 0) {
            this.E = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.E = f9;
        }
        if ((1073741824 & i2) == 0) {
            this.F = true;
        } else {
            this.F = z3;
        }
        if ((i2 & Integer.MIN_VALUE) == 0) {
            this.G = null;
        } else {
            this.G = b5Var;
        }
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.c a() {
        return this.r;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float b() {
        return this.n;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final Map c() {
        return this.t;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.b0 d() {
        return this.o;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final List e() {
        return this.s;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return Intrinsics.e(this.b, d1Var.b) && Float.compare(this.f25859c, d1Var.f25859c) == 0 && Float.compare(this.f25860d, d1Var.f25860d) == 0 && Float.compare(this.f25861e, d1Var.f25861e) == 0 && Float.compare(this.f25862f, d1Var.f25862f) == 0 && Float.compare(this.f25863g, d1Var.f25863g) == 0 && Float.compare(this.f25864h, d1Var.f25864h) == 0 && this.f25865i == d1Var.f25865i && Intrinsics.e(this.f25866j, d1Var.f25866j) && Intrinsics.e(this.f25867k, d1Var.f25867k) && Intrinsics.e(this.f25868l, d1Var.f25868l) && this.f25869m == d1Var.f25869m && Float.compare(this.n, d1Var.n) == 0 && Intrinsics.e(this.o, d1Var.o) && Intrinsics.e(this.p, d1Var.p) && Intrinsics.e(this.q, d1Var.q) && Intrinsics.e(this.r, d1Var.r) && Intrinsics.e(this.s, d1Var.s) && Intrinsics.e(this.t, d1Var.t) && Intrinsics.e(this.u, d1Var.u) && Intrinsics.e(this.v, d1Var.v) && Intrinsics.e(this.w, d1Var.w) && this.x == d1Var.x && Intrinsics.e(this.y, d1Var.y) && this.z == d1Var.z && Intrinsics.e(this.A, d1Var.A) && Intrinsics.e(this.B, d1Var.B) && Intrinsics.e(this.C, d1Var.C) && this.D == d1Var.D && Float.compare(this.E, d1Var.E) == 0 && this.F == d1Var.F && Intrinsics.e(this.G, d1Var.G);
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.m0 f() {
        return this.p;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.y0 g() {
        return this.q;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.b1 h() {
        return this.f25868l;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.n, androidx.camera.camera2.internal.l.b(this.f25869m, (this.f25868l.hashCode() + com.appsflyer.internal.k.c(this.f25867k, com.appsflyer.internal.k.c(this.f25866j, defpackage.w.c(androidx.appcompat.widget.a1.c(this.f25864h, androidx.appcompat.widget.a1.c(this.f25863g, androidx.appcompat.widget.a1.c(this.f25862f, androidx.appcompat.widget.a1.c(this.f25861e, androidx.appcompat.widget.a1.c(this.f25860d, androidx.appcompat.widget.a1.c(this.f25859c, this.b.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31, this.f25865i), 31), 31)) * 31, 31), 31);
        com.swiggy.android.dw.schema.properties.b0 b0Var = this.o;
        int iHashCode = (iC + (b0Var == null ? 0 : b0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.m0 m0Var = this.p;
        int iHashCode2 = (iHashCode + (m0Var == null ? 0 : m0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.y0 y0Var = this.q;
        int iHashCode3 = (iHashCode2 + (y0Var == null ? 0 : y0Var.f26291a.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.c cVar = this.r;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.s);
        Map map = this.t;
        int iD2 = androidx.camera.camera2.internal.l.d((iD + (map == null ? 0 : map.hashCode())) * 31, 31, this.u);
        j7 j7Var = this.v;
        int iHashCode4 = (iD2 + (j7Var == null ? 0 : j7Var.hashCode())) * 31;
        x2 x2Var = this.w;
        int iC2 = defpackage.w.c(androidx.appcompat.widget.a1.c(this.E, defpackage.w.c((this.C.hashCode() + ((this.B.hashCode() + ((this.A.hashCode() + androidx.camera.camera2.internal.l.b(this.z, (this.y.hashCode() + androidx.camera.camera2.internal.l.b(this.x, (iHashCode4 + (x2Var == null ? 0 : x2Var.hashCode())) * 31, 31)) * 31, 31)) * 31)) * 31)) * 31, 31, this.D), 31), 31, this.F);
        b5 b5Var = this.G;
        return iC2 + (b5Var != null ? b5Var.hashCode() : 0);
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final List i() {
        return this.u;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final int j() {
        return this.f25869m;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float k() {
        return this.f25862f;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 l() {
        return this.f25867k;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float m() {
        return this.f25864h;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float n() {
        return this.f25863g;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float o() {
        return this.f25859c;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float p() {
        return this.f25860d;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 q() {
        return this.f25866j;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float r() {
        return this.f25861e;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final boolean s() {
        return this.f25865i;
    }

    public final String toString() {
        String strA = s1.a(this.f25869m);
        String strA2 = m2.a(this.x);
        String strA3 = b7.a(this.z);
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("VideoDataModel(id=", this.b, ", offsetX=", this.f25859c, ", offsetY=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25860d, ", width=", this.f25861e, ", height=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25862f, ", minWidth=", this.f25863g, ", minHeight=");
        com.appsflyer.internal.k.z(sbJ, this.f25864h, ", isVisible=", this.f25865i, ", padding=");
        sbJ.append(this.f25866j);
        sbJ.append(", margin=");
        sbJ.append(this.f25867k);
        sbJ.append(", cornerRadius=");
        sbJ.append(this.f25868l);
        sbJ.append(", elevation=");
        sbJ.append(strA);
        sbJ.append(", alpha=");
        sbJ.append(this.n);
        sbJ.append(", background=");
        sbJ.append(this.o);
        sbJ.append(", border=");
        sbJ.append(this.p);
        sbJ.append(", clickTarget=");
        sbJ.append(this.q);
        sbJ.append(", accessibility=");
        sbJ.append(this.r);
        sbJ.append(", behaviours=");
        sbJ.append(this.s);
        sbJ.append(", analytics=");
        sbJ.append(this.t);
        sbJ.append(", effects=");
        sbJ.append(this.u);
        sbJ.append(", source=");
        sbJ.append(this.v);
        sbJ.append(", thumbnail=");
        sbJ.append(this.w);
        sbJ.append(", thumbnailScaleType=");
        sbJ.append(strA2);
        sbJ.append(", repeatMode=");
        sbJ.append(this.y);
        sbJ.append(", scaleType=");
        sbJ.append(strA3);
        sbJ.append(", playPauseUiConfig=");
        sbJ.append(this.A);
        sbJ.append(", muteUnmuteUiConfig=");
        sbJ.append(this.B);
        sbJ.append(", seekBarUIConfig=");
        sbJ.append(this.C);
        sbJ.append(", isMutedOnLoad=");
        sbJ.append(this.D);
        sbJ.append(", thumbnailDismissalDelay=");
        sbJ.append(this.E);
        sbJ.append(", showOverlayBackdrop=");
        sbJ.append(this.F);
        sbJ.append(", playbackBehavior=");
        sbJ.append(this.G);
        sbJ.append(")");
        return sbJ.toString();
    }
}
