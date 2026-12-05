package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f6 {

    @NotNull
    public static final e6 Companion = new e6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26162a;
    public final float b;

    public /* synthetic */ f6(int i2, float f2, float f3) {
        if ((i2 & 1) == 0) {
            this.f26162a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.f26162a = f2;
        }
        if ((i2 & 2) == 0) {
            this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.b = f3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f6)) {
            return false;
        }
        f6 f6Var = (f6) obj;
        return Float.compare(this.f26162a, f6Var.f26162a) == 0 && Float.compare(this.b, f6Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f26162a) * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.n("TextCorrection(offsetX=", this.f26162a, ", offsetY=", this.b, ")");
    }
}
