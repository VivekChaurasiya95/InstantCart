package in.swiggy.android.swiggylynx.ui.fragment.eventhandler;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.activity.compose.c f65965a;

    public c(androidx.activity.compose.c cVar) {
        this.f65965a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f65965a == ((c) obj).f65965a;
    }

    public final int hashCode() {
        return this.f65965a.hashCode();
    }

    public final String toString() {
        return "IsInstamartOrGenie(callback=" + this.f65965a + ")";
    }
}
