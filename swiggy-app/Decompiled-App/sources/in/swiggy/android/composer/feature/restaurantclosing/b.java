package in.swiggy.android.composer.feature.restaurantclosing;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38843a;
    public final String b;

    public b(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f38843a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f38843a, bVar.f38843a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f38843a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("RestaurantClosingPillUiState(message=", this.f38843a, ", timerText=", this.b, ")");
    }
}
