package in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.presentation.dinersone.v1.DayWiseOfferInfo;
import com.swiggy.presentation.dinersone.v1.DealAndOfferInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OfferType;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.gradient.a;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BI\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0001\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001bR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001cR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/DealAndOfferInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DealAndOfferInfo;", "Lcom/swiggy/presentation/dinersone/v1/DayWiseOfferInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DayWiseOfferInfo;", "dayWiseOfferInfoTransformer", "Lin/swiggy/android/tejas/commons/gradient/a;", "gradientStyleTransformer", "Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;", "headerStylingTransformer", "Lin/swiggy/android/tejas/feature/listing/grid/transformer/v2/footer/a;", "gridFooterTransformer", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/gradient/a;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/feature/listing/grid/transformer/v2/footer/a;Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;)V", "Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType;", "dealAndOfferInfoType", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OfferType;", "mapOfferType", "(Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType;)Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OfferType;", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DealAndOfferInfo;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/gradient/a;", "Lin/swiggy/android/tejas/feature/listing/grid/transformer/v2/footer/a;", "Lin/swiggy/android/tejas/commons/listing/analytics/transformer/AnalyticsTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DealAndOfferInfoTransformer implements c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final c dayWiseOfferInfoTransformer;

    @NotNull
    private final a gradientStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer.a gridFooterTransformer;

    @NotNull
    private final c headerStylingTransformer;

    public DealAndOfferInfoTransformer(@NotNull c cVar, @NotNull a aVar, @NotNull c cVar2, @NotNull in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer.a aVar2, @NotNull AnalyticsTransformer analyticsTransformer) {
        cVar.getClass();
        aVar.getClass();
        cVar2.getClass();
        aVar2.getClass();
        analyticsTransformer.getClass();
        this.dayWiseOfferInfoTransformer = cVar;
        this.gradientStyleTransformer = aVar;
        this.headerStylingTransformer = cVar2;
        this.gridFooterTransformer = aVar2;
        this.analyticsTransformer = analyticsTransformer;
    }

    private final OfferType mapOfferType(DealAndOfferInfo.DealAndOfferInfoType dealAndOfferInfoType) {
        if (Intrinsics.e(dealAndOfferInfoType, DealAndOfferInfo.DealAndOfferInfoType.DEAL_AND_OFFER_INFO_TYPE_PILL_TAB.INSTANCE)) {
            return OfferType.TYPE_PILL;
        }
        return Intrinsics.e(dealAndOfferInfoType, DealAndOfferInfo.DealAndOfferInfoType.DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2.INSTANCE) ? OfferType.DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2 : OfferType.TYPE_DEFAULT;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealAndOfferInfo transform(@NotNull DealAndOfferInfo t) {
        t.getClass();
        if (!t.equals(new DealAndOfferInfo(null, null, null, null, null, null, null, null, null, null, null, 2047, null))) {
            List<DayWiseOfferInfo> day_wise_offer_info = t.getDay_wise_offer_info();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = day_wise_offer_info.iterator();
            while (it.hasNext()) {
                in.swiggy.android.tejas.commons.feature.dineout.offers.model.DayWiseOfferInfo dayWiseOfferInfo = (in.swiggy.android.tejas.commons.feature.dineout.offers.model.DayWiseOfferInfo) this.dayWiseOfferInfoTransformer.transform((DayWiseOfferInfo) it.next());
                if (dayWiseOfferInfo != null) {
                    arrayList.add(dayWiseOfferInfo);
                }
            }
            if (!arrayList.isEmpty()) {
                Padding padding = t.getPadding();
                if (padding == null) {
                    padding = new Padding(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null);
                }
                in.swiggy.android.tejas.commons.listing.grid.model.Padding padding2 = new in.swiggy.android.tejas.commons.listing.grid.model.Padding(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom());
                OfferType offerTypeMapOfferType = mapOfferType(t.getType());
                c cVar = this.headerStylingTransformer;
                Header.HeaderStyle header_style = t.getHeader_style();
                if (header_style == null) {
                    header_style = new Header.HeaderStyle(null, 0, 0, null, null, null, 0, null, false, null, null, null, null, null, 16383, null);
                }
                HeaderStyling headerStyling = (HeaderStyling) cVar.transform(header_style);
                a aVar = this.gradientStyleTransformer;
                GradientStyle gradient_style = t.getGradient_style();
                if (gradient_style == null) {
                    gradient_style = new GradientStyle(null, 0, null, 0, 0, null, 63, null);
                }
                aVar.getClass();
                in.swiggy.android.tejas.commons.gradient.GradientStyle gradientStyleA = a.a(gradient_style);
                BorderStyle border_style = t.getBorder_style();
                String color = border_style != null ? border_style.getColor() : null;
                if (color == null) {
                    color = "";
                }
                BorderStyle border_style2 = t.getBorder_style();
                WidgetBorder widgetBorder = new WidgetBorder(color, border_style2 != null ? border_style2.getHeight() : b.DEFAULT_ASPECT_RATIO);
                in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer.a aVar2 = this.gridFooterTransformer;
                Footer footer = t.getFooter();
                if (footer == null) {
                    footer = new Footer(null, null, null, null, null, null, 63, null);
                }
                FooterEntity footerEntityTransform = aVar2.transform(footer);
                AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
                Analytics analytics = t.getAnalytics();
                if (analytics == null) {
                    analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
                }
                return new in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealAndOfferInfo(arrayList, gradientStyleA, padding2, headerStyling, widgetBorder, offerTypeMapOfferType, footerEntityTransform, analyticsTransformer.transform(analytics));
            }
        }
        return null;
    }
}
