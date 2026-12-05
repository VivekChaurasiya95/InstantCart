package in.swiggy.android.composer.feature.poac.ui.event;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38126a;

    public d(String str) {
        this.f38126a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f38126a, ((d) obj).f38126a);
    }

    public final int hashCode() {
        String str = this.f38126a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("ShowConfirmation(addressId=", this.f38126a, ")");
    }
}
