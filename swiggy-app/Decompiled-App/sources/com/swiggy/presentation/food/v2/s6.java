package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.DynamicWidget;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        MealInfo mealInfoDecode = null;
        Analytics analyticsDecode = null;
        Restaurant restaurantDecode = null;
        DynamicWidget dynamicWidgetDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Meal(mealInfoDecode, analyticsDecode, restaurantDecode, dynamicWidgetDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                mealInfoDecode = MealInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                restaurantDecode = Restaurant.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dynamicWidgetDecode = DynamicWidget.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Meal meal = (Meal) obj;
        if (meal.getInfo() != null) {
            MealInfo.ADAPTER.encodeWithTag(protoWriter, 1, meal.getInfo());
        }
        if (meal.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, meal.getAnalytics());
        }
        if (meal.getRestaurant() != null) {
            Restaurant.ADAPTER.encodeWithTag(protoWriter, 3, meal.getRestaurant());
        }
        if (meal.getDynamic_widget() != null) {
            DynamicWidget.ADAPTER.encodeWithTag(protoWriter, 4, meal.getDynamic_widget());
        }
        protoWriter.writeBytes(meal.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Meal meal = (Meal) obj;
        int iE = meal.unknownFields().e();
        if (meal.getInfo() != null) {
            iE += MealInfo.ADAPTER.encodedSizeWithTag(1, meal.getInfo());
        }
        if (meal.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(2, meal.getAnalytics());
        }
        if (meal.getRestaurant() != null) {
            iE += Restaurant.ADAPTER.encodedSizeWithTag(3, meal.getRestaurant());
        }
        return meal.getDynamic_widget() != null ? DynamicWidget.ADAPTER.encodedSizeWithTag(4, meal.getDynamic_widget()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Meal meal = (Meal) obj;
        MealInfo info = meal.getInfo();
        MealInfo mealInfoRedact = info != null ? MealInfo.ADAPTER.redact(info) : null;
        Analytics analytics = meal.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Restaurant restaurant = meal.getRestaurant();
        Restaurant restaurantRedact = restaurant != null ? Restaurant.ADAPTER.redact(restaurant) : null;
        DynamicWidget dynamic_widget = meal.getDynamic_widget();
        return new Meal(mealInfoRedact, analyticsRedact, restaurantRedact, dynamic_widget != null ? DynamicWidget.ADAPTER.redact(dynamic_widget) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Meal meal = (Meal) obj;
        reverseProtoWriter.writeBytes(meal.unknownFields());
        if (meal.getDynamic_widget() != null) {
            DynamicWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 4, meal.getDynamic_widget());
        }
        if (meal.getRestaurant() != null) {
            Restaurant.ADAPTER.encodeWithTag(reverseProtoWriter, 3, meal.getRestaurant());
        }
        if (meal.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, meal.getAnalytics());
        }
        if (meal.getInfo() != null) {
            MealInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, meal.getInfo());
        }
    }
}
