package in.swiggy.dls.componentkit.orderitemcard.models;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81372a;
    public final float b;

    public c(String str, float f2) {
        str.getClass();
        this.f81372a = str;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f81372a, cVar.f81372a) && Float.compare(this.b, cVar.b) == 0;
    }

    public final int hashCode() {
        return Integer.hashCode(5) + a1.c(this.b, this.f81372a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Rating(label=" + this.f81372a + ", rating=" + this.b + ", totalRating=5)";
    }
}
