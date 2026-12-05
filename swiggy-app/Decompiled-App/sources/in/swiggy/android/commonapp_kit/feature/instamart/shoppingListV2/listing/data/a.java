package in.swiggy.android.commonapp_kit.feature.instamart.shoppingListV2.listing.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31848a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31849c;

    public a(String str, String str2, String str3) {
        str.getClass();
        this.f31848a = str;
        this.b = str2;
        this.f31849c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f31848a, aVar.f31848a) && Intrinsics.e(this.b, aVar.b) && this.f31849c.equals(aVar.f31849c);
    }

    public final int hashCode() {
        int iHashCode = this.f31848a.hashCode() * 31;
        String str = this.b;
        return this.f31849c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return l.v(w.w("ShoppingListToastData(message=", this.f31848a, ", ctaText=", this.b, ", ctaLink="), this.f31849c, ")");
    }
}
