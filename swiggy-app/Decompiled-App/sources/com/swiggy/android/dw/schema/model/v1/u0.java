package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.e5;
import com.swiggy.android.dw.schema.properties.h5;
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
public final class u0 extends b0 {

    @NotNull
    public static final t0 Companion = new t0();
    public static final Lazy[] z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f25958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f25959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f25960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f25961j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e5 f25962k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e5 f25963l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.swiggy.android.dw.schema.properties.b1 f25964m;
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
    public final int x;
    public final int y;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        z = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(26)), null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(27)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(28)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(29)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r0(0)), null, null};
    }

    public u0(int i2, String str, float f2, float f3, float f4, float f5, float f6, float f7, boolean z2, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, s1 s1Var, float f8, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.properties.m0 m0Var, com.swiggy.android.dw.schema.properties.y0 y0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, List list2, Map map, List list3, h5 h5Var, com.swiggy.android.dw.schema.properties.f fVar) {
        int i3;
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, s0.f25952a.getDescriptor());
            throw null;
        }
        this.f25954c = str;
        if ((i2 & 2) == 0) {
            this.f25955d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25955d = f2;
        }
        if ((i2 & 4) == 0) {
            this.f25956e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25956e = f3;
        }
        if ((i2 & 8) == 0) {
            this.f25957f = -2.0f;
        } else {
            this.f25957f = f4;
        }
        if ((i2 & 16) == 0) {
            this.f25958g = -2.0f;
        } else {
            this.f25958g = f5;
        }
        if ((i2 & 32) == 0) {
            this.f25959h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25959h = f6;
        }
        if ((i2 & 64) == 0) {
            this.f25960i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25960i = f7;
        }
        if ((i2 & 128) == 0) {
            this.f25961j = true;
        } else {
            this.f25961j = z2;
        }
        if ((i2 & 256) == 0) {
            this.f25962k = com.swiggy.android.dw.schema.utils.a.f26300c;
        } else {
            this.f25962k = e5Var;
        }
        if ((i2 & 512) == 0) {
            this.f25963l = com.swiggy.android.dw.schema.utils.a.f26301d;
        } else {
            this.f25963l = e5Var2;
        }
        if ((i2 & 1024) == 0) {
            this.f25964m = com.swiggy.android.dw.schema.utils.a.f26302e;
        } else {
            this.f25964m = b1Var;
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
        this.w = (1048576 & i2) == 0 ? EmptyList.f87280a : list3;
        if ((2097152 & i2) == 0) {
            h5.Companion.getClass();
            this.x = 1;
        } else {
            this.x = h5Var.f26177a;
        }
        if ((i2 & 4194304) != 0) {
            this.y = fVar.f26159a;
        } else {
            com.swiggy.android.dw.schema.properties.f.Companion.getClass();
            this.y = 1;
        }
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
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return Intrinsics.e(this.f25954c, u0Var.f25954c) && Float.compare(this.f25955d, u0Var.f25955d) == 0 && Float.compare(this.f25956e, u0Var.f25956e) == 0 && Float.compare(this.f25957f, u0Var.f25957f) == 0 && Float.compare(this.f25958g, u0Var.f25958g) == 0 && Float.compare(this.f25959h, u0Var.f25959h) == 0 && Float.compare(this.f25960i, u0Var.f25960i) == 0 && this.f25961j == u0Var.f25961j && Intrinsics.e(this.f25962k, u0Var.f25962k) && Intrinsics.e(this.f25963l, u0Var.f25963l) && Intrinsics.e(this.f25964m, u0Var.f25964m) && this.n == u0Var.n && Float.compare(this.o, u0Var.o) == 0 && Intrinsics.e(this.p, u0Var.p) && Intrinsics.e(this.q, u0Var.q) && Intrinsics.e(this.r, u0Var.r) && Intrinsics.e(this.s, u0Var.s) && Intrinsics.e(this.t, u0Var.t) && Intrinsics.e(this.u, u0Var.u) && Intrinsics.e(this.v, u0Var.v) && Intrinsics.e(this.w, u0Var.w) && this.x == u0Var.x && this.y == u0Var.y;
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
        return this.f25964m;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.o, androidx.camera.camera2.internal.l.b(this.n, (this.f25964m.hashCode() + com.appsflyer.internal.k.c(this.f25963l, com.appsflyer.internal.k.c(this.f25962k, defpackage.w.c(androidx.appcompat.widget.a1.c(this.f25960i, androidx.appcompat.widget.a1.c(this.f25959h, androidx.appcompat.widget.a1.c(this.f25958g, androidx.appcompat.widget.a1.c(this.f25957f, androidx.appcompat.widget.a1.c(this.f25956e, androidx.appcompat.widget.a1.c(this.f25955d, this.f25954c.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31, this.f25961j), 31), 31)) * 31, 31), 31);
        com.swiggy.android.dw.schema.properties.b0 b0Var = this.p;
        int iHashCode = (iC + (b0Var == null ? 0 : b0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.m0 m0Var = this.q;
        int iHashCode2 = (iHashCode + (m0Var == null ? 0 : m0Var.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.y0 y0Var = this.r;
        int iHashCode3 = (iHashCode2 + (y0Var == null ? 0 : y0Var.f26291a.hashCode())) * 31;
        com.swiggy.android.dw.schema.properties.c cVar = this.s;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.t), 31, this.u);
        Map map = this.v;
        return Integer.hashCode(this.y) + androidx.camera.camera2.internal.l.b(this.x, androidx.camera.camera2.internal.l.d((iD + (map != null ? map.hashCode() : 0)) * 31, 31, this.w), 31);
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
        return this.f25958g;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 l() {
        return this.f25963l;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float m() {
        return this.f25960i;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float n() {
        return this.f25959h;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float o() {
        return this.f25955d;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float p() {
        return this.f25956e;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 q() {
        return this.f25962k;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float r() {
        return this.f25957f;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final boolean s() {
        return this.f25961j;
    }

    public final String toString() {
        String strA = s1.a(this.n);
        String strA2 = h5.a(this.x);
        String strA3 = com.swiggy.android.dw.schema.properties.f.a(this.y);
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("StackDataModel(id=", this.f25954c, ", offsetX=", this.f25955d, ", offsetY=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25956e, ", width=", this.f25957f, ", height=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25958g, ", minWidth=", this.f25959h, ", minHeight=");
        com.appsflyer.internal.k.z(sbJ, this.f25960i, ", isVisible=", this.f25961j, ", padding=");
        sbJ.append(this.f25962k);
        sbJ.append(", margin=");
        sbJ.append(this.f25963l);
        sbJ.append(", cornerRadius=");
        sbJ.append(this.f25964m);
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
        androidx.activity.a.B(sbJ, this.w, ", orientation=", strA2, ", contentAlignment=");
        return androidx.camera.camera2.internal.l.v(sbJ, strA3, ")");
    }
}
