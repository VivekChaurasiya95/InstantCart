package com.swiggy.android.dw.schema.model.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.properties.Typography;
import com.swiggy.android.dw.schema.properties.b6;
import com.swiggy.android.dw.schema.properties.c6;
import com.swiggy.android.dw.schema.properties.w5;
import com.swiggy.android.dw.schema.properties.x5;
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
public final class a1 extends m1 {

    @NotNull
    public static final z0 Companion = new z0();
    public static final Lazy[] q;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1 f25992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c6 f25993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x5 f25994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f25995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f25996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f25997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f25998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f25999j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f26000k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f26001l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f26002m;
    public final Typography n;
    public final List o;
    public final Map p;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        q = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(14)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(15)), null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(16)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(17)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(18))};
    }

    public a1(int i2, String str, k1 k1Var, c6 c6Var, x5 x5Var, float f2, Integer num, Integer num2, com.swiggy.android.dw.schema.properties.f fVar, boolean z, boolean z2, boolean z3, boolean z4, Typography typography, List list, Map map) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, y0.f26125a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f25992c = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        } else {
            this.f25992c = k1Var;
        }
        if ((i2 & 4) == 0) {
            this.f25993d = null;
        } else {
            this.f25993d = c6Var;
        }
        this.f25994e = (i2 & 8) == 0 ? new w5("#000000") : x5Var;
        this.f25995f = (i2 & 16) == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2;
        if ((i2 & 32) == 0) {
            this.f25996g = null;
        } else {
            this.f25996g = num;
        }
        if ((i2 & 64) == 0) {
            this.f25997h = null;
        } else {
            this.f25997h = num2;
        }
        if ((i2 & 128) == 0) {
            com.swiggy.android.dw.schema.properties.f.Companion.getClass();
            this.f25998i = 1;
        } else {
            this.f25998i = fVar.f26159a;
        }
        if ((i2 & 256) == 0) {
            this.f25999j = false;
        } else {
            this.f25999j = z;
        }
        if ((i2 & 512) == 0) {
            this.f26000k = false;
        } else {
            this.f26000k = z2;
        }
        if ((i2 & 1024) == 0) {
            this.f26001l = false;
        } else {
            this.f26001l = z3;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f26002m = false;
        } else {
            this.f26002m = z4;
        }
        this.n = (i2 & 4096) == 0 ? Typography.BODY1_REGULAR : typography;
        this.o = (i2 & 8192) == 0 ? EmptyList.f87280a : list;
        this.p = (i2 & 16384) == 0 ? kotlin.collections.p0.c() : map;
    }

    public static a1 c(a1 a1Var, String str, k1 k1Var, c6 c6Var, x5 x5Var, float f2, Integer num, Integer num2, int i2, boolean z, boolean z2, boolean z3, boolean z4, Typography typography, List list, Map map, int i3) {
        String str2 = (i3 & 1) != 0 ? a1Var.b : str;
        k1 k1Var2 = (i3 & 2) != 0 ? a1Var.f25992c : k1Var;
        c6 c6Var2 = (i3 & 4) != 0 ? a1Var.f25993d : c6Var;
        x5 x5Var2 = (i3 & 8) != 0 ? a1Var.f25994e : x5Var;
        float f3 = (i3 & 16) != 0 ? a1Var.f25995f : f2;
        Integer num3 = (i3 & 32) != 0 ? a1Var.f25996g : num;
        Integer num4 = (i3 & 64) != 0 ? a1Var.f25997h : num2;
        int i4 = (i3 & 128) != 0 ? a1Var.f25998i : i2;
        boolean z5 = (i3 & 256) != 0 ? a1Var.f25999j : z;
        boolean z6 = (i3 & 512) != 0 ? a1Var.f26000k : z2;
        boolean z7 = (i3 & 1024) != 0 ? a1Var.f26001l : z3;
        boolean z8 = (i3 & Barcode.FORMAT_PDF417) != 0 ? a1Var.f26002m : z4;
        Typography typography2 = (i3 & 4096) != 0 ? a1Var.n : typography;
        List list2 = (i3 & 8192) != 0 ? a1Var.o : list;
        Map map2 = (i3 & 16384) != 0 ? a1Var.p : map;
        a1Var.getClass();
        str2.getClass();
        k1Var2.getClass();
        x5Var2.getClass();
        typography2.getClass();
        list2.getClass();
        map2.getClass();
        return new a1(str2, k1Var2, c6Var2, x5Var2, f3, num3, num4, i4, z5, z6, z7, z8, typography2, list2, map2);
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final String a() {
        return this.b;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final k1 b() {
        return this.f25992c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return Intrinsics.e(this.b, a1Var.b) && Intrinsics.e(this.f25992c, a1Var.f25992c) && Intrinsics.e(this.f25993d, a1Var.f25993d) && Intrinsics.e(this.f25994e, a1Var.f25994e) && Float.compare(this.f25995f, a1Var.f25995f) == 0 && Intrinsics.e(this.f25996g, a1Var.f25996g) && Intrinsics.e(this.f25997h, a1Var.f25997h) && this.f25998i == a1Var.f25998i && this.f25999j == a1Var.f25999j && this.f26000k == a1Var.f26000k && this.f26001l == a1Var.f26001l && this.f26002m == a1Var.f26002m && this.n == a1Var.n && Intrinsics.e(this.o, a1Var.o) && Intrinsics.e(this.p, a1Var.p);
    }

    public final int hashCode() {
        int iHashCode = (this.f25992c.hashCode() + (this.b.hashCode() * 31)) * 31;
        c6 c6Var = this.f25993d;
        int iC = androidx.appcompat.widget.a1.c(this.f25995f, defpackage.w.b((iHashCode + (c6Var == null ? 0 : ((b6) c6Var).b.hashCode())) * 31, 31, ((w5) this.f25994e).b), 31);
        Integer num = this.f25996g;
        int iHashCode2 = (iC + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f25997h;
        return this.p.hashCode() + androidx.camera.camera2.internal.l.d((this.n.hashCode() + defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f25998i, (iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31, 31), 31, this.f25999j), 31, this.f26000k), 31, this.f26001l), 31, this.f26002m)) * 31, 31, this.o);
    }

    public final String toString() {
        String strA = com.swiggy.android.dw.schema.properties.f.a(this.f25998i);
        StringBuilder sb = new StringBuilder("TextDataModel(id=");
        sb.append(this.b);
        sb.append(", viewData=");
        sb.append(this.f25992c);
        sb.append(", text=");
        sb.append(this.f25993d);
        sb.append(", textColor=");
        sb.append(this.f25994e);
        sb.append(", textSize=");
        sb.append(this.f25995f);
        sb.append(", maxLines=");
        sb.append(this.f25996g);
        sb.append(", minLines=");
        androidx.appcompat.widget.a1.y(this.f25997h, ", contentAlignment=", strA, ", isStrikeThrough=", sb);
        com.airbnb.lottie.compose.a.A(sb, this.f25999j, ", isUnderlined=", this.f26000k, ", isEllipsized=");
        com.airbnb.lottie.compose.a.A(sb, this.f26001l, ", isAllCaps=", this.f26002m, ", typography=");
        sb.append(this.n);
        sb.append(", highlights=");
        sb.append(this.o);
        sb.append(", textCorrection=");
        return androidx.appcompat.widget.a1.n(sb, this.p, ")");
    }

    public a1(String str, k1 k1Var, c6 c6Var, x5 x5Var, float f2, Integer num, Integer num2, int i2, boolean z, boolean z2, boolean z3, boolean z4, Typography typography, List list, Map map) {
        str.getClass();
        k1Var.getClass();
        x5Var.getClass();
        typography.getClass();
        list.getClass();
        this.b = str;
        this.f25992c = k1Var;
        this.f25993d = c6Var;
        this.f25994e = x5Var;
        this.f25995f = f2;
        this.f25996g = num;
        this.f25997h = num2;
        this.f25998i = i2;
        this.f25999j = z;
        this.f26000k = z2;
        this.f26001l = z3;
        this.f26002m = z4;
        this.n = typography;
        this.o = list;
        this.p = map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a1(String str, k1 k1Var, b6 b6Var, w5 w5Var, float f2, Integer num, int i2, boolean z, boolean z2, boolean z3, boolean z4, Typography typography, List list, int i3) {
        int i4;
        k1 k1Var2 = (i3 & 2) != 0 ? new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151) : k1Var;
        b6 b6Var2 = (i3 & 4) != 0 ? null : b6Var;
        w5 w5Var2 = (i3 & 8) != 0 ? new w5("#000000") : w5Var;
        float f3 = (i3 & 16) != 0 ? 0.0f : f2;
        Integer num2 = (i3 & 32) != 0 ? null : num;
        if ((i3 & 128) != 0) {
            com.swiggy.android.dw.schema.properties.f.Companion.getClass();
            i4 = 1;
        } else {
            i4 = i2;
        }
        this(str, k1Var2, b6Var2, w5Var2, f3, num2, null, i4, (i3 & 256) != 0 ? false : z, (i3 & 512) != 0 ? false : z2, (i3 & 1024) != 0 ? false : z3, (i3 & Barcode.FORMAT_PDF417) != 0 ? false : z4, (i3 & 4096) != 0 ? Typography.BODY1_REGULAR : typography, (i3 & 8192) != 0 ? EmptyList.f87280a : list, kotlin.collections.p0.c());
    }
}
