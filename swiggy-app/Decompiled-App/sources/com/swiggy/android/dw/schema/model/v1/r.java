package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.properties.Icon;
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
public final class r extends f1 {

    @NotNull
    public static final q Companion = new q();
    public static final Lazy[] x;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f25943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f25944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f25945i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e5 f25946j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e5 f25947k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.swiggy.android.dw.schema.properties.b1 f25948l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f25949m;
    public final float n;
    public final com.swiggy.android.dw.schema.properties.b0 o;
    public final com.swiggy.android.dw.schema.properties.m0 p;
    public final com.swiggy.android.dw.schema.properties.y0 q;
    public final com.swiggy.android.dw.schema.properties.c r;
    public final List s;
    public final Map t;
    public final List u;
    public final Icon v;
    public final String w;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        x = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.renderer.compose.n(25)), null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.renderer.compose.n(26)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.renderer.compose.n(27)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.renderer.compose.n(28)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.renderer.compose.n(29)), null};
    }

    public r(int i2, String str, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, e5 e5Var, e5 e5Var2, com.swiggy.android.dw.schema.properties.b1 b1Var, s1 s1Var, float f8, com.swiggy.android.dw.schema.properties.b0 b0Var, com.swiggy.android.dw.schema.properties.m0 m0Var, com.swiggy.android.dw.schema.properties.y0 y0Var, com.swiggy.android.dw.schema.properties.c cVar, List list, Map map, List list2, Icon icon, String str2) {
        int i3;
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, p.f25938a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f25939c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25939c = f2;
        }
        if ((i2 & 4) == 0) {
            this.f25940d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25940d = f3;
        }
        if ((i2 & 8) == 0) {
            this.f25941e = -2.0f;
        } else {
            this.f25941e = f4;
        }
        if ((i2 & 16) == 0) {
            this.f25942f = -2.0f;
        } else {
            this.f25942f = f5;
        }
        if ((i2 & 32) == 0) {
            this.f25943g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25943g = f6;
        }
        if ((i2 & 64) == 0) {
            this.f25944h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f25944h = f7;
        }
        if ((i2 & 128) == 0) {
            this.f25945i = true;
        } else {
            this.f25945i = z;
        }
        if ((i2 & 256) == 0) {
            this.f25946j = com.swiggy.android.dw.schema.utils.a.f26300c;
        } else {
            this.f25946j = e5Var;
        }
        if ((i2 & 512) == 0) {
            this.f25947k = com.swiggy.android.dw.schema.utils.a.f26301d;
        } else {
            this.f25947k = e5Var2;
        }
        if ((i2 & 1024) == 0) {
            this.f25948l = com.swiggy.android.dw.schema.utils.a.f26302e;
        } else {
            this.f25948l = b1Var;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            b8 b8Var = com.swiggy.android.dw.schema.utils.a.f26299a;
            i3 = 0;
        } else {
            i3 = s1Var.f26253a;
        }
        this.f25949m = i3;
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
            this.v = icon;
        }
        this.w = (i2 & 2097152) == 0 ? "#000000" : str2;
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
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.b, rVar.b) && Float.compare(this.f25939c, rVar.f25939c) == 0 && Float.compare(this.f25940d, rVar.f25940d) == 0 && Float.compare(this.f25941e, rVar.f25941e) == 0 && Float.compare(this.f25942f, rVar.f25942f) == 0 && Float.compare(this.f25943g, rVar.f25943g) == 0 && Float.compare(this.f25944h, rVar.f25944h) == 0 && this.f25945i == rVar.f25945i && Intrinsics.e(this.f25946j, rVar.f25946j) && Intrinsics.e(this.f25947k, rVar.f25947k) && Intrinsics.e(this.f25948l, rVar.f25948l) && this.f25949m == rVar.f25949m && Float.compare(this.n, rVar.n) == 0 && Intrinsics.e(this.o, rVar.o) && Intrinsics.e(this.p, rVar.p) && Intrinsics.e(this.q, rVar.q) && Intrinsics.e(this.r, rVar.r) && Intrinsics.e(this.s, rVar.s) && Intrinsics.e(this.t, rVar.t) && Intrinsics.e(this.u, rVar.u) && this.v == rVar.v && Intrinsics.e(this.w, rVar.w);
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
        return this.f25948l;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.n, androidx.camera.camera2.internal.l.b(this.f25949m, (this.f25948l.hashCode() + com.appsflyer.internal.k.c(this.f25947k, com.appsflyer.internal.k.c(this.f25946j, defpackage.w.c(androidx.appcompat.widget.a1.c(this.f25944h, androidx.appcompat.widget.a1.c(this.f25943g, androidx.appcompat.widget.a1.c(this.f25942f, androidx.appcompat.widget.a1.c(this.f25941e, androidx.appcompat.widget.a1.c(this.f25940d, androidx.appcompat.widget.a1.c(this.f25939c, this.b.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31, this.f25945i), 31), 31)) * 31, 31), 31);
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
        Icon icon = this.v;
        return this.w.hashCode() + ((iD2 + (icon != null ? icon.hashCode() : 0)) * 31);
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final List i() {
        return this.u;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final int j() {
        return this.f25949m;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float k() {
        return this.f25942f;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 l() {
        return this.f25947k;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float m() {
        return this.f25944h;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float n() {
        return this.f25943g;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float o() {
        return this.f25939c;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float p() {
        return this.f25940d;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final e5 q() {
        return this.f25946j;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final float r() {
        return this.f25941e;
    }

    @Override // com.swiggy.android.dw.schema.model.v1.f1
    public final boolean s() {
        return this.f25945i;
    }

    public final String toString() {
        String strA = s1.a(this.f25949m);
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("IconDataModel(id=", this.b, ", offsetX=", this.f25939c, ", offsetY=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25940d, ", width=", this.f25941e, ", height=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f25942f, ", minWidth=", this.f25943g, ", minHeight=");
        com.appsflyer.internal.k.z(sbJ, this.f25944h, ", isVisible=", this.f25945i, ", padding=");
        sbJ.append(this.f25946j);
        sbJ.append(", margin=");
        sbJ.append(this.f25947k);
        sbJ.append(", cornerRadius=");
        sbJ.append(this.f25948l);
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
        sbJ.append(", icon=");
        sbJ.append(this.v);
        sbJ.append(", tint=");
        sbJ.append(this.w);
        sbJ.append(")");
        return sbJ.toString();
    }
}
