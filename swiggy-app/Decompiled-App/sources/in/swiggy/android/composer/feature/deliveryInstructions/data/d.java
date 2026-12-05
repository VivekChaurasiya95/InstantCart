package in.swiggy.android.composer.feature.deliveryInstructions.data;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37861a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37863d;

    public d(String str, String str2, String str3, boolean z) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f37861a = str;
        this.b = str2;
        this.f37862c = str3;
        this.f37863d = z;
    }

    public static d a(d dVar, String str, boolean z, int i2) {
        String str2 = dVar.f37861a;
        String str3 = dVar.b;
        if ((i2 & 4) != 0) {
            str = dVar.f37862c;
        }
        str2.getClass();
        str3.getClass();
        str.getClass();
        return new d(str2, str3, str, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f37861a, dVar.f37861a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f37862c, dVar.f37862c) && this.f37863d == dVar.f37863d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37863d) + w.b(w.b(this.f37861a.hashCode() * 31, 31, this.b), 31, this.f37862c);
    }

    public final String toString() {
        return x0.n(w.w("DirectionsToReachUiState(inactiveIconUrl=", this.f37861a, ", activeIconUrl=", this.b, ", directionsToReach="), this.f37862c, ", hasVoiceDirections=", this.f37863d, ")");
    }
}
