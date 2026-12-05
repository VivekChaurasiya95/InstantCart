package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import android.net.Uri;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.AdProviderType;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ExternalMarketing;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.MediaInfoOverlay;
import com.swiggy.gandalf.widgets.v2.ThemeType;
import com.swiggy.gandalf.widgets.v2.VideoCardInfo;
import com.swiggy.presentation.food.v2.CollectionDiscoverCard;
import com.swiggy.presentation.food.v2.CollectionThumbnail;
import com.swiggy.presentation.food.v2.CreatorContent;
import com.swiggy.presentation.food.v2.DiscoverCardEntity;
import com.swiggy.presentation.food.v2.DiscoverCardLayout;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.CollectionDiscoveryCard;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCollectionDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.SlaDetails;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c clusterThemeTypeTransformer;

    @NotNull
    private final j creatorContentTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaInfoOverlayTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c slaDetailsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c thirdPartyAdsTrackerTransformer;

    public h(j jVar, h0 h0Var, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, f fVar, in.swiggy.android.tejas.feature.scenes.grid.transformers.e eVar, in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a aVar) {
        cVar.getClass();
        cVar2.getClass();
        this.creatorContentTransformer = jVar;
        this.slaDetailsTransformer = h0Var;
        this.frequencyCappingTransformer = cVar;
        this.analyticsTransformer = cVar2;
        this.clusterThemeTypeTransformer = fVar;
        this.mediaInfoOverlayTransformer = eVar;
        this.thirdPartyAdsTrackerTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Dimension dimension;
        String name;
        String name2;
        ImageInfoLayoutCard.ItemStyle card_style;
        com.swiggy.gandalf.widgets.v2.Dimension width;
        com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference reference;
        ImageInfoLayoutCard.ItemStyle card_style2;
        com.swiggy.gandalf.widgets.v2.Dimension width2;
        ImageInfoLayoutCard.ItemStyle card_style3;
        com.swiggy.gandalf.widgets.v2.Dimension width3;
        com.swiggy.gandalf.widgets.v2.Dimension.Type type;
        Dimension dimension2;
        String name3;
        String name4;
        ImageInfoLayoutCard.ItemStyle card_style4;
        com.swiggy.gandalf.widgets.v2.Dimension height;
        com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference reference2;
        ImageInfoLayoutCard.ItemStyle card_style5;
        com.swiggy.gandalf.widgets.v2.Dimension height2;
        ImageInfoLayoutCard.ItemStyle card_style6;
        com.swiggy.gandalf.widgets.v2.Dimension height3;
        com.swiggy.gandalf.widgets.v2.Dimension.Type type2;
        Layout.CornerRadius cornerRadius;
        GridImageItem gridImageItem;
        Analytics analytics;
        ImageInfoLayoutCard.SlaDetails slaDetails;
        FrequencyCapping frequencyCapping;
        ThemeType theme_type;
        MediaInfoOverlay mediaInfoOverlay;
        AdProviderType ad_provider_type;
        ExternalMarketing externalMarketing;
        ImageInfoLayoutCard.Accessibility accessibility;
        ImageInfoLayoutCard.Accessibility accessibility2;
        Cta action;
        Cta action2;
        Cta action3;
        Dimension dimension3;
        String name5;
        String name6;
        ImageInfoLayoutCard.ItemStyle image_style;
        com.swiggy.gandalf.widgets.v2.Dimension width4;
        com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference reference3;
        ImageInfoLayoutCard.ItemStyle image_style2;
        com.swiggy.gandalf.widgets.v2.Dimension width5;
        ImageInfoLayoutCard.ItemStyle image_style3;
        com.swiggy.gandalf.widgets.v2.Dimension width6;
        com.swiggy.gandalf.widgets.v2.Dimension.Type type3;
        Dimension dimension4;
        String name7;
        String name8;
        ImageInfoLayoutCard.ItemStyle image_style4;
        com.swiggy.gandalf.widgets.v2.Dimension height4;
        com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference reference4;
        ImageInfoLayoutCard.ItemStyle image_style5;
        com.swiggy.gandalf.widgets.v2.Dimension height5;
        ImageInfoLayoutCard.ItemStyle image_style6;
        com.swiggy.gandalf.widgets.v2.Dimension height6;
        com.swiggy.gandalf.widgets.v2.Dimension.Type type4;
        CollectionDiscoverCard collectionDiscoverCard;
        List<CreatorContent> creator_contents;
        RestaurantInfo info;
        RestaurantInfo info2;
        AnyMessage card_info;
        RestaurantInfo info3;
        CollectionDiscoverCard collectionDiscoverCard2 = (CollectionDiscoverCard) obj;
        collectionDiscoverCard2.getClass();
        ArrayList arrayList = new ArrayList();
        String str = "";
        for (CollectionDiscoverCard.CollectionCardInfo collectionCardInfo : collectionDiscoverCard2.getCards()) {
            ArrayList arrayList2 = new ArrayList();
            String strValueOf = "";
            for (DiscoverCardEntity discoverCardEntity : collectionCardInfo.getEntities()) {
                if (Intrinsics.e(discoverCardEntity.getRestaurant(), new Restaurant(null, null, null, null, null, null, null, null, null, 511, null)) || discoverCardEntity.getRestaurant() == null) {
                    collectionDiscoverCard = collectionDiscoverCard2;
                } else {
                    Restaurant restaurant = discoverCardEntity.getRestaurant();
                    if (restaurant == null || (info3 = restaurant.getInfo()) == null || (creator_contents = info3.getCreator_contents()) == null) {
                        creator_contents = EmptyList.f87280a;
                    }
                    if (creator_contents.isEmpty() || restaurant == null) {
                        collectionDiscoverCard = collectionDiscoverCard2;
                        Restaurant restaurant2 = discoverCardEntity.getRestaurant();
                        String id = (restaurant2 == null || (info2 = restaurant2.getInfo()) == null) ? null : info2.getId();
                        if (id == null) {
                            id = "";
                        }
                        Restaurant restaurant3 = discoverCardEntity.getRestaurant();
                        arrayList2.add(new in.swiggy.android.tejas.commons.f(id, (restaurant3 == null || (info = restaurant3.getInfo()) == null) ? false : info.getPromoted(), null));
                    } else {
                        for (CreatorContent creatorContent : creator_contents) {
                            RestaurantInfo info4 = restaurant.getInfo();
                            String id2 = info4 != null ? info4.getId() : null;
                            String str2 = id2 == null ? "" : id2;
                            RestaurantInfo info5 = restaurant.getInfo();
                            CollectionDiscoverCard collectionDiscoverCard3 = collectionDiscoverCard2;
                            arrayList2.add(new in.swiggy.android.tejas.commons.f(str2, info5 != null ? info5.getPromoted() : false, this.creatorContentTransformer.transform(creatorContent)));
                            collectionDiscoverCard2 = collectionDiscoverCard3;
                        }
                        collectionDiscoverCard = collectionDiscoverCard2;
                        RestaurantInfo info6 = restaurant.getInfo();
                        if (StringsKt.T(strValueOf) && info6 != null) {
                            CreatorContent.ContentCreative creative = info6.getCreator_contents().get(0).getCreative();
                            if (creative != null && (card_info = creative.getCard_info()) != null) {
                                ProtoAdapter<VideoCardInfo> protoAdapter = VideoCardInfo.ADAPTER;
                                if (card_info.unpackOrNull(protoAdapter) != null) {
                                    Cta cta = ((VideoCardInfo) card_info.unpack(protoAdapter)).getCta();
                                    String link = cta != null ? cta.getLink() : null;
                                    if (link == null) {
                                        link = "";
                                    }
                                    strValueOf = String.valueOf(Uri.parse(String.valueOf(Uri.parse(link).getQueryParameter("webview_url"))).getQueryParameter("collectionName"));
                                }
                            }
                        }
                    }
                    collectionDiscoverCard2 = collectionDiscoverCard;
                }
                collectionDiscoverCard2 = collectionDiscoverCard;
            }
            CollectionDiscoverCard collectionDiscoverCard4 = collectionDiscoverCard2;
            if (strValueOf.length() > 0) {
                str = StringsKt.T(str) ? "&collectionList=" + ((Object) strValueOf) : ((Object) str) + ":" + ((Object) strValueOf);
            }
            CollectionThumbnail thumbnail = collectionCardInfo.getThumbnail();
            CollectionThumbnail thumbnail2 = collectionCardInfo.getThumbnail();
            if ((thumbnail2 != null ? thumbnail2.getImage_style() : null) == null) {
                dimension3 = new Dimension(DimensionType.TYPE_INVALID, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, DimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID);
            } else {
                if (thumbnail == null || (image_style3 = thumbnail.getImage_style()) == null || (width6 = image_style3.getWidth()) == null || (type3 = width6.getType()) == null || (name5 = DimensionTypeKt.getName(type3)) == null) {
                    name5 = DimensionTypeKt.getName(com.swiggy.gandalf.widgets.v2.Dimension.Type.TYPE_INVALID.INSTANCE);
                }
                DimensionType dimensionTypeValueOf = DimensionType.valueOf(name5);
                float value_ = (thumbnail == null || (image_style2 = thumbnail.getImage_style()) == null || (width5 = image_style2.getWidth()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : width5.getValue_();
                if (thumbnail == null || (image_style = thumbnail.getImage_style()) == null || (width4 = image_style.getWidth()) == null || (reference3 = width4.getReference()) == null || (name6 = DimensionTypeKt.getName(reference3)) == null) {
                    name6 = DimensionTypeKt.getName(com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE);
                }
                dimension3 = new Dimension(dimensionTypeValueOf, value_, DimensionReference.valueOf(name6));
            }
            Dimension dimension5 = dimension3;
            CollectionThumbnail thumbnail3 = collectionCardInfo.getThumbnail();
            if ((thumbnail3 != null ? thumbnail3.getImage_style() : null) == null) {
                dimension4 = new Dimension(DimensionType.TYPE_INVALID, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, DimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID);
            } else {
                if (thumbnail == null || (image_style6 = thumbnail.getImage_style()) == null || (height6 = image_style6.getHeight()) == null || (type4 = height6.getType()) == null || (name7 = DimensionTypeKt.getName(type4)) == null) {
                    name7 = DimensionTypeKt.getName(com.swiggy.gandalf.widgets.v2.Dimension.Type.TYPE_INVALID.INSTANCE);
                }
                DimensionType dimensionTypeValueOf2 = DimensionType.valueOf(name7);
                float value_2 = (thumbnail == null || (image_style5 = thumbnail.getImage_style()) == null || (height5 = image_style5.getHeight()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : height5.getValue_();
                if (thumbnail == null || (image_style4 = thumbnail.getImage_style()) == null || (height4 = image_style4.getHeight()) == null || (reference4 = height4.getReference()) == null || (name8 = DimensionTypeKt.getName(reference4)) == null) {
                    name8 = DimensionTypeKt.getName(com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE);
                }
                dimension4 = new Dimension(dimensionTypeValueOf2, value_2, DimensionReference.valueOf(name8));
            }
            ItemStyle itemStyle = new ItemStyle(dimension5, dimension4, null, null, null, null, 60, null);
            String title = thumbnail != null ? thumbnail.getTitle() : null;
            if (title == null) {
                title = "";
            }
            String subtitle = thumbnail != null ? thumbnail.getSubtitle() : null;
            if (subtitle == null) {
                subtitle = "";
            }
            String image_id = thumbnail != null ? thumbnail.getImage_id() : null;
            if (image_id == null) {
                image_id = "";
            }
            arrayList.add(new CollectionDiscoveryCard(arrayList2, new in.swiggy.android.tejas.commons.listing.grid.model.CollectionThumbnail(title, subtitle, image_id, itemStyle), collectionCardInfo.getCollection_id()));
            collectionDiscoverCard2 = collectionDiscoverCard4;
        }
        CollectionDiscoverCard collectionDiscoverCard5 = collectionDiscoverCard2;
        DiscoverCardLayout layout = collectionDiscoverCard5.getLayout();
        if ((layout != null ? layout.getCard_style() : null) == null) {
            dimension = new Dimension(DimensionType.TYPE_INVALID, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, DimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID);
        } else {
            DiscoverCardLayout layout2 = collectionDiscoverCard5.getLayout();
            if (layout2 == null || (card_style3 = layout2.getCard_style()) == null || (width3 = card_style3.getWidth()) == null || (type = width3.getType()) == null || (name = DimensionTypeKt.getName(type)) == null) {
                name = DimensionTypeKt.getName(com.swiggy.gandalf.widgets.v2.Dimension.Type.TYPE_INVALID.INSTANCE);
            }
            DimensionType dimensionTypeValueOf3 = DimensionType.valueOf(name);
            DiscoverCardLayout layout3 = collectionDiscoverCard5.getLayout();
            float value_3 = (layout3 == null || (card_style2 = layout3.getCard_style()) == null || (width2 = card_style2.getWidth()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : width2.getValue_();
            DiscoverCardLayout layout4 = collectionDiscoverCard5.getLayout();
            if (layout4 == null || (card_style = layout4.getCard_style()) == null || (width = card_style.getWidth()) == null || (reference = width.getReference()) == null || (name2 = DimensionTypeKt.getName(reference)) == null) {
                name2 = DimensionTypeKt.getName(com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE);
            }
            dimension = new Dimension(dimensionTypeValueOf3, value_3, DimensionReference.valueOf(name2));
        }
        Dimension dimension6 = dimension;
        DiscoverCardLayout layout5 = collectionDiscoverCard5.getLayout();
        if ((layout5 != null ? layout5.getCard_style() : null) == null) {
            dimension2 = new Dimension(DimensionType.TYPE_INVALID, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, DimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID);
        } else {
            DiscoverCardLayout layout6 = collectionDiscoverCard5.getLayout();
            if (layout6 == null || (card_style6 = layout6.getCard_style()) == null || (height3 = card_style6.getHeight()) == null || (type2 = height3.getType()) == null || (name3 = DimensionTypeKt.getName(type2)) == null) {
                name3 = DimensionTypeKt.getName(com.swiggy.gandalf.widgets.v2.Dimension.Type.TYPE_INVALID.INSTANCE);
            }
            DimensionType dimensionTypeValueOf4 = DimensionType.valueOf(name3);
            DiscoverCardLayout layout7 = collectionDiscoverCard5.getLayout();
            float value_4 = (layout7 == null || (card_style5 = layout7.getCard_style()) == null || (height2 = card_style5.getHeight()) == null) ? 0.0f : height2.getValue_();
            DiscoverCardLayout layout8 = collectionDiscoverCard5.getLayout();
            if (layout8 == null || (card_style4 = layout8.getCard_style()) == null || (height = card_style4.getHeight()) == null || (reference2 = height.getReference()) == null || (name4 = DimensionTypeKt.getName(reference2)) == null) {
                name4 = DimensionTypeKt.getName(com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE);
            }
            dimension2 = new Dimension(dimensionTypeValueOf4, value_4, DimensionReference.valueOf(name4));
        }
        ItemStyle itemStyle2 = new ItemStyle(dimension6, dimension2, null, null, null, null, 60, null);
        DiscoverCardLayout layout9 = collectionDiscoverCard5.getLayout();
        if (layout9 == null || (cornerRadius = layout9.getCard_corner_radius()) == null) {
            cornerRadius = new Layout.CornerRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        CornerRadius cornerRadius2 = new CornerRadius(cornerRadius.getTop_left(), cornerRadius.getTop_right(), cornerRadius.getBottom_left(), cornerRadius.getBottom_right());
        ImageInfoLayoutCard.ImageCardInfo view_more = collectionDiscoverCard5.getView_more();
        String image_id2 = view_more != null ? view_more.getImage_id() : null;
        if (image_id2 == null || StringsKt.T(image_id2)) {
            gridImageItem = null;
        } else {
            ImageInfoLayoutCard.ImageCardInfo view_more2 = collectionDiscoverCard5.getView_more();
            String link2 = (view_more2 == null || (action3 = view_more2.getAction()) == null) ? null : action3.getLink();
            String str3 = link2 == null ? "" : link2;
            String text = (view_more2 == null || (action2 = view_more2.getAction()) == null) ? null : action2.getText();
            String str4 = text == null ? "" : text;
            String type5 = (view_more2 == null || (action = view_more2.getAction()) == null) ? null : action.getType();
            CTA cta2 = new CTA(str3, str4, type5 == null ? "" : type5, null, null, null, null, null, null, null, null, null, 4088, null);
            String id3 = view_more2 != null ? view_more2.getId() : null;
            String str5 = id3 == null ? "" : id3;
            String image_id3 = view_more2 != null ? view_more2.getImage_id() : null;
            String str6 = image_id3 == null ? "" : image_id3;
            String entity_type = view_more2 != null ? view_more2.getEntity_type() : null;
            String str7 = entity_type == null ? "" : entity_type;
            boolean is_frequency_capping_enabled = view_more2 != null ? view_more2.getIs_frequency_capping_enabled() : false;
            in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
            if (view_more2 == null || (analytics = view_more2.getAnalytics()) == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
            String alt_text = (view_more2 == null || (accessibility2 = view_more2.getAccessibility()) == null) ? null : accessibility2.getAlt_text();
            String str8 = alt_text == null ? "" : alt_text;
            String alt_text_cta = (view_more2 == null || (accessibility = view_more2.getAccessibility()) == null) ? null : accessibility.getAlt_text_cta();
            String str9 = alt_text_cta == null ? "" : alt_text_cta;
            in.swiggy.android.tejas.commons.transformers.c cVar2 = this.slaDetailsTransformer;
            if (view_more2 == null || (slaDetails = view_more2.getSla_details()) == null) {
                slaDetails = new ImageInfoLayoutCard.SlaDetails(null, null, null, null, null, 31, null);
            }
            SlaDetails slaDetails2 = (SlaDetails) cVar2.transform(slaDetails);
            in.swiggy.android.tejas.commons.transformers.c cVar3 = this.frequencyCappingTransformer;
            if (view_more2 == null || (frequencyCapping = view_more2.getFrequency_capping()) == null) {
                frequencyCapping = new FrequencyCapping(false, null, null, 7, null);
            }
            in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCapping2 = (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar3.transform(frequencyCapping);
            boolean is_manual_ads = view_more2 != null ? view_more2.getIs_manual_ads() : false;
            in.swiggy.android.tejas.commons.transformers.c cVar4 = this.clusterThemeTypeTransformer;
            if (view_more2 == null || (theme_type = view_more2.getTheme_type()) == null) {
                theme_type = ThemeType.THEME_TYPE_INVALID.INSTANCE;
            }
            ClusterThemeType clusterThemeType = (ClusterThemeType) cVar4.transform(theme_type);
            in.swiggy.android.tejas.commons.transformers.c cVar5 = this.mediaInfoOverlayTransformer;
            if (view_more2 == null || (mediaInfoOverlay = view_more2.getOverlay()) == null) {
                mediaInfoOverlay = new MediaInfoOverlay(null, null, null, null, null, null, null, 127, null);
            }
            MediaInfoOverlayEntity mediaInfoOverlayEntity = (MediaInfoOverlayEntity) cVar5.transform(mediaInfoOverlay);
            String ad_unit_id = view_more2 != null ? view_more2.getAd_unit_id() : null;
            String str10 = ad_unit_id == null ? "" : ad_unit_id;
            if (view_more2 == null || (ad_provider_type = view_more2.getAd_provider_type()) == null) {
                ad_provider_type = AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE;
            }
            in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType = (!Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE) && Intrinsics.e(ad_provider_type, AdProviderType.AD_PROVIDER_TYPE_AD_MOB.INSTANCE)) ? in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.GoogleAdMob : in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType.None;
            in.swiggy.android.tejas.commons.listing.grid.model.AdProviderType adProviderType2 = adProviderType;
            in.swiggy.android.tejas.commons.transformers.c cVar6 = this.thirdPartyAdsTrackerTransformer;
            if (view_more2 == null || (externalMarketing = view_more2.getExternal_marketing()) == null) {
                externalMarketing = new ExternalMarketing(null, null, null, 7, null);
            }
            gridImageItem = new GridImageItem(str5, str6, cta2, str7, is_frequency_capping_enabled, analyticsData, str8, str9, slaDetails2, frequencyCapping2, is_manual_ads, (ThirdPartyAdsTracker) cVar6.transform(externalMarketing), null, null, adProviderType2, clusterThemeType, null, mediaInfoOverlayEntity, null, null, null, str10, null, 6107136, null);
        }
        return new GridCollectionDiscoveryCardSection(arrayList, itemStyle2, cornerRadius2, str, gridImageItem);
    }
}
