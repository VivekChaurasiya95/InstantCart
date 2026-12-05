package in.swiggy.android.header_widget;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51816a;
    public final String b;

    public g(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f51816a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f51816a, gVar.f51816a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f51816a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("HeaderAddressTitles(primary=", this.f51816a, ", secondary=", this.b, ")");
    }
}
