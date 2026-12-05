package in.swiggy.android.widget.faq.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71422a;
    public final String b;

    public d(String str, String str2) {
        this.f71422a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f71422a.equals(dVar.f71422a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f71422a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("FaqHyperlinkData(text=", this.f71422a, ", link=", this.b, ")");
    }
}
