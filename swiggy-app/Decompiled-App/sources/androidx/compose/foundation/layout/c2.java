package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes3.dex */
public final class c2 implements a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3551a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3553d;

    public c2(float f2, float f3, float f4, float f5) {
        this.f3551a = f2;
        this.b = f3;
        this.f3552c = f4;
        this.f3553d = f5;
        if (!((f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) & (f3 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) & (f4 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) || !(f5 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
            androidx.compose.foundation.layout.internal.a.a("Padding must be non-negative");
        }
    }

    @Override // androidx.compose.foundation.layout.a2
    public final float a() {
        return this.f3553d;
    }

    @Override // androidx.compose.foundation.layout.a2
    public final float b(LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? this.f3551a : this.f3552c;
    }

    @Override // androidx.compose.foundation.layout.a2
    public final float c(LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? this.f3552c : this.f3551a;
    }

    @Override // androidx.compose.foundation.layout.a2
    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) obj;
        return androidx.compose.ui.unit.g.c(this.f3551a, c2Var.f3551a) && androidx.compose.ui.unit.g.c(this.b, c2Var.b) && androidx.compose.ui.unit.g.c(this.f3552c, c2Var.f3552c) && androidx.compose.ui.unit.g.c(this.f3553d, c2Var.f3553d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f3553d) + androidx.appcompat.widget.a1.c(this.f3552c, androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f3551a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) androidx.compose.ui.unit.g.d(this.f3551a)) + ", top=" + ((Object) androidx.compose.ui.unit.g.d(this.b)) + ", end=" + ((Object) androidx.compose.ui.unit.g.d(this.f3552c)) + ", bottom=" + ((Object) androidx.compose.ui.unit.g.d(this.f3553d)) + ')';
    }
}
