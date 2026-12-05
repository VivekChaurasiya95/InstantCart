package in.swiggy.android.tejas.feature.listing.aisuggestions.transformer;

import com.swiggy.gandalf.widgets.v2.AiSuggestionItem;
import com.swiggy.gandalf.widgets.v2.AiSuggestions;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Label;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.aisuggestions.model.b;
import in.swiggy.android.tejas.feature.listing.label.transformer.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c labelTransformer;

    public a(d dVar, c cVar) {
        cVar.getClass();
        this.labelTransformer = dVar;
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AiSuggestions aiSuggestions = (AiSuggestions) obj;
        aiSuggestions.getClass();
        List<AiSuggestionItem> suggestions = aiSuggestions.getSuggestions();
        ArrayList arrayList = new ArrayList(b0.q(suggestions, 10));
        Iterator<T> it = suggestions.iterator();
        while (true) {
            AnalyticsData analyticsData = null;
            if (!it.hasNext()) {
                break;
            }
            AiSuggestionItem aiSuggestionItem = (AiSuggestionItem) it.next();
            Label label = aiSuggestionItem.getLabel();
            LabelEntity labelEntity = label != null ? (LabelEntity) this.labelTransformer.transform(label) : null;
            Analytics analytics = aiSuggestionItem.getAnalytics();
            if (analytics != null) {
                analyticsData = (AnalyticsData) this.analyticsTransformer.transform(analytics);
            }
            arrayList.add(new in.swiggy.android.tejas.feature.listing.aisuggestions.model.a(labelEntity, analyticsData));
        }
        Analytics analytics2 = aiSuggestions.getAnalytics();
        AnalyticsData analyticsData2 = analytics2 != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics2) : null;
        String id = aiSuggestions.getId();
        Label header_ = aiSuggestions.getHeader_();
        return new in.swiggy.android.tejas.feature.listing.aisuggestions.model.c(new b(id, header_ != null ? (LabelEntity) this.labelTransformer.transform(header_) : null, arrayList), analyticsData2, aiSuggestions.getId());
    }
}
