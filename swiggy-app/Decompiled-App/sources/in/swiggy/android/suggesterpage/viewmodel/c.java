package in.swiggy.android.suggesterpage.viewmodel;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64692a;
    public final String b;

    public c(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f64692a = str;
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
        return Intrinsics.e(this.f64692a, cVar.f64692a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f64692a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("PendingKeyboardSearch(query=", this.f64692a, ", randomTrackingId=", this.b, ")");
    }
}
