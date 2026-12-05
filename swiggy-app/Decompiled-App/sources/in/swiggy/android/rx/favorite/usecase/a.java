package in.swiggy.android.rx.favorite.usecase;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62957a;
    public final String b;

    public a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f62957a = str;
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
        return Intrinsics.e(this.f62957a, aVar.f62957a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f62957a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("FavoriteAccessibilityStrings(contentDescription=", this.f62957a, ", ctaAction=", this.b, ")");
    }
}
