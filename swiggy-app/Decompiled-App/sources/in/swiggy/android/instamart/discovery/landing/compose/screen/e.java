package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53655a;
    public final String b;

    public e(String str, String str2) {
        str.getClass();
        this.f53655a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f53655a, eVar.f53655a) && this.b.equals(eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f53655a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("CategoryListingNavTab(name=", this.f53655a, ", imageUrl=", this.b, ")");
    }
}
