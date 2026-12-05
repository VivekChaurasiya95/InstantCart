package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.b3;
import com.swiggy.android.dw.schema.properties.c3;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.x2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class r extends m1 {

    @NotNull
    public static final q Companion = new q();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy[] f26092h;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1 f26093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x2 f26094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s4 f26096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c3 f26097g;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f26092h = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.schema.model.v1.r0(27)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.schema.model.v1.r0(28)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new com.swiggy.android.dw.schema.model.v1.r0(29))};
    }

    public /* synthetic */ r(int i2, String str, k1 k1Var, x2 x2Var, m2 m2Var, s4 s4Var, c3 c3Var) {
        int i3;
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, p.f26080a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f26093c = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        } else {
            this.f26093c = k1Var;
        }
        if ((i2 & 4) == 0) {
            this.f26094d = null;
        } else {
            this.f26094d = x2Var;
        }
        if ((i2 & 8) == 0) {
            m2.Companion.getClass();
            i3 = 2;
        } else {
            i3 = m2Var.f26221a;
        }
        this.f26095e = i3;
        if ((i2 & 16) == 0) {
            this.f26096f = null;
        } else {
            this.f26096f = s4Var;
        }
        if ((i2 & 32) == 0) {
            this.f26097g = null;
        } else {
            this.f26097g = c3Var;
        }
    }

    public static r c(r rVar, String str, k1 k1Var, x2 x2Var, int i2, s4 s4Var, c3 c3Var, int i3) {
        if ((i3 & 1) != 0) {
            str = rVar.b;
        }
        String str2 = str;
        if ((i3 & 2) != 0) {
            k1Var = rVar.f26093c;
        }
        k1 k1Var2 = k1Var;
        if ((i3 & 4) != 0) {
            x2Var = rVar.f26094d;
        }
        x2 x2Var2 = x2Var;
        if ((i3 & 8) != 0) {
            i2 = rVar.f26095e;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            s4Var = rVar.f26096f;
        }
        s4 s4Var2 = s4Var;
        if ((i3 & 32) != 0) {
            c3Var = rVar.f26097g;
        }
        rVar.getClass();
        str2.getClass();
        k1Var2.getClass();
        return new r(str2, k1Var2, x2Var2, i4, s4Var2, c3Var);
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final String a() {
        return this.b;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final k1 b() {
        return this.f26093c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.b, rVar.b) && Intrinsics.e(this.f26093c, rVar.f26093c) && Intrinsics.e(this.f26094d, rVar.f26094d) && this.f26095e == rVar.f26095e && Intrinsics.e(this.f26096f, rVar.f26096f) && Intrinsics.e(this.f26097g, rVar.f26097g);
    }

    public final int hashCode() {
        int iHashCode = (this.f26093c.hashCode() + (this.b.hashCode() * 31)) * 31;
        x2 x2Var = this.f26094d;
        int iB = androidx.camera.camera2.internal.l.b(this.f26095e, (iHashCode + (x2Var == null ? 0 : x2Var.hashCode())) * 31, 31);
        s4 s4Var = this.f26096f;
        int iHashCode2 = (iB + (s4Var == null ? 0 : s4Var.hashCode())) * 31;
        c3 c3Var = this.f26097g;
        return iHashCode2 + (c3Var != null ? ((b3) c3Var).b.hashCode() : 0);
    }

    public final String toString() {
        return "ImageDataModel(id=" + this.b + ", viewData=" + this.f26093c + ", src=" + this.f26094d + ", scaleType=" + m2.a(this.f26095e) + ", placeholder=" + this.f26096f + ", tint=" + this.f26097g + ")";
    }

    public r(String str, k1 k1Var, x2 x2Var, int i2, s4 s4Var, c3 c3Var) {
        str.getClass();
        k1Var.getClass();
        this.b = str;
        this.f26093c = k1Var;
        this.f26094d = x2Var;
        this.f26095e = i2;
        this.f26096f = s4Var;
        this.f26097g = c3Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ r(String str, k1 k1Var, x2 x2Var, int i2, b3 b3Var, int i3) {
        int i4;
        k1 k1Var2 = (i3 & 2) != 0 ? new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151) : k1Var;
        x2 x2Var2 = (i3 & 4) != 0 ? null : x2Var;
        if ((i3 & 8) != 0) {
            m2.Companion.getClass();
            i4 = 2;
        } else {
            i4 = i2;
        }
        this(str, k1Var2, x2Var2, i4, (s4) null, (i3 & 32) != 0 ? null : b3Var);
    }
}
