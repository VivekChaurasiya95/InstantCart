package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.im.v1.CardInfo;
import com.swiggy.im.v1.CompositeMediaLayoutCard;
import com.swiggy.im.v1.CreativeType;
import com.swiggy.im.v1.MetaInfo;
import com.swiggy.im.v1.StateProperties;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeCreativeType;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeMediaCardItem;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeMediaState;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeMetaInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    public i(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.analyticsTransformer = cVar;
        this.ctaTransformer = cVar2;
    }

    public static CompositeMediaState a(StateProperties stateProperties, in.swiggy.android.tejas.commons.transformers.c cVar) {
        if (stateProperties == null) {
            return null;
        }
        String asset_id = stateProperties.getAsset_id();
        if (StringsKt.T(asset_id)) {
            return null;
        }
        Analytics analytics = stateProperties.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new CompositeMediaState(asset_id, (AnalyticsData) cVar.transform(analytics));
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final CompositeCardSection transform(CompositeMediaLayoutCard compositeMediaLayoutCard) {
        String name;
        String name2;
        String name3;
        String name4;
        Dimension height;
        Dimension.RelativeDimensionReference reference;
        Dimension height2;
        Dimension height3;
        Dimension.Type type;
        Dimension width;
        Dimension.RelativeDimensionReference reference2;
        Dimension width2;
        Dimension width3;
        Dimension.Type type2;
        Analytics analytics;
        compositeMediaLayoutCard.getClass();
        if (compositeMediaLayoutCard.equals(new CompositeMediaLayoutCard(null, null, null, 7, null))) {
            return null;
        }
        List<CardInfo> info = compositeMediaLayoutCard.getInfo();
        ArrayList arrayList = new ArrayList();
        for (CardInfo cardInfo : info) {
            CreativeType asset_media_type = cardInfo.getAsset_media_type();
            CompositeCreativeType compositeCreativeType = Intrinsics.e(asset_media_type, CreativeType.CREATIVE_TYPE_LOTTIE.INSTANCE) ? CompositeCreativeType.CREATIVE_TYPE_LOTTIE : Intrinsics.e(asset_media_type, CreativeType.CREATIVE_TYPE_IMAGE.INSTANCE) ? CompositeCreativeType.CREATIVE_TYPE_IMAGE : CompositeCreativeType.CREATIVE_TYPE_INVALID;
            StateProperties default_state = cardInfo.getDefault_state();
            AnalyticsData analyticsData = (default_state == null || (analytics = default_state.getAnalytics()) == null) ? null : (AnalyticsData) this.analyticsTransformer.transform(analytics);
            String id = cardInfo.getId();
            String id2 = cardInfo.getId();
            CompositeMediaState compositeMediaStateA = a(cardInfo.getDefault_state(), this.analyticsTransformer);
            CompositeMediaState compositeMediaStateA2 = a(cardInfo.getToggled_state(), this.analyticsTransformer);
            in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
            Cta action = cardInfo.getAction();
            if (action == null) {
                action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            CTA cta = (CTA) cVar.transform(action);
            MetaInfo meta_info = cardInfo.getMeta_info();
            String campaign_id = meta_info != null ? meta_info.getCampaign_id() : null;
            if (campaign_id == null) {
                campaign_id = "";
            }
            arrayList.add(new CompositeMediaCardItem(id, id2, compositeCreativeType, cta, compositeMediaStateA, compositeMediaStateA2, analyticsData, new CompositeMetaInfo(campaign_id)));
        }
        ImageInfoLayoutCard.ItemStyle style = compositeMediaLayoutCard.getStyle();
        if (style == null || (width3 = style.getWidth()) == null || (type2 = width3.getType()) == null || (name = DimensionTypeKt.getName(type2)) == null) {
            name = DimensionTypeKt.getName(Dimension.Type.TYPE_INVALID.INSTANCE);
        }
        DimensionType dimensionTypeValueOf = DimensionType.valueOf(name);
        ImageInfoLayoutCard.ItemStyle style2 = compositeMediaLayoutCard.getStyle();
        float value_ = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float value_2 = (style2 == null || (width2 = style2.getWidth()) == null) ? 0.0f : width2.getValue_();
        ImageInfoLayoutCard.ItemStyle style3 = compositeMediaLayoutCard.getStyle();
        if (style3 == null || (width = style3.getWidth()) == null || (reference2 = width.getReference()) == null || (name2 = DimensionTypeKt.getName(reference2)) == null) {
            name2 = DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf, value_2, DimensionReference.valueOf(name2));
        ImageInfoLayoutCard.ItemStyle style4 = compositeMediaLayoutCard.getStyle();
        if (style4 == null || (height3 = style4.getHeight()) == null || (type = height3.getType()) == null || (name3 = DimensionTypeKt.getName(type)) == null) {
            name3 = DimensionTypeKt.getName(Dimension.Type.TYPE_INVALID.INSTANCE);
        }
        DimensionType dimensionTypeValueOf2 = DimensionType.valueOf(name3);
        ImageInfoLayoutCard.ItemStyle style5 = compositeMediaLayoutCard.getStyle();
        if (style5 != null && (height2 = style5.getHeight()) != null) {
            value_ = height2.getValue_();
        }
        ImageInfoLayoutCard.ItemStyle style6 = compositeMediaLayoutCard.getStyle();
        if (style6 == null || (height = style6.getHeight()) == null || (reference = height.getReference()) == null || (name4 = DimensionTypeKt.getName(reference)) == null) {
            name4 = DimensionTypeKt.getName(Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE);
        }
        return new CompositeCardSection(arrayList, new ItemStyle(dimension, new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf2, value_, DimensionReference.valueOf(name4)), null, null, null, null, 60, null));
    }
}
