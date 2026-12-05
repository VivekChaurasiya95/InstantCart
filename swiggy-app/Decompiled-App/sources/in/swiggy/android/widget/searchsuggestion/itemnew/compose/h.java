package in.swiggy.android.widget.searchsuggestion.itemnew.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78208a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SearchSuggestionItemNewImageShape f78209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f78210d;

    public h(String str, Integer num, SearchSuggestionItemNewImageShape searchSuggestionItemNewImageShape, boolean z) {
        searchSuggestionItemNewImageShape.getClass();
        this.f78208a = str;
        this.b = num;
        this.f78209c = searchSuggestionItemNewImageShape;
        this.f78210d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f78208a.equals(hVar.f78208a) && this.b.equals(hVar.b) && this.f78209c == hVar.f78209c && this.f78210d == hVar.f78210d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f78210d) + ((this.f78209c.hashCode() + com.swiggy.gandalf.widgets.v2.h.d(this.b, this.f78208a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = com.appsflyer.internal.k.m("SearchSuggestionItemNewPrimaryMedia(imageUrl=", this.f78208a, ", placeholderRes=", ", shape=", this.b);
        sbM.append(this.f78209c);
        sbM.append(", isGreyscale=");
        sbM.append(this.f78210d);
        sbM.append(")");
        return sbM.toString();
    }
}
