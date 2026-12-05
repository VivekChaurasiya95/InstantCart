package in.swiggy.dls.componentkit.nuggets.logocard;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81239a;
    public final String b;

    public a(String str, String str2) {
        str.getClass();
        this.f81239a = str;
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
        return Intrinsics.e(this.f81239a, aVar.f81239a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f81239a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("LogoCardOfferData(title=", this.f81239a, ", description=", this.b, ")");
    }
}
