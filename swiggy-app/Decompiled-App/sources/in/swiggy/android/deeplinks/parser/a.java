package in.swiggy.android.deeplinks.parser;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f41439a;
    public final String b;

    public a(String str, String str2) {
        this.f41439a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f41439a.equals(aVar.f41439a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f41439a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("SuffixPattern(suffix=", this.f41439a, ", metaMapKey=", this.b, ")");
    }
}
