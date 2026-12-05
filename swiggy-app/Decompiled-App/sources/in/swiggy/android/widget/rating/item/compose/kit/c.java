package in.swiggy.android.widget.rating.item.compose.kit;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76576a;
    public final String b;

    public c(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f76576a = str;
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
        return Intrinsics.e(this.f76576a, cVar.f76576a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f76576a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("ReviewChanged(itemId=", this.f76576a, ", review=", this.b, ")");
    }
}
