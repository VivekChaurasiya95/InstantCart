package in.swiggy.android.overlays.preSearchOverlay;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61441a;
    public final String b;

    public c(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f61441a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f61441a, cVar.f61441a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f61441a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("Suggestion(icon=", this.f61441a, ", text=", this.b, ")");
    }
}
