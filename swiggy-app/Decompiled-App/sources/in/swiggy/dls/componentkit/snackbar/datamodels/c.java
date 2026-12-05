package in.swiggy.dls.componentkit.snackbar.datamodels;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f82053a;

    public c(int i2) {
        this.f82053a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f82053a == ((c) obj).f82053a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f82053a);
    }

    public final String toString() {
        return l.j(this.f82053a, "ModifiedData(padding=", ")");
    }
}
