package in.swiggy.android.tejas.im.pdp.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.im.v1.InfoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.pdp.data.InfoCardEntity;
import in.swiggy.android.tejas.im.pdp.data.ViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/im/pdp/transformer/InfoCardTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/InfoCard;", "Lin/swiggy/android/tejas/im/pdp/data/InfoCardEntity;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/im/v1/InfoCard;)Lin/swiggy/android/tejas/im/pdp/data/InfoCardEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InfoCardTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    public InfoCardTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.analyticsTransformer = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public InfoCardEntity transform(@NotNull InfoCard t) {
        ViewType viewType;
        t.getClass();
        String str = null;
        Object[] objArr = 0;
        if (Intrinsics.e(t, new InfoCard(null, null, false, null, null, null, null, null, 255, null)) || t.getDescription().length() == 0) {
            return null;
        }
        InfoCard.ViewType view_type = t.getView_type();
        if (Intrinsics.e(view_type, InfoCard.ViewType.VIEW_TYPE_INNER.INSTANCE)) {
            viewType = ViewType.VIEW_TYPE_INNER;
        } else if (Intrinsics.e(view_type, InfoCard.ViewType.VIEW_TYPE_OUTER.INSTANCE)) {
            viewType = ViewType.VIEW_TYPE_OUTER;
        } else {
            viewType = (!Intrinsics.e(view_type, InfoCard.ViewType.VIEW_TYPE_INVALID.INSTANCE) && Intrinsics.e(view_type, InfoCard.ViewType.VIEW_TYPE_ITEM_PASS.INSTANCE)) ? ViewType.VIEW_TYPE_ITEM_PASS : ViewType.VIEW_TYPE_INVALID;
        }
        ViewType viewType2 = viewType;
        String title = t.getTitle();
        String description = t.getDescription();
        Boolean boolValueOf = Boolean.valueOf(t.getExpand());
        c cVar = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        InfoCard.Styling styling = t.getStyling();
        String title_font_name = styling != null ? styling.getTitle_font_name() : null;
        InfoCard.Styling styling2 = t.getStyling();
        return new InfoCardEntity(str, new in.swiggy.android.tejas.im.pdp.data.c(title, description, boolValueOf, viewType2, analyticsData, title_font_name, styling2 != null ? styling2.getDescription_font_name() : null), 1, objArr == true ? 1 : 0);
    }
}
