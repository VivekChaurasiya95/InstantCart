package in.swiggy.android.dodigitalmenu.curation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.ondevicellm.food.f f45874a;
    public final String b;

    public a(in.swiggy.android.ondevicellm.food.f fVar, String str) {
        this.f45874a = fVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f45874a.equals(aVar.f45874a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f45874a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "DigitalMenuCandidate(item=" + this.f45874a + ", parentType=" + this.b + ")";
    }
}
