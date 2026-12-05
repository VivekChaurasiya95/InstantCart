package androidx.compose.foundation.layout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3567a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    public boolean b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f3568c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        return Float.compare(this.f3567a, f2Var.f3567a) == 0 && this.b == f2Var.b && Intrinsics.e(this.f3568c, f2Var.f3568c);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(Float.hashCode(this.f3567a) * 31, 31, this.b);
        k kVar = this.f3568c;
        return (iC + (kVar == null ? 0 : kVar.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f3567a + ", fill=" + this.b + ", crossAxisAlignment=" + this.f3568c + ", flowLayoutData=null)";
    }
}
