package in.swiggy.android.search.query.compose;

import androidx.compose.ui.text.input.y;

/* JADX INFO: loaded from: classes7.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f63479a;
    public final boolean b;

    public s(y yVar, boolean z) {
        this.f63479a = yVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f63479a.equals(sVar.f63479a) && this.b == sVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f63479a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchQueryTextEdit(value=" + this.f63479a + ", wasTruncated=" + this.b + ")";
    }
}
