package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c4 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.snackbar.datamodels.g f57242a;

    public c4(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        gVar.getClass();
        this.f57242a = gVar;
    }

    public final in.swiggy.dls.componentkit.snackbar.datamodels.g a() {
        return this.f57242a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c4) && Intrinsics.e(this.f57242a, ((c4) obj).f57242a);
    }

    public final int hashCode() {
        return this.f57242a.hashCode();
    }

    public final String toString() {
        return "ShowSnackBar(snackbarDataModel=" + this.f57242a + ")";
    }
}
