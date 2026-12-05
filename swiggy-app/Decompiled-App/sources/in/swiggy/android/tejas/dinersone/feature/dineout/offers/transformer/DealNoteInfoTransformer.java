package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.presentation.dinersone.v1.DealNote;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealNoteInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.home.transformers.config.splash.TextInfoTransformer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridThemeTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B-\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/DealNoteInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DealNote;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DealNoteInfo;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridThemeTransformer;", "gridThemeTransformer", "Lin/swiggy/android/tejas/commons/feature/home/transformers/config/splash/TextInfoTransformer;", "textInfoTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridThemeTransformer;Lin/swiggy/android/tejas/commons/feature/home/transformers/config/splash/TextInfoTransformer;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DealNote;)Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DealNoteInfo;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/GridThemeTransformer;", "Lin/swiggy/android/tejas/commons/feature/home/transformers/config/splash/TextInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DealNoteInfoTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final GridThemeTransformer gridThemeTransformer;

    @NotNull
    private final TextInfoTransformer textInfoTransformer;

    public DealNoteInfoTransformer(@NotNull GridThemeTransformer gridThemeTransformer, @NotNull TextInfoTransformer textInfoTransformer, @NotNull c cVar) {
        gridThemeTransformer.getClass();
        textInfoTransformer.getClass();
        cVar.getClass();
        this.gridThemeTransformer = gridThemeTransformer;
        this.textInfoTransformer = textInfoTransformer;
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public DealNoteInfo transform(@NotNull DealNote t) {
        t.getClass();
        GridThemeTransformer gridThemeTransformer = this.gridThemeTransformer;
        Layout.Theme widget_theme = t.getWidget_theme();
        if (widget_theme == null) {
            widget_theme = new Layout.Theme(null, null, null, 7, null);
        }
        WidgetTheme widgetThemeTransform = gridThemeTransformer.transform(widget_theme);
        TextInfoTransformer textInfoTransformer = this.textInfoTransformer;
        RichText tnc = t.getTnc();
        if (tnc == null) {
            tnc = new RichText(null, null, null, null, null, null, null, 127, null);
        }
        TextInfo textInfoTransform = textInfoTransformer.transform(tnc);
        boolean z = !t.getDefault_collapsed();
        Analytics analytics_info = t.getAnalytics_info();
        return new DealNoteInfo(textInfoTransform, z, widgetThemeTransform, analytics_info != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics_info) : null);
    }
}
