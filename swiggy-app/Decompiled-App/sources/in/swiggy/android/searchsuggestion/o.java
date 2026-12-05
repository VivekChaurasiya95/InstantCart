package in.swiggy.android.searchsuggestion;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public class o extends in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i {
    public final AnalyticsData A2;
    public final ObservableField x2;
    public final ObservableField y2;
    public final boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(in.swiggy.android.tejas.feature.search.suggestions.model.f fVar, int i2, BusinessLine businessLine, String str, Function0 function0) {
        Map<String, String> extraData;
        Map<String, String> extraData2;
        super(fVar, i2, businessLine, str == null ? "" : str, function0, 32);
        fVar.getClass();
        businessLine.getClass();
        this.x2 = new ObservableField();
        this.y2 = new ObservableField(TextStyleV2.BODY2_NEUTRAL_REGULAR);
        this.z2 = fVar.a().T() == SuggestionsType.SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME;
        AnalyticsData analyticsData = fVar.getAnalyticsData();
        LinkedHashMap linkedHashMapK = null;
        int iS = com.facebook.appevents.j.S(-1, (analyticsData == null || (extraData2 = analyticsData.getExtraData()) == null) ? null : extraData2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION));
        String str2 = str == null ? "store-menu-search-suggestion-instamart" : str;
        String str3 = this.m2;
        AnalyticsData analyticsData2 = fVar.getAnalyticsData();
        String context = analyticsData2 != null ? analyticsData2.getContext() : null;
        AnalyticsData analyticsData3 = fVar.getAnalyticsData();
        String impressionObjectName = analyticsData3 != null ? analyticsData3.getImpressionObjectName() : null;
        AnalyticsData analyticsData4 = fVar.getAnalyticsData();
        String clickObjectName = analyticsData4 != null ? analyticsData4.getClickObjectName() : null;
        iS = iS < 0 ? i2 + 1 : iS;
        AnalyticsData analyticsData5 = fVar.getAnalyticsData();
        if (analyticsData5 != null && (extraData = analyticsData5.getExtraData()) != null) {
            linkedHashMapK = p0.k(extraData, o0.b(new Pair("bl", "IM")));
        }
        this.A2 = new AnalyticsData(str2, str3, context, impressionObjectName, clickObjectName, Integer.valueOf(iS), null, linkedHashMapK);
    }

    @Override // in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public void init() {
        super.init();
        in.swiggy.android.tejas.feature.search.suggestions.model.f fVar = this.f58703a;
        SuggestionsType suggestionsTypeT = fVar.a().T();
        SuggestionsType suggestionsType = SuggestionsType.SUGGESTION_TYPE_INSTAMART_CATEGORY_HOME;
        ObservableInt observableInt = this.y;
        ObservableField observableField = this.y2;
        ObservableField observableField2 = this.x2;
        ObservableInt observableInt2 = this.f58708g;
        if (suggestionsTypeT == suggestionsType) {
            observableInt2.f(in.swiggy.android.commonsui.ui.g.dimen_21dp);
            observableField2.f(fVar.a().M());
            observableField.f(TextStyleV2.BODY2_NEUTRAL_REGULAR);
            observableInt.f(in.swiggy.android.searchsuggestion.commons.b.bg_search_suggestion_result_v2_dish);
        } else {
            observableInt2.f(in.swiggy.android.commonsui.ui.g.dimen_8dp);
            observableField.f(TextStyleV2.BODY2_NEUTRAL_MEDIUM);
            observableInt.f(i.bg_im_search_suggestion);
        }
        if (fVar.a().T() == SuggestionsType.SUGGESTION_TYPE_OTHERS) {
            in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = this.s;
            String strN = bVar.N();
            ObservableField observableField3 = this.S;
            if (strN == null || strN.length() == 0) {
                observableField3.f(TextColor.COLOR_PRIMARY_INSTAMART);
            } else {
                observableField3.f(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(bVar.N(), "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
            }
            observableField2.f(fVar.a().M());
        }
    }

    @Override // in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i, in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.A2;
    }
}
