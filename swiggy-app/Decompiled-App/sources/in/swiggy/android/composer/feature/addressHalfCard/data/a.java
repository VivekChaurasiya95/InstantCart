package in.swiggy.android.composer.feature.addressHalfCard.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37792a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f37795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f37796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f37797g;

    public a(String str, String str2, String str3, boolean z, int i2, String str4, boolean z2) {
        this.f37792a = str;
        this.b = str2;
        this.f37793c = z;
        this.f37794d = z2;
        this.f37795e = i2;
        this.f37796f = str3;
        this.f37797g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f37792a, aVar.f37792a) && this.b.equals(aVar.b) && this.f37793c == aVar.f37793c && this.f37794d == aVar.f37794d && this.f37795e == aVar.f37795e && this.f37796f.equals(aVar.f37796f) && this.f37797g.equals(aVar.f37797g);
    }

    public final int hashCode() {
        String str = this.f37792a;
        return this.f37797g.hashCode() + w.b(l.b(this.f37795e, w.c(w.c(w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.f37793c), 31, this.f37794d), 31), 31, this.f37796f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("AddressItemData(id=", this.f37792a, ", distanceInKms=", this.b, ", currentlySelected=");
        com.airbnb.lottie.compose.a.A(sbW, this.f37793c, ", isAddressWithinThreshold=", this.f37794d, ", iconResource=");
        androidx.compose.ui.unit.a.x(sbW, this.f37795e, ", title=", this.f37796f, ", subtitle=");
        return l.v(sbW, this.f37797g, ")");
    }
}
