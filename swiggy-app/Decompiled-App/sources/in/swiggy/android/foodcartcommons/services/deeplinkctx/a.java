package in.swiggy.android.foodcartcommons.services.deeplinkctx;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51335a;
    public final String b;

    public a(String str, String str2) {
        this.f51335a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f51335a.equals(aVar.f51335a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f51335a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("CinepolisContext(restaurantId=", this.f51335a, ", ctxJson=", this.b, ")");
    }
}
