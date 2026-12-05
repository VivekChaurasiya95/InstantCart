package androidx.compose.material;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.shape.f f5712a;
    public final androidx.compose.foundation.shape.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.foundation.shape.f f5713c;

    public k3() {
        androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(4.0f);
        androidx.compose.foundation.shape.f fVarB2 = androidx.compose.foundation.shape.g.b(4.0f);
        androidx.compose.foundation.shape.f fVarB3 = androidx.compose.foundation.shape.g.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f5712a = fVarB;
        this.b = fVarB2;
        this.f5713c = fVarB3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k3)) {
            return false;
        }
        k3 k3Var = (k3) obj;
        return Intrinsics.e(this.f5712a, k3Var.f5712a) && Intrinsics.e(this.b, k3Var.b) && Intrinsics.e(this.f5713c, k3Var.f5713c);
    }

    public final int hashCode() {
        return this.f5713c.hashCode() + ((this.b.hashCode() + (this.f5712a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(small=" + this.f5712a + ", medium=" + this.b + ", large=" + this.f5713c + ')';
    }
}
