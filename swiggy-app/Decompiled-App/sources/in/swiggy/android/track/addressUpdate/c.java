package in.swiggy.android.track.addressUpdate;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66178a;

    public c(String str) {
        this.f66178a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f66178a, ((c) obj).f66178a);
    }

    public final int hashCode() {
        String str = this.f66178a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("ShowConfirmation(addressId=", this.f66178a, ")");
    }
}
