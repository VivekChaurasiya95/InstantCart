package in.swiggy.android.apputils.appUpdate;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.play.core.appupdate.a f30280a;

    public c(com.google.android.play.core.appupdate.a aVar) {
        aVar.getClass();
        this.f30280a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f30280a, ((c) obj).f30280a);
    }

    public final int hashCode() {
        return this.f30280a.hashCode();
    }

    public final String toString() {
        return "UpdateInfoReceived(appUpdateInfo=" + this.f30280a + ")";
    }
}
