package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.b3;
import com.swiggy.android.dw.schema.properties.c3;
import com.swiggy.android.dw.schema.properties.r5;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.s5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class w0 extends m1 {

    @NotNull
    public static final v0 Companion = new v0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy[] f26120g;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1 f26121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s5 f26122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s4 f26123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c3 f26124f;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f26120g = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(10)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(11)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(12))};
    }

    public /* synthetic */ w0(int i2, String str, k1 k1Var, s5 s5Var, s4 s4Var, c3 c3Var) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, u0.f26118a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f26121c = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        } else {
            this.f26121c = k1Var;
        }
        if ((i2 & 4) == 0) {
            this.f26122d = null;
        } else {
            this.f26122d = s5Var;
        }
        if ((i2 & 8) == 0) {
            this.f26123e = null;
        } else {
            this.f26123e = s4Var;
        }
        if ((i2 & 16) == 0) {
            this.f26124f = null;
        } else {
            this.f26124f = c3Var;
        }
    }

    public static w0 c(w0 w0Var, String str, k1 k1Var, s5 s5Var, c3 c3Var, int i2) {
        if ((i2 & 1) != 0) {
            str = w0Var.b;
        }
        String str2 = str;
        if ((i2 & 2) != 0) {
            k1Var = w0Var.f26121c;
        }
        k1 k1Var2 = k1Var;
        if ((i2 & 4) != 0) {
            s5Var = w0Var.f26122d;
        }
        s5 s5Var2 = s5Var;
        s4 s4Var = (i2 & 8) != 0 ? w0Var.f26123e : null;
        if ((i2 & 16) != 0) {
            c3Var = w0Var.f26124f;
        }
        w0Var.getClass();
        str2.getClass();
        k1Var2.getClass();
        return new w0(str2, k1Var2, s5Var2, s4Var, c3Var);
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final String a() {
        return this.b;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final k1 b() {
        return this.f26121c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return Intrinsics.e(this.b, w0Var.b) && Intrinsics.e(this.f26121c, w0Var.f26121c) && Intrinsics.e(this.f26122d, w0Var.f26122d) && Intrinsics.e(this.f26123e, w0Var.f26123e) && Intrinsics.e(this.f26124f, w0Var.f26124f);
    }

    public final int hashCode() {
        int iHashCode = (this.f26121c.hashCode() + (this.b.hashCode() * 31)) * 31;
        s5 s5Var = this.f26122d;
        int iHashCode2 = (iHashCode + (s5Var == null ? 0 : s5Var.hashCode())) * 31;
        s4 s4Var = this.f26123e;
        int iHashCode3 = (iHashCode2 + (s4Var == null ? 0 : s4Var.hashCode())) * 31;
        c3 c3Var = this.f26124f;
        return iHashCode3 + (c3Var != null ? ((b3) c3Var).b.hashCode() : 0);
    }

    public final String toString() {
        return "SvgDataModel(id=" + this.b + ", viewData=" + this.f26121c + ", src=" + this.f26122d + ", placeholder=" + this.f26123e + ", tint=" + this.f26124f + ")";
    }

    public w0(String str, k1 k1Var, s5 s5Var, s4 s4Var, c3 c3Var) {
        str.getClass();
        k1Var.getClass();
        this.b = str;
        this.f26121c = k1Var;
        this.f26122d = s5Var;
        this.f26123e = s4Var;
        this.f26124f = c3Var;
    }

    public /* synthetic */ w0(String str, k1 k1Var, r5 r5Var, b3 b3Var, int i2) {
        this(str, (i2 & 2) != 0 ? new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151) : k1Var, (i2 & 4) != 0 ? null : r5Var, (s4) null, (i2 & 16) != 0 ? null : b3Var);
    }
}
