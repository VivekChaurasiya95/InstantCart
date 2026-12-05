package in.swiggy.android.composer.feature.onboarding.data;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38106a;
    public final String b;

    public a(String str, String str2) {
        this.f38106a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f38106a, aVar.f38106a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        String str = this.f38106a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("Accessibility(altText=", this.f38106a, ", altTextCTA=", this.b, ")");
    }
}
