package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends com.payu.crashlogger.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f53726a;
    public final in.swiggy.android.tejas.feature.listing.l b;

    public h(j jVar, in.swiggy.android.tejas.feature.listing.l lVar) {
        lVar.getClass();
        this.f53726a = jVar;
        this.b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f53726a.equals(hVar.f53726a) && Intrinsics.e(this.b, hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f53726a.hashCode() * 31);
    }

    public final String toString() {
        return "Replaced(pane=" + this.f53726a + ", response=" + this.b + ")";
    }
}
