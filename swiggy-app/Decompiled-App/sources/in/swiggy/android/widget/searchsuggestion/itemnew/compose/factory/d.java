package in.swiggy.android.widget.searchsuggestion.itemnew.compose.factory;

import androidx.work.impl.model.p;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;
import in.swiggy.android.widget.searchsuggestion.itemnew.compose.SearchSuggestionItemNewRatingAsset;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.Set;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f78195a = x.U(new SuggestionsType[]{null, SuggestionsType.SUGGESTION_TYPE_INVALID, SuggestionsType.SUGGESTION_TYPE_RESTAURANT, SuggestionsType.SUGGESTION_TYPE_DISH, SuggestionsType.SUGGESTION_TYPE_OTHERS});

    public static final TextColor a(String str, String str2) {
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                str2 = str;
            }
        }
        return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(str2, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
    }

    public static final SearchSuggestionItemNewRatingAsset b(RatingAssetBracket ratingAssetBracket) {
        switch (c.f78194a[ratingAssetBracket.ordinal()]) {
            case 1:
                return SearchSuggestionItemNewRatingAsset.EXPERIMENT_OFF;
            case 2:
                return SearchSuggestionItemNewRatingAsset.NEW;
            case 3:
                return SearchSuggestionItemNewRatingAsset.GREY;
            case 4:
                return SearchSuggestionItemNewRatingAsset.ORANGE;
            case 5:
                return SearchSuggestionItemNewRatingAsset.GREEN;
            case 6:
                return SearchSuggestionItemNewRatingAsset.GREEN_2;
            default:
                p.j();
                return null;
        }
    }
}
