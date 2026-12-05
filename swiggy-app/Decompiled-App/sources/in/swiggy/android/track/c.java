package in.swiggy.android.track;

import android.os.Bundle;
import androidx.navigation.b0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66265a;
    public final int b = j.launchTrackActionsFragment;

    public c(String str) {
        this.f66265a = str;
    }

    @Override // androidx.navigation.b0
    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("orderId", this.f66265a);
        return bundle;
    }

    @Override // androidx.navigation.b0
    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f66265a, ((c) obj).f66265a);
    }

    public final int hashCode() {
        String str = this.f66265a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("LaunchTrackActionsFragment(orderId=", this.f66265a, ")");
    }
}
