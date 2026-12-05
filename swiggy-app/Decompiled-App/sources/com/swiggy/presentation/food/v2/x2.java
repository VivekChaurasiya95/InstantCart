package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        WidgetType.WIDGET_TYPE_INVALID widget_type_invalid = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Analytics analyticsDecode = null;
        Restaurant restaurantDecode = null;
        AddButtonConfiguration addButtonConfigurationDecode = null;
        ApplicableFacets applicableFacetsDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        WidgetType widgetTypeDecode = widget_type_invalid;
        DishInfo dishInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Dish(dishInfoDecode, analyticsDecode, restaurantDecode, zBooleanValue, zBooleanValue2, zBooleanValue3, addButtonConfigurationDecode, applicableFacetsDecode, widgetTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    dishInfoDecode = DishInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    restaurantDecode = Restaurant.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    addButtonConfigurationDecode = AddButtonConfiguration.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    applicableFacetsDecode = ApplicableFacets.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    try {
                        widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Dish dish = (Dish) obj;
        if (dish.getInfo() != null) {
            DishInfo.ADAPTER.encodeWithTag(protoWriter, 1, dish.getInfo());
        }
        if (dish.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, dish.getAnalytics());
        }
        if (dish.getRestaurant() != null) {
            Restaurant.ADAPTER.encodeWithTag(protoWriter, 3, dish.getRestaurant());
        }
        if (dish.getHide_restaurant_details()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(dish.getHide_restaurant_details()));
        }
        if (dish.getHide_restaurant_rating()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(dish.getHide_restaurant_rating()));
        }
        if (dish.getHide_dish_rating()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(dish.getHide_dish_rating()));
        }
        if (dish.getAdd_button_configuration() != null) {
            AddButtonConfiguration.ADAPTER.encodeWithTag(protoWriter, 7, dish.getAdd_button_configuration());
        }
        if (dish.getApplicable_facets() != null) {
            ApplicableFacets.ADAPTER.encodeWithTag(protoWriter, 8, dish.getApplicable_facets());
        }
        if (!Intrinsics.e(dish.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 9, dish.getWidget_type());
        }
        protoWriter.writeBytes(dish.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Dish dish = (Dish) obj;
        int iE = dish.unknownFields().e();
        if (dish.getInfo() != null) {
            iE += DishInfo.ADAPTER.encodedSizeWithTag(1, dish.getInfo());
        }
        if (dish.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(2, dish.getAnalytics());
        }
        if (dish.getRestaurant() != null) {
            iE += Restaurant.ADAPTER.encodedSizeWithTag(3, dish.getRestaurant());
        }
        if (dish.getHide_restaurant_details()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(dish.getHide_restaurant_details()));
        }
        if (dish.getHide_restaurant_rating()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(dish.getHide_restaurant_rating()));
        }
        if (dish.getHide_dish_rating()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(dish.getHide_dish_rating()));
        }
        if (dish.getAdd_button_configuration() != null) {
            iE += AddButtonConfiguration.ADAPTER.encodedSizeWithTag(7, dish.getAdd_button_configuration());
        }
        if (dish.getApplicable_facets() != null) {
            iE += ApplicableFacets.ADAPTER.encodedSizeWithTag(8, dish.getApplicable_facets());
        }
        return !Intrinsics.e(dish.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE) ? WidgetType.ADAPTER.encodedSizeWithTag(9, dish.getWidget_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Dish dish = (Dish) obj;
        DishInfo info = dish.getInfo();
        DishInfo dishInfoRedact = info != null ? DishInfo.ADAPTER.redact(info) : null;
        Analytics analytics = dish.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Restaurant restaurant = dish.getRestaurant();
        Restaurant restaurantRedact = restaurant != null ? Restaurant.ADAPTER.redact(restaurant) : null;
        AddButtonConfiguration add_button_configuration = dish.getAdd_button_configuration();
        AddButtonConfiguration addButtonConfigurationRedact = add_button_configuration != null ? AddButtonConfiguration.ADAPTER.redact(add_button_configuration) : null;
        ApplicableFacets applicable_facets = dish.getApplicable_facets();
        return Dish.a(dish, dishInfoRedact, analyticsRedact, restaurantRedact, addButtonConfigurationRedact, applicable_facets != null ? ApplicableFacets.ADAPTER.redact(applicable_facets) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Dish dish = (Dish) obj;
        reverseProtoWriter.writeBytes(dish.unknownFields());
        if (!Intrinsics.e(dish.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 9, dish.getWidget_type());
        }
        if (dish.getApplicable_facets() != null) {
            ApplicableFacets.ADAPTER.encodeWithTag(reverseProtoWriter, 8, dish.getApplicable_facets());
        }
        if (dish.getAdd_button_configuration() != null) {
            AddButtonConfiguration.ADAPTER.encodeWithTag(reverseProtoWriter, 7, dish.getAdd_button_configuration());
        }
        if (dish.getHide_dish_rating()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(dish.getHide_dish_rating()));
        }
        if (dish.getHide_restaurant_rating()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(dish.getHide_restaurant_rating()));
        }
        if (dish.getHide_restaurant_details()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(dish.getHide_restaurant_details()));
        }
        if (dish.getRestaurant() != null) {
            Restaurant.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dish.getRestaurant());
        }
        if (dish.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dish.getAnalytics());
        }
        if (dish.getInfo() != null) {
            DishInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dish.getInfo());
        }
    }
}
