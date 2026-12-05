package in.swiggy.android.compose.mrocart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.basecrouton.models.h f33773a;
    public final boolean b;

    public a(in.swiggy.dls.componentkit.basecrouton.models.h hVar, boolean z) {
        this.f33773a = hVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f33773a, aVar.f33773a) && this.b == aVar.b;
    }

    public final int hashCode() {
        in.swiggy.dls.componentkit.basecrouton.models.h hVar = this.f33773a;
        return Boolean.hashCode(this.b) + ((hVar == null ? 0 : hVar.hashCode()) * 31);
    }

    public final String toString() {
        return "MroCartBannerState(bannerConfig=" + this.f33773a + ", showPmmOnMroCrouton=" + this.b + ")";
    }

    public /* synthetic */ a() {
        this(null, false);
    }
}
