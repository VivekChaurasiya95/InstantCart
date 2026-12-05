package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class y0 {

    @SerializedName("crossSellMessage")
    public String mHeader;

    @SerializedName("id")
    public String mSuggestionID;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    public List<MenuItem> mSuggestionsItems = new ArrayList(1);

    @SerializedName("crossSellTitle")
    public String mTitle;

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewedCartSuggestions{mSuggestionID='");
        sb.append(this.mSuggestionID);
        sb.append("'mSuggestionTitle='");
        sb.append(this.mTitle);
        sb.append("'mSuggestionHeader='");
        sb.append(this.mHeader);
        sb.append("', mSuggestionsItems=");
        return androidx.activity.a.p(sb, this.mSuggestionsItems, '}');
    }
}
