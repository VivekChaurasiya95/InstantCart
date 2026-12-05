package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class e5 {

    @NotNull
    public static final d5 Companion = new d5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26155a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f26156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26157d;

    public /* synthetic */ e5(float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 1) == 0) {
            this.f26155a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f26155a = f2;
        }
        if ((i2 & 2) == 0) {
            this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.b = f3;
        }
        if ((i2 & 4) == 0) {
            this.f26156c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f26156c = f4;
        }
        if ((i2 & 8) == 0) {
            this.f26157d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f26157d = f5;
        }
    }

    public final e5 a(e5 e5Var) {
        return new e5(this.f26155a + e5Var.f26155a, this.b + e5Var.b, this.f26156c + e5Var.f26156c, this.f26157d + e5Var.f26157d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e5)) {
            return false;
        }
        e5 e5Var = (e5) obj;
        return Float.compare(this.f26155a, e5Var.f26155a) == 0 && Float.compare(this.b, e5Var.b) == 0 && Float.compare(this.f26156c, e5Var.f26156c) == 0 && Float.compare(this.f26157d, e5Var.f26157d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26157d) + androidx.appcompat.widget.a1.c(this.f26156c, androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f26155a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(defpackage.w.t("Spacing(left=", this.f26155a, ", top=", this.b, ", right="), this.f26156c, ", bottom=", this.f26157d, ")");
    }

    public e5(float f2, float f3, float f4, float f5) {
        this.f26155a = f2;
        this.b = f3;
        this.f26156c = f4;
        this.f26157d = f5;
    }

    public e5() {
        this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }
}
