package androidx.compose.ui.text.font;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i.c f8464f;

    public w(i.c cVar) {
        this.f8464f = cVar;
    }

    public final i.c a() {
        return this.f8464f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w) {
            return this.f8464f == ((w) obj).f8464f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8464f.hashCode();
    }

    public final String toString() {
        return "LoadedFontFamily(typeface=" + this.f8464f + ')';
    }
}
