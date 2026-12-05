package com.swiggy.presentation.food.v2;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.cms.catalogintelligence.entityattributes.v1.ItemCartCategoryType;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TextWithLimiter;
import com.swiggy.gandalf.widgets.v2.VideoCardInfo;
import com.swiggy.gandalf.widgets.v2.cp;
import com.swiggy.sand.badges.v1.BadgesEntityResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
public final class g3 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27137a;

    public g3(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.food.v2.DishInfo", syntax, (Object) null, "swiggy/presentation/food/v2/dish.proto");
        this.f27137a = LazyKt.lazy(new cp(21));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ItemCartCategoryType itemCartCategoryType;
        ArrayList arrayList;
        ItemLevelDiscount itemLevelDiscountDecode;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ItemLevelDiscount.ITEM_LEVEL_DISCOUNT_INVALID item_level_discount_invalid = ItemLevelDiscount.ITEM_LEVEL_DISCOUNT_INVALID.INSTANCE;
        ImageView.IMAGE_VIEW_INVALID image_view_invalid = ImageView.IMAGE_VIEW_INVALID.INSTANCE;
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_INVALID item_cart_category_type_invalid = ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_INVALID.INSTANCE;
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        OfferCategory.OFFER_CATEGORY_INVALID offer_category_invalid = OfferCategory.OFFER_CATEGORY_INVALID.INSTANCE;
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ImageView imageViewDecode = image_view_invalid;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList13 = arrayList3;
        ArrayList arrayList14 = arrayList4;
        long jBeginMessage = protoReader.beginMessage();
        ItemLevelDiscount itemLevelDiscount = item_level_discount_invalid;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        String strDecode12 = strDecode11;
        String strDecode13 = strDecode12;
        String strDecode14 = strDecode13;
        String strDecode15 = strDecode14;
        String strDecode16 = strDecode15;
        String strDecode17 = strDecode16;
        String strDecode18 = strDecode17;
        String strDecode19 = strDecode18;
        String strDecode20 = strDecode19;
        String strDecode21 = strDecode20;
        String strDecode22 = strDecode21;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        int iIntValue5 = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        boolean zBooleanValue5 = false;
        int iIntValue6 = 0;
        boolean zBooleanValue6 = false;
        boolean zBooleanValue7 = false;
        boolean zBooleanValue8 = false;
        boolean zBooleanValue9 = false;
        boolean zBooleanValue10 = false;
        boolean zBooleanValue11 = false;
        boolean zBooleanValue12 = false;
        boolean zBooleanValue13 = false;
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        float fFloatValue4 = 0.0f;
        float fFloatValue5 = 0.0f;
        Variant variantDecode = null;
        VariantsV2 variantsV2Decode = null;
        DishAttribute dishAttributeDecode = null;
        Ribbon ribbonDecode = null;
        SpecialCategoryTag specialCategoryTagDecode = null;
        BadgesEntityResponse badgesEntityResponseDecode = null;
        DishInfo.Accessibility accessibilityDecode = null;
        Ratings ratingsDecode = null;
        DishPersonalizedMarker dishPersonalizedMarkerDecode = null;
        Eatlists eatlistsDecode = null;
        StaticDishInfo staticDishInfoDecode = null;
        ImageBadges.RelativeSize relativeSizeDecode = null;
        ServeSize serveSizeDecode = null;
        MenuScrollConfig menuScrollConfigDecode = null;
        DishOfTheDayPresentation dishOfTheDayPresentationDecode = null;
        MastheadPresentation mastheadPresentationDecode = null;
        VideoCardInfo videoCardInfoDecode = null;
        TextInfo textInfoDecode = null;
        TextWithLimiter textWithLimiterDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        Footer footerDecode = null;
        PriceComparisonComms priceComparisonCommsDecode = null;
        LootMetaInfo lootMetaInfoDecode = null;
        OfferCategory offerCategoryDecode = offer_category_invalid;
        String strDecode23 = strDecode22;
        String strDecode24 = strDecode23;
        String strDecode25 = strDecode24;
        ItemCartCategoryType itemCartCategoryTypeDecode = item_cart_category_type_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                ArrayList arrayList15 = arrayList11;
                ByteString byteStringEndMessageAndGetUnknownFields = protoReader.endMessageAndGetUnknownFields(jBeginMessage);
                return new DishInfo(strDecode23, strDecode24, strDecode25, strDecode, strDecode2, iIntValue, iIntValue2, fFloatValue, fFloatValue2, variantDecode, variantsV2Decode, iIntValue3, iIntValue4, arrayList2, strDecode3, strDecode4, dishAttributeDecode, fFloatValue3, ribbonDecode, strDecode5, strDecode6, fFloatValue4, iIntValue5, zBooleanValue, strDecode7, strDecode8, strDecode9, zBooleanValue2, arrayList13, specialCategoryTagDecode, strDecode10, badgesEntityResponseDecode, strDecode11, strDecode12, accessibilityDecode, arrayList14, arrayList5, zBooleanValue3, itemLevelDiscount, imageViewDecode, zBooleanValue4, zBooleanValue5, ratingsDecode, arrayList6, arrayList7, dishPersonalizedMarkerDecode, iIntValue6, itemCartCategoryTypeDecode, zBooleanValue6, zBooleanValue7, eatlistsDecode, strDecode13, strDecode14, strDecode15, zBooleanValue8, strDecode16, arrayList8, arrayList9, zBooleanValue9, staticDishInfoDecode, strDecode17, strDecode18, relativeSizeDecode, serveSizeDecode, arrayList10, zBooleanValue10, strDecode19, strDecode20, menuScrollConfigDecode, zBooleanValue11, dishOfTheDayPresentationDecode, fFloatValue5, offerCategoryDecode, strDecode21, strDecode22, mastheadPresentationDecode, videoCardInfoDecode, textInfoDecode, textWithLimiterDecode, itemStyleDecode, footerDecode, zBooleanValue12, arrayList15, arrayList12, zBooleanValue13, priceComparisonCommsDecode, linkedHashMap, lootMetaInfoDecode, byteStringEndMessageAndGetUnknownFields);
            }
            switch (iNextTag) {
                case 1:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    strDecode23 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    strDecode24 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    strDecode25 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 7:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 8:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 9:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 10:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    variantDecode = Variant.ADAPTER.decode(protoReader);
                    break;
                case 11:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    variantsV2Decode = VariantsV2.ADAPTER.decode(protoReader);
                    break;
                case 12:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 13:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 14:
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    arrayList2.add(AddonGroup.ADAPTER.decode(protoReader));
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 15:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 16:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 17:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    dishAttributeDecode = DishAttribute.ADAPTER.decode(protoReader);
                    break;
                case 18:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    fFloatValue3 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    ribbonDecode = Ribbon.ADAPTER.decode(protoReader);
                    break;
                case 20:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 21:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 22:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    fFloatValue4 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 23:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    iIntValue5 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 24:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 25:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 26:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 28:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 29:
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    arrayList14 = arrayList14;
                    arrayList = arrayList13;
                    arrayList.add(OfferTag.ADAPTER.decode(protoReader));
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 30:
                    specialCategoryTagDecode = SpecialCategoryTag.ADAPTER.decode(protoReader);
                    arrayList = arrayList13;
                    break;
                case 31:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList13;
                    break;
                case 32:
                    badgesEntityResponseDecode = BadgesEntityResponse.ADAPTER.decode(protoReader);
                    arrayList = arrayList13;
                    break;
                case 33:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList13;
                    break;
                case 34:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList13;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    accessibilityDecode = DishInfo.Accessibility.ADAPTER.decode(protoReader);
                    arrayList = arrayList13;
                    break;
                case 36:
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    arrayList14 = arrayList14;
                    arrayList14.add(ItemInfoTag.ADAPTER.decode(protoReader));
                    arrayList = arrayList13;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 37:
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    arrayList5.add(SpecialCategoryTag.ADAPTER.decode(protoReader));
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 38:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 39:
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    try {
                        itemLevelDiscountDecode = ItemLevelDiscount.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        itemLevelDiscountDecode = itemLevelDiscount;
                    }
                    itemLevelDiscount = itemLevelDiscountDecode;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 40:
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    try {
                        imageViewDecode = ImageView.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 42:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    zBooleanValue5 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 43:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    ratingsDecode = Ratings.ADAPTER.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 44:
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    arrayList6.add(CustomisationCategory.ADAPTER.decode(protoReader));
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 45:
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    arrayList7.add(CreatorContent.ADAPTER.decode(protoReader));
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 46:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    dishPersonalizedMarkerDecode = DishPersonalizedMarker.ADAPTER.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 47:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    iIntValue6 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    linkedHashMap = linkedHashMap;
                    ItemCartCategoryType itemCartCategoryType2 = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    try {
                        itemCartCategoryTypeDecode = ItemCartCategoryType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        itemCartCategoryTypeDecode = itemCartCategoryType2;
                    }
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 49:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    zBooleanValue6 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 50:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    zBooleanValue7 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 51:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    eatlistsDecode = Eatlists.ADAPTER.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 52:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    strDecode13 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 53:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    strDecode14 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 54:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    strDecode15 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 55:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    zBooleanValue8 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 56:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    strDecode16 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 57:
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    arrayList8.add(ImageBadges.ADAPTER.decode(protoReader));
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 58:
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    arrayList9.add(ProtoAdapter.STRING.decode(protoReader));
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 59:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    zBooleanValue9 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    staticDishInfoDecode = StaticDishInfo.ADAPTER.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 61:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    strDecode17 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 62:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    strDecode18 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    relativeSizeDecode = ImageBadges.RelativeSize.ADAPTER.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 64:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    serveSizeDecode = ServeSize.ADAPTER.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 65:
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    arrayList10.add(ImageBadges.ADAPTER.decode(protoReader));
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 66:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    zBooleanValue10 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 67:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    strDecode19 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 68:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    strDecode20 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 69:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    menuScrollConfigDecode = MenuScrollConfig.ADAPTER.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    zBooleanValue11 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 71:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    dishOfTheDayPresentationDecode = DishOfTheDayPresentation.ADAPTER.decode(protoReader);
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 72:
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    fFloatValue5 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 73:
                    try {
                        offerCategoryDecode = OfferCategory.ADAPTER.decode(protoReader);
                        linkedHashMap = linkedHashMap;
                        itemCartCategoryType = itemCartCategoryTypeDecode;
                        arrayList11 = arrayList11;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e5) {
                        linkedHashMap = linkedHashMap;
                        itemCartCategoryType = itemCartCategoryTypeDecode;
                        arrayList11 = arrayList11;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e5.value));
                    }
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 74:
                    strDecode21 = ProtoAdapter.STRING.decode(protoReader);
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 75:
                    strDecode22 = ProtoAdapter.STRING.decode(protoReader);
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 76:
                    mastheadPresentationDecode = MastheadPresentation.ADAPTER.decode(protoReader);
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 77:
                    videoCardInfoDecode = VideoCardInfo.ADAPTER.decode(protoReader);
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 78:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 79:
                    textWithLimiterDecode = TextWithLimiter.ADAPTER.decode(protoReader);
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 81:
                    footerDecode = Footer.ADAPTER.decode(protoReader);
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 82:
                    zBooleanValue12 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 83:
                    arrayList11.add(ProtoAdapter.STRING.decode(protoReader));
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 84:
                    arrayList12.add(PositionedWidgetBadgeList.ADAPTER.decode(protoReader));
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 85:
                    zBooleanValue13 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 86:
                    priceComparisonCommsDecode = PriceComparisonComms.ADAPTER.decode(protoReader);
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                case 87:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27137a.getF87262a()).decode(protoReader));
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
                case 88:
                    lootMetaInfoDecode = LootMetaInfo.ADAPTER.decode(protoReader);
                    linkedHashMap = linkedHashMap;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    linkedHashMap = linkedHashMap;
                    itemCartCategoryType = itemCartCategoryTypeDecode;
                    arrayList11 = arrayList11;
                    arrayList = arrayList13;
                    arrayList14 = arrayList14;
                    itemCartCategoryTypeDecode = itemCartCategoryType;
                    break;
            }
            arrayList14 = arrayList14;
            arrayList13 = arrayList;
            linkedHashMap = linkedHashMap;
            arrayList11 = arrayList11;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DishInfo dishInfo = (DishInfo) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!Intrinsics.e(dishInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dishInfo.getId());
        }
        if (!Intrinsics.e(dishInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dishInfo.getName());
        }
        if (!Intrinsics.e(dishInfo.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dishInfo.getCategory());
        }
        if (!Intrinsics.e(dishInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dishInfo.getDescription());
        }
        if (!Intrinsics.e(dishInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, dishInfo.getImage_id());
        }
        if (dishInfo.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(dishInfo.getIn_stock()));
        }
        if (dishInfo.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(dishInfo.getIs_veg()));
        }
        if (!Float.valueOf(dishInfo.getPrice()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 8, Float.valueOf(dishInfo.getPrice()));
        }
        if (!Float.valueOf(dishInfo.getFinal_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 9, Float.valueOf(dishInfo.getFinal_price()));
        }
        if (dishInfo.getVariants() != null) {
            Variant.ADAPTER.encodeWithTag(protoWriter, 10, dishInfo.getVariants());
        }
        if (dishInfo.getVariants_v2() != null) {
            VariantsV2.ADAPTER.encodeWithTag(protoWriter, 11, dishInfo.getVariants_v2());
        }
        if (dishInfo.getMax_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 12, Integer.valueOf(dishInfo.getMax_addons()));
        }
        if (dishInfo.getMax_free_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 13, Integer.valueOf(dishInfo.getMax_free_addons()));
        }
        AddonGroup.ADAPTER.asRepeated().encodeWithTag(protoWriter, 14, dishInfo.getAddons());
        if (!Intrinsics.e(dishInfo.getOut_of_stock_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, dishInfo.getOut_of_stock_message());
        }
        if (!Intrinsics.e(dishInfo.getNext_available_at_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, dishInfo.getNext_available_at_message());
        }
        if (dishInfo.getItem_attribute() != null) {
            DishAttribute.ADAPTER.encodeWithTag(protoWriter, 17, dishInfo.getItem_attribute());
        }
        if (!Float.valueOf(dishInfo.getDefault_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 18, Float.valueOf(dishInfo.getDefault_price()));
        }
        if (dishInfo.getRibbon() != null) {
            Ribbon.ADAPTER.encodeWithTag(protoWriter, 19, dishInfo.getRibbon());
        }
        if (!Intrinsics.e(dishInfo.getReward_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 20, dishInfo.getReward_type());
        }
        if (!Intrinsics.e(dishInfo.getRest_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 21, dishInfo.getRest_id());
        }
        if (!Float.valueOf(dishInfo.getVariants_v2_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 22, Float.valueOf(dishInfo.getVariants_v2_price()));
        }
        if (dishInfo.getMax_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 23, Integer.valueOf(dishInfo.getMax_quantity()));
        }
        if (dishInfo.getShow_image()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 24, Boolean.valueOf(dishInfo.getShow_image()));
        }
        if (!Intrinsics.e(dishInfo.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 25, dishInfo.getType());
        }
        if (!Intrinsics.e(dishInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 26, dishInfo.getText());
        }
        if (!Intrinsics.e(dishInfo.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 27, dishInfo.getSub_text());
        }
        if (dishInfo.getShow_ribbon()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 28, Boolean.valueOf(dishInfo.getShow_ribbon()));
        }
        OfferTag.ADAPTER.asRepeated().encodeWithTag(protoWriter, 29, dishInfo.getOffer_tags());
        if (dishInfo.getItem_badge() != null) {
            SpecialCategoryTag.ADAPTER.encodeWithTag(protoWriter, 30, dishInfo.getItem_badge());
        }
        if (!Intrinsics.e(dishInfo.getQuantity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 31, dishInfo.getQuantity());
        }
        if (dishInfo.getBadges_v2() != null) {
            BadgesEntityResponse.ADAPTER.encodeWithTag(protoWriter, 32, dishInfo.getBadges_v2());
        }
        if (!Intrinsics.e(dishInfo.getItem_nudge_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 33, dishInfo.getItem_nudge_type());
        }
        if (!Intrinsics.e(dishInfo.getAlt_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 34, dishInfo.getAlt_text());
        }
        if (dishInfo.getAccessibility() != null) {
            DishInfo.Accessibility.ADAPTER.encodeWithTag(protoWriter, 35, dishInfo.getAccessibility());
        }
        ItemInfoTag.ADAPTER.asRepeated().encodeWithTag(protoWriter, 36, dishInfo.getItem_info_tags());
        SpecialCategoryTag.ADAPTER.asRepeated().encodeWithTag(protoWriter, 37, dishInfo.getSpecial_category_tags());
        if (dishInfo.getIs_healthy()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 38, Boolean.valueOf(dishInfo.getIs_healthy()));
        }
        if (!Intrinsics.e(dishInfo.getItem_level_discount(), ItemLevelDiscount.ITEM_LEVEL_DISCOUNT_INVALID.INSTANCE)) {
            ItemLevelDiscount.ADAPTER.encodeWithTag(protoWriter, 39, dishInfo.getItem_level_discount());
        }
        if (!Intrinsics.e(dishInfo.getImage_view(), ImageView.IMAGE_VIEW_INVALID.INSTANCE)) {
            ImageView.ADAPTER.encodeWithTag(protoWriter, 40, dishInfo.getImage_view());
        }
        if (dishInfo.getIs_bestseller()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 41, Boolean.valueOf(dishInfo.getIs_bestseller()));
        }
        if (dishInfo.getIs_guiltfree()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 42, Boolean.valueOf(dishInfo.getIs_guiltfree()));
        }
        if (dishInfo.getRatings() != null) {
            Ratings.ADAPTER.encodeWithTag(protoWriter, 43, dishInfo.getRatings());
        }
        CustomisationCategory.ADAPTER.asRepeated().encodeWithTag(protoWriter, 44, dishInfo.getCustomisation_categories());
        CreatorContent.ADAPTER.asRepeated().encodeWithTag(protoWriter, 45, dishInfo.getCreator_contents());
        if (dishInfo.getDish_personalized_marker() != null) {
            DishPersonalizedMarker.ADAPTER.encodeWithTag(protoWriter, 46, dishInfo.getDish_personalized_marker());
        }
        if (dishInfo.getPre_added_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 47, Integer.valueOf(dishInfo.getPre_added_quantity()));
        }
        if (!Intrinsics.e(dishInfo.getItem_cart_category_type(), ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_INVALID.INSTANCE)) {
            ItemCartCategoryType.ADAPTER.encodeWithTag(protoWriter, 48, dishInfo.getItem_cart_category_type());
        }
        if (dishInfo.getIs_kidcategory()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 49, Boolean.valueOf(dishInfo.getIs_kidcategory()));
        }
        if (dishInfo.getItem_price_strike_off()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 50, Boolean.valueOf(dishInfo.getItem_price_strike_off()));
        }
        if (dishInfo.getEatlists() != null) {
            Eatlists.ADAPTER.encodeWithTag(protoWriter, 51, dishInfo.getEatlists());
        }
        if (!Intrinsics.e(dishInfo.getOut_of_stock_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 52, dishInfo.getOut_of_stock_image_id());
        }
        if (!Intrinsics.e(dishInfo.getCart_context(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 53, dishInfo.getCart_context());
        }
        if (!Intrinsics.e(dishInfo.getImage_overlay_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 54, dishInfo.getImage_overlay_text());
        }
        if (dishInfo.getIs_bolt()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 55, Boolean.valueOf(dishInfo.getIs_bolt()));
        }
        if (!Intrinsics.e(dishInfo.getBolt_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 56, dishInfo.getBolt_image_id());
        }
        ProtoAdapter<ImageBadges> protoAdapter = ImageBadges.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 57, dishInfo.getImage_badges());
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.asRepeated().encodeWithTag(protoWriter, 58, dishInfo.getOffer_ids());
        if (dishInfo.getHas_static_info()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 59, Boolean.valueOf(dishInfo.getHas_static_info()));
        }
        if (dishInfo.getStatic_dish_info() != null) {
            StaticDishInfo.ADAPTER.encodeWithTag(protoWriter, 60, dishInfo.getStatic_dish_info());
        }
        if (!Intrinsics.e(dishInfo.getItem_offer_cart_meta(), "")) {
            protoAdapter2.encodeWithTag(protoWriter, 61, dishInfo.getItem_offer_cart_meta());
        }
        if (!Intrinsics.e(dishInfo.getEdgecache_dish_id(), "")) {
            protoAdapter2.encodeWithTag(protoWriter, 62, dishInfo.getEdgecache_dish_id());
        }
        if (dishInfo.getSize() != null) {
            ImageBadges.RelativeSize.ADAPTER.encodeWithTag(protoWriter, 63, dishInfo.getSize());
        }
        if (dishInfo.getServe_size() != null) {
            ServeSize.ADAPTER.encodeWithTag(protoWriter, 64, dishInfo.getServe_size());
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 65, dishInfo.getItem_overlay_tags());
        if (dishInfo.getIs_ninetyninestore_item()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 66, Boolean.valueOf(dishInfo.getIs_ninetyninestore_item()));
        }
        if (!Intrinsics.e(dishInfo.getNinetyninestore_image(), "")) {
            protoAdapter2.encodeWithTag(protoWriter, 67, dishInfo.getNinetyninestore_image());
        }
        if (!Intrinsics.e(dishInfo.getParent_id(), "")) {
            protoAdapter2.encodeWithTag(protoWriter, 68, dishInfo.getParent_id());
        }
        if (dishInfo.getMenu_scroll_config() != null) {
            MenuScrollConfig.ADAPTER.encodeWithTag(protoWriter, 69, dishInfo.getMenu_scroll_config());
        }
        if (dishInfo.getHide_description()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 70, Boolean.valueOf(dishInfo.getHide_description()));
        }
        if (dishInfo.getDish_of_the_day_presentation() != null) {
            DishOfTheDayPresentation.ADAPTER.encodeWithTag(protoWriter, 71, dishInfo.getDish_of_the_day_presentation());
        }
        if (!Float.valueOf(dishInfo.getPotential_discounted_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 72, Float.valueOf(dishInfo.getPotential_discounted_price()));
        }
        if (!Intrinsics.e(dishInfo.getOffer_category(), OfferCategory.OFFER_CATEGORY_INVALID.INSTANCE)) {
            OfferCategory.ADAPTER.encodeWithTag(protoWriter, 73, dishInfo.getOffer_category());
        }
        if (!Intrinsics.e(dishInfo.getOffer_header(), "")) {
            protoAdapter2.encodeWithTag(protoWriter, 74, dishInfo.getOffer_header());
        }
        if (!Intrinsics.e(dishInfo.getOffer_sub_header(), "")) {
            protoAdapter2.encodeWithTag(protoWriter, 75, dishInfo.getOffer_sub_header());
        }
        if (dishInfo.getMasthead_presentation() != null) {
            MastheadPresentation.ADAPTER.encodeWithTag(protoWriter, 76, dishInfo.getMasthead_presentation());
        }
        if (dishInfo.getVideo_info() != null) {
            VideoCardInfo.ADAPTER.encodeWithTag(protoWriter, 77, dishInfo.getVideo_info());
        }
        if (dishInfo.getName_v2() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 78, dishInfo.getName_v2());
        }
        if (dishInfo.getDescription_v2() != null) {
            TextWithLimiter.ADAPTER.encodeWithTag(protoWriter, 79, dishInfo.getDescription_v2());
        }
        if (dishInfo.getMedia_dimensions() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 80, dishInfo.getMedia_dimensions());
        }
        if (dishInfo.getNext_category() != null) {
            Footer.ADAPTER.encodeWithTag(protoWriter, 81, dishInfo.getNext_category());
        }
        if (dishInfo.getIs_promoted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 82, Boolean.valueOf(dishInfo.getIs_promoted()));
        }
        protoAdapter2.asRepeated().encodeWithTag(protoWriter, 83, dishInfo.getMenu_filter_ids());
        PositionedWidgetBadgeList.ADAPTER.asRepeated().encodeWithTag(protoWriter, 84, dishInfo.getWidget_badges());
        if (dishInfo.getEnable_widget_badges()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 85, Boolean.valueOf(dishInfo.getEnable_widget_badges()));
        }
        if (dishInfo.getPrice_comparison_comms() != null) {
            PriceComparisonComms.ADAPTER.encodeWithTag(protoWriter, 86, dishInfo.getPrice_comparison_comms());
        }
        ((ProtoAdapter) this.f27137a.getF87262a()).encodeWithTag(protoWriter, 87, dishInfo.getInstrumentation_meta_map());
        if (dishInfo.getLoot_meta_info() != null) {
            LootMetaInfo.ADAPTER.encodeWithTag(protoWriter, 88, dishInfo.getLoot_meta_info());
        }
        protoWriter.writeBytes(dishInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DishInfo dishInfo = (DishInfo) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iE = dishInfo.unknownFields().e();
        if (!Intrinsics.e(dishInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dishInfo.getId());
        }
        if (!Intrinsics.e(dishInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dishInfo.getName());
        }
        if (!Intrinsics.e(dishInfo.getCategory(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, dishInfo.getCategory());
        }
        if (!Intrinsics.e(dishInfo.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, dishInfo.getDescription());
        }
        if (!Intrinsics.e(dishInfo.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, dishInfo.getImage_id());
        }
        if (dishInfo.getIn_stock() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(dishInfo.getIn_stock()));
        }
        if (dishInfo.getIs_veg() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(dishInfo.getIs_veg()));
        }
        if (!Float.valueOf(dishInfo.getPrice()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(8, Float.valueOf(dishInfo.getPrice()));
        }
        if (!Float.valueOf(dishInfo.getFinal_price()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(9, Float.valueOf(dishInfo.getFinal_price()));
        }
        if (dishInfo.getVariants() != null) {
            iE += Variant.ADAPTER.encodedSizeWithTag(10, dishInfo.getVariants());
        }
        if (dishInfo.getVariants_v2() != null) {
            iE += VariantsV2.ADAPTER.encodedSizeWithTag(11, dishInfo.getVariants_v2());
        }
        if (dishInfo.getMax_addons() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(12, Integer.valueOf(dishInfo.getMax_addons()));
        }
        if (dishInfo.getMax_free_addons() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(13, Integer.valueOf(dishInfo.getMax_free_addons()));
        }
        int iEncodedSizeWithTag = AddonGroup.ADAPTER.asRepeated().encodedSizeWithTag(14, dishInfo.getAddons()) + iE;
        if (!Intrinsics.e(dishInfo.getOut_of_stock_message(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(15, dishInfo.getOut_of_stock_message());
        }
        if (!Intrinsics.e(dishInfo.getNext_available_at_message(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(16, dishInfo.getNext_available_at_message());
        }
        if (dishInfo.getItem_attribute() != null) {
            iEncodedSizeWithTag += DishAttribute.ADAPTER.encodedSizeWithTag(17, dishInfo.getItem_attribute());
        }
        if (!Float.valueOf(dishInfo.getDefault_price()).equals(fValueOf)) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(18, Float.valueOf(dishInfo.getDefault_price()));
        }
        if (dishInfo.getRibbon() != null) {
            iEncodedSizeWithTag += Ribbon.ADAPTER.encodedSizeWithTag(19, dishInfo.getRibbon());
        }
        if (!Intrinsics.e(dishInfo.getReward_type(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(20, dishInfo.getReward_type());
        }
        if (!Intrinsics.e(dishInfo.getRest_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(21, dishInfo.getRest_id());
        }
        if (!Float.valueOf(dishInfo.getVariants_v2_price()).equals(fValueOf)) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(22, Float.valueOf(dishInfo.getVariants_v2_price()));
        }
        if (dishInfo.getMax_quantity() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(23, Integer.valueOf(dishInfo.getMax_quantity()));
        }
        if (dishInfo.getShow_image()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(24, Boolean.valueOf(dishInfo.getShow_image()));
        }
        if (!Intrinsics.e(dishInfo.getType(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(25, dishInfo.getType());
        }
        if (!Intrinsics.e(dishInfo.getText(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(26, dishInfo.getText());
        }
        if (!Intrinsics.e(dishInfo.getSub_text(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(27, dishInfo.getSub_text());
        }
        if (dishInfo.getShow_ribbon()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(28, Boolean.valueOf(dishInfo.getShow_ribbon()));
        }
        int iEncodedSizeWithTag2 = OfferTag.ADAPTER.asRepeated().encodedSizeWithTag(29, dishInfo.getOffer_tags()) + iEncodedSizeWithTag;
        if (dishInfo.getItem_badge() != null) {
            iEncodedSizeWithTag2 += SpecialCategoryTag.ADAPTER.encodedSizeWithTag(30, dishInfo.getItem_badge());
        }
        if (!Intrinsics.e(dishInfo.getQuantity(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(31, dishInfo.getQuantity());
        }
        if (dishInfo.getBadges_v2() != null) {
            iEncodedSizeWithTag2 += BadgesEntityResponse.ADAPTER.encodedSizeWithTag(32, dishInfo.getBadges_v2());
        }
        if (!Intrinsics.e(dishInfo.getItem_nudge_type(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(33, dishInfo.getItem_nudge_type());
        }
        if (!Intrinsics.e(dishInfo.getAlt_text(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(34, dishInfo.getAlt_text());
        }
        if (dishInfo.getAccessibility() != null) {
            iEncodedSizeWithTag2 += DishInfo.Accessibility.ADAPTER.encodedSizeWithTag(35, dishInfo.getAccessibility());
        }
        int iEncodedSizeWithTag3 = SpecialCategoryTag.ADAPTER.asRepeated().encodedSizeWithTag(37, dishInfo.getSpecial_category_tags()) + ItemInfoTag.ADAPTER.asRepeated().encodedSizeWithTag(36, dishInfo.getItem_info_tags()) + iEncodedSizeWithTag2;
        if (dishInfo.getIs_healthy()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(38, Boolean.valueOf(dishInfo.getIs_healthy()));
        }
        if (!Intrinsics.e(dishInfo.getItem_level_discount(), ItemLevelDiscount.ITEM_LEVEL_DISCOUNT_INVALID.INSTANCE)) {
            iEncodedSizeWithTag3 += ItemLevelDiscount.ADAPTER.encodedSizeWithTag(39, dishInfo.getItem_level_discount());
        }
        if (!Intrinsics.e(dishInfo.getImage_view(), ImageView.IMAGE_VIEW_INVALID.INSTANCE)) {
            iEncodedSizeWithTag3 += ImageView.ADAPTER.encodedSizeWithTag(40, dishInfo.getImage_view());
        }
        if (dishInfo.getIs_bestseller()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(41, Boolean.valueOf(dishInfo.getIs_bestseller()));
        }
        if (dishInfo.getIs_guiltfree()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(42, Boolean.valueOf(dishInfo.getIs_guiltfree()));
        }
        if (dishInfo.getRatings() != null) {
            iEncodedSizeWithTag3 += Ratings.ADAPTER.encodedSizeWithTag(43, dishInfo.getRatings());
        }
        int iEncodedSizeWithTag4 = CreatorContent.ADAPTER.asRepeated().encodedSizeWithTag(45, dishInfo.getCreator_contents()) + CustomisationCategory.ADAPTER.asRepeated().encodedSizeWithTag(44, dishInfo.getCustomisation_categories()) + iEncodedSizeWithTag3;
        if (dishInfo.getDish_personalized_marker() != null) {
            iEncodedSizeWithTag4 += DishPersonalizedMarker.ADAPTER.encodedSizeWithTag(46, dishInfo.getDish_personalized_marker());
        }
        if (dishInfo.getPre_added_quantity() != 0) {
            iEncodedSizeWithTag4 += ProtoAdapter.INT32.encodedSizeWithTag(47, Integer.valueOf(dishInfo.getPre_added_quantity()));
        }
        if (!Intrinsics.e(dishInfo.getItem_cart_category_type(), ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag4 += ItemCartCategoryType.ADAPTER.encodedSizeWithTag(48, dishInfo.getItem_cart_category_type());
        }
        if (dishInfo.getIs_kidcategory()) {
            iEncodedSizeWithTag4 += ProtoAdapter.BOOL.encodedSizeWithTag(49, Boolean.valueOf(dishInfo.getIs_kidcategory()));
        }
        if (dishInfo.getItem_price_strike_off()) {
            iEncodedSizeWithTag4 += ProtoAdapter.BOOL.encodedSizeWithTag(50, Boolean.valueOf(dishInfo.getItem_price_strike_off()));
        }
        if (dishInfo.getEatlists() != null) {
            iEncodedSizeWithTag4 += Eatlists.ADAPTER.encodedSizeWithTag(51, dishInfo.getEatlists());
        }
        if (!Intrinsics.e(dishInfo.getOut_of_stock_image_id(), "")) {
            iEncodedSizeWithTag4 += ProtoAdapter.STRING.encodedSizeWithTag(52, dishInfo.getOut_of_stock_image_id());
        }
        if (!Intrinsics.e(dishInfo.getCart_context(), "")) {
            iEncodedSizeWithTag4 += ProtoAdapter.STRING.encodedSizeWithTag(53, dishInfo.getCart_context());
        }
        if (!Intrinsics.e(dishInfo.getImage_overlay_text(), "")) {
            iEncodedSizeWithTag4 += ProtoAdapter.STRING.encodedSizeWithTag(54, dishInfo.getImage_overlay_text());
        }
        if (dishInfo.getIs_bolt()) {
            iEncodedSizeWithTag4 += ProtoAdapter.BOOL.encodedSizeWithTag(55, Boolean.valueOf(dishInfo.getIs_bolt()));
        }
        if (!Intrinsics.e(dishInfo.getBolt_image_id(), "")) {
            iEncodedSizeWithTag4 += ProtoAdapter.STRING.encodedSizeWithTag(56, dishInfo.getBolt_image_id());
        }
        ProtoAdapter<ImageBadges> protoAdapter = ImageBadges.ADAPTER;
        int iEncodedSizeWithTag5 = protoAdapter.asRepeated().encodedSizeWithTag(57, dishInfo.getImage_badges()) + iEncodedSizeWithTag4;
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        int iEncodedSizeWithTag6 = protoAdapter2.asRepeated().encodedSizeWithTag(58, dishInfo.getOffer_ids()) + iEncodedSizeWithTag5;
        if (dishInfo.getHas_static_info()) {
            iEncodedSizeWithTag6 += ProtoAdapter.BOOL.encodedSizeWithTag(59, Boolean.valueOf(dishInfo.getHas_static_info()));
        }
        if (dishInfo.getStatic_dish_info() != null) {
            iEncodedSizeWithTag6 += StaticDishInfo.ADAPTER.encodedSizeWithTag(60, dishInfo.getStatic_dish_info());
        }
        if (!Intrinsics.e(dishInfo.getItem_offer_cart_meta(), "")) {
            iEncodedSizeWithTag6 += protoAdapter2.encodedSizeWithTag(61, dishInfo.getItem_offer_cart_meta());
        }
        if (!Intrinsics.e(dishInfo.getEdgecache_dish_id(), "")) {
            iEncodedSizeWithTag6 += protoAdapter2.encodedSizeWithTag(62, dishInfo.getEdgecache_dish_id());
        }
        if (dishInfo.getSize() != null) {
            iEncodedSizeWithTag6 += ImageBadges.RelativeSize.ADAPTER.encodedSizeWithTag(63, dishInfo.getSize());
        }
        if (dishInfo.getServe_size() != null) {
            iEncodedSizeWithTag6 += ServeSize.ADAPTER.encodedSizeWithTag(64, dishInfo.getServe_size());
        }
        int iEncodedSizeWithTag7 = protoAdapter.asRepeated().encodedSizeWithTag(65, dishInfo.getItem_overlay_tags()) + iEncodedSizeWithTag6;
        if (dishInfo.getIs_ninetyninestore_item()) {
            iEncodedSizeWithTag7 += ProtoAdapter.BOOL.encodedSizeWithTag(66, Boolean.valueOf(dishInfo.getIs_ninetyninestore_item()));
        }
        if (!Intrinsics.e(dishInfo.getNinetyninestore_image(), "")) {
            iEncodedSizeWithTag7 += protoAdapter2.encodedSizeWithTag(67, dishInfo.getNinetyninestore_image());
        }
        if (!Intrinsics.e(dishInfo.getParent_id(), "")) {
            iEncodedSizeWithTag7 += protoAdapter2.encodedSizeWithTag(68, dishInfo.getParent_id());
        }
        if (dishInfo.getMenu_scroll_config() != null) {
            iEncodedSizeWithTag7 += MenuScrollConfig.ADAPTER.encodedSizeWithTag(69, dishInfo.getMenu_scroll_config());
        }
        if (dishInfo.getHide_description()) {
            iEncodedSizeWithTag7 += ProtoAdapter.BOOL.encodedSizeWithTag(70, Boolean.valueOf(dishInfo.getHide_description()));
        }
        if (dishInfo.getDish_of_the_day_presentation() != null) {
            iEncodedSizeWithTag7 += DishOfTheDayPresentation.ADAPTER.encodedSizeWithTag(71, dishInfo.getDish_of_the_day_presentation());
        }
        if (!Float.valueOf(dishInfo.getPotential_discounted_price()).equals(fValueOf)) {
            iEncodedSizeWithTag7 += ProtoAdapter.FLOAT.encodedSizeWithTag(72, Float.valueOf(dishInfo.getPotential_discounted_price()));
        }
        if (!Intrinsics.e(dishInfo.getOffer_category(), OfferCategory.OFFER_CATEGORY_INVALID.INSTANCE)) {
            iEncodedSizeWithTag7 += OfferCategory.ADAPTER.encodedSizeWithTag(73, dishInfo.getOffer_category());
        }
        if (!Intrinsics.e(dishInfo.getOffer_header(), "")) {
            iEncodedSizeWithTag7 += protoAdapter2.encodedSizeWithTag(74, dishInfo.getOffer_header());
        }
        if (!Intrinsics.e(dishInfo.getOffer_sub_header(), "")) {
            iEncodedSizeWithTag7 += protoAdapter2.encodedSizeWithTag(75, dishInfo.getOffer_sub_header());
        }
        if (dishInfo.getMasthead_presentation() != null) {
            iEncodedSizeWithTag7 += MastheadPresentation.ADAPTER.encodedSizeWithTag(76, dishInfo.getMasthead_presentation());
        }
        if (dishInfo.getVideo_info() != null) {
            iEncodedSizeWithTag7 += VideoCardInfo.ADAPTER.encodedSizeWithTag(77, dishInfo.getVideo_info());
        }
        if (dishInfo.getName_v2() != null) {
            iEncodedSizeWithTag7 += TextInfo.ADAPTER.encodedSizeWithTag(78, dishInfo.getName_v2());
        }
        if (dishInfo.getDescription_v2() != null) {
            iEncodedSizeWithTag7 += TextWithLimiter.ADAPTER.encodedSizeWithTag(79, dishInfo.getDescription_v2());
        }
        if (dishInfo.getMedia_dimensions() != null) {
            iEncodedSizeWithTag7 += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(80, dishInfo.getMedia_dimensions());
        }
        if (dishInfo.getNext_category() != null) {
            iEncodedSizeWithTag7 += Footer.ADAPTER.encodedSizeWithTag(81, dishInfo.getNext_category());
        }
        if (dishInfo.getIs_promoted()) {
            iEncodedSizeWithTag7 += ProtoAdapter.BOOL.encodedSizeWithTag(82, Boolean.valueOf(dishInfo.getIs_promoted()));
        }
        int iEncodedSizeWithTag8 = PositionedWidgetBadgeList.ADAPTER.asRepeated().encodedSizeWithTag(84, dishInfo.getWidget_badges()) + protoAdapter2.asRepeated().encodedSizeWithTag(83, dishInfo.getMenu_filter_ids()) + iEncodedSizeWithTag7;
        if (dishInfo.getEnable_widget_badges()) {
            iEncodedSizeWithTag8 += ProtoAdapter.BOOL.encodedSizeWithTag(85, Boolean.valueOf(dishInfo.getEnable_widget_badges()));
        }
        if (dishInfo.getPrice_comparison_comms() != null) {
            iEncodedSizeWithTag8 += PriceComparisonComms.ADAPTER.encodedSizeWithTag(86, dishInfo.getPrice_comparison_comms());
        }
        int iEncodedSizeWithTag9 = ((ProtoAdapter) this.f27137a.getF87262a()).encodedSizeWithTag(87, dishInfo.getInstrumentation_meta_map()) + iEncodedSizeWithTag8;
        return dishInfo.getLoot_meta_info() != null ? LootMetaInfo.ADAPTER.encodedSizeWithTag(88, dishInfo.getLoot_meta_info()) + iEncodedSizeWithTag9 : iEncodedSizeWithTag9;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DishInfo dishInfo = (DishInfo) obj;
        Variant variants = dishInfo.getVariants();
        Variant variantRedact = variants != null ? Variant.ADAPTER.redact(variants) : null;
        VariantsV2 variants_v2 = dishInfo.getVariants_v2();
        VariantsV2 variantsV2Redact = variants_v2 != null ? VariantsV2.ADAPTER.redact(variants_v2) : null;
        List listM256redactElements = Internal.m256redactElements(dishInfo.getAddons(), AddonGroup.ADAPTER);
        DishAttribute item_attribute = dishInfo.getItem_attribute();
        DishAttribute dishAttributeRedact = item_attribute != null ? DishAttribute.ADAPTER.redact(item_attribute) : null;
        Ribbon ribbon = dishInfo.getRibbon();
        Ribbon ribbonRedact = ribbon != null ? Ribbon.ADAPTER.redact(ribbon) : null;
        List listM256redactElements2 = Internal.m256redactElements(dishInfo.getOffer_tags(), OfferTag.ADAPTER);
        SpecialCategoryTag item_badge = dishInfo.getItem_badge();
        SpecialCategoryTag specialCategoryTagRedact = item_badge != null ? SpecialCategoryTag.ADAPTER.redact(item_badge) : null;
        BadgesEntityResponse badges_v2 = dishInfo.getBadges_v2();
        BadgesEntityResponse badgesEntityResponseRedact = badges_v2 != null ? BadgesEntityResponse.ADAPTER.redact(badges_v2) : null;
        DishInfo.Accessibility accessibility = dishInfo.getAccessibility();
        DishInfo.Accessibility accessibilityRedact = accessibility != null ? DishInfo.Accessibility.ADAPTER.redact(accessibility) : null;
        List listM256redactElements3 = Internal.m256redactElements(dishInfo.getItem_info_tags(), ItemInfoTag.ADAPTER);
        List listM256redactElements4 = Internal.m256redactElements(dishInfo.getSpecial_category_tags(), SpecialCategoryTag.ADAPTER);
        Ratings ratings = dishInfo.getRatings();
        Ratings ratingsRedact = ratings != null ? Ratings.ADAPTER.redact(ratings) : null;
        List listM256redactElements5 = Internal.m256redactElements(dishInfo.getCustomisation_categories(), CustomisationCategory.ADAPTER);
        List listM256redactElements6 = Internal.m256redactElements(dishInfo.getCreator_contents(), CreatorContent.ADAPTER);
        DishPersonalizedMarker dish_personalized_marker = dishInfo.getDish_personalized_marker();
        Variant variant = variantRedact;
        DishPersonalizedMarker dishPersonalizedMarkerRedact = dish_personalized_marker != null ? DishPersonalizedMarker.ADAPTER.redact(dish_personalized_marker) : null;
        Eatlists eatlists = dishInfo.getEatlists();
        Eatlists eatlistsRedact = eatlists != null ? Eatlists.ADAPTER.redact(eatlists) : null;
        List<ImageBadges> image_badges = dishInfo.getImage_badges();
        ProtoAdapter<ImageBadges> protoAdapter = ImageBadges.ADAPTER;
        List listM256redactElements7 = Internal.m256redactElements(image_badges, protoAdapter);
        StaticDishInfo static_dish_info = dishInfo.getStatic_dish_info();
        StaticDishInfo staticDishInfoRedact = static_dish_info != null ? StaticDishInfo.ADAPTER.redact(static_dish_info) : null;
        ImageBadges.RelativeSize size = dishInfo.getSize();
        StaticDishInfo staticDishInfo = staticDishInfoRedact;
        ImageBadges.RelativeSize relativeSizeRedact = size != null ? ImageBadges.RelativeSize.ADAPTER.redact(size) : null;
        ServeSize serve_size = dishInfo.getServe_size();
        ImageBadges.RelativeSize relativeSize = relativeSizeRedact;
        ServeSize serveSizeRedact = serve_size != null ? ServeSize.ADAPTER.redact(serve_size) : null;
        List listM256redactElements8 = Internal.m256redactElements(dishInfo.getItem_overlay_tags(), protoAdapter);
        MenuScrollConfig menu_scroll_config = dishInfo.getMenu_scroll_config();
        MenuScrollConfig menuScrollConfigRedact = menu_scroll_config != null ? MenuScrollConfig.ADAPTER.redact(menu_scroll_config) : null;
        DishOfTheDayPresentation dish_of_the_day_presentation = dishInfo.getDish_of_the_day_presentation();
        DishOfTheDayPresentation dishOfTheDayPresentationRedact = dish_of_the_day_presentation != null ? DishOfTheDayPresentation.ADAPTER.redact(dish_of_the_day_presentation) : null;
        MastheadPresentation masthead_presentation = dishInfo.getMasthead_presentation();
        MastheadPresentation mastheadPresentationRedact = masthead_presentation != null ? MastheadPresentation.ADAPTER.redact(masthead_presentation) : null;
        VideoCardInfo video_info = dishInfo.getVideo_info();
        VideoCardInfo videoCardInfoRedact = video_info != null ? VideoCardInfo.ADAPTER.redact(video_info) : null;
        TextInfo name_v2 = dishInfo.getName_v2();
        TextInfo textInfoRedact = name_v2 != null ? TextInfo.ADAPTER.redact(name_v2) : null;
        TextWithLimiter description_v2 = dishInfo.getDescription_v2();
        TextWithLimiter textWithLimiterRedact = description_v2 != null ? TextWithLimiter.ADAPTER.redact(description_v2) : null;
        ImageInfoLayoutCard.ItemStyle media_dimensions = dishInfo.getMedia_dimensions();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = media_dimensions != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(media_dimensions) : null;
        Footer next_category = dishInfo.getNext_category();
        Footer footerRedact = next_category != null ? Footer.ADAPTER.redact(next_category) : null;
        List listM256redactElements9 = Internal.m256redactElements(dishInfo.getWidget_badges(), PositionedWidgetBadgeList.ADAPTER);
        PriceComparisonComms price_comparison_comms = dishInfo.getPrice_comparison_comms();
        PriceComparisonComms priceComparisonCommsRedact = price_comparison_comms != null ? PriceComparisonComms.ADAPTER.redact(price_comparison_comms) : null;
        LootMetaInfo loot_meta_info = dishInfo.getLoot_meta_info();
        return DishInfo.a(dishInfo, variant, variantsV2Redact, listM256redactElements, dishAttributeRedact, ribbonRedact, listM256redactElements2, specialCategoryTagRedact, badgesEntityResponseRedact, accessibilityRedact, listM256redactElements3, listM256redactElements4, ratingsRedact, listM256redactElements5, listM256redactElements6, dishPersonalizedMarkerRedact, eatlistsRedact, listM256redactElements7, staticDishInfo, relativeSize, serveSizeRedact, listM256redactElements8, menuScrollConfigRedact, dishOfTheDayPresentationRedact, mastheadPresentationRedact, videoCardInfoRedact, textInfoRedact, textWithLimiterRedact, itemStyleRedact, footerRedact, listM256redactElements9, priceComparisonCommsRedact, loot_meta_info != null ? LootMetaInfo.ADAPTER.redact(loot_meta_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DishInfo dishInfo = (DishInfo) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        reverseProtoWriter.writeBytes(dishInfo.unknownFields());
        if (dishInfo.getLoot_meta_info() != null) {
            LootMetaInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 88, dishInfo.getLoot_meta_info());
        }
        ((ProtoAdapter) this.f27137a.getF87262a()).encodeWithTag(reverseProtoWriter, 87, dishInfo.getInstrumentation_meta_map());
        if (dishInfo.getPrice_comparison_comms() != null) {
            PriceComparisonComms.ADAPTER.encodeWithTag(reverseProtoWriter, 86, dishInfo.getPrice_comparison_comms());
        }
        if (dishInfo.getEnable_widget_badges()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 85, Boolean.valueOf(dishInfo.getEnable_widget_badges()));
        }
        PositionedWidgetBadgeList.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 84, dishInfo.getWidget_badges());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 83, dishInfo.getMenu_filter_ids());
        if (dishInfo.getIs_promoted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 82, Boolean.valueOf(dishInfo.getIs_promoted()));
        }
        if (dishInfo.getNext_category() != null) {
            Footer.ADAPTER.encodeWithTag(reverseProtoWriter, 81, dishInfo.getNext_category());
        }
        if (dishInfo.getMedia_dimensions() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 80, dishInfo.getMedia_dimensions());
        }
        if (dishInfo.getDescription_v2() != null) {
            TextWithLimiter.ADAPTER.encodeWithTag(reverseProtoWriter, 79, dishInfo.getDescription_v2());
        }
        if (dishInfo.getName_v2() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 78, dishInfo.getName_v2());
        }
        if (dishInfo.getVideo_info() != null) {
            VideoCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 77, dishInfo.getVideo_info());
        }
        if (dishInfo.getMasthead_presentation() != null) {
            MastheadPresentation.ADAPTER.encodeWithTag(reverseProtoWriter, 76, dishInfo.getMasthead_presentation());
        }
        if (!Intrinsics.e(dishInfo.getOffer_sub_header(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 75, dishInfo.getOffer_sub_header());
        }
        if (!Intrinsics.e(dishInfo.getOffer_header(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 74, dishInfo.getOffer_header());
        }
        if (!Intrinsics.e(dishInfo.getOffer_category(), OfferCategory.OFFER_CATEGORY_INVALID.INSTANCE)) {
            OfferCategory.ADAPTER.encodeWithTag(reverseProtoWriter, 73, dishInfo.getOffer_category());
        }
        if (!Float.valueOf(dishInfo.getPotential_discounted_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 72, Float.valueOf(dishInfo.getPotential_discounted_price()));
        }
        if (dishInfo.getDish_of_the_day_presentation() != null) {
            DishOfTheDayPresentation.ADAPTER.encodeWithTag(reverseProtoWriter, 71, dishInfo.getDish_of_the_day_presentation());
        }
        if (dishInfo.getHide_description()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 70, Boolean.valueOf(dishInfo.getHide_description()));
        }
        if (dishInfo.getMenu_scroll_config() != null) {
            MenuScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 69, dishInfo.getMenu_scroll_config());
        }
        if (!Intrinsics.e(dishInfo.getParent_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 68, dishInfo.getParent_id());
        }
        if (!Intrinsics.e(dishInfo.getNinetyninestore_image(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 67, dishInfo.getNinetyninestore_image());
        }
        if (dishInfo.getIs_ninetyninestore_item()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 66, Boolean.valueOf(dishInfo.getIs_ninetyninestore_item()));
        }
        ProtoAdapter<ImageBadges> protoAdapter2 = ImageBadges.ADAPTER;
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 65, dishInfo.getItem_overlay_tags());
        if (dishInfo.getServe_size() != null) {
            ServeSize.ADAPTER.encodeWithTag(reverseProtoWriter, 64, dishInfo.getServe_size());
        }
        if (dishInfo.getSize() != null) {
            ImageBadges.RelativeSize.ADAPTER.encodeWithTag(reverseProtoWriter, 63, dishInfo.getSize());
        }
        if (!Intrinsics.e(dishInfo.getEdgecache_dish_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 62, dishInfo.getEdgecache_dish_id());
        }
        if (!Intrinsics.e(dishInfo.getItem_offer_cart_meta(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 61, dishInfo.getItem_offer_cart_meta());
        }
        if (dishInfo.getStatic_dish_info() != null) {
            StaticDishInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 60, dishInfo.getStatic_dish_info());
        }
        if (dishInfo.getHas_static_info()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 59, Boolean.valueOf(dishInfo.getHas_static_info()));
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 58, dishInfo.getOffer_ids());
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 57, dishInfo.getImage_badges());
        if (!Intrinsics.e(dishInfo.getBolt_image_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 56, dishInfo.getBolt_image_id());
        }
        if (dishInfo.getIs_bolt()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 55, Boolean.valueOf(dishInfo.getIs_bolt()));
        }
        if (!Intrinsics.e(dishInfo.getImage_overlay_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 54, dishInfo.getImage_overlay_text());
        }
        if (!Intrinsics.e(dishInfo.getCart_context(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 53, dishInfo.getCart_context());
        }
        if (!Intrinsics.e(dishInfo.getOut_of_stock_image_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 52, dishInfo.getOut_of_stock_image_id());
        }
        if (dishInfo.getEatlists() != null) {
            Eatlists.ADAPTER.encodeWithTag(reverseProtoWriter, 51, dishInfo.getEatlists());
        }
        if (dishInfo.getItem_price_strike_off()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 50, Boolean.valueOf(dishInfo.getItem_price_strike_off()));
        }
        if (dishInfo.getIs_kidcategory()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 49, Boolean.valueOf(dishInfo.getIs_kidcategory()));
        }
        if (!Intrinsics.e(dishInfo.getItem_cart_category_type(), ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_INVALID.INSTANCE)) {
            ItemCartCategoryType.ADAPTER.encodeWithTag(reverseProtoWriter, 48, dishInfo.getItem_cart_category_type());
        }
        if (dishInfo.getPre_added_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 47, Integer.valueOf(dishInfo.getPre_added_quantity()));
        }
        if (dishInfo.getDish_personalized_marker() != null) {
            DishPersonalizedMarker.ADAPTER.encodeWithTag(reverseProtoWriter, 46, dishInfo.getDish_personalized_marker());
        }
        CreatorContent.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 45, dishInfo.getCreator_contents());
        CustomisationCategory.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 44, dishInfo.getCustomisation_categories());
        if (dishInfo.getRatings() != null) {
            Ratings.ADAPTER.encodeWithTag(reverseProtoWriter, 43, dishInfo.getRatings());
        }
        if (dishInfo.getIs_guiltfree()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 42, Boolean.valueOf(dishInfo.getIs_guiltfree()));
        }
        if (dishInfo.getIs_bestseller()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 41, Boolean.valueOf(dishInfo.getIs_bestseller()));
        }
        if (!Intrinsics.e(dishInfo.getImage_view(), ImageView.IMAGE_VIEW_INVALID.INSTANCE)) {
            ImageView.ADAPTER.encodeWithTag(reverseProtoWriter, 40, dishInfo.getImage_view());
        }
        if (!Intrinsics.e(dishInfo.getItem_level_discount(), ItemLevelDiscount.ITEM_LEVEL_DISCOUNT_INVALID.INSTANCE)) {
            ItemLevelDiscount.ADAPTER.encodeWithTag(reverseProtoWriter, 39, dishInfo.getItem_level_discount());
        }
        if (dishInfo.getIs_healthy()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 38, Boolean.valueOf(dishInfo.getIs_healthy()));
        }
        ProtoAdapter<SpecialCategoryTag> protoAdapter3 = SpecialCategoryTag.ADAPTER;
        protoAdapter3.asRepeated().encodeWithTag(reverseProtoWriter, 37, dishInfo.getSpecial_category_tags());
        ItemInfoTag.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 36, dishInfo.getItem_info_tags());
        if (dishInfo.getAccessibility() != null) {
            DishInfo.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 35, dishInfo.getAccessibility());
        }
        if (!Intrinsics.e(dishInfo.getAlt_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 34, dishInfo.getAlt_text());
        }
        if (!Intrinsics.e(dishInfo.getItem_nudge_type(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 33, dishInfo.getItem_nudge_type());
        }
        if (dishInfo.getBadges_v2() != null) {
            BadgesEntityResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 32, dishInfo.getBadges_v2());
        }
        if (!Intrinsics.e(dishInfo.getQuantity(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 31, dishInfo.getQuantity());
        }
        if (dishInfo.getItem_badge() != null) {
            protoAdapter3.encodeWithTag(reverseProtoWriter, 30, dishInfo.getItem_badge());
        }
        OfferTag.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 29, dishInfo.getOffer_tags());
        if (dishInfo.getShow_ribbon()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 28, Boolean.valueOf(dishInfo.getShow_ribbon()));
        }
        if (!Intrinsics.e(dishInfo.getSub_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 27, dishInfo.getSub_text());
        }
        if (!Intrinsics.e(dishInfo.getText(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 26, dishInfo.getText());
        }
        if (!Intrinsics.e(dishInfo.getType(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 25, dishInfo.getType());
        }
        if (dishInfo.getShow_image()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 24, Boolean.valueOf(dishInfo.getShow_image()));
        }
        if (dishInfo.getMax_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 23, Integer.valueOf(dishInfo.getMax_quantity()));
        }
        if (!Float.valueOf(dishInfo.getVariants_v2_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 22, Float.valueOf(dishInfo.getVariants_v2_price()));
        }
        if (!Intrinsics.e(dishInfo.getRest_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 21, dishInfo.getRest_id());
        }
        if (!Intrinsics.e(dishInfo.getReward_type(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 20, dishInfo.getReward_type());
        }
        if (dishInfo.getRibbon() != null) {
            Ribbon.ADAPTER.encodeWithTag(reverseProtoWriter, 19, dishInfo.getRibbon());
        }
        if (!Float.valueOf(dishInfo.getDefault_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 18, Float.valueOf(dishInfo.getDefault_price()));
        }
        if (dishInfo.getItem_attribute() != null) {
            DishAttribute.ADAPTER.encodeWithTag(reverseProtoWriter, 17, dishInfo.getItem_attribute());
        }
        if (!Intrinsics.e(dishInfo.getNext_available_at_message(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 16, dishInfo.getNext_available_at_message());
        }
        if (!Intrinsics.e(dishInfo.getOut_of_stock_message(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 15, dishInfo.getOut_of_stock_message());
        }
        AddonGroup.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 14, dishInfo.getAddons());
        if (dishInfo.getMax_free_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 13, Integer.valueOf(dishInfo.getMax_free_addons()));
        }
        if (dishInfo.getMax_addons() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 12, Integer.valueOf(dishInfo.getMax_addons()));
        }
        if (dishInfo.getVariants_v2() != null) {
            VariantsV2.ADAPTER.encodeWithTag(reverseProtoWriter, 11, dishInfo.getVariants_v2());
        }
        if (dishInfo.getVariants() != null) {
            Variant.ADAPTER.encodeWithTag(reverseProtoWriter, 10, dishInfo.getVariants());
        }
        if (!Float.valueOf(dishInfo.getFinal_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 9, Float.valueOf(dishInfo.getFinal_price()));
        }
        if (!Float.valueOf(dishInfo.getPrice()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 8, Float.valueOf(dishInfo.getPrice()));
        }
        if (dishInfo.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(dishInfo.getIs_veg()));
        }
        if (dishInfo.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(dishInfo.getIn_stock()));
        }
        if (!Intrinsics.e(dishInfo.getImage_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, dishInfo.getImage_id());
        }
        if (!Intrinsics.e(dishInfo.getDescription(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, dishInfo.getDescription());
        }
        if (!Intrinsics.e(dishInfo.getCategory(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, dishInfo.getCategory());
        }
        if (!Intrinsics.e(dishInfo.getName(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, dishInfo.getName());
        }
        if (Intrinsics.e(dishInfo.getId(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, dishInfo.getId());
    }
}
