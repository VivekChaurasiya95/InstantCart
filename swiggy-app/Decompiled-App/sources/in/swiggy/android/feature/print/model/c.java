package in.swiggy.android.feature.print.model;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49735a;

    public c(int i2) {
        this.f49735a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f49735a == ((c) obj).f49735a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f49735a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f49735a, "ChangeInNumCopies(copies=", ")");
    }
}
