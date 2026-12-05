package in.swiggy.android.tejas.feature.search.suggestions.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestion;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.IconType;
import com.swiggy.gandalf.widgets.v2.Offer;
import com.swiggy.gandalf.widgets.v2.Orderability;
import com.swiggy.gandalf.widgets.v2.OrderabilityCommunication;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.SuggestionType;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.BadgeType;
import in.swiggy.android.instamart_base.product.Icon;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.feature.search.suggestions.model.SubCategoryIcon;
import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final b badgeTransformer;

    @NotNull
    private final ContainerStyleV2Transformer containerStyleV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fontTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c inlineWidgets;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offersTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c subCategoryIconTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar, i iVar, in.swiggy.android.tejas.commons.transformers.c cVar2, h hVar, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.tejas.commons.transformers.c cVar4, f fVar, ContainerStyleV2Transformer containerStyleV2Transformer, b bVar) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.ctaTransformer = cVar;
        this.offersTransformer = iVar;
        this.fontTransformer = cVar2;
        this.subCategoryIconTransformer = hVar;
        this.analyticsTransformer = cVar3;
        this.textInfoTransformer = cVar4;
        this.inlineWidgets = fVar;
        this.containerStyleV2Transformer = containerStyleV2Transformer;
        this.badgeTransformer = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e5 A[Catch: Exception -> 0x00f2, TryCatch #0 {Exception -> 0x00f2, blocks: (B:41:0x00da, B:47:0x00ec, B:44:0x00df, B:46:0x00e5), top: B:125:0x00da }] */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.search.suggestions.model.b transform(GlobalAutoSuggestion globalAutoSuggestion) {
        SuggestionsType suggestionsTypeValueOf;
        List<String> colours;
        globalAutoSuggestion.getClass();
        List<Offer> offers = globalAutoSuggestion.getOffers();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = offers.iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.search.suggestions.model.h hVar = (in.swiggy.android.tejas.feature.search.suggestions.model.h) this.offersTransformer.transform((Offer) it.next());
            if (hVar != null) {
                arrayList.add(hVar);
            }
        }
        OrderabilityCommunication orderxability_communication = globalAutoSuggestion.getOrderxability_communication();
        in.swiggy.android.tejas.feature.search.suggestions.model.g gVar = (Intrinsics.e(orderxability_communication, new OrderabilityCommunication(null, null, null, null, 15, null)) || orderxability_communication == null) ? null : new in.swiggy.android.tejas.feature.search.suggestions.model.g(orderxability_communication.getText(), orderxability_communication.getText_colour(), orderxability_communication.getIcon_id());
        Orderability orderability = globalAutoSuggestion.getOrderability();
        in.swiggy.android.tejas.feature.search.suggestions.model.i iVar = (Intrinsics.e(orderability, new Orderability(false, false, null, null, null, 31, null)) || orderability == null) ? null : new in.swiggy.android.tejas.feature.search.suggestions.model.i(orderability.getServiceability(), orderability.getAvailability(), orderability.getDelivery_time(), Intrinsics.e(orderability.getIcon_type(), IconType.ICON_TYPE_EXPRESS.INSTANCE) ? in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType.ICON_TYPE_EXPRESS : in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType.ICON_TYPE_INVALID);
        Padding container_padding = globalAutoSuggestion.getContainer_padding();
        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float left = container_padding != null ? container_padding.getLeft() : 0.0f;
        Padding container_padding2 = globalAutoSuggestion.getContainer_padding();
        float top = container_padding2 != null ? container_padding2.getTop() : 0.0f;
        Padding container_padding3 = globalAutoSuggestion.getContainer_padding();
        float right = container_padding3 != null ? container_padding3.getRight() : 0.0f;
        Padding container_padding4 = globalAutoSuggestion.getContainer_padding();
        if (container_padding4 != null) {
            bottom = container_padding4.getBottom();
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Padding padding = new in.swiggy.android.tejas.commons.listing.grid.model.Padding(left, top, right, bottom);
        SuggestionType suggestion_type = globalAutoSuggestion.getSuggestion_type();
        String string = "UNRECOGNIZED";
        if (suggestion_type != null) {
            try {
                if (!(suggestion_type instanceof SuggestionType.Unrecognized)) {
                    string = suggestion_type.toString();
                }
                if (string == null) {
                    SuggestionType.SUGGESTION_TYPE_INVALID.INSTANCE.getClass();
                    string = "SUGGESTION_TYPE_INVALID";
                }
                suggestionsTypeValueOf = SuggestionsType.valueOf(string);
            } catch (Exception unused) {
                suggestionsTypeValueOf = SuggestionsType.SUGGESTION_TYPE_INVALID;
            }
        } else {
            SuggestionType.SUGGESTION_TYPE_INVALID.INSTANCE.getClass();
            string = "SUGGESTION_TYPE_INVALID";
            suggestionsTypeValueOf = SuggestionsType.valueOf(string);
        }
        String category = globalAutoSuggestion.getCategory();
        String category_color = globalAutoSuggestion.getCategory_color();
        LabelFont labelFont = (LabelFont) this.fontTransformer.transform(globalAutoSuggestion.getCategory_font());
        String sub_category = globalAutoSuggestion.getSub_category();
        String sub_category_color = globalAutoSuggestion.getSub_category_color();
        String text = globalAutoSuggestion.getText();
        String highlighted_text = globalAutoSuggestion.getHighlighted_text();
        String highlight_pre_string = globalAutoSuggestion.getHighlight_pre_string();
        String highlight_post_string = globalAutoSuggestion.getHighlight_post_string();
        String price = globalAutoSuggestion.getPrice();
        String discount = globalAutoSuggestion.getDiscount();
        String cloudinary_id = globalAutoSuggestion.getCloudinary_id();
        String location = globalAutoSuggestion.getLocation();
        String rating = globalAutoSuggestion.getRating();
        String ratings_count = globalAutoSuggestion.getRatings_count();
        String distance = globalAutoSuggestion.getDistance();
        String additional_info = globalAutoSuggestion.getAdditional_info();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta cta = globalAutoSuggestion.getCta();
        CTA cta2 = (CTA) cVar.transform(cta == null ? new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null) : cta);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.ctaTransformer;
        Cta secondary_cta = globalAutoSuggestion.getSecondary_cta();
        CTA cta3 = (CTA) cVar2.transform(secondary_cta == null ? new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null) : secondary_cta);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ctaTransformer;
        Cta tertiary_cta = globalAutoSuggestion.getTertiary_cta();
        if (tertiary_cta == null) {
            tertiary_cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta4 = (CTA) cVar3.transform(tertiary_cta);
        boolean is_disabled = globalAutoSuggestion.getIs_disabled();
        LabelFont labelFont2 = (LabelFont) this.fontTransformer.transform(globalAutoSuggestion.getSub_category_font());
        String leading_image_id = globalAutoSuggestion.getLeading_image_id();
        SubCategoryIcon subCategoryIcon = (SubCategoryIcon) this.subCategoryIconTransformer.transform(globalAutoSuggestion.getSub_category_icon());
        GradientStyle gradient = globalAutoSuggestion.getGradient();
        if (gradient == null || (colours = gradient.getColours()) == null) {
            colours = EmptyList.f87280a;
        }
        List<String> list = colours;
        int corner_radius = globalAutoSuggestion.getCorner_radius();
        List<GlobalAutoSuggestion> nested_suggestions = globalAutoSuggestion.getNested_suggestions();
        ArrayList arrayList2 = new ArrayList();
        for (GlobalAutoSuggestion globalAutoSuggestion2 : nested_suggestions) {
            int i2 = corner_radius;
            SuggestionsType suggestionsType = suggestionsTypeValueOf;
            in.swiggy.android.tejas.feature.search.suggestions.model.b bVarTransform = transform(globalAutoSuggestion2);
            in.swiggy.android.tejas.commons.transformers.c cVar4 = this.analyticsTransformer;
            Analytics analytics = globalAutoSuggestion2.getAnalytics();
            AnalyticsData analyticsData = (AnalyticsData) cVar4.transform(analytics == null ? new Analytics(null, null, null, null, null, null, null, 0, null, 511, null) : analytics);
            in.swiggy.android.tejas.feature.search.suggestions.model.f fVar = analyticsData == null ? null : new in.swiggy.android.tejas.feature.search.suggestions.model.f(bVarTransform, analyticsData, 2);
            if (fVar != null) {
                arrayList2.add(fVar);
            }
            suggestionsTypeValueOf = suggestionsType;
            corner_radius = i2;
            category_color = category_color;
            category = category;
        }
        int i3 = corner_radius;
        SuggestionsType suggestionsType2 = suggestionsTypeValueOf;
        String variant_type = globalAutoSuggestion.getVariant_type();
        String background_color = globalAutoSuggestion.getBackground_color();
        String intent_text = globalAutoSuggestion.getIntent_text();
        String plan_type = globalAutoSuggestion.getPlan_type();
        String restaurant_id = globalAutoSuggestion.getRestaurant_id();
        boolean is_promoted = globalAutoSuggestion.getIs_promoted();
        String ad_tracking_id = globalAutoSuggestion.getAd_tracking_id();
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.textInfoTransformer;
        TextInfo subtext = globalAutoSuggestion.getSubtext();
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar5.transform(subtext == null ? new TextInfo(null, null, null, false, null, null, null, 127, null) : subtext);
        ContainerStyleV2Transformer containerStyleV2Transformer = this.containerStyleV2Transformer;
        ContainerStyle container_style = globalAutoSuggestion.getContainer_style();
        if (container_style == null) {
            container_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        ContainerStyleV2 containerStyleV2Transform = containerStyleV2Transformer.transform(container_style);
        in.swiggy.android.tejas.commons.transformers.c cVar6 = this.analyticsTransformer;
        Analytics analytics2 = globalAutoSuggestion.getAnalytics();
        AnalyticsData analyticsData2 = (AnalyticsData) cVar6.transform(analytics2 == null ? new Analytics(null, null, null, null, null, null, null, 0, null, 511, null) : analytics2);
        SuggestionsType suggestionsType3 = suggestionsType2;
        String entity_id = globalAutoSuggestion.getEntity_id();
        in.swiggy.android.tejas.commons.transformers.c cVar7 = this.inlineWidgets;
        GlobalAutoSuggestion.InlineWidgets inline_widgets = globalAutoSuggestion.getInline_widgets();
        in.swiggy.android.tejas.feature.search.suggestions.model.e eVar = (in.swiggy.android.tejas.feature.search.suggestions.model.e) cVar7.transform(inline_widgets == null ? new GlobalAutoSuggestion.InlineWidgets(false, null, null, false, null, null, null, null, null, 511, null) : inline_widgets);
        List<GlobalAutoSuggestion.Badge> badges = globalAutoSuggestion.getBadges();
        ArrayList arrayList3 = new ArrayList();
        for (Iterator it2 = badges.iterator(); it2.hasNext(); it2 = it2) {
            arrayList3.add(this.badgeTransformer.transform((GlobalAutoSuggestion.Badge) it2.next()));
            suggestionsType3 = suggestionsType3;
        }
        SuggestionsType suggestionsType4 = suggestionsType3;
        List<GlobalAutoSuggestion.Badge> badges2 = globalAutoSuggestion.getBadges();
        ArrayList arrayList4 = new ArrayList(b0.q(badges2, 10));
        Iterator it3 = badges2.iterator();
        while (it3.hasNext()) {
            GlobalAutoSuggestion.Badge badge = (GlobalAutoSuggestion.Badge) it3.next();
            Iterator it4 = it3;
            arrayList4.add(new Badge(badge.getText(), badge.getText_color(), badge.getBackground_color(), Intrinsics.e(badge.getType(), GlobalAutoSuggestion.Badge.BadgeType.BADGE_TYPE_AD.INSTANCE) ? BadgeType.BADGE_TYPE_AD : BadgeType.BADGE_TYPE_INVALID, (Icon) null, 16, (DefaultConstructorMarker) null));
            it3 = it4;
        }
        String special_highlight_pre_string = globalAutoSuggestion.getSpecial_highlight_pre_string();
        String str = special_highlight_pre_string.length() > 0 ? special_highlight_pre_string : null;
        String special_highlight_post_string = globalAutoSuggestion.getSpecial_highlight_post_string();
        String str2 = special_highlight_post_string.length() > 0 ? special_highlight_post_string : null;
        String special_highlight_color = globalAutoSuggestion.getSpecial_highlight_color();
        return new in.swiggy.android.tejas.feature.search.suggestions.model.b(suggestionsType4, category, category_color, labelFont, sub_category, labelFont2, sub_category_color, text, highlighted_text, highlight_pre_string, highlight_post_string, price, discount, cloudinary_id, location, rating, ratings_count, distance, additional_info, cta2, cta3, is_disabled, gVar, iVar, arrayList, leading_image_id, subCategoryIcon, list, Integer.valueOf(i3), padding, arrayList2, variant_type, background_color, intent_text, plan_type, restaurant_id, Boolean.valueOf(is_promoted), ad_tracking_id, textInfoV2, containerStyleV2Transform, cta4, analyticsData2, entity_id, eVar, arrayList3, arrayList4, str, str2, special_highlight_color.length() > 0 ? special_highlight_color : null, 0, 4096);
    }
}
