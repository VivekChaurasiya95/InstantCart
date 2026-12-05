package in.swiggy.android.track;

import android.os.Bundle;
import androidx.navigation.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66266a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f66267c = j.launch_trackOrderFragmentV4;

    public d(String str, boolean z) {
        this.f66266a = str;
        this.b = z;
    }

    @Override // androidx.navigation.b0
    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("orderId", this.f66266a);
        bundle.putBoolean("showAskRating", this.b);
        return bundle;
    }

    @Override // androidx.navigation.b0
    public final int b() {
        return this.f66267c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f66266a, dVar.f66266a) && this.b == dVar.b;
    }

    public final int hashCode() {
        String str = this.f66266a;
        return Boolean.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("LaunchTrackOrderFragmentV4(orderId=", this.f66266a, ", showAskRating=", this.b, ")");
    }
}
