package in.swiggy.android.swiggylynx.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SwiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest f66081a;

    public p(SwiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest swiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest) {
        swiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest.getClass();
        this.f66081a = swiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Intrinsics.e(this.f66081a, ((p) obj).f66081a);
    }

    public final int hashCode() {
        return this.f66081a.hashCode();
    }

    public final String toString() {
        return "Success(request=" + this.f66081a + ")";
    }
}
