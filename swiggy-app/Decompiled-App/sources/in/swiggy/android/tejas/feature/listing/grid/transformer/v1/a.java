package in.swiggy.android.tejas.feature.listing.grid.transformer.v1;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.AssociatedParams;
import com.swiggy.gandalf.widgets.v2.BannerCardInfoWithStyle;
import com.swiggy.gandalf.widgets.v2.BannerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.DynamicInfo;
import in.swiggy.android.tejas.commons.feature.home.model.AssociatedParam;
import in.swiggy.android.tejas.commons.feature.home.model.DynamicData;
import in.swiggy.android.tejas.commons.feature.listing.grid.transformer.ProtoDimensionUtil;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import in.swiggy.android.tejas.commons.listing.grid.model.GridBannerItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridBannerSection;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    public a(c cVar) {
        cVar.getClass();
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String name;
        String name2;
        Dimension height;
        Dimension.RelativeDimensionReference reference;
        String name3;
        Dimension height2;
        Dimension height3;
        Dimension.Type type;
        String name4;
        Dimension width;
        Dimension.RelativeDimensionReference reference2;
        Dimension width2;
        Dimension width3;
        Dimension.Type type2;
        BannerCardInfoWithStyle bannerCardInfoWithStyle = (BannerCardInfoWithStyle) obj;
        bannerCardInfoWithStyle.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<BannerCardInfoWithStyle.BannerCardInfo> it = bannerCardInfoWithStyle.getInfo().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BannerCardInfoWithStyle.BannerCardInfo next = it.next();
            Cta action = next.getAction();
            String link = action != null ? action.getLink() : null;
            if (link == null) {
                link = "";
            }
            Cta action2 = next.getAction();
            String text = action2 != null ? action2.getText() : null;
            if (text == null) {
                text = "";
            }
            Cta action3 = next.getAction();
            String type3 = action3 != null ? action3.getType() : null;
            if (type3 == null) {
                type3 = "";
            }
            CTA cta = new CTA(link, text, type3, null, null, null, null, null, null, null, null, null, 4088, null);
            ArrayList arrayList2 = new ArrayList();
            for (DynamicInfo dynamicInfo : next.getDynamic_info_v2()) {
                ArrayList arrayList3 = new ArrayList();
                for (AssociatedParams associatedParams : dynamicInfo.getAssociated_params()) {
                    arrayList3.add(new AssociatedParam(associatedParams.getId(), associatedParams.getValue_()));
                }
                arrayList2.add(new DynamicData(dynamicInfo.getId(), dynamicInfo.getValue_(), dynamicInfo.getType(), arrayList3));
            }
            String id = next.getId();
            String image_id = next.getImage_id();
            String entity_type = next.getEntity_type();
            boolean is_frequency_capping_enabled = next.getIs_frequency_capping_enabled();
            c cVar = this.analyticsTransformer;
            Analytics analytics = next.getAnalytics();
            if (analytics == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
            BannerCardInfoWithStyle.Accessibility accessibility = next.getAccessibility();
            String alt_text = accessibility != null ? accessibility.getAlt_text() : null;
            if (alt_text == null) {
                alt_text = "";
            }
            BannerCardInfoWithStyle.Accessibility accessibility2 = next.getAccessibility();
            String alt_text_cta = accessibility2 != null ? accessibility2.getAlt_text_cta() : null;
            arrayList.add(new GridBannerItem(id, image_id, cta, entity_type, is_frequency_capping_enabled, analyticsData, alt_text, alt_text_cta == null ? "" : alt_text_cta, arrayList2));
        }
        BannerStyle style = bannerCardInfoWithStyle.getStyle();
        String str = "TYPE_INVALID";
        if (style == null || (width3 = style.getWidth()) == null || (type2 = width3.getType()) == null || (name = DimensionTypeKt.getName(type2)) == null) {
            name = "TYPE_INVALID";
        }
        DimensionType dimensionTypeValueOf = DimensionType.valueOf(name);
        BannerStyle style2 = bannerCardInfoWithStyle.getStyle();
        float value_ = b.DEFAULT_ASPECT_RATIO;
        float value_2 = (style2 == null || (width2 = style2.getWidth()) == null) ? 0.0f : width2.getValue_();
        BannerStyle style3 = bannerCardInfoWithStyle.getStyle();
        String str2 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        if (style3 == null || (width = style3.getWidth()) == null || (reference2 = width.getReference()) == null || (name2 = DimensionTypeKt.getName(reference2)) == null) {
            name2 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf, value_2, DimensionReference.valueOf(name2));
        BannerStyle style4 = bannerCardInfoWithStyle.getStyle();
        if (style4 != null && (height3 = style4.getHeight()) != null && (type = height3.getType()) != null && (name4 = DimensionTypeKt.getName(type)) != null) {
            str = name4;
        }
        DimensionType dimensionTypeValueOf2 = DimensionType.valueOf(str);
        BannerStyle style5 = bannerCardInfoWithStyle.getStyle();
        if (style5 != null && (height2 = style5.getHeight()) != null) {
            value_ = height2.getValue_();
        }
        BannerStyle style6 = bannerCardInfoWithStyle.getStyle();
        if (style6 != null && (height = style6.getHeight()) != null && (reference = height.getReference()) != null && (name3 = DimensionTypeKt.getName(reference)) != null) {
            str2 = name3;
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension2 = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf2, value_, DimensionReference.valueOf(str2));
        ProtoDimensionUtil protoDimensionUtil = ProtoDimensionUtil.INSTANCE;
        if (protoDimensionUtil.isTypeInvalid(dimension, dimension2) || protoDimensionUtil.isRelativeInvalid(dimension, dimension2) || protoDimensionUtil.isRelativeLoop(dimension, dimension2) || arrayList.isEmpty()) {
            return null;
        }
        return new GridBannerSection(arrayList, new ItemStyle(dimension, dimension2, null, null, null, null, 60, null));
    }
}
