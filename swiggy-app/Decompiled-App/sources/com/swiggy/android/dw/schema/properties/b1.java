package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class b1 {

    @NotNull
    public static final a1 Companion = new a1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26134a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f26135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26136d;

    public /* synthetic */ b1(float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) == 0) {
            this.f26134a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f26134a = f2;
        }
        if ((i2 & 2) == 0) {
            this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.b = f3;
        }
        if ((i2 & 4) == 0) {
            this.f26135c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f26135c = f4;
        }
        if ((i2 & 8) == 0) {
            this.f26136d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f26136d = f5;
        }
    }

    public final boolean a() {
        return this.f26134a == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && this.b == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && this.f26135c == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && this.f26136d == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return Float.compare(this.f26134a, b1Var.f26134a) == 0 && Float.compare(this.b, b1Var.b) == 0 && Float.compare(this.f26135c, b1Var.f26135c) == 0 && Float.compare(this.f26136d, b1Var.f26136d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26136d) + androidx.appcompat.widget.a1.c(this.f26135c, androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f26134a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(defpackage.w.t("CornerRadius(topLeft=", this.f26134a, ", topRight=", this.b, ", bottomRight="), this.f26135c, ", bottomLeft=", this.f26136d, ")");
    }

    public b1(float f2, float f3, float f4, float f5) {
        this.f26134a = f2;
        this.b = f3;
        this.f26135c = f4;
        this.f26136d = f5;
    }
}
