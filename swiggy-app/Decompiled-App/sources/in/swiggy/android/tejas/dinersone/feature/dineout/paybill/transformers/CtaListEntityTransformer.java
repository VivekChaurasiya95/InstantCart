package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import com.swiggy.presentation.dinersone.v1.CtaList;
import com.swiggy.presentation.dinersone.v1.Nudge;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListState;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListType;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorData;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NudgeTransformer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0099\u0001\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0001\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0001\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0001\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u0001\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0001\u0012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u0004\u0018\u00010\u00032\u0006\u0010$\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010(R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010(R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010(R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010*R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010(R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010(¨\u0006+"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/CtaListEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/CtaList;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/ctalist/CtaListEntity;", "Lin/swiggy/android/tejas/commons/listing/cta/transformer/CtaTransformer;", "ctaInfoTransformer", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/splash/TextInfo;", "textInfoTransformer", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "textInfoV2Transformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "gridThemeTransformer", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/ScrollAnchorTransformer;", "scrollAnchorTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeTransformer;", "nudgeTransformer", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/ctalist/CtaListType;", "ctaListTypeTransformer", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/ctalist/CtaListState;", "ctaListStateTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/listing/cta/transformer/CtaTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/ScrollAnchorTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "ctasList", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCtaList", "(Ljava/util/List;)Ljava/util/List;", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/CtaList;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/ctalist/CtaListEntity;", "Lin/swiggy/android/tejas/commons/listing/cta/transformer/CtaTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/ScrollAnchorTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NudgeTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CtaListEntityTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final CtaTransformer ctaInfoTransformer;

    @NotNull
    private final c ctaListStateTransformer;

    @NotNull
    private final c ctaListTypeTransformer;

    @NotNull
    private final c gridThemeTransformer;

    @NotNull
    private final NudgeTransformer nudgeTransformer;

    @NotNull
    private final ScrollAnchorTransformer scrollAnchorTransformer;

    @NotNull
    private final c textInfoTransformer;

    @NotNull
    private final c textInfoV2Transformer;

    public CtaListEntityTransformer(@NotNull CtaTransformer ctaTransformer, @NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4, @NotNull ScrollAnchorTransformer scrollAnchorTransformer, @NotNull NudgeTransformer nudgeTransformer, @NotNull c cVar5, @NotNull c cVar6) {
        ctaTransformer.getClass();
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        scrollAnchorTransformer.getClass();
        nudgeTransformer.getClass();
        cVar5.getClass();
        cVar6.getClass();
        this.ctaInfoTransformer = ctaTransformer;
        this.textInfoTransformer = cVar;
        this.textInfoV2Transformer = cVar2;
        this.analyticsTransformer = cVar3;
        this.gridThemeTransformer = cVar4;
        this.scrollAnchorTransformer = scrollAnchorTransformer;
        this.nudgeTransformer = nudgeTransformer;
        this.ctaListTypeTransformer = cVar5;
        this.ctaListStateTransformer = cVar6;
    }

    private final List<CTA> getCtaList(List<Cta> ctasList) {
        List<Cta> list = ctasList;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.ctaInfoTransformer.transform((Cta) it.next()));
        }
        return arrayList;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public CtaListEntity transform(@NotNull CtaList t) {
        t.getClass();
        if (Intrinsics.e(t, new CtaList(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null))) {
            return null;
        }
        c cVar = this.analyticsTransformer;
        Analytics analytics_info = t.getAnalytics_info();
        if (analytics_info == null) {
            analytics_info = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics_info);
        ScrollAnchorTransformer scrollAnchorTransformer = this.scrollAnchorTransformer;
        ScrollAnchor scroll_anchor = t.getScroll_anchor();
        if (scroll_anchor == null) {
            scroll_anchor = new ScrollAnchor(null, null, false, 0, null, null, 63, null);
        }
        ScrollAnchorData scrollAnchorDataTransform = scrollAnchorTransformer.transform(scroll_anchor);
        Nudge nudge = (Nudge) CollectionsKt.firstOrNull(t.getNudges());
        NudgeData nudgeDataTransform = nudge != null ? this.nudgeTransformer.transform(nudge) : null;
        CtaListType ctaListType = (CtaListType) this.ctaListTypeTransformer.transform(t.getCta_list_type());
        CtaListState ctaListState = (CtaListState) this.ctaListStateTransformer.transform(t.getCta_list_state());
        List<CTA> ctaList = getCtaList(t.getCtas());
        c cVar2 = this.textInfoTransformer;
        RichText text = t.getText();
        if (text == null) {
            text = new RichText(null, null, null, null, null, null, null, 127, null);
        }
        TextInfo textInfo = (TextInfo) cVar2.transform(text);
        c cVar3 = this.textInfoV2Transformer;
        com.swiggy.gandalf.widgets.v2.TextInfo subtext = t.getSubtext();
        if (subtext == null) {
            subtext = new com.swiggy.gandalf.widgets.v2.TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar3.transform(subtext);
        c cVar4 = this.gridThemeTransformer;
        Layout.Theme widget_theme = t.getWidget_theme();
        if (widget_theme == null) {
            widget_theme = new Layout.Theme(null, null, null, 7, null);
        }
        WidgetTheme widgetTheme = (WidgetTheme) cVar4.transform(widget_theme);
        c cVar5 = this.textInfoV2Transformer;
        com.swiggy.gandalf.widgets.v2.TextInfo description = t.getDescription();
        if (description == null) {
            description = new com.swiggy.gandalf.widgets.v2.TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        return new CtaListEntity(new CtaListData(ctaList, textInfo, textInfoV2, widgetTheme, analyticsData, nudgeDataTransform, ctaListType, ctaListState, (TextInfoV2) cVar5.transform(description)), scrollAnchorDataTransform.getScrollAnchorId());
    }
}
