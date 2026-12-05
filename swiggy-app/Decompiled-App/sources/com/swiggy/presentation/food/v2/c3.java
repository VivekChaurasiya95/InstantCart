package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        DishSRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_INVALID dish_srp_offer_variant_type_invalid = DishSRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_INVALID.INSTANCE;
        DishGroupViewType.DISH_GROUP_VIEW_TYPE_INVALID dish_group_view_type_invalid = DishGroupViewType.DISH_GROUP_VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        HeaderAction headerActionDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        boolean zBooleanValue = false;
        DishGroupViewType dishGroupViewTypeDecode = dish_group_view_type_invalid;
        Restaurant restaurantDecode = null;
        Explore exploreDecode = null;
        DishSRPOfferVariantType dishSRPOfferVariantTypeDecode = dish_srp_offer_variant_type_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DishGroup(restaurantDecode, arrayList, strDecode, zBooleanValue, dishSRPOfferVariantTypeDecode, dishGroupViewTypeDecode, strDecode2, exploreDecode, headerActionDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    restaurantDecode = Restaurant.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    dishGroupViewTypeDecode = dishGroupViewTypeDecode;
                    restaurantDecode = restaurantDecode;
                    arrayList.add(Dish.ADAPTER.decode(protoReader));
                    restaurantDecode = restaurantDecode;
                    exploreDecode = exploreDecode;
                    dishGroupViewTypeDecode = dishGroupViewTypeDecode;
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    dishGroupViewTypeDecode = dishGroupViewTypeDecode;
                    restaurantDecode = restaurantDecode;
                    try {
                        restaurantDecode = restaurantDecode;
                        dishSRPOfferVariantTypeDecode = DishSRPOfferVariantType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        restaurantDecode = restaurantDecode;
                        exploreDecode = exploreDecode;
                    }
                    dishGroupViewTypeDecode = dishGroupViewTypeDecode;
                    break;
                case 6:
                    try {
                        dishGroupViewTypeDecode = DishGroupViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        restaurantDecode = restaurantDecode;
                        exploreDecode = exploreDecode;
                        dishGroupViewTypeDecode = dishGroupViewTypeDecode;
                    }
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    exploreDecode = Explore.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    headerActionDecode = HeaderAction.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    restaurantDecode = restaurantDecode;
                    exploreDecode = exploreDecode;
                    dishGroupViewTypeDecode = dishGroupViewTypeDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DishGroup dishGroup = (DishGroup) obj;
        if (dishGroup.getRestaurant() != null) {
            Restaurant.ADAPTER.encodeWithTag(protoWriter, 1, dishGroup.getRestaurant());
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, dishGroup.getDishes());
        if (!Intrinsics.e(dishGroup.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dishGroup.getId());
        }
        if (dishGroup.getIs_menu_visitable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(dishGroup.getIs_menu_visitable()));
        }
        if (!Intrinsics.e(dishGroup.getDish_srp_offer_variant_type(), DishSRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_INVALID.INSTANCE)) {
            DishSRPOfferVariantType.ADAPTER.encodeWithTag(protoWriter, 5, dishGroup.getDish_srp_offer_variant_type());
        }
        if (!Intrinsics.e(dishGroup.getDish_group_view_type(), DishGroupViewType.DISH_GROUP_VIEW_TYPE_INVALID.INSTANCE)) {
            DishGroupViewType.ADAPTER.encodeWithTag(protoWriter, 6, dishGroup.getDish_group_view_type());
        }
        if (!Intrinsics.e(dishGroup.getDish_group_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, dishGroup.getDish_group_title());
        }
        if (dishGroup.getExplore() != null) {
            Explore.ADAPTER.encodeWithTag(protoWriter, 8, dishGroup.getExplore());
        }
        if (dishGroup.getHeader_action() != null) {
            HeaderAction.ADAPTER.encodeWithTag(protoWriter, 9, dishGroup.getHeader_action());
        }
        protoWriter.writeBytes(dishGroup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DishGroup dishGroup = (DishGroup) obj;
        int iE = dishGroup.unknownFields().e();
        if (dishGroup.getRestaurant() != null) {
            iE += Restaurant.ADAPTER.encodedSizeWithTag(1, dishGroup.getRestaurant());
        }
        int iEncodedSizeWithTag = Dish.ADAPTER.asRepeated().encodedSizeWithTag(2, dishGroup.getDishes()) + iE;
        if (!Intrinsics.e(dishGroup.getId(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, dishGroup.getId());
        }
        if (dishGroup.getIs_menu_visitable()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(dishGroup.getIs_menu_visitable()));
        }
        if (!Intrinsics.e(dishGroup.getDish_srp_offer_variant_type(), DishSRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += DishSRPOfferVariantType.ADAPTER.encodedSizeWithTag(5, dishGroup.getDish_srp_offer_variant_type());
        }
        if (!Intrinsics.e(dishGroup.getDish_group_view_type(), DishGroupViewType.DISH_GROUP_VIEW_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += DishGroupViewType.ADAPTER.encodedSizeWithTag(6, dishGroup.getDish_group_view_type());
        }
        if (!Intrinsics.e(dishGroup.getDish_group_title(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, dishGroup.getDish_group_title());
        }
        if (dishGroup.getExplore() != null) {
            iEncodedSizeWithTag += Explore.ADAPTER.encodedSizeWithTag(8, dishGroup.getExplore());
        }
        return dishGroup.getHeader_action() != null ? HeaderAction.ADAPTER.encodedSizeWithTag(9, dishGroup.getHeader_action()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DishGroup dishGroup = (DishGroup) obj;
        Restaurant restaurant = dishGroup.getRestaurant();
        Restaurant restaurantRedact = restaurant != null ? Restaurant.ADAPTER.redact(restaurant) : null;
        List listM256redactElements = Internal.m256redactElements(dishGroup.getDishes(), Dish.ADAPTER);
        Explore explore = dishGroup.getExplore();
        Explore exploreRedact = explore != null ? Explore.ADAPTER.redact(explore) : null;
        HeaderAction header_action = dishGroup.getHeader_action();
        return DishGroup.a(dishGroup, restaurantRedact, listM256redactElements, exploreRedact, header_action != null ? HeaderAction.ADAPTER.redact(header_action) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DishGroup dishGroup = (DishGroup) obj;
        reverseProtoWriter.writeBytes(dishGroup.unknownFields());
        if (dishGroup.getHeader_action() != null) {
            HeaderAction.ADAPTER.encodeWithTag(reverseProtoWriter, 9, dishGroup.getHeader_action());
        }
        if (dishGroup.getExplore() != null) {
            Explore.ADAPTER.encodeWithTag(reverseProtoWriter, 8, dishGroup.getExplore());
        }
        if (!Intrinsics.e(dishGroup.getDish_group_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, dishGroup.getDish_group_title());
        }
        if (!Intrinsics.e(dishGroup.getDish_group_view_type(), DishGroupViewType.DISH_GROUP_VIEW_TYPE_INVALID.INSTANCE)) {
            DishGroupViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 6, dishGroup.getDish_group_view_type());
        }
        if (!Intrinsics.e(dishGroup.getDish_srp_offer_variant_type(), DishSRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_INVALID.INSTANCE)) {
            DishSRPOfferVariantType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, dishGroup.getDish_srp_offer_variant_type());
        }
        if (dishGroup.getIs_menu_visitable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(dishGroup.getIs_menu_visitable()));
        }
        if (!Intrinsics.e(dishGroup.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, dishGroup.getId());
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, dishGroup.getDishes());
        if (dishGroup.getRestaurant() != null) {
            Restaurant.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dishGroup.getRestaurant());
        }
    }
}
