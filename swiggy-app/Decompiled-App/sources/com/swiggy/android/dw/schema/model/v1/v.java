package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.s1;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.x2;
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
public final class v extends f1 {

    @NotNull
    public static final u Companion = new u();
    public static final Lazy[] z;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f25969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f25970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f25971i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e5 f25972j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e5 f25973k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.swiggy.android.dw.schema.properties.b1 f25974l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f25975m;
    public final float n;
    public final com.swiggy.android.dw.schema.properties.b0 o;
    public final com.swiggy.android.dw.schema.properties.m0 p;
    public final com.swiggy.android.dw.schema.properties.y0 q;
    public final com.swiggy.android.dw.schema.properties.c r;
    public final List s;
    public final Map t;
    public final List u;
    public final x2 v;
    public final int w;
    public final s4 x;
    public final String y;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        z = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(0)), null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(1)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(2)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(3)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(4)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(5)), null};
    }

    public v(int i2, String str, float f2, float f3, float f4, float f5, float f6, float f7, boolean z2, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, s1 s1Var, float f8, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.properties.m0 m0Var, com.swiggy.android.dw.schema.properties.y0 y0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, Map map, List list2, x2 x2Var, m2 m2Var, s4 s4Var, String str2) {
        int i3;
        int i4;
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, t.f25953a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f25965c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25965c = f2;
        }
        if ((i2 & 4) == 0) {
            this.f25966d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25966d = f3;
        }
        if ((i2 & 8) == 0) {
            this.f25967e = -2.0f;
        } else {
            this.f25967e = f4;
        }
        if ((i2 & 16) == 0) {
            this.f25968f = -2.0f;
        } else {
            this.f25968f = f5;
        }
        if ((i2 & 32) == 0) {
            this.f25969g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25969g = f6;
        }
        if ((i2 & 64) == 0) {
            this.f25970h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25970h = f7;
        }
        if ((i2 & 128) == 0) {
            this.f25971i = true;
        } else {
            this.f25971i = z2;
        }
        if ((i2 & 256) == 0) {
            this.f25972j = com.swiggy.android.dw.schema.utils.a.f26300c;
        } else {
            this.f25972j = e5Var;
        }
        if ((i2 & 512) == 0) {
            this.f25973k = com.swiggy.android.dw.schema.utils.a.f26301d;
        } else {
            this.f25973k = e5Var2;
        }
        if ((i2 & 1024) == 0) {
            this.f25974l = com.swiggy.android.dw.schema.utils.a.f26302e;
        } else {
            this.f25974l = b1Var;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
            i3 = 0;
        } else {
            i3 = s1Var.f26253a;
        }
        this.f25975m = i3;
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
            this.v = x2Var;
        }
        if ((2097152 & i2) == 0) {
            m2.Companion.getClass();
            i4 = 2;
        } else {
            i4 = m2Var.f26221a;
        }
        this.w = i4;
        if ((4194304 & i2) == 0) {
            this.x = null;
        } else {
            this.x = s4Var;
        }
        if ((i2 & 8388608) == 0) {
            this.y = null;
        } else {
            this.y = str2;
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
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.e(this.b, vVar.b) && Float.compare(this.f25965c, vVar.f25965c) == 0 && Float.compare(this.f25966d, vVar.f25966d) == 0 && Float.compare(this.f25967e, vVar.f25967e) == 0 && Float.compare(this.f25968f, vVar.f25968f) == 0 && Float.compare(this.f25969g, vVar.f25969g) == 0 && Float.compare(this.f25970h, vVar.f25970h) == 0 && this.f25971i == vVar.f25971i && Intrinsics.e(this.f25972j, vVar.f25972j) && Intrinsics.e(this.f25973k, vVar.f25973k) && Intrinsics.e(this.f25974l, vVar.f25974l) && this.f25975m == vVar.f25975m && Float.compare(this.n, vVar.n) == 0 && Intrinsics.e(this.o, vVar.o) && Intrinsics.e(this.p, vVar.p) && Intrinsics.e(this.q, vVar.q) && Intrinsics.e(this.r, vVar.r) && Intrinsics.e(this.s, vVar.s) && Intrinsics.e(this.t, vVar.t) && Intrinsics.e(this.u, vVar.u) && Intrinsics.e(this.v, vVar.v) && this.w == vVar.w && Intrinsics.e(this.x, vVar.x) && Intrinsics.e(this.y, vVar.y);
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
        return this.f25974l;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.n, androidx.camera.camera2.internal.l.b(this.f25975m, (this.f25974l.hashCode() + com.appsflyer.internal.k.c(this.f25973k, com.appsflyer.internal.k.c(this.f25972j, defpackage.w.c(androidx.appcompat.widget.a1.c(this.f25970h, androidx.appcompat.widget.a1.c(this.f25969g, androidx.appcompat.widget.a1.c(this.f25968f, androidx.appcompat.widget.a1.c(this.f25967e, androidx.appcompat.widget.a1.c(this.f25966d, androidx.appcompat.widget.a1.c(this.f25965c, this.b.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31, this.f25971i), 31), 31)) * 31, 31), 31);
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
        x2 x2Var = this.v;
        int iB = androidx.camera.camera2.internal.l.b(this.w, (iD2 + (x2Var == null ? 0 : x2Var.hashCode())) * 31, 31);
        s4 s4Var = this.x;
        int iHashCode4 = (iB + (s4Var == null ? 0 : s4Var.hashCode())) * 31;
        String str = this.y;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final List i() {
        return this.u;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final int j() {
        return this.f25975m;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float k() {
        return this.f25968f;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 l() {
        return this.f25973k;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float m() {
        return this.f25970h;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float n() {
        return this.f25969g;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float o() {
        return this.f25965c;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float p() {
        return this.f25966d;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 q() {
        return this.f25972j;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float r() {
        return this.f25967e;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final boolean s() {
        return this.f25971i;
    }

    public final String toString() {
        String strA = s1.a(this.f25975m);
        String strA2 = m2.a(this.w);
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("ImageDataModel(id=", this.b, ", offsetX=", this.f25965c, ", offsetY=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25966d, ", width=", this.f25967e, ", height=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25968f, ", minWidth=", this.f25969g, ", minHeight=");
        com.appsflyer.internal.k.z(sbJ, this.f25970h, ", isVisible=", this.f25971i, ", padding=");
        sbJ.append(this.f25972j);
        sbJ.append(", margin=");
        sbJ.append(this.f25973k);
        sbJ.append(", cornerRadius=");
        sbJ.append(this.f25974l);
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
        sbJ.append(", src=");
        sbJ.append(this.v);
        sbJ.append(", scaleType=");
        sbJ.append(strA2);
        sbJ.append(", placeholder=");
        sbJ.append(this.x);
        sbJ.append(", tint=");
        sbJ.append(this.y);
        sbJ.append(")");
        return sbJ.toString();
    }
}
