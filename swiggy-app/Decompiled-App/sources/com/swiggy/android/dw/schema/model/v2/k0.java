package com.swiggy.android.dw.schema.model.v2;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class k0 extends m1 {

    @NotNull
    public static final j0 Companion = new j0();
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1 f26049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26050d;

    public k0(int i2, String str, k1 k1Var, String str2) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, i0.f26046a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f26049c = new k1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, 2097151);
        } else {
            this.f26049c = k1Var;
        }
        if ((i2 & 4) == 0) {
            this.f26050d = str;
        } else {
            this.f26050d = str2;
        }
    }

    public static k0 c(k0 k0Var, String str, k1 k1Var, String str2, int i2) {
        if ((i2 & 1) != 0) {
            str = k0Var.b;
        }
        if ((i2 & 2) != 0) {
            k1Var = k0Var.f26049c;
        }
        if ((i2 & 4) != 0) {
            str2 = k0Var.f26050d;
        }
        k0Var.getClass();
        str.getClass();
        k1Var.getClass();
        str2.getClass();
        return new k0(str, k1Var, str2);
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final String a() {
        return this.b;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.m1
    public final k1 b() {
        return this.f26049c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return Intrinsics.e(this.b, k0Var.b) && Intrinsics.e(this.f26049c, k0Var.f26049c) && Intrinsics.e(this.f26050d, k0Var.f26050d);
    }

    public final int hashCode() {
        return this.f26050d.hashCode() + ((this.f26049c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotDataModel(id=");
        sb.append(this.b);
        sb.append(", viewData=");
        sb.append(this.f26049c);
        sb.append(", slotId=");
        return androidx.camera.camera2.internal.l.v(sb, this.f26050d, ")");
    }

    public k0(String str, k1 k1Var, String str2) {
        str.getClass();
        str2.getClass();
        this.b = str;
        this.f26049c = k1Var;
        this.f26050d = str2;
    }
}
