package in.swiggy.android.tejas.im.retryfeedback.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient;
import com.swiggy.gandalf.widgets.v2.SearchItem;
import com.swiggy.im.v1.RetryFeedbackWidget;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.retryfeedback.data.RetryFeedbackWidgetEntity;
import in.swiggy.android.tejas.im.retryfeedback.data.RetryFilterType;
import in.swiggy.android.tejas.im.retryfeedback.data.a;
import in.swiggy.android.tejas.im.retryfeedback.data.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00102\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/im/retryfeedback/transformers/RetryFeedbackWidgetTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/RetryFeedbackWidget;", "Lin/swiggy/android/tejas/im/retryfeedback/data/RetryFeedbackWidgetEntity;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/SearchItem;", "Lin/swiggy/android/tejas/commons/feature/listing/presearchquery/model/PreSearchQueryItem;", "itemTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "input", "transform", "(Lcom/swiggy/im/v1/RetryFeedbackWidget;)Lin/swiggy/android/tejas/im/retryfeedback/data/RetryFeedbackWidgetEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RetryFeedbackWidgetTransformer implements c {

    @NotNull
    private static final String gradientSearch = "GRADIENT_FILTER";

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c itemTransformer;

    public RetryFeedbackWidgetTransformer(@NotNull c cVar, @NotNull c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.analyticsTransformer = cVar;
        this.itemTransformer = cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public RetryFeedbackWidgetEntity transform(@NotNull RetryFeedbackWidget input) {
        input.getClass();
        String str = null;
        Object[] objArr = 0;
        if (input.equals(new RetryFeedbackWidget(null, null, null, null, 0, 0, null, null, null, 511, null))) {
            return null;
        }
        List<SearchItem> search_items = input.getSearch_items();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = search_items.iterator();
        while (it.hasNext()) {
            PreSearchQueryItem preSearchQueryItem = (PreSearchQueryItem) this.itemTransformer.transform((SearchItem) it.next());
            if (preSearchQueryItem != null) {
                arrayList.add(preSearchQueryItem);
            }
        }
        RetryFilterType retryFilterType = Intrinsics.e(input.getText_style_type(), RetryFeedbackWidget.TextStyleType.TEXT_STYLE_TYPE_GRADIENT.INSTANCE) ? RetryFilterType.GRADIENT_FILTER : RetryFilterType.INVALID;
        LeftToRightLinearGradient text_gradient = input.getText_gradient();
        a aVar = text_gradient != null ? new a(text_gradient.getStart_color_hexcode(), text_gradient.getMid_color_hexcode(), text_gradient.getEnd_color_hexcode()) : null;
        String title = input.getTitle();
        String sub_title = input.getSub_title();
        int min_items_in_row = input.getMin_items_in_row();
        int max_items_in_row = input.getMax_items_in_row();
        c cVar = this.analyticsTransformer;
        Analytics analytics = input.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new RetryFeedbackWidgetEntity(new b(title, sub_title, retryFilterType, aVar, min_items_in_row, max_items_in_row, arrayList, (AnalyticsData) cVar.transform(analytics)), str, 2, objArr == true ? 1 : 0);
    }
}
