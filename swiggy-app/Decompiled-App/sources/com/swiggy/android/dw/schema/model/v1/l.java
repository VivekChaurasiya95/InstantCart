package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.s1;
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
public final class l extends b0 {

    @NotNull
    public static final k Companion = new k();
    public static final Lazy[] x;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f25923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f25924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f25925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f25926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e5 f25927k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e5 f25928l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.swiggy.android.dw.schema.properties.b1 f25929m;
    public final int n;
    public final float o;
    public final com.swiggy.android.dw.schema.properties.b0 p;
    public final com.swiggy.android.dw.schema.properties.m0 q;
    public final com.swiggy.android.dw.schema.properties.y0 r;
    public final com.swiggy.android.dw.schema.properties.c s;
    public final List t;
    public final List u;
    public final Map v;
    public final List w;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        x = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.renderer.compose.n(19)), null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.renderer.compose.n(20)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.renderer.compose.n(21)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.renderer.compose.n(22)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.renderer.compose.n(23))};
    }

    public l(int i2, String str, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, s1 s1Var, float f8, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.properties.m0 m0Var, com.swiggy.android.dw.schema.properties.y0 y0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, List list2, Map map, List list3) {
        int i3;
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, j.f25907a.getDescriptor());
            throw null;
        }
        this.f25919c = str;
        if ((i2 & 2) == 0) {
            this.f25920d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25920d = f2;
        }
        if ((i2 & 4) == 0) {
            this.f25921e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25921e = f3;
        }
        if ((i2 & 8) == 0) {
            this.f25922f = -2.0f;
        } else {
            this.f25922f = f4;
        }
        if ((i2 & 16) == 0) {
            this.f25923g = -2.0f;
        } else {
            this.f25923g = f5;
        }
        if ((i2 & 32) == 0) {
            this.f25924h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25924h = f6;
        }
        if ((i2 & 64) == 0) {
            this.f25925i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25925i = f7;
        }
        if ((i2 & 128) == 0) {
            this.f25926j = true;
        } else {
            this.f25926j = z;
        }
        if ((i2 & 256) == 0) {
            this.f25927k = com.swiggy.android.dw.schema.utils.a.f26300c;
        } else {
            this.f25927k = e5Var;
        }
        if ((i2 & 512) == 0) {
            this.f25928l = com.swiggy.android.dw.schema.utils.a.f26301d;
        } else {
            this.f25928l = e5Var2;
        }
        if ((i2 & 1024) == 0) {
            this.f25929m = com.swiggy.android.dw.schema.utils.a.f26302e;
        } else {
            this.f25929m = b1Var;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
            i3 = 0;
        } else {
            i3 = s1Var.f26253a;
        }
        this.n = i3;
        this.o = (i2 & 4096) == 0 ? 1.0f : f8;
        if ((i2 & 8192) == 0) {
            b8 b8Var2 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.p = null;
        } else {
            this.p = b0Var;
        }
        if ((i2 & 16384) == 0) {
            b8 b8Var3 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.q = null;
        } else {
            this.q = m0Var;
        }
        if ((32768 & i2) == 0) {
            b8 b8Var4 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.r = null;
        } else {
            this.r = y0Var;
        }
        if ((65536 & i2) == 0) {
            b8 b8Var5 = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.s = null;
        } else {
            this.s = cVar;
        }
        this.t = (131072 & i2) == 0 ? EmptyList.f87280a : list;
        this.u = (262144 & i2) == 0 ? EmptyList.f87280a : list2;
        this.v = (524288 & i2) == 0 ? com.swiggy.android.dw.schema.utils.a.f26303f : map;
        this.w = (i2 & 1048576) == 0 ? EmptyList.f87280a : list3;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.c a() {
        return this.s;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float b() {
        return this.o;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final Map c() {
        return this.v;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.b0 d() {
        return this.p;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final List e() {
        return this.t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f25919c, lVar.f25919c) && Float.compare(this.f25920d, lVar.f25920d) == 0 && Float.compare(this.f25921e, lVar.f25921e) == 0 && Float.compare(this.f25922f, lVar.f25922f) == 0 && Float.compare(this.f25923g, lVar.f25923g) == 0 && Float.compare(this.f25924h, lVar.f25924h) == 0 && Float.compare(this.f25925i, lVar.f25925i) == 0 && this.f25926j == lVar.f25926j && Intrinsics.e(this.f25927k, lVar.f25927k) && Intrinsics.e(this.f25928l, lVar.f25928l) && Intrinsics.e(this.f25929m, lVar.f25929m) && this.n == lVar.n && Float.compare(this.o, lVar.o) == 0 && Intrinsics.e(this.p, lVar.p) && Intrinsics.e(this.q, lVar.q) && Intrinsics.e(this.r, lVar.r) && Intrinsics.e(this.s, lVar.s) && Intrinsics.e(this.t, lVar.t) && Intrinsics.e(this.u, lVar.u) && Intrinsics.e(this.v, lVar.v) && Intrinsics.e(this.w, lVar.w);
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.m0 f() {
        return this.q;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.y0 g() {
        return this.r;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final com.swiggy.android.dw.schema.properties.b1 h() {
        return this.f25929m;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.o, androidx.camera.camera2.internal.l.b(this.n, (this.f25929m.hashCode() + com.appsflyer.internal.k.c(this.f25928l, com.appsflyer.internal.k.c(this.f25927k, defpackage.w.c(androidx.appcompat.widget.a1.c(this.f25925i, androidx.appcompat.widget.a1.c(this.f25924h, androidx.appcompat.widget.a1.c(this.f25923g, androidx.appcompat.widget.a1.c(this.f25922f, androidx.appcompat.widget.a1.c(this.f25921e, androidx.appcompat.widget.a1.c(this.f25920d, this.f25919c.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31, this.f25926j), 31), 31)) * 31, 31), 31);
        com.swiggy.android.dw.schema.properties.b0 b0Var = this.p;
        int iHashCode = (iC + (b0Var == null ? 0 : b0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.m0 m0Var = this.q;
        int iHashCode2 = (iHashCode + (m0Var == null ? 0 : m0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.y0 y0Var = this.r;
        int iHashCode3 = (iHashCode2 + (y0Var == null ? 0 : y0Var.f26291a.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.c cVar = this.s;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.t), 31, this.u);
        Map map = this.v;
        return this.w.hashCode() + ((iD + (map != null ? map.hashCode() : 0)) * 31);
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final List i() {
        return this.w;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final int j() {
        return this.n;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float k() {
        return this.f25923g;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 l() {
        return this.f25928l;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float m() {
        return this.f25925i;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float n() {
        return this.f25924h;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float o() {
        return this.f25920d;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float p() {
        return this.f25921e;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 q() {
        return this.f25927k;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float r() {
        return this.f25922f;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final boolean s() {
        return this.f25926j;
    }

    public final String toString() {
        String strA = s1.a(this.n);
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("CouponDataModel(id=", this.f25919c, ", offsetX=", this.f25920d, ", offsetY=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25921e, ", width=", this.f25922f, ", height=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25923g, ", minWidth=", this.f25924h, ", minHeight=");
        com.appsflyer.internal.k.z(sbJ, this.f25925i, ", isVisible=", this.f25926j, ", padding=");
        sbJ.append(this.f25927k);
        sbJ.append(", margin=");
        sbJ.append(this.f25928l);
        sbJ.append(", cornerRadius=");
        sbJ.append(this.f25929m);
        sbJ.append(", elevation=");
        sbJ.append(strA);
        sbJ.append(", alpha=");
        sbJ.append(this.o);
        sbJ.append(", background=");
        sbJ.append(this.p);
        sbJ.append(", border=");
        sbJ.append(this.q);
        sbJ.append(", clickTarget=");
        sbJ.append(this.r);
        sbJ.append(", accessibility=");
        sbJ.append(this.s);
        sbJ.append(", behaviours=");
        sbJ.append(this.t);
        sbJ.append(", children=");
        sbJ.append(this.u);
        sbJ.append(", analytics=");
        sbJ.append(this.v);
        sbJ.append(", effects=");
        return androidx.appcompat.widget.a1.m(sbJ, this.w, ")");
    }
}
