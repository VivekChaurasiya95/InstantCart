package in.swiggy.android.widget.page.section.navigator.compose.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76060a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76061c;

    public d(String str, String str2, int i2) {
        str.getClass();
        this.f76060a = str;
        this.b = str2;
        this.f76061c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f76060a, dVar.f76060a) && Intrinsics.e(this.b, dVar.b) && this.f76061c == dVar.f76061c;
    }

    public final int hashCode() {
        int iHashCode = this.f76060a.hashCode() * 31;
        String str = this.b;
        return Integer.hashCode(this.f76061c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return l.r(w.w("TabTap(tabId=", this.f76060a, ", ctaLink=", this.b, ", position="), this.f76061c, ")");
    }
}
