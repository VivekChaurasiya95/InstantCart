package in.swiggy.android.mvvm.viewmodels.forceupdate;

import in.swiggy.android.apputils.appUpdate.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f58119a;

    public b(e eVar) {
        eVar.getClass();
        this.f58119a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f58119a, ((b) obj).f58119a);
    }

    public final int hashCode() {
        return this.f58119a.hashCode();
    }

    public final String toString() {
        return "LaunchAppUpdateScreen(swiggyAppUpdateManager=" + this.f58119a + ")";
    }
}
