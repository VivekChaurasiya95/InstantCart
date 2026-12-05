package in.swiggy.address.searchLocation.service.navigation;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28514a;

    public b(String str) {
        this.f28514a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f28514a, ((b) obj).f28514a);
    }

    public final int hashCode() {
        String str = this.f28514a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("EditAddress(addressJson=", this.f28514a, ")");
    }
}
