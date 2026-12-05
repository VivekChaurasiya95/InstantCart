package in.swiggy.android.dls.onelabel;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45181a;
    public final String b;

    public d(String str, String str2) {
        this.f45181a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f45181a, dVar.f45181a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        String str = this.f45181a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return l.q("WithImageTypeAndText(bannerText=", this.f45181a, ", oneType=", this.b, ")");
    }
}
