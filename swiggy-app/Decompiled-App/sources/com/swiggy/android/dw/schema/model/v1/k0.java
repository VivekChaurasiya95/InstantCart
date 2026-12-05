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
public final class k0 extends f1 {

    @NotNull
    public static final j0 Companion = new j0();
    public static final Lazy[] y;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f25912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f25913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f25914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e5 f25915j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e5 f25916k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.swiggy.android.dw.schema.properties.b1 f25917l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f25918m;
    public final float n;
    public final com.swiggy.android.dw.schema.properties.b0 o;
    public final com.swiggy.android.dw.schema.properties.m0 p;
    public final com.swiggy.android.dw.schema.properties.y0 q;
    public final com.swiggy.android.dw.schema.properties.c r;
    public final List s;
    public final Map t;
    public final List u;
    public final String v;
    public final String w;
    public final int x;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        y = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(21)), null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(22)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(23)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(24)), null, null, null};
    }

    public k0(int i2, String str, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, s1 s1Var, float f8, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.properties.m0 m0Var, com.swiggy.android.dw.schema.properties.y0 y0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, Map map, List list2, String str2, String str3, int i3) {
        int i4;
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, i0.f25906a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f25908c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25908c = f2;
        }
        if ((i2 & 4) == 0) {
            this.f25909d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25909d = f3;
        }
        if ((i2 & 8) == 0) {
            this.f25910e = 16.0f;
        } else {
            this.f25910e = f4;
        }
        if ((i2 & 16) == 0) {
            this.f25911f = 16.0f;
        } else {
            this.f25911f = f5;
        }
        if ((i2 & 32) == 0) {
            this.f25912g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25912g = f6;
        }
        if ((i2 & 64) == 0) {
            this.f25913h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25913h = f7;
        }
        if ((i2 & 128) == 0) {
            this.f25914i = true;
        } else {
            this.f25914i = z;
        }
        if ((i2 & 256) == 0) {
            this.f25915j = com.swiggy.android.dw.schema.utils.a.f26300c;
        } else {
            this.f25915j = e5Var;
        }
        if ((i2 & 512) == 0) {
            this.f25916k = com.swiggy.android.dw.schema.utils.a.f26301d;
        } else {
            this.f25916k = e5Var2;
        }
        if ((i2 & 1024) == 0) {
            this.f25917l = com.swiggy.android.dw.schema.utils.a.f26302e;
        } else {
            this.f25917l = b1Var;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
            i4 = 0;
        } else {
            i4 = s1Var.f26253a;
        }
        this.f25918m = i4;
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
            this.v = str2;
        }
        if ((2097152 & i2) == 0) {
            this.w = null;
        } else {
            this.w = str3;
        }
        if ((i2 & 4194304) == 0) {
            this.x = 1;
        } else {
            this.x = i3;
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
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Intrinsics.e(this.b, k0Var.b) && Float.compare(this.f25908c, k0Var.f25908c) == 0 && Float.compare(this.f25909d, k0Var.f25909d) == 0 && Float.compare(this.f25910e, k0Var.f25910e) == 0 && Float.compare(this.f25911f, k0Var.f25911f) == 0 && Float.compare(this.f25912g, k0Var.f25912g) == 0 && Float.compare(this.f25913h, k0Var.f25913h) == 0 && this.f25914i == k0Var.f25914i && Intrinsics.e(this.f25915j, k0Var.f25915j) && Intrinsics.e(this.f25916k, k0Var.f25916k) && Intrinsics.e(this.f25917l, k0Var.f25917l) && this.f25918m == k0Var.f25918m && Float.compare(this.n, k0Var.n) == 0 && Intrinsics.e(this.o, k0Var.o) && Intrinsics.e(this.p, k0Var.p) && Intrinsics.e(this.q, k0Var.q) && Intrinsics.e(this.r, k0Var.r) && Intrinsics.e(this.s, k0Var.s) && Intrinsics.e(this.t, k0Var.t) && Intrinsics.e(this.u, k0Var.u) && Intrinsics.e(this.v, k0Var.v) && Intrinsics.e(this.w, k0Var.w) && this.x == k0Var.x;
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
        return this.f25917l;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.n, androidx.camera.camera2.internal.l.b(this.f25918m, (this.f25917l.hashCode() + com.appsflyer.internal.k.c(this.f25916k, com.appsflyer.internal.k.c(this.f25915j, defpackage.w.c(androidx.appcompat.widget.a1.c(this.f25913h, androidx.appcompat.widget.a1.c(this.f25912g, androidx.appcompat.widget.a1.c(this.f25911f, androidx.appcompat.widget.a1.c(this.f25910e, androidx.appcompat.widget.a1.c(this.f25909d, androidx.appcompat.widget.a1.c(this.f25908c, this.b.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31, this.f25914i), 31), 31)) * 31, 31), 31);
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
        String str = this.v;
        int iHashCode4 = (iD2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.w;
        return Integer.hashCode(this.x) + ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final List i() {
        return this.u;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final int j() {
        return this.f25918m;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float k() {
        return this.f25911f;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 l() {
        return this.f25916k;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float m() {
        return this.f25913h;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float n() {
        return this.f25912g;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float o() {
        return this.f25908c;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float p() {
        return this.f25909d;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 q() {
        return this.f25915j;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float r() {
        return this.f25910e;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final boolean s() {
        return this.f25914i;
    }

    public final String toString() {
        String strA = s1.a(this.f25918m);
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("RatingDataModel(id=", this.b, ", offsetX=", this.f25908c, ", offsetY=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25909d, ", width=", this.f25910e, ", height=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25911f, ", minWidth=", this.f25912g, ", minHeight=");
        com.appsflyer.internal.k.z(sbJ, this.f25913h, ", isVisible=", this.f25914i, ", padding=");
        sbJ.append(this.f25915j);
        sbJ.append(", margin=");
        sbJ.append(this.f25916k);
        sbJ.append(", cornerRadius=");
        sbJ.append(this.f25917l);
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
        sbJ.append(", tint=");
        androidx.compose.ui.unit.a.z(sbJ, this.v, ", ratingValue=", this.w, ", ratingType=");
        return androidx.camera.camera2.internal.l.r(sbJ, this.x, ")");
    }
}
