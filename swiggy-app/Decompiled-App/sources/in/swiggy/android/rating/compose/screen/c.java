package in.swiggy.android.rating.compose.screen;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62376a;
    public final String b;

    public c(String str, String str2) {
        this.f62376a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f62376a.equals(cVar.f62376a) && this.b.equals(cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f62376a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("RatingHeaderState(title=", this.f62376a, ", description=", this.b, ")");
    }
}
