package in.swiggy.android.widget.searchsuggestion.itemnew.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchSuggestionItemNewRatingAsset f78211a;
    public final SearchSuggestionItemNewRatingAsset b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SearchSuggestionItemNewRatingFill f78212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78213d;

    public i(SearchSuggestionItemNewRatingAsset searchSuggestionItemNewRatingAsset, SearchSuggestionItemNewRatingAsset searchSuggestionItemNewRatingAsset2, SearchSuggestionItemNewRatingFill searchSuggestionItemNewRatingFill, String str) {
        searchSuggestionItemNewRatingAsset.getClass();
        searchSuggestionItemNewRatingAsset2.getClass();
        searchSuggestionItemNewRatingFill.getClass();
        this.f78211a = searchSuggestionItemNewRatingAsset;
        this.b = searchSuggestionItemNewRatingAsset2;
        this.f78212c = searchSuggestionItemNewRatingFill;
        this.f78213d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f78211a == iVar.f78211a && this.b == iVar.b && this.f78212c == iVar.f78212c && this.f78213d.equals(iVar.f78213d);
    }

    public final int hashCode() {
        return this.f78213d.hashCode() + ((this.f78212c.hashCode() + ((this.b.hashCode() + (this.f78211a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SearchSuggestionItemNewRating(asset=" + this.f78211a + ", experimentAsset=" + this.b + ", fill=" + this.f78212c + ", embeddedText=" + this.f78213d + ")";
    }
}
