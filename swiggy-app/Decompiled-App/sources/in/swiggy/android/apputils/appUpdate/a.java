package in.swiggy.android.apputils.appUpdate;

import com.google.android.play.core.install.zza;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zza f30278a;

    public a(zza zzaVar) {
        this.f30278a = zzaVar;
    }

    public final zza a() {
        return this.f30278a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f30278a.equals(((a) obj).f30278a);
    }

    public final int hashCode() {
        return this.f30278a.hashCode();
    }

    public final String toString() {
        return "InstallStateChanged(installState=" + this.f30278a + ")";
    }
}
