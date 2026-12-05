package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        RestaurantInfo restaurantInfoDecode = null;
        Cta ctaDecode = null;
        RestaurantCtaWithParams restaurantCtaWithParamsDecode = null;
        GroupCartInfo groupCartInfoDecode = null;
        Restaurant.DishStyle dishStyleDecode = null;
        Layout.Theme themeDecode = null;
        String strDecode = "";
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Restaurant(restaurantInfoDecode, analyticsDecode, ctaDecode, restaurantCtaWithParamsDecode, strDecode, groupCartInfoDecode, dishStyleDecode, themeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    restaurantInfoDecode = RestaurantInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    restaurantCtaWithParamsDecode = RestaurantCtaWithParams.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    groupCartInfoDecode = GroupCartInfo.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    dishStyleDecode = Restaurant.DishStyle.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    themeDecode = Layout.Theme.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Restaurant restaurant = (Restaurant) obj;
        if (restaurant.getInfo() != null) {
            RestaurantInfo.ADAPTER.encodeWithTag(protoWriter, 1, restaurant.getInfo());
        }
        if (restaurant.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, restaurant.getAnalytics());
        }
        if (restaurant.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, restaurant.getCta());
        }
        if (restaurant.getCta_with_params() != null) {
            RestaurantCtaWithParams.ADAPTER.encodeWithTag(protoWriter, 4, restaurant.getCta_with_params());
        }
        if (!Intrinsics.e(restaurant.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, restaurant.getWidget_id());
        }
        if (restaurant.getGroup_cart_info() != null) {
            GroupCartInfo.ADAPTER.encodeWithTag(protoWriter, 6, restaurant.getGroup_cart_info());
        }
        if (restaurant.getDish_style() != null) {
            Restaurant.DishStyle.ADAPTER.encodeWithTag(protoWriter, 7, restaurant.getDish_style());
        }
        if (restaurant.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 8, restaurant.getWidget_theme());
        }
        protoWriter.writeBytes(restaurant.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Restaurant restaurant = (Restaurant) obj;
        int iE = restaurant.unknownFields().e();
        if (restaurant.getInfo() != null) {
            iE += RestaurantInfo.ADAPTER.encodedSizeWithTag(1, restaurant.getInfo());
        }
        if (restaurant.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(2, restaurant.getAnalytics());
        }
        if (restaurant.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, restaurant.getCta());
        }
        if (restaurant.getCta_with_params() != null) {
            iE += RestaurantCtaWithParams.ADAPTER.encodedSizeWithTag(4, restaurant.getCta_with_params());
        }
        if (!Intrinsics.e(restaurant.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, restaurant.getWidget_id());
        }
        if (restaurant.getGroup_cart_info() != null) {
            iE += GroupCartInfo.ADAPTER.encodedSizeWithTag(6, restaurant.getGroup_cart_info());
        }
        if (restaurant.getDish_style() != null) {
            iE += Restaurant.DishStyle.ADAPTER.encodedSizeWithTag(7, restaurant.getDish_style());
        }
        return restaurant.getWidget_theme() != null ? Layout.Theme.ADAPTER.encodedSizeWithTag(8, restaurant.getWidget_theme()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Restaurant restaurant = (Restaurant) obj;
        RestaurantInfo info = restaurant.getInfo();
        RestaurantInfo restaurantInfoRedact = info != null ? RestaurantInfo.ADAPTER.redact(info) : null;
        Analytics analytics = restaurant.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Cta cta = restaurant.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        RestaurantCtaWithParams cta_with_params = restaurant.getCta_with_params();
        RestaurantCtaWithParams restaurantCtaWithParamsRedact = cta_with_params != null ? RestaurantCtaWithParams.ADAPTER.redact(cta_with_params) : null;
        GroupCartInfo group_cart_info = restaurant.getGroup_cart_info();
        GroupCartInfo groupCartInfoRedact = group_cart_info != null ? GroupCartInfo.ADAPTER.redact(group_cart_info) : null;
        Restaurant.DishStyle dish_style = restaurant.getDish_style();
        Restaurant.DishStyle dishStyleRedact = dish_style != null ? Restaurant.DishStyle.ADAPTER.redact(dish_style) : null;
        Layout.Theme widget_theme = restaurant.getWidget_theme();
        return Restaurant.a(restaurant, restaurantInfoRedact, analyticsRedact, ctaRedact, restaurantCtaWithParamsRedact, groupCartInfoRedact, dishStyleRedact, widget_theme != null ? Layout.Theme.ADAPTER.redact(widget_theme) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Restaurant restaurant = (Restaurant) obj;
        reverseProtoWriter.writeBytes(restaurant.unknownFields());
        if (restaurant.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 8, restaurant.getWidget_theme());
        }
        if (restaurant.getDish_style() != null) {
            Restaurant.DishStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 7, restaurant.getDish_style());
        }
        if (restaurant.getGroup_cart_info() != null) {
            GroupCartInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, restaurant.getGroup_cart_info());
        }
        if (!Intrinsics.e(restaurant.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, restaurant.getWidget_id());
        }
        if (restaurant.getCta_with_params() != null) {
            RestaurantCtaWithParams.ADAPTER.encodeWithTag(reverseProtoWriter, 4, restaurant.getCta_with_params());
        }
        if (restaurant.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, restaurant.getCta());
        }
        if (restaurant.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, restaurant.getAnalytics());
        }
        if (restaurant.getInfo() != null) {
            RestaurantInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, restaurant.getInfo());
        }
    }
}
