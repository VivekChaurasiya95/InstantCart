package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77747a;
    public final in.swiggy.android.widget.compose.kit.h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o1 f77748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RigThumbnailNestedImpressionPolicy f77749d;

    public l1(String str, in.swiggy.android.widget.compose.kit.h0 h0Var, o1 o1Var, RigThumbnailNestedImpressionPolicy rigThumbnailNestedImpressionPolicy, int i2) {
        this(str, h0Var, (i2 & 4) != 0 ? new n1() : o1Var, (i2 & 8) != 0 ? RigThumbnailNestedImpressionPolicy.FORWARD : rigThumbnailNestedImpressionPolicy);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return Intrinsics.e(this.f77747a, l1Var.f77747a) && Intrinsics.e(this.b, l1Var.b) && Intrinsics.e(this.f77748c, l1Var.f77748c) && this.f77749d == l1Var.f77749d;
    }

    public final int hashCode() {
        return this.f77749d.hashCode() + ((this.f77748c.hashCode() + ((this.b.hashCode() + (this.f77747a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RigThumbnailNestedItemSlot(occurrenceKey=" + this.f77747a + ", slot=" + this.b + ", measurement=" + this.f77748c + ", impressionPolicy=" + this.f77749d + ")";
    }

    public l1(String str, in.swiggy.android.widget.compose.kit.h0 h0Var, o1 o1Var, RigThumbnailNestedImpressionPolicy rigThumbnailNestedImpressionPolicy) {
        o1Var.getClass();
        rigThumbnailNestedImpressionPolicy.getClass();
        this.f77747a = str;
        this.b = h0Var;
        this.f77748c = o1Var;
        this.f77749d = rigThumbnailNestedImpressionPolicy;
    }
}
