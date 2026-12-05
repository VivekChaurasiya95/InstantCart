package in.swiggy.android.overlays.network;

import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CroutonSource f61433a;

    public i(CroutonSource croutonSource) {
        croutonSource.getClass();
        this.f61433a = croutonSource;
    }

    public final CroutonSource a() {
        return this.f61433a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f61433a == ((i) obj).f61433a;
    }

    public final int hashCode() {
        return this.f61433a.hashCode();
    }

    public final String toString() {
        return "TrackSourceMeta(source=" + this.f61433a + ")";
    }
}
