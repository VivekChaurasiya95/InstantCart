package in.swiggy.android.tejas.feature.search.models.network.response.suggestions;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR6\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R6\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R6\u0010'\u001a\u0016\u0012\u0004\u0012\u00020&\u0018\u00010\tj\n\u0012\u0004\u0012\u00020&\u0018\u0001`\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\r\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010\u0011¨\u0006*"}, d2 = {"Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/b;", "", "", "query", "Ljava/lang/String;", "getQuery", "()Ljava/lang/String;", "setQuery", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/a;", "Lkotlin/collections/ArrayList;", "suggestions", "Ljava/util/ArrayList;", "getSuggestions", "()Ljava/util/ArrayList;", "setSuggestions", "(Ljava/util/ArrayList;)V", "secondarySuggestions", "getSecondarySuggestions", "setSecondarySuggestions", "Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/d;", "tooltip", "Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/d;", "getTooltip", "()Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/d;", "setTooltip", "(Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/d;)V", "Lin/swiggy/android/tejas/feature/listing/label/model/a;", "suggestionsTitle", "Lin/swiggy/android/tejas/feature/listing/label/model/a;", "getSuggestionsTitle", "()Lin/swiggy/android/tejas/feature/listing/label/model/a;", "setSuggestionsTitle", "(Lin/swiggy/android/tejas/feature/listing/label/model/a;)V", "secondarySuggestionsTitle", "getSecondarySuggestionsTitle", "setSecondarySuggestionsTitle", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "showAllSuggestions", "getShowAllSuggestions", "setShowAllSuggestions", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("query")
    private String query = null;

    @SerializedName("suggestions")
    private ArrayList<a> suggestions = null;

    @SerializedName("secondarySuggestions")
    private ArrayList<a> secondarySuggestions = null;

    @SerializedName("tooltip")
    private d tooltip = null;

    @SerializedName("suggestionsTitle")
    private in.swiggy.android.tejas.feature.listing.label.model.a suggestionsTitle = null;

    @SerializedName("secondarySuggestionsTitle")
    private in.swiggy.android.tejas.feature.listing.label.model.a secondarySuggestionsTitle = null;

    @SerializedName("showAllSuggestions")
    private ArrayList<CTA> showAllSuggestions = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.query, bVar.query) && Intrinsics.e(this.suggestions, bVar.suggestions) && Intrinsics.e(this.secondarySuggestions, bVar.secondarySuggestions) && Intrinsics.e(this.tooltip, bVar.tooltip) && Intrinsics.e(this.suggestionsTitle, bVar.suggestionsTitle) && Intrinsics.e(this.secondarySuggestionsTitle, bVar.secondarySuggestionsTitle) && Intrinsics.e(this.showAllSuggestions, bVar.showAllSuggestions);
    }

    public final int hashCode() {
        String str = this.query;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<a> arrayList = this.suggestions;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<a> arrayList2 = this.secondarySuggestions;
        int iHashCode3 = (iHashCode2 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        d dVar = this.tooltip;
        int iHashCode4 = (iHashCode3 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.listing.label.model.a aVar = this.suggestionsTitle;
        int iHashCode5 = (iHashCode4 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        in.swiggy.android.tejas.feature.listing.label.model.a aVar2 = this.secondarySuggestionsTitle;
        int iHashCode6 = (iHashCode5 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        ArrayList<CTA> arrayList3 = this.showAllSuggestions;
        return iHashCode6 + (arrayList3 != null ? arrayList3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.query;
        ArrayList<a> arrayList = this.suggestions;
        ArrayList<a> arrayList2 = this.secondarySuggestions;
        d dVar = this.tooltip;
        in.swiggy.android.tejas.feature.listing.label.model.a aVar = this.suggestionsTitle;
        in.swiggy.android.tejas.feature.listing.label.model.a aVar2 = this.secondarySuggestionsTitle;
        ArrayList<CTA> arrayList3 = this.showAllSuggestions;
        StringBuilder sb = new StringBuilder("SearchSuggestionResponse(query=");
        sb.append(str);
        sb.append(", suggestions=");
        sb.append(arrayList);
        sb.append(", secondarySuggestions=");
        sb.append(arrayList2);
        sb.append(", tooltip=");
        sb.append(dVar);
        sb.append(", suggestionsTitle=");
        sb.append(aVar);
        sb.append(", secondarySuggestionsTitle=");
        sb.append(aVar2);
        sb.append(", showAllSuggestions=");
        return androidx.activity.a.l(")", sb, arrayList3);
    }
}
