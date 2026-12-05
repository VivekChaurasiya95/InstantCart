package in.swiggy.android.track;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.b0;
import in.swiggy.android.track.relay.RelayInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66357a;
    public final RelayInfo b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f66358c;

    public f(String str, RelayInfo relayInfo) {
        str.getClass();
        this.f66357a = str;
        this.b = relayInfo;
        this.f66358c = j.launchTrackRelayInfoHalfCardFragment;
    }

    @Override // androidx.navigation.b0
    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("orderId", this.f66357a);
        boolean zIsAssignableFrom = Parcelable.class.isAssignableFrom(RelayInfo.class);
        Parcelable parcelable = this.b;
        if (zIsAssignableFrom) {
            bundle.putParcelable("relayInfo", parcelable);
            return bundle;
        }
        if (Serializable.class.isAssignableFrom(RelayInfo.class)) {
            bundle.putSerializable("relayInfo", (Serializable) parcelable);
            return bundle;
        }
        kotlinx.io.a.y(RelayInfo.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
        return null;
    }

    @Override // androidx.navigation.b0
    public final int b() {
        return this.f66358c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f66357a, fVar.f66357a) && this.b.equals(fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f66357a.hashCode() * 31);
    }

    public final String toString() {
        return "LaunchTrackRelayInfoHalfCardFragment(orderId=" + this.f66357a + ", relayInfo=" + this.b + ")";
    }
}
