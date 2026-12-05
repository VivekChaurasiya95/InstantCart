package in.swiggy.dls.componentkit.snackbar.datamodels;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f82055a;

    public f(Integer num) {
        this.f82055a = num;
    }

    public final boolean equals(Object obj) {
        Object obj2 = 0;
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f82055a.equals(((f) obj).f82055a) && obj2.equals(obj2);
    }

    public final int hashCode() {
        Integer num = 0;
        return num.hashCode() + (this.f82055a.hashCode() * 31);
    }

    public final String toString() {
        return "SnackbarAdditionalUIData(verticalPadding=" + this.f82055a + ", elevation=" + ((Object) 0) + ")";
    }
}
