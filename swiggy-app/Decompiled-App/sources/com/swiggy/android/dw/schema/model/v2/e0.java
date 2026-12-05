package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.a4;
import com.swiggy.android.dw.schema.properties.f4;
import com.swiggy.android.dw.schema.properties.i4;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.s4;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class e0 extends m1 {

    @NotNull
    public static final d0 Companion = new d0();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Lazy[] f26014k;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1 f26015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s4 f26018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i4 f26019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f26020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s4 f26021i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a4 f26022j;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f26014k = new Lazy[]{null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(5)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(6)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(7)), null};
    }

    public /* synthetic */ e0(int i2, String str, k1 k1Var, String str2, m2 m2Var, s4 s4Var, i4 i4Var, float f2, s4 s4Var2, a4 a4Var) {
        int i3;
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, c0.f26011a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f26015c = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        } else {
            this.f26015c = k1Var;
        }
        this.f26016d = (i2 & 4) == 0 ? "" : str2;
        if ((i2 & 8) == 0) {
            m2.Companion.getClass();
            i3 = 2;
        } else {
            i3 = m2Var.f26221a;
        }
        this.f26017e = i3;
        if ((i2 & 16) == 0) {
            this.f26018f = null;
        } else {
            this.f26018f = s4Var;
        }
        this.f26019g = (i2 & 32) == 0 ? f4.INSTANCE : i4Var;
        this.f26020h = (i2 & 64) == 0 ? 1.0f : f2;
        if ((i2 & 128) == 0) {
            this.f26021i = null;
        } else {
            this.f26021i = s4Var2;
        }
        if ((i2 & 256) == 0) {
            this.f26022j = null;
        } else {
            this.f26022j = a4Var;
        }
    }

    public static e0 c(e0 e0Var, String str, k1 k1Var, String str2, int i2, s4 s4Var, i4 i4Var, float f2, s4 s4Var2, a4 a4Var, int i3) {
        if ((i3 & 1) != 0) {
            str = e0Var.b;
        }
        String str3 = str;
        if ((i3 & 2) != 0) {
            k1Var = e0Var.f26015c;
        }
        k1 k1Var2 = k1Var;
        if ((i3 & 4) != 0) {
            str2 = e0Var.f26016d;
        }
        String str4 = str2;
        if ((i3 & 8) != 0) {
            i2 = e0Var.f26017e;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            s4Var = e0Var.f26018f;
        }
        s4 s4Var3 = s4Var;
        i4 i4Var2 = (i3 & 32) != 0 ? e0Var.f26019g : i4Var;
        float f3 = (i3 & 64) != 0 ? e0Var.f26020h : f2;
        s4 s4Var4 = (i3 & 128) != 0 ? e0Var.f26021i : s4Var2;
        a4 a4Var2 = (i3 & 256) != 0 ? e0Var.f26022j : a4Var;
        e0Var.getClass();
        str3.getClass();
        k1Var2.getClass();
        str4.getClass();
        i4Var2.getClass();
        return new e0(str3, k1Var2, str4, i4, s4Var3, i4Var2, f3, s4Var4, a4Var2);
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final String a() {
        return this.b;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final k1 b() {
        return this.f26015c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.b, e0Var.b) && Intrinsics.e(this.f26015c, e0Var.f26015c) && Intrinsics.e(this.f26016d, e0Var.f26016d) && this.f26017e == e0Var.f26017e && Intrinsics.e(this.f26018f, e0Var.f26018f) && Intrinsics.e(this.f26019g, e0Var.f26019g) && Float.compare(this.f26020h, e0Var.f26020h) == 0 && Intrinsics.e(this.f26021i, e0Var.f26021i) && Intrinsics.e(this.f26022j, e0Var.f26022j);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f26017e, defpackage.w.b((this.f26015c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, this.f26016d), 31);
        s4 s4Var = this.f26018f;
        int iC = androidx.appcompat.widget.a1.c(this.f26020h, (this.f26019g.hashCode() + ((iB + (s4Var == null ? 0 : s4Var.hashCode())) * 31)) * 31, 31);
        s4 s4Var2 = this.f26021i;
        int iHashCode = (iC + (s4Var2 == null ? 0 : s4Var2.hashCode())) * 31;
        a4 a4Var = this.f26022j;
        return iHashCode + (a4Var != null ? a4Var.hashCode() : 0);
    }

    public final String toString() {
        String strA = m2.a(this.f26017e);
        StringBuilder sb = new StringBuilder("LottieDataModel(id=");
        sb.append(this.b);
        sb.append(", viewData=");
        sb.append(this.f26015c);
        sb.append(", src=");
        androidx.compose.ui.unit.a.z(sb, this.f26016d, ", scaleType=", strA, ", placeholder=");
        sb.append(this.f26018f);
        sb.append(", repeatMode=");
        sb.append(this.f26019g);
        sb.append(", speed=");
        sb.append(this.f26020h);
        sb.append(", fallbackImage=");
        sb.append(this.f26021i);
        sb.append(", dynamicDataDelegates=");
        sb.append(this.f26022j);
        sb.append(")");
        return sb.toString();
    }

    public e0(String str, k1 k1Var, String str2, int i2, s4 s4Var, i4 i4Var, float f2, s4 s4Var2, a4 a4Var) {
        str.getClass();
        k1Var.getClass();
        str2.getClass();
        i4Var.getClass();
        this.b = str;
        this.f26015c = k1Var;
        this.f26016d = str2;
        this.f26017e = i2;
        this.f26018f = s4Var;
        this.f26019g = i4Var;
        this.f26020h = f2;
        this.f26021i = s4Var2;
        this.f26022j = a4Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ e0(String str, k1 k1Var, String str2, i4 i4Var, a4 a4Var, int i2) {
        k1 k1Var2 = (i2 & 2) != 0 ? new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151) : k1Var;
        String str3 = (i2 & 4) != 0 ? "" : str2;
        m2.Companion.getClass();
        this(str, k1Var2, str3, 2, null, (i2 & 32) != 0 ? f4.INSTANCE : i4Var, 1.0f, null, (i2 & 256) != 0 ? null : a4Var);
    }
}
