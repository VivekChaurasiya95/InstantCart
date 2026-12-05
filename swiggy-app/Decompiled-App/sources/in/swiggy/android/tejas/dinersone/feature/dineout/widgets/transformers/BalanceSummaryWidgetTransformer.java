package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BalanceSummaryWidget;
import com.swiggy.gandalf.widgets.v2.ContentBlockV2;
import com.swiggy.gandalf.widgets.v2.ExtendedContentBlock;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BalanceSummaryWidgetData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CollapseConfig;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.ContentBlockV2Transformer;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.g;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BA\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0015R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/BalanceSummaryWidgetTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/BalanceSummaryWidget;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BalanceSummaryWidgetData;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/ContentBlockV2Transformer;", "contentBlockV2Transformer", "Lin/swiggy/android/tejas/feature/listing/grid/transformer/v2/g;", "collapseConfigTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/ContentBlockV2Transformer;Lin/swiggy/android/tejas/feature/listing/grid/transformer/v2/g;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/BalanceSummaryWidget;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BalanceSummaryWidgetData;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/ContentBlockV2Transformer;", "Lin/swiggy/android/tejas/feature/listing/grid/transformer/v2/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BalanceSummaryWidgetTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final g collapseConfigTransformer;

    @NotNull
    private final ContentBlockV2Transformer contentBlockV2Transformer;

    @NotNull
    private final c textInfoV2Transformer;

    public BalanceSummaryWidgetTransformer(@NotNull c cVar, @NotNull ContentBlockV2Transformer contentBlockV2Transformer, @NotNull g gVar, @NotNull c cVar2) {
        cVar.getClass();
        contentBlockV2Transformer.getClass();
        gVar.getClass();
        cVar2.getClass();
        this.textInfoV2Transformer = cVar;
        this.contentBlockV2Transformer = contentBlockV2Transformer;
        this.collapseConfigTransformer = gVar;
        this.analyticsTransformer = cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.swiggy.gandalf.widgets.v2.ContentBlockV2] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11, types: [in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ContentBlockV2] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r6v1, types: [in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ContentBlockV2] */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public BalanceSummaryWidgetData transform(@NotNull BalanceSummaryWidget t) {
        t.getClass();
        ?? Transform = 0;
        Transform = 0;
        if (t.equals(new BalanceSummaryWidget(null, Transform, null, null, null, null, null, null, 255, null))) {
            return null;
        }
        c cVar = this.textInfoV2Transformer;
        TextInfo header_text = t.getHeader_text();
        if (header_text == null) {
            header_text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar.transform(header_text);
        ContentBlockV2 content_block = t.getContent_block();
        if (content_block != null) {
            ContentBlockV2 contentBlockV2 = !content_block.equals(new ContentBlockV2(null, null, null, null, null, null, null, false, null, null, 1023, null)) ? content_block : null;
            if (contentBlockV2 != null) {
                Transform = this.contentBlockV2Transformer.transform(new ExtendedContentBlock(contentBlockV2, null, null, null, null, 30, null));
            }
        }
        ?? r6 = Transform;
        g gVar = this.collapseConfigTransformer;
        Header.CollapseConfig collapse_config = t.getCollapse_config();
        if (collapse_config == null) {
            collapse_config = new Header.CollapseConfig(false, false, null, null, null, 31, null);
        }
        gVar.getClass();
        CollapseConfig collapseConfigA = g.a(collapse_config);
        ContentBlockV2Transformer contentBlockV2Transformer = this.contentBlockV2Transformer;
        ExtendedContentBlock info = t.getInfo();
        if (info == null) {
            info = new ExtendedContentBlock(null, null, null, null, null, 31, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ContentBlockV2 contentBlockV2Transform = contentBlockV2Transformer.transform(info);
        c cVar2 = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new BalanceSummaryWidgetData(textInfoV2, r6, collapseConfigA, contentBlockV2Transform, (AnalyticsData) cVar2.transform(analytics), this.contentBlockV2Transformer.transform(new ExtendedContentBlock(t.getFooter(), null, null, null, null, 30, null)));
    }
}
