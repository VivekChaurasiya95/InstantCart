package com.swiggy.android.dw.schema.model.v2;

import com.swiggy.android.dw.schema.properties.g3;
import com.swiggy.android.dw.schema.properties.h3;
import com.swiggy.android.dw.schema.properties.k3;
import com.swiggy.android.dw.schema.properties.w3;
import com.swiggy.android.dw.schema.properties.x3;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class b0 extends m1 {

    @NotNull
    public static final a0 Companion = new a0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy[] f26003g;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1 f26004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x3 f26005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h3 f26007f;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f26003g = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(3)), null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new s(4))};
    }

    public /* synthetic */ b0(int i2, String str, k1 k1Var, x3 x3Var, k3 k3Var, h3 h3Var) {
        int i3;
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, z.f26126a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f26004c = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        } else {
            this.f26004c = k1Var;
        }
        this.f26005d = (i2 & 4) == 0 ? w3.INSTANCE : x3Var;
        if ((i2 & 8) == 0) {
            k3.Companion.getClass();
            i3 = 0;
        } else {
            i3 = k3Var.f26208a;
        }
        this.f26006e = i3;
        this.f26007f = (i2 & 16) == 0 ? new g3("#000000") : h3Var;
    }

    public static b0 c(b0 b0Var, String str, k1 k1Var, x3 x3Var, int i2, h3 h3Var, int i3) {
        if ((i3 & 1) != 0) {
            str = b0Var.b;
        }
        String str2 = str;
        if ((i3 & 2) != 0) {
            k1Var = b0Var.f26004c;
        }
        k1 k1Var2 = k1Var;
        if ((i3 & 4) != 0) {
            x3Var = b0Var.f26005d;
        }
        x3 x3Var2 = x3Var;
        if ((i3 & 8) != 0) {
            i2 = b0Var.f26006e;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            h3Var = b0Var.f26007f;
        }
        h3 h3Var2 = h3Var;
        b0Var.getClass();
        str2.getClass();
        k1Var2.getClass();
        x3Var2.getClass();
        h3Var2.getClass();
        return new b0(str2, k1Var2, x3Var2, i4, h3Var2);
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final String a() {
        return this.b;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final k1 b() {
        return this.f26004c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.e(this.b, b0Var.b) && Intrinsics.e(this.f26004c, b0Var.f26004c) && Intrinsics.e(this.f26005d, b0Var.f26005d) && this.f26006e == b0Var.f26006e && Intrinsics.e(this.f26007f, b0Var.f26007f);
    }

    public final int hashCode() {
        return ((g3) this.f26007f).b.hashCode() + androidx.camera.camera2.internal.l.b(this.f26006e, (this.f26005d.hashCode() + ((this.f26004c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "LineDataModel(id=" + this.b + ", viewData=" + this.f26004c + ", lineType=" + this.f26005d + ", lineOrientation=" + k3.a(this.f26006e) + ", lineColor=" + this.f26007f + ")";
    }

    public b0(String str, k1 k1Var, x3 x3Var, int i2, h3 h3Var) {
        str.getClass();
        x3Var.getClass();
        this.b = str;
        this.f26004c = k1Var;
        this.f26005d = x3Var;
        this.f26006e = i2;
        this.f26007f = h3Var;
    }
}
