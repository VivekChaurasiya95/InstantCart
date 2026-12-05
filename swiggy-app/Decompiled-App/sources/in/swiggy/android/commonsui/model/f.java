package in.swiggy.android.commonsui.model;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32305a;
    public final String b;

    public f(String str, String str2) {
        this.f32305a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f32305a, fVar.f32305a) && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        String str = this.f32305a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) - 10336989) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("WishTagSelectorTheme(borderColor=", this.f32305a, ", backgroundColor=#00000000, iconColor=", this.b, ")");
    }
}
