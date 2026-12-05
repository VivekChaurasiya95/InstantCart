package in.swiggy.android.feature.landing.croutonbanner;

import in.swiggy.dls.componentkit.basecrouton.models.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f49260a;
    public final boolean b;

    public c(h hVar, boolean z) {
        this.f49260a = hVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f49260a, cVar.f49260a) && this.b == cVar.b;
    }

    public final int hashCode() {
        h hVar = this.f49260a;
        return Boolean.hashCode(this.b) + ((hVar == null ? 0 : hVar.hashCode()) * 31);
    }

    public final String toString() {
        return "CroutonBannerState(bannerConfig=" + this.f49260a + ", showPmmOnMroCrouton=" + this.b + ")";
    }

    public /* synthetic */ c() {
        this(null, false);
    }
}
