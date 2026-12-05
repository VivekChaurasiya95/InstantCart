package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v1 implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a f53902a;

    public v1(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar) {
        this.f53902a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v1) && Intrinsics.e(this.f53902a, ((v1) obj).f53902a);
    }

    public final int hashCode() {
        in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar = this.f53902a;
        if (aVar == null) {
            return 0;
        }
        return aVar.hashCode();
    }

    public final String toString() {
        return "Loading(header=" + this.f53902a + ")";
    }
}
