package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ba extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        DishGroup dishGroupDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantDishGroup(dishGroupDecode, widgetTypeDecode, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dishGroupDecode = DishGroup.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantDishGroup restaurantDishGroup = (RestaurantDishGroup) obj;
        if (restaurantDishGroup.getDish_group() != null) {
            DishGroup.ADAPTER.encodeWithTag(protoWriter, 1, restaurantDishGroup.getDish_group());
        }
        if (!Intrinsics.e(restaurantDishGroup.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 2, restaurantDishGroup.getWidget_type());
        }
        if (restaurantDishGroup.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 3, restaurantDishGroup.getStyle());
        }
        protoWriter.writeBytes(restaurantDishGroup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantDishGroup restaurantDishGroup = (RestaurantDishGroup) obj;
        int iE = restaurantDishGroup.unknownFields().e();
        if (restaurantDishGroup.getDish_group() != null) {
            iE += DishGroup.ADAPTER.encodedSizeWithTag(1, restaurantDishGroup.getDish_group());
        }
        if (!Intrinsics.e(restaurantDishGroup.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iE += WidgetType.ADAPTER.encodedSizeWithTag(2, restaurantDishGroup.getWidget_type());
        }
        return restaurantDishGroup.getStyle() != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(3, restaurantDishGroup.getStyle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantDishGroup restaurantDishGroup = (RestaurantDishGroup) obj;
        DishGroup dish_group = restaurantDishGroup.getDish_group();
        DishGroup dishGroupRedact = dish_group != null ? DishGroup.ADAPTER.redact(dish_group) : null;
        ImageInfoLayoutCard.ItemStyle style = restaurantDishGroup.getStyle();
        return RestaurantDishGroup.a(restaurantDishGroup, dishGroupRedact, style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantDishGroup restaurantDishGroup = (RestaurantDishGroup) obj;
        reverseProtoWriter.writeBytes(restaurantDishGroup.unknownFields());
        if (restaurantDishGroup.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, restaurantDishGroup.getStyle());
        }
        if (!Intrinsics.e(restaurantDishGroup.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, restaurantDishGroup.getWidget_type());
        }
        if (restaurantDishGroup.getDish_group() != null) {
            DishGroup.ADAPTER.encodeWithTag(reverseProtoWriter, 1, restaurantDishGroup.getDish_group());
        }
    }
}
