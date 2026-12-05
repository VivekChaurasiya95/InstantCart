package in.swiggy.android.feature.rating.sampling.viewmodel;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49960a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49961c;

    public b(String str, String str2, String str3) {
        str3.getClass();
        this.f49960a = str;
        this.b = str2;
        this.f49961c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f49960a.equals(bVar.f49960a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f49961c, bVar.f49961c);
    }

    public final int hashCode() {
        int iHashCode = this.f49960a.hashCode() * 31;
        String str = this.b;
        return this.f49961c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return l.v(w.w("ItemMeta(orderId=", this.f49960a, ", productId=", this.b, ", review="), this.f49961c, ")");
    }
}
