package in.swiggy.android.partialcart;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f61658a;
    public final String b;

    public b(String str, LinkedHashMap linkedHashMap) {
        this.f61658a = linkedHashMap;
        this.b = str;
    }

    public final Map a() {
        return this.f61658a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f61658a.equals(bVar.f61658a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f61658a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "AipCheckoutQuantityResult(limitMessagesByKey=" + this.f61658a + ", trimmedSnackbarMessage=" + this.b + ")";
    }
}
