package in.swiggy.android.composer.feature.settings.ui.state;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38886a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f38888d;

    public a(String str, String str2, boolean z, boolean z2) {
        str.getClass();
        this.f38886a = str;
        this.b = z;
        this.f38887c = str2;
        this.f38888d = z2;
    }

    public static a a(a aVar, boolean z, boolean z2, int i2) {
        String str = aVar.f38886a;
        if ((i2 & 2) != 0) {
            z = aVar.b;
        }
        String str2 = aVar.f38887c;
        if ((i2 & 8) != 0) {
            z2 = aVar.f38888d;
        }
        str.getClass();
        return new a(str, str2, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f38886a, aVar.f38886a) && this.b == aVar.b && this.f38887c.equals(aVar.f38887c) && this.f38888d == aVar.f38888d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f38888d) + w.b(w.c(this.f38886a.hashCode() * 31, 31, this.b), 31, this.f38887c);
    }

    public final String toString() {
        return x0.n(com.airbnb.lottie.compose.a.r("CommunicationChannel(title=", this.f38886a, ", enabled=", this.b, ", identifier="), this.f38887c, ", askPermissionToTurnOff=", this.f38888d, ")");
    }
}
