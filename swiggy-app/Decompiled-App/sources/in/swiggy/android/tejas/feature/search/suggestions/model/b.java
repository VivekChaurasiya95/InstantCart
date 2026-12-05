package in.swiggy.android.tejas.feature.search.suggestions.model;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final String adTrackingId;
    private final String additionalInfo;
    private final AnalyticsData analytics;
    private final String backgroundColor;
    private final List<String> backgroundColors;
    private final List<a> badges;
    private final List<Badge> badgesList;
    private final String category;
    private final String categoryColor;
    private final LabelFont categoryFont;
    private final String cloudinaryId;
    private final g communication;
    private final Padding containerPadding;
    private final ContainerStyleV2 containerStyle;
    private final Integer cornerRadius;
    private CTA cta;
    private final boolean disabled;
    private final String discount;
    private final String distance;
    private final String entityId;
    private final String highlightedPostString;
    private final String highlightedPreString;
    private final String highlightedText;
    private final e inlineWidget;
    private final String intentText;
    private final boolean isInlineWidget;
    private final Boolean isPromoted;
    private final String leadingImageId;
    private final String location;
    private final List<f> nestedSuggestions;
    private final List<h> offers;
    private final i orderability;
    private final String planType;
    private final String price;
    private final String rating;
    private final String ratingCounts;
    private final String restaurantId;
    private final CTA secondaryCta;
    private final String specialHighlightColor;
    private final String specialHighlightPostString;
    private final String specialHighlightPreString;
    private final String subCategory;
    private final String subCategoryColor;
    private final LabelFont subCategoryFont;
    private final SubCategoryIcon subCategoryIcon;
    private final TextInfoV2 subText;
    private final CTA tertiaryCta;
    private final String text;
    private final SuggestionsType type;
    private final String variantType;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ b(SuggestionsType suggestionsType, String str, String str2, LabelFont labelFont, String str3, LabelFont labelFont2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, CTA cta, CTA cta2, boolean z, g gVar, i iVar, ArrayList arrayList, String str17, SubCategoryIcon subCategoryIcon, List list, Integer num, Padding padding, List list2, String str18, String str19, String str20, String str21, String str22, Boolean bool, String str23, TextInfoV2 textInfoV2, ContainerStyleV2 containerStyleV2, CTA cta3, AnalyticsData analyticsData, String str24, e eVar, ArrayList arrayList2, ArrayList arrayList3, String str25, String str26, String str27, int i2, int i3) {
        SuggestionsType suggestionsType2 = (i2 & 1) != 0 ? null : suggestionsType;
        String str28 = (i2 & 2) != 0 ? null : str;
        String str29 = (i2 & 4) != 0 ? null : str2;
        LabelFont labelFont3 = (i2 & 8) != 0 ? null : labelFont;
        String str30 = (i2 & 16) != 0 ? null : str3;
        LabelFont labelFont4 = (i2 & 32) != 0 ? null : labelFont2;
        String str31 = (i2 & 64) != 0 ? null : str4;
        String str32 = (i2 & 128) != 0 ? null : str5;
        String str33 = (i2 & 256) != 0 ? null : str6;
        String str34 = (i2 & 512) != 0 ? null : str7;
        String str35 = (i2 & 1024) != 0 ? null : str8;
        String str36 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str9;
        String str37 = (i2 & 4096) != 0 ? null : str10;
        String str38 = (i2 & 8192) != 0 ? null : str11;
        SuggestionsType suggestionsType3 = suggestionsType2;
        String str39 = (i2 & 16384) != 0 ? null : str12;
        String str40 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : str13;
        String str41 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : str14;
        String str42 = (i2 & 131072) != 0 ? null : str15;
        String str43 = (i2 & 262144) != 0 ? null : str16;
        CTA cta4 = (i2 & 524288) != 0 ? null : cta;
        CTA cta5 = (i2 & 1048576) != 0 ? null : cta2;
        boolean z2 = (i2 & 2097152) != 0 ? false : z;
        g gVar2 = (i2 & 4194304) != 0 ? null : gVar;
        i iVar2 = (i2 & 8388608) != 0 ? null : iVar;
        ArrayList arrayList4 = (i2 & 16777216) != 0 ? null : arrayList;
        String str44 = (i2 & 33554432) != 0 ? null : str17;
        SubCategoryIcon subCategoryIcon2 = (i2 & 67108864) != 0 ? null : subCategoryIcon;
        List list3 = (i2 & 134217728) != 0 ? null : list;
        Integer num2 = (i2 & 268435456) != 0 ? null : num;
        Padding padding2 = (i2 & 536870912) != 0 ? null : padding;
        List list4 = (i2 & 1073741824) != 0 ? null : list2;
        String str45 = (i2 & Integer.MIN_VALUE) != 0 ? null : str18;
        String str46 = (i3 & 1) != 0 ? null : str19;
        String str47 = (i3 & 2) != 0 ? null : str20;
        String str48 = (i3 & 4) != 0 ? null : str21;
        String str49 = (i3 & 8) != 0 ? null : str22;
        Boolean bool2 = (i3 & 16) != 0 ? Boolean.FALSE : bool;
        String str50 = (i3 & 32) != 0 ? null : str23;
        TextInfoV2 textInfoV3 = (i3 & 64) != 0 ? null : textInfoV2;
        String str51 = str45;
        ContainerStyleV2 containerStyleV3 = (i3 & 128) != 0 ? null : containerStyleV2;
        String str52 = str28;
        String str53 = str29;
        LabelFont labelFont5 = labelFont3;
        String str54 = str30;
        LabelFont labelFont6 = labelFont4;
        String str55 = str31;
        String str56 = str32;
        String str57 = str33;
        String str58 = str34;
        String str59 = str35;
        String str60 = str36;
        String str61 = str37;
        this(suggestionsType3, str52, str53, labelFont5, str54, labelFont6, str55, str56, str57, str58, str59, str60, str61, str38, str39, str40, str41, str42, str43, cta4, cta5, z2, gVar2, iVar2, arrayList4, str44, subCategoryIcon2, list3, num2, padding2, list4, str51, str46, str47, str48, str49, bool2, str50, textInfoV3, containerStyleV3, (i3 & 256) != 0 ? null : cta3, (i3 & 512) != 0 ? null : analyticsData, (i3 & 1024) != 0 ? null : str24, (i3 & Barcode.FORMAT_PDF417) != 0 ? null : eVar, false, (i3 & 8192) != 0 ? null : arrayList2, (i3 & 16384) != 0 ? null : arrayList3, (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : str25, (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : str26, (i3 & 131072) != 0 ? null : str27);
    }

    public static b a(b bVar) {
        SuggestionsType suggestionsType = bVar.type;
        String str = bVar.category;
        String str2 = bVar.categoryColor;
        LabelFont labelFont = bVar.categoryFont;
        String str3 = bVar.subCategory;
        LabelFont labelFont2 = bVar.subCategoryFont;
        String str4 = bVar.subCategoryColor;
        String str5 = bVar.text;
        String str6 = bVar.highlightedText;
        String str7 = bVar.highlightedPreString;
        String str8 = bVar.highlightedPostString;
        String str9 = bVar.price;
        String str10 = bVar.discount;
        String str11 = bVar.cloudinaryId;
        String str12 = bVar.location;
        String str13 = bVar.rating;
        String str14 = bVar.ratingCounts;
        String str15 = bVar.distance;
        String str16 = bVar.additionalInfo;
        CTA cta = bVar.cta;
        CTA cta2 = bVar.secondaryCta;
        boolean z = bVar.disabled;
        g gVar = bVar.communication;
        i iVar = bVar.orderability;
        List<h> list = bVar.offers;
        String str17 = bVar.leadingImageId;
        SubCategoryIcon subCategoryIcon = bVar.subCategoryIcon;
        List<String> list2 = bVar.backgroundColors;
        Integer num = bVar.cornerRadius;
        Padding padding = bVar.containerPadding;
        List<f> list3 = bVar.nestedSuggestions;
        String str18 = bVar.variantType;
        String str19 = bVar.backgroundColor;
        String str20 = bVar.intentText;
        String str21 = bVar.planType;
        String str22 = bVar.restaurantId;
        Boolean bool = bVar.isPromoted;
        String str23 = bVar.adTrackingId;
        TextInfoV2 textInfoV2 = bVar.subText;
        ContainerStyleV2 containerStyleV2 = bVar.containerStyle;
        CTA cta3 = bVar.tertiaryCta;
        AnalyticsData analyticsData = bVar.analytics;
        String str24 = bVar.entityId;
        e eVar = bVar.inlineWidget;
        List<a> list4 = bVar.badges;
        List<Badge> list5 = bVar.badgesList;
        String str25 = bVar.specialHighlightPreString;
        String str26 = bVar.specialHighlightPostString;
        String str27 = bVar.specialHighlightColor;
        bVar.getClass();
        return new b(suggestionsType, str, str2, labelFont, str3, labelFont2, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, cta, cta2, z, gVar, iVar, list, str17, subCategoryIcon, list2, num, padding, list3, str18, str19, str20, str21, str22, bool, str23, textInfoV2, containerStyleV2, cta3, analyticsData, str24, eVar, true, list4, list5, str25, str26, str27);
    }

    public final List A() {
        return this.nestedSuggestions;
    }

    public final List B() {
        return this.offers;
    }

    public final i C() {
        return this.orderability;
    }

    public final String D() {
        return this.planType;
    }

    public final String E() {
        return this.price;
    }

    public final String F() {
        return this.rating;
    }

    public final String G() {
        return this.ratingCounts;
    }

    public final String H() {
        return this.restaurantId;
    }

    public final CTA I() {
        return this.secondaryCta;
    }

    public final String J() {
        return this.specialHighlightColor;
    }

    public final String K() {
        return this.specialHighlightPostString;
    }

    public final String L() {
        return this.specialHighlightPreString;
    }

    public final String M() {
        return this.subCategory;
    }

    public final String N() {
        return this.subCategoryColor;
    }

    public final LabelFont O() {
        return this.subCategoryFont;
    }

    public final SubCategoryIcon P() {
        return this.subCategoryIcon;
    }

    public final TextInfoV2 Q() {
        return this.subText;
    }

    public final CTA R() {
        return this.tertiaryCta;
    }

    public final String S() {
        return this.text;
    }

    public final SuggestionsType T() {
        return this.type;
    }

    public final String U() {
        return this.variantType;
    }

    public final boolean V() {
        return this.isInlineWidget;
    }

    public final Boolean W() {
        return this.isPromoted;
    }

    public final String b() {
        return this.additionalInfo;
    }

    public final AnalyticsData c() {
        return this.analytics;
    }

    public final String d() {
        return this.backgroundColor;
    }

    public final List e() {
        return this.backgroundColors;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.type == bVar.type && Intrinsics.e(this.category, bVar.category) && Intrinsics.e(this.categoryColor, bVar.categoryColor) && this.categoryFont == bVar.categoryFont && Intrinsics.e(this.subCategory, bVar.subCategory) && this.subCategoryFont == bVar.subCategoryFont && Intrinsics.e(this.subCategoryColor, bVar.subCategoryColor) && Intrinsics.e(this.text, bVar.text) && Intrinsics.e(this.highlightedText, bVar.highlightedText) && Intrinsics.e(this.highlightedPreString, bVar.highlightedPreString) && Intrinsics.e(this.highlightedPostString, bVar.highlightedPostString) && Intrinsics.e(this.price, bVar.price) && Intrinsics.e(this.discount, bVar.discount) && Intrinsics.e(this.cloudinaryId, bVar.cloudinaryId) && Intrinsics.e(this.location, bVar.location) && Intrinsics.e(this.rating, bVar.rating) && Intrinsics.e(this.ratingCounts, bVar.ratingCounts) && Intrinsics.e(this.distance, bVar.distance) && Intrinsics.e(this.additionalInfo, bVar.additionalInfo) && Intrinsics.e(this.cta, bVar.cta) && Intrinsics.e(this.secondaryCta, bVar.secondaryCta) && this.disabled == bVar.disabled && Intrinsics.e(this.communication, bVar.communication) && Intrinsics.e(this.orderability, bVar.orderability) && Intrinsics.e(this.offers, bVar.offers) && Intrinsics.e(this.leadingImageId, bVar.leadingImageId) && this.subCategoryIcon == bVar.subCategoryIcon && Intrinsics.e(this.backgroundColors, bVar.backgroundColors) && Intrinsics.e(this.cornerRadius, bVar.cornerRadius) && Intrinsics.e(this.containerPadding, bVar.containerPadding) && Intrinsics.e(this.nestedSuggestions, bVar.nestedSuggestions) && Intrinsics.e(this.variantType, bVar.variantType) && Intrinsics.e(this.backgroundColor, bVar.backgroundColor) && Intrinsics.e(this.intentText, bVar.intentText) && Intrinsics.e(this.planType, bVar.planType) && Intrinsics.e(this.restaurantId, bVar.restaurantId) && Intrinsics.e(this.isPromoted, bVar.isPromoted) && Intrinsics.e(this.adTrackingId, bVar.adTrackingId) && Intrinsics.e(this.subText, bVar.subText) && Intrinsics.e(this.containerStyle, bVar.containerStyle) && Intrinsics.e(this.tertiaryCta, bVar.tertiaryCta) && Intrinsics.e(this.analytics, bVar.analytics) && Intrinsics.e(this.entityId, bVar.entityId) && Intrinsics.e(this.inlineWidget, bVar.inlineWidget) && this.isInlineWidget == bVar.isInlineWidget && Intrinsics.e(this.badges, bVar.badges) && Intrinsics.e(this.badgesList, bVar.badgesList) && Intrinsics.e(this.specialHighlightPreString, bVar.specialHighlightPreString) && Intrinsics.e(this.specialHighlightPostString, bVar.specialHighlightPostString) && Intrinsics.e(this.specialHighlightColor, bVar.specialHighlightColor);
    }

    public final List f() {
        return this.badges;
    }

    public final List g() {
        return this.badgesList;
    }

    public final String h() {
        return this.category;
    }

    public final int hashCode() {
        SuggestionsType suggestionsType = this.type;
        int iHashCode = (suggestionsType == null ? 0 : suggestionsType.hashCode()) * 31;
        String str = this.category;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.categoryColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LabelFont labelFont = this.categoryFont;
        int iHashCode4 = (iHashCode3 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        String str3 = this.subCategory;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LabelFont labelFont2 = this.subCategoryFont;
        int iHashCode6 = (iHashCode5 + (labelFont2 == null ? 0 : labelFont2.hashCode())) * 31;
        String str4 = this.subCategoryColor;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.text;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.highlightedText;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.highlightedPreString;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.highlightedPostString;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.price;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.discount;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.cloudinaryId;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.location;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.rating;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.ratingCounts;
        int iHashCode17 = (iHashCode16 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.distance;
        int iHashCode18 = (iHashCode17 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.additionalInfo;
        int iHashCode19 = (iHashCode18 + (str16 == null ? 0 : str16.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode20 = (iHashCode19 + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        int iC = w.c((iHashCode20 + (cta2 == null ? 0 : cta2.hashCode())) * 31, 31, this.disabled);
        g gVar = this.communication;
        int iHashCode21 = (iC + (gVar == null ? 0 : gVar.hashCode())) * 31;
        i iVar = this.orderability;
        int iHashCode22 = (iHashCode21 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        List<h> list = this.offers;
        int iHashCode23 = (iHashCode22 + (list == null ? 0 : list.hashCode())) * 31;
        String str17 = this.leadingImageId;
        int iHashCode24 = (iHashCode23 + (str17 == null ? 0 : str17.hashCode())) * 31;
        SubCategoryIcon subCategoryIcon = this.subCategoryIcon;
        int iHashCode25 = (iHashCode24 + (subCategoryIcon == null ? 0 : subCategoryIcon.hashCode())) * 31;
        List<String> list2 = this.backgroundColors;
        int iHashCode26 = (iHashCode25 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.cornerRadius;
        int iHashCode27 = (iHashCode26 + (num == null ? 0 : num.hashCode())) * 31;
        Padding padding = this.containerPadding;
        int iHashCode28 = (iHashCode27 + (padding == null ? 0 : padding.hashCode())) * 31;
        List<f> list3 = this.nestedSuggestions;
        int iHashCode29 = (iHashCode28 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str18 = this.variantType;
        int iHashCode30 = (iHashCode29 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.backgroundColor;
        int iHashCode31 = (iHashCode30 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.intentText;
        int iHashCode32 = (iHashCode31 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.planType;
        int iHashCode33 = (iHashCode32 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.restaurantId;
        int iHashCode34 = (iHashCode33 + (str22 == null ? 0 : str22.hashCode())) * 31;
        Boolean bool = this.isPromoted;
        int iHashCode35 = (iHashCode34 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str23 = this.adTrackingId;
        int iHashCode36 = (iHashCode35 + (str23 == null ? 0 : str23.hashCode())) * 31;
        TextInfoV2 textInfoV2 = this.subText;
        int iHashCode37 = (iHashCode36 + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        int iHashCode38 = (iHashCode37 + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode())) * 31;
        CTA cta3 = this.tertiaryCta;
        int iHashCode39 = (iHashCode38 + (cta3 == null ? 0 : cta3.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode40 = (iHashCode39 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str24 = this.entityId;
        int iHashCode41 = (iHashCode40 + (str24 == null ? 0 : str24.hashCode())) * 31;
        e eVar = this.inlineWidget;
        int iC2 = w.c((iHashCode41 + (eVar == null ? 0 : eVar.hashCode())) * 31, 31, this.isInlineWidget);
        List<a> list4 = this.badges;
        int iHashCode42 = (iC2 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<Badge> list5 = this.badgesList;
        int iHashCode43 = (iHashCode42 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str25 = this.specialHighlightPreString;
        int iHashCode44 = (iHashCode43 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.specialHighlightPostString;
        int iHashCode45 = (iHashCode44 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.specialHighlightColor;
        return iHashCode45 + (str27 != null ? str27.hashCode() : 0);
    }

    public final String i() {
        return this.categoryColor;
    }

    public final LabelFont j() {
        return this.categoryFont;
    }

    public final String k() {
        return this.cloudinaryId;
    }

    public final g l() {
        return this.communication;
    }

    public final Padding m() {
        return this.containerPadding;
    }

    public final ContainerStyleV2 n() {
        return this.containerStyle;
    }

    public final Integer o() {
        return this.cornerRadius;
    }

    public final CTA p() {
        return this.cta;
    }

    public final boolean q() {
        return this.disabled;
    }

    public final String r() {
        return this.distance;
    }

    public final String s() {
        return this.entityId;
    }

    public final String t() {
        return this.highlightedPostString;
    }

    public final String toString() {
        SuggestionsType suggestionsType = this.type;
        String str = this.category;
        String str2 = this.categoryColor;
        LabelFont labelFont = this.categoryFont;
        String str3 = this.subCategory;
        LabelFont labelFont2 = this.subCategoryFont;
        String str4 = this.subCategoryColor;
        String str5 = this.text;
        String str6 = this.highlightedText;
        String str7 = this.highlightedPreString;
        String str8 = this.highlightedPostString;
        String str9 = this.price;
        String str10 = this.discount;
        String str11 = this.cloudinaryId;
        String str12 = this.location;
        String str13 = this.rating;
        String str14 = this.ratingCounts;
        String str15 = this.distance;
        String str16 = this.additionalInfo;
        CTA cta = this.cta;
        CTA cta2 = this.secondaryCta;
        boolean z = this.disabled;
        g gVar = this.communication;
        i iVar = this.orderability;
        List<h> list = this.offers;
        String str17 = this.leadingImageId;
        SubCategoryIcon subCategoryIcon = this.subCategoryIcon;
        List<String> list2 = this.backgroundColors;
        Integer num = this.cornerRadius;
        Padding padding = this.containerPadding;
        List<f> list3 = this.nestedSuggestions;
        String str18 = this.variantType;
        String str19 = this.backgroundColor;
        String str20 = this.intentText;
        String str21 = this.planType;
        String str22 = this.restaurantId;
        Boolean bool = this.isPromoted;
        String str23 = this.adTrackingId;
        TextInfoV2 textInfoV2 = this.subText;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        CTA cta3 = this.tertiaryCta;
        AnalyticsData analyticsData = this.analytics;
        String str24 = this.entityId;
        e eVar = this.inlineWidget;
        boolean z2 = this.isInlineWidget;
        List<a> list4 = this.badges;
        List<Badge> list5 = this.badgesList;
        String str25 = this.specialHighlightPreString;
        String str26 = this.specialHighlightPostString;
        String str27 = this.specialHighlightColor;
        StringBuilder sb = new StringBuilder("GlobalSearchSuggestion(type=");
        sb.append(suggestionsType);
        sb.append(", category=");
        sb.append(str);
        sb.append(", categoryColor=");
        sb.append(str2);
        sb.append(", categoryFont=");
        sb.append(labelFont);
        sb.append(", subCategory=");
        sb.append(str3);
        sb.append(", subCategoryFont=");
        sb.append(labelFont2);
        sb.append(", subCategoryColor=");
        androidx.compose.ui.unit.a.z(sb, str4, ", text=", str5, ", highlightedText=");
        androidx.compose.ui.unit.a.z(sb, str6, ", highlightedPreString=", str7, ", highlightedPostString=");
        androidx.compose.ui.unit.a.z(sb, str8, ", price=", str9, ", discount=");
        androidx.compose.ui.unit.a.z(sb, str10, ", cloudinaryId=", str11, ", location=");
        androidx.compose.ui.unit.a.z(sb, str12, ", rating=", str13, ", ratingCounts=");
        androidx.compose.ui.unit.a.z(sb, str14, ", distance=", str15, ", additionalInfo=");
        sb.append(str16);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", secondaryCta=");
        sb.append(cta2);
        sb.append(", disabled=");
        sb.append(z);
        sb.append(", communication=");
        sb.append(gVar);
        sb.append(", orderability=");
        sb.append(iVar);
        sb.append(", offers=");
        androidx.activity.a.B(sb, list, ", leadingImageId=", str17, ", subCategoryIcon=");
        sb.append(subCategoryIcon);
        sb.append(", backgroundColors=");
        sb.append(list2);
        sb.append(", cornerRadius=");
        sb.append(num);
        sb.append(", containerPadding=");
        sb.append(padding);
        sb.append(", nestedSuggestions=");
        androidx.activity.a.B(sb, list3, ", variantType=", str18, ", backgroundColor=");
        androidx.compose.ui.unit.a.z(sb, str19, ", intentText=", str20, ", planType=");
        androidx.compose.ui.unit.a.z(sb, str21, ", restaurantId=", str22, ", isPromoted=");
        k.A(sb, bool, ", adTrackingId=", str23, ", subText=");
        sb.append(textInfoV2);
        sb.append(", containerStyle=");
        sb.append(containerStyleV2);
        sb.append(", tertiaryCta=");
        sb.append(cta3);
        sb.append(", analytics=");
        sb.append(analyticsData);
        sb.append(", entityId=");
        sb.append(str24);
        sb.append(", inlineWidget=");
        sb.append(eVar);
        sb.append(", isInlineWidget=");
        com.airbnb.lottie.compose.a.z(sb, z2, ", badges=", list4, ", badgesList=");
        androidx.activity.a.B(sb, list5, ", specialHighlightPreString=", str25, ", specialHighlightPostString=");
        return l.w(sb, str26, ", specialHighlightColor=", str27, ")");
    }

    public final String u() {
        return this.highlightedPreString;
    }

    public final String v() {
        return this.highlightedText;
    }

    public final e w() {
        return this.inlineWidget;
    }

    public final String x() {
        return this.intentText;
    }

    public final String y() {
        return this.leadingImageId;
    }

    public final String z() {
        return this.location;
    }

    public b(SuggestionsType suggestionsType, String str, String str2, LabelFont labelFont, String str3, LabelFont labelFont2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, CTA cta, CTA cta2, boolean z, g gVar, i iVar, List list, String str17, SubCategoryIcon subCategoryIcon, List list2, Integer num, Padding padding, List list3, String str18, String str19, String str20, String str21, String str22, Boolean bool, String str23, TextInfoV2 textInfoV2, ContainerStyleV2 containerStyleV2, CTA cta3, AnalyticsData analyticsData, String str24, e eVar, boolean z2, List list4, List list5, String str25, String str26, String str27) {
        this.type = suggestionsType;
        this.category = str;
        this.categoryColor = str2;
        this.categoryFont = labelFont;
        this.subCategory = str3;
        this.subCategoryFont = labelFont2;
        this.subCategoryColor = str4;
        this.text = str5;
        this.highlightedText = str6;
        this.highlightedPreString = str7;
        this.highlightedPostString = str8;
        this.price = str9;
        this.discount = str10;
        this.cloudinaryId = str11;
        this.location = str12;
        this.rating = str13;
        this.ratingCounts = str14;
        this.distance = str15;
        this.additionalInfo = str16;
        this.cta = cta;
        this.secondaryCta = cta2;
        this.disabled = z;
        this.communication = gVar;
        this.orderability = iVar;
        this.offers = list;
        this.leadingImageId = str17;
        this.subCategoryIcon = subCategoryIcon;
        this.backgroundColors = list2;
        this.cornerRadius = num;
        this.containerPadding = padding;
        this.nestedSuggestions = list3;
        this.variantType = str18;
        this.backgroundColor = str19;
        this.intentText = str20;
        this.planType = str21;
        this.restaurantId = str22;
        this.isPromoted = bool;
        this.adTrackingId = str23;
        this.subText = textInfoV2;
        this.containerStyle = containerStyleV2;
        this.tertiaryCta = cta3;
        this.analytics = analyticsData;
        this.entityId = str24;
        this.inlineWidget = eVar;
        this.isInlineWidget = z2;
        this.badges = list4;
        this.badgesList = list5;
        this.specialHighlightPreString = str25;
        this.specialHighlightPostString = str26;
        this.specialHighlightColor = str27;
    }

    public b() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 262143);
    }
}
