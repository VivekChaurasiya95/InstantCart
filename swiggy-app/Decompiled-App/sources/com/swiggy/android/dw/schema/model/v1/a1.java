package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.properties.Typography;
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
public final class a1 extends f1 {

    @NotNull
    public static final z0 Companion = new z0();
    public static final Lazy[] G;
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final Typography E;
    public final List F;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f25847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f25848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f25849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e5 f25850j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e5 f25851k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.swiggy.android.dw.schema.properties.b1 f25852l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f25853m;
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
    public final float x;
    public final Integer y;
    public final int z;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        G = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(7)), null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(8)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(9)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(10)), null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(11)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(12))};
    }

    public a1(int i2, String str, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, s1 s1Var, float f8, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.properties.m0 m0Var, com.swiggy.android.dw.schema.properties.y0 y0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, Map map, List list2, String str2, String str3, float f9, Integer num, com.swiggy.android.dw.schema.properties.f fVar, boolean z2, boolean z3, boolean z4, boolean z5, Typography typography, List list3) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, y0.f25989a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f25843c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25843c = f2;
        }
        if ((i2 & 4) == 0) {
            this.f25844d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25844d = f3;
        }
        if ((i2 & 8) == 0) {
            this.f25845e = -2.0f;
        } else {
            this.f25845e = f4;
        }
        if ((i2 & 16) == 0) {
            this.f25846f = -2.0f;
        } else {
            this.f25846f = f5;
        }
        if ((i2 & 32) == 0) {
            this.f25847g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25847g = f6;
        }
        if ((i2 & 64) == 0) {
            this.f25848h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25848h = f7;
        }
        if ((i2 & 128) == 0) {
            this.f25849i = true;
        } else {
            this.f25849i = z;
        }
        if ((i2 & 256) == 0) {
            this.f25850j = com.swiggy.android.dw.schema.utils.a.f26300c;
        } else {
            this.f25850j = e5Var;
        }
        if ((i2 & 512) == 0) {
            this.f25851k = com.swiggy.android.dw.schema.utils.a.f26301d;
        } else {
            this.f25851k = e5Var2;
        }
        if ((i2 & 1024) == 0) {
            this.f25852l = com.swiggy.android.dw.schema.utils.a.f26302e;
        } else {
            this.f25852l = b1Var;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
            this.f25853m = 0;
        } else {
            this.f25853m = s1Var.f26253a;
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
            this.v = str2;
        }
        this.w = (2097152 & i2) == 0 ? "#000000" : str3;
        if ((4194304 & i2) == 0) {
            this.x = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.x = f9;
        }
        if ((8388608 & i2) == 0) {
            this.y = null;
        } else {
            this.y = num;
        }
        if ((16777216 & i2) == 0) {
            com.swiggy.android.dw.schema.properties.f.Companion.getClass();
            this.z = 1;
        } else {
            this.z = fVar.f26159a;
        }
        if ((33554432 & i2) == 0) {
            this.A = false;
        } else {
            this.A = z2;
        }
        if ((67108864 & i2) == 0) {
            this.B = false;
        } else {
            this.B = z3;
        }
        if ((134217728 & i2) == 0) {
            this.C = false;
        } else {
            this.C = z4;
        }
        if ((268435456 & i2) == 0) {
            this.D = false;
        } else {
            this.D = z5;
        }
        this.E = (536870912 & i2) == 0 ? Typography.BODY1_REGULAR : typography;
        this.F = (i2 & 1073741824) == 0 ? EmptyList.f87280a : list3;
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
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return Intrinsics.e(this.b, a1Var.b) && Float.compare(this.f25843c, a1Var.f25843c) == 0 && Float.compare(this.f25844d, a1Var.f25844d) == 0 && Float.compare(this.f25845e, a1Var.f25845e) == 0 && Float.compare(this.f25846f, a1Var.f25846f) == 0 && Float.compare(this.f25847g, a1Var.f25847g) == 0 && Float.compare(this.f25848h, a1Var.f25848h) == 0 && this.f25849i == a1Var.f25849i && Intrinsics.e(this.f25850j, a1Var.f25850j) && Intrinsics.e(this.f25851k, a1Var.f25851k) && Intrinsics.e(this.f25852l, a1Var.f25852l) && this.f25853m == a1Var.f25853m && Float.compare(this.n, a1Var.n) == 0 && Intrinsics.e(this.o, a1Var.o) && Intrinsics.e(this.p, a1Var.p) && Intrinsics.e(this.q, a1Var.q) && Intrinsics.e(this.r, a1Var.r) && Intrinsics.e(this.s, a1Var.s) && Intrinsics.e(this.t, a1Var.t) && Intrinsics.e(this.u, a1Var.u) && Intrinsics.e(this.v, a1Var.v) && Intrinsics.e(this.w, a1Var.w) && Float.compare(this.x, a1Var.x) == 0 && Intrinsics.e(this.y, a1Var.y) && this.z == a1Var.z && this.A == a1Var.A && this.B == a1Var.B && this.C == a1Var.C && this.D == a1Var.D && this.E == a1Var.E && Intrinsics.e(this.F, a1Var.F);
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
        return this.f25852l;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.n, androidx.camera.camera2.internal.l.b(this.f25853m, (this.f25852l.hashCode() + com.appsflyer.internal.k.c(this.f25851k, com.appsflyer.internal.k.c(this.f25850j, defpackage.w.c(androidx.appcompat.widget.a1.c(this.f25848h, androidx.appcompat.widget.a1.c(this.f25847g, androidx.appcompat.widget.a1.c(this.f25846f, androidx.appcompat.widget.a1.c(this.f25845e, androidx.appcompat.widget.a1.c(this.f25844d, androidx.appcompat.widget.a1.c(this.f25843c, this.b.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31, this.f25849i), 31), 31)) * 31, 31), 31);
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
        int iC2 = androidx.appcompat.widget.a1.c(this.x, defpackage.w.b((iD2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.w), 31);
        Integer num = this.y;
        return this.F.hashCode() + ((this.E.hashCode() + defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.z, (iC2 + (num != null ? num.hashCode() : 0)) * 31, 31), 31, this.A), 31, this.B), 31, this.C), 31, this.D)) * 31);
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final List i() {
        return this.u;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final int j() {
        return this.f25853m;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float k() {
        return this.f25846f;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 l() {
        return this.f25851k;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float m() {
        return this.f25848h;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float n() {
        return this.f25847g;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float o() {
        return this.f25843c;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float p() {
        return this.f25844d;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 q() {
        return this.f25850j;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float r() {
        return this.f25845e;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final boolean s() {
        return this.f25849i;
    }

    public final String toString() {
        String strA = s1.a(this.f25853m);
        String strA2 = com.swiggy.android.dw.schema.properties.f.a(this.z);
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("TextDataModel(id=", this.b, ", offsetX=", this.f25843c, ", offsetY=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25844d, ", width=", this.f25845e, ", height=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25846f, ", minWidth=", this.f25847g, ", minHeight=");
        com.appsflyer.internal.k.z(sbJ, this.f25848h, ", isVisible=", this.f25849i, ", padding=");
        sbJ.append(this.f25850j);
        sbJ.append(", margin=");
        sbJ.append(this.f25851k);
        sbJ.append(", cornerRadius=");
        sbJ.append(this.f25852l);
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
        sbJ.append(", text=");
        androidx.compose.ui.unit.a.z(sbJ, this.v, ", textColor=", this.w, ", textSize=");
        sbJ.append(this.x);
        sbJ.append(", maxLines=");
        sbJ.append(this.y);
        sbJ.append(", contentAlignment=");
        androidx.compose.ui.unit.a.A(sbJ, strA2, ", isStrikeThrough=", this.A, ", isUnderlined=");
        com.airbnb.lottie.compose.a.A(sbJ, this.B, ", isEllipsized=", this.C, ", isAllCaps=");
        sbJ.append(this.D);
        sbJ.append(", typography=");
        sbJ.append(this.E);
        sbJ.append(", highlights=");
        return androidx.appcompat.widget.a1.m(sbJ, this.F, ")");
    }
}
