package com.swiggy.android.dw.schema.model.v2;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class q0 extends w {

    @NotNull
    public static final p0 Companion = new p0();
    public final float b;

    public /* synthetic */ q0(float f2, int i2) {
        if ((i2 & 1) == 0) {
            this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            this.b = f2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q0) && Float.compare(this.b, ((q0) obj).b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.j("StackChildProperties(weight=", this.b, ")");
    }

    public q0(float f2) {
        this.b = f2;
    }

    public /* synthetic */ q0() {
        this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }
}
