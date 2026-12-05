package in.swiggy.android.crosspollination;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39119a;
    public final long b;

    public a(String str, long j2) {
        str.getClass();
        this.f39119a = str;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f39119a, aVar.f39119a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f39119a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "LastShownTime(widgetId=", this.f39119a, ", lastShownTimeInMillis=");
        sbO.append(")");
        return sbO.toString();
    }
}
