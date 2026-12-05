package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class l3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.snackbar.datamodels.g f57323a;

    public l3(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        this.f57323a = gVar;
    }

    public final in.swiggy.dls.componentkit.snackbar.datamodels.g a() {
        return this.f57323a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l3) && this.f57323a.equals(((l3) obj).f57323a);
    }

    public final int hashCode() {
        return this.f57323a.hashCode();
    }

    public final String toString() {
        return "ShowIMStressSnackBar(snackbarDataModel=" + this.f57323a + ")";
    }
}
