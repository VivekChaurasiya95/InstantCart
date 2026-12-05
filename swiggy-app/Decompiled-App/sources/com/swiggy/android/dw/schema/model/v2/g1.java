package com.swiggy.android.dw.schema.model.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.properties.b5;
import com.swiggy.android.dw.schema.properties.b7;
import com.swiggy.android.dw.schema.properties.i7;
import com.swiggy.android.dw.schema.properties.j7;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.m7;
import com.swiggy.android.dw.schema.properties.t2;
import com.swiggy.android.dw.schema.properties.x2;
import com.swiggy.android.dw.schema.properties.x6;
import com.swiggy.android.dw.schema.properties.y6;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g1 extends m1 {

    @NotNull
    public static final f1 Companion = new f1();
    public static final Lazy[] p;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1 f26026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j7 f26027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x2 f26028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y6 f26030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f26031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m7 f26032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m7 f26033j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final m7 f26034k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f26035l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f26036m;
    public final boolean n;
    public final b5 o;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        p = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(20)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(21)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(22)), null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(23))};
    }

    public /* synthetic */ g1(int i2, String str, k1 k1Var, j7 j7Var, x2 x2Var, m2 m2Var, y6 y6Var, b7 b7Var, m7 m7Var, m7 m7Var2, m7 m7Var3, boolean z, float f2, boolean z2, b5 b5Var) {
        int i3;
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, e1.f26023a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f26026c = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        } else {
            this.f26026c = k1Var;
        }
        if ((i2 & 4) == 0) {
            this.f26027d = null;
        } else {
            this.f26027d = j7Var;
        }
        if ((i2 & 8) == 0) {
            this.f26028e = null;
        } else {
            this.f26028e = x2Var;
        }
        if ((i2 & 16) == 0) {
            m2.Companion.getClass();
            i3 = 2;
        } else {
            i3 = m2Var.f26221a;
        }
        this.f26029f = i3;
        this.f26030g = (i2 & 32) == 0 ? x6.INSTANCE : y6Var;
        if ((i2 & 64) == 0) {
            b7.Companion.getClass();
            this.f26031h = 1;
        } else {
            this.f26031h = b7Var.f26138a;
        }
        this.f26032i = (i2 & 128) == 0 ? new m7() : m7Var;
        this.f26033j = (i2 & 256) == 0 ? new m7() : m7Var2;
        this.f26034k = (i2 & 512) == 0 ? new m7() : m7Var3;
        if ((i2 & 1024) == 0) {
            this.f26035l = true;
        } else {
            this.f26035l = z;
        }
        this.f26036m = (i2 & Barcode.FORMAT_PDF417) == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2;
        if ((i2 & 4096) == 0) {
            this.n = true;
        } else {
            this.n = z2;
        }
        if ((i2 & 8192) == 0) {
            this.o = null;
        } else {
            this.o = b5Var;
        }
    }

    public static g1 c(g1 g1Var, String str, k1 k1Var, j7 j7Var, x2 x2Var, int i2, y6 y6Var, int i3, m7 m7Var, m7 m7Var2, m7 m7Var3, boolean z, float f2, boolean z2, b5 b5Var, int i4) {
        String str2 = (i4 & 1) != 0 ? g1Var.b : str;
        k1 k1Var2 = (i4 & 2) != 0 ? g1Var.f26026c : k1Var;
        j7 j7Var2 = (i4 & 4) != 0 ? g1Var.f26027d : j7Var;
        x2 x2Var2 = (i4 & 8) != 0 ? g1Var.f26028e : x2Var;
        int i5 = (i4 & 16) != 0 ? g1Var.f26029f : i2;
        y6 y6Var2 = (i4 & 32) != 0 ? g1Var.f26030g : y6Var;
        int i6 = (i4 & 64) != 0 ? g1Var.f26031h : i3;
        m7 m7Var4 = (i4 & 128) != 0 ? g1Var.f26032i : m7Var;
        m7 m7Var5 = (i4 & 256) != 0 ? g1Var.f26033j : m7Var2;
        m7 m7Var6 = (i4 & 512) != 0 ? g1Var.f26034k : m7Var3;
        boolean z3 = (i4 & 1024) != 0 ? g1Var.f26035l : z;
        float f3 = (i4 & Barcode.FORMAT_PDF417) != 0 ? g1Var.f26036m : f2;
        boolean z4 = (i4 & 4096) != 0 ? g1Var.n : z2;
        b5 b5Var2 = (i4 & 8192) != 0 ? g1Var.o : b5Var;
        g1Var.getClass();
        str2.getClass();
        k1Var2.getClass();
        y6Var2.getClass();
        m7Var4.getClass();
        m7Var5.getClass();
        m7Var6.getClass();
        return new g1(str2, k1Var2, j7Var2, x2Var2, i5, y6Var2, i6, m7Var4, m7Var5, m7Var6, z3, f3, z4, b5Var2);
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final String a() {
        return this.b;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final k1 b() {
        return this.f26026c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return Intrinsics.e(this.b, g1Var.b) && Intrinsics.e(this.f26026c, g1Var.f26026c) && Intrinsics.e(this.f26027d, g1Var.f26027d) && Intrinsics.e(this.f26028e, g1Var.f26028e) && this.f26029f == g1Var.f26029f && Intrinsics.e(this.f26030g, g1Var.f26030g) && this.f26031h == g1Var.f26031h && Intrinsics.e(this.f26032i, g1Var.f26032i) && Intrinsics.e(this.f26033j, g1Var.f26033j) && Intrinsics.e(this.f26034k, g1Var.f26034k) && this.f26035l == g1Var.f26035l && Float.compare(this.f26036m, g1Var.f26036m) == 0 && this.n == g1Var.n && Intrinsics.e(this.o, g1Var.o);
    }

    public final int hashCode() {
        int iHashCode = (this.f26026c.hashCode() + (this.b.hashCode() * 31)) * 31;
        j7 j7Var = this.f26027d;
        int iHashCode2 = (iHashCode + (j7Var == null ? 0 : j7Var.hashCode())) * 31;
        x2 x2Var = this.f26028e;
        int iC = defpackage.w.c(androidx.appcompat.widget.a1.c(this.f26036m, defpackage.w.c((this.f26034k.hashCode() + ((this.f26033j.hashCode() + ((this.f26032i.hashCode() + androidx.camera.camera2.internal.l.b(this.f26031h, (this.f26030g.hashCode() + androidx.camera.camera2.internal.l.b(this.f26029f, (iHashCode2 + (x2Var == null ? 0 : x2Var.hashCode())) * 31, 31)) * 31, 31)) * 31)) * 31)) * 31, 31, this.f26035l), 31), 31, this.n);
        b5 b5Var = this.o;
        return iC + (b5Var != null ? b5Var.hashCode() : 0);
    }

    public final String toString() {
        return "VideoDataModel(id=" + this.b + ", viewData=" + this.f26026c + ", source=" + this.f26027d + ", thumbnail=" + this.f26028e + ", thumbnailScaleType=" + m2.a(this.f26029f) + ", repeatMode=" + this.f26030g + ", scaleType=" + b7.a(this.f26031h) + ", playPauseUiConfig=" + this.f26032i + ", muteUnmuteUiConfig=" + this.f26033j + ", seekBarUIConfig=" + this.f26034k + ", isMutedOnLoad=" + this.f26035l + ", thumbnailDismissalDelay=" + this.f26036m + ", showOverlayBackdrop=" + this.n + ", playbackBehavior=" + this.o + ")";
    }

    public g1(String str, k1 k1Var, j7 j7Var, x2 x2Var, int i2, y6 y6Var, int i3, m7 m7Var, m7 m7Var2, m7 m7Var3, boolean z, float f2, boolean z2, b5 b5Var) {
        str.getClass();
        k1Var.getClass();
        y6Var.getClass();
        m7Var.getClass();
        m7Var2.getClass();
        m7Var3.getClass();
        this.b = str;
        this.f26026c = k1Var;
        this.f26027d = j7Var;
        this.f26028e = x2Var;
        this.f26029f = i2;
        this.f26030g = y6Var;
        this.f26031h = i3;
        this.f26032i = m7Var;
        this.f26033j = m7Var2;
        this.f26034k = m7Var3;
        this.f26035l = z;
        this.f26036m = f2;
        this.n = z2;
        this.o = b5Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ g1(String str, k1 k1Var, i7 i7Var, t2 t2Var, y6 y6Var, m7 m7Var, m7 m7Var2, m7 m7Var3, boolean z, int i2) {
        k1 k1Var2 = (i2 & 2) != 0 ? new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151) : k1Var;
        i7 i7Var2 = (i2 & 4) != 0 ? null : i7Var;
        t2 t2Var2 = (i2 & 8) != 0 ? null : t2Var;
        m2.Companion.getClass();
        y6 y6Var2 = (i2 & 32) != 0 ? x6.INSTANCE : y6Var;
        b7.Companion.getClass();
        this(str, k1Var2, i7Var2, t2Var2, 2, y6Var2, 1, (i2 & 128) != 0 ? new m7() : m7Var, (i2 & 256) != 0 ? new m7() : m7Var2, (i2 & 512) != 0 ? new m7() : m7Var3, (i2 & 1024) != 0 ? true : z, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, null);
    }
}
