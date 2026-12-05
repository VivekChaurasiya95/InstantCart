package in.swiggy.android.compose.instamart.giftcard.customization.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class y {

    @NotNull
    public static final x Companion = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f33241a;
    public final j b;

    public /* synthetic */ y(int i2, j jVar, j jVar2) {
        if ((i2 & 1) == 0) {
            this.f33241a = null;
        } else {
            this.f33241a = jVar;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = jVar2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.f33241a, yVar.f33241a) && Intrinsics.e(this.b, yVar.b);
    }

    public final int hashCode() {
        j jVar = this.f33241a;
        int iHashCode = (jVar == null ? 0 : jVar.hashCode()) * 31;
        j jVar2 = this.b;
        return iHashCode + (jVar2 != null ? jVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ItemStyleDto(width=" + this.f33241a + ", height=" + this.b + ")";
    }
}
