package in.swiggy.android.widget.restaurant.highlights.compose.kit;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77277a;
    public final String b;

    public c(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f77277a = str;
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
        return Intrinsics.e(this.f77277a, cVar.f77277a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f77277a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("RestaurantHighlightItem(info=", this.f77277a, ", iconUrl=", this.b, ")");
    }
}
