package in.swiggy.android.widget.loud.offer.compose.kit;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74830a;
    public final String b;

    public b(String str, String str2) {
        str.getClass();
        this.f74830a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f74830a, bVar.f74830a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f74830a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("LoudOfferDetailsUiData(text=", this.f74830a, ", accessibilityText=", this.b, ")");
    }
}
