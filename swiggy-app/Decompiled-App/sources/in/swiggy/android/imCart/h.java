package in.swiggy.android.imCart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52338a;
    public final String b;

    public h(String str, String str2) {
        str2.getClass();
        this.f52338a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f52338a.equals(hVar.f52338a) && Intrinsics.e(this.b, hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f52338a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("BxGyFreebieSelectionKey(offerId=", this.f52338a, ", spinId=", this.b, ")");
    }
}
