package in.swiggy.android.widget.searchsuggestion.itemnew.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78186a;
    public final Integer b;

    public e(String str, Integer num) {
        this.f78186a = str;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f78186a.equals(eVar.f78186a) && this.b.equals(eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f78186a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchSuggestionItemNewLeadingMedia(imageUrl=" + this.f78186a + ", placeholderRes=" + this.b + ")";
    }
}
