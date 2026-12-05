package in.swiggy.android.imCart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52408a;
    public final String b;

    public o(String str, String str2) {
        this.f52408a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f52408a, oVar.f52408a) && this.b.equals(oVar.b);
    }

    public final int hashCode() {
        String str = this.f52408a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("Hide(uniqueItemId=", this.f52408a, ", productId=", this.b, ")");
    }
}
