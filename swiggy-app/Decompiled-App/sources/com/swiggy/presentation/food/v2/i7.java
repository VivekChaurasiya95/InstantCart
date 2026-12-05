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
public final class i7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        RestaurantBadges restaurantBadgesDecode = null;
        while (true) {
            RestaurantBadges restaurantBadges = restaurantBadgesDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new MenuVegFilterAndBadgeV2(arrayList, restaurantBadges, arrayList2, widgetTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    arrayList.add(Filter.ADAPTER.decode(protoReader));
                } else if (iNextTag != 2) {
                    if (iNextTag == 3) {
                        arrayList2.add(RestaurantAttributes.ADAPTER.decode(protoReader));
                    } else if (iNextTag != 4) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        try {
                            widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                    }
                }
            }
            restaurantBadgesDecode = RestaurantBadges.ADAPTER.decode(protoReader);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MenuVegFilterAndBadgeV2 menuVegFilterAndBadgeV2 = (MenuVegFilterAndBadgeV2) obj;
        Filter.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, menuVegFilterAndBadgeV2.getFilter());
        if (menuVegFilterAndBadgeV2.getBadges() != null) {
            RestaurantBadges.ADAPTER.encodeWithTag(protoWriter, 2, menuVegFilterAndBadgeV2.getBadges());
        }
        RestaurantAttributes.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, menuVegFilterAndBadgeV2.getAttributes());
        if (!Intrinsics.e(menuVegFilterAndBadgeV2.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 4, menuVegFilterAndBadgeV2.getWidget_type());
        }
        protoWriter.writeBytes(menuVegFilterAndBadgeV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MenuVegFilterAndBadgeV2 menuVegFilterAndBadgeV2 = (MenuVegFilterAndBadgeV2) obj;
        int iEncodedSizeWithTag = Filter.ADAPTER.asRepeated().encodedSizeWithTag(1, menuVegFilterAndBadgeV2.getFilter()) + menuVegFilterAndBadgeV2.unknownFields().e();
        if (menuVegFilterAndBadgeV2.getBadges() != null) {
            iEncodedSizeWithTag += RestaurantBadges.ADAPTER.encodedSizeWithTag(2, menuVegFilterAndBadgeV2.getBadges());
        }
        int iEncodedSizeWithTag2 = RestaurantAttributes.ADAPTER.asRepeated().encodedSizeWithTag(3, menuVegFilterAndBadgeV2.getAttributes()) + iEncodedSizeWithTag;
        return !Intrinsics.e(menuVegFilterAndBadgeV2.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE) ? WidgetType.ADAPTER.encodedSizeWithTag(4, menuVegFilterAndBadgeV2.getWidget_type()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MenuVegFilterAndBadgeV2 menuVegFilterAndBadgeV2 = (MenuVegFilterAndBadgeV2) obj;
        List listM256redactElements = Internal.m256redactElements(menuVegFilterAndBadgeV2.getFilter(), Filter.ADAPTER);
        RestaurantBadges badges = menuVegFilterAndBadgeV2.getBadges();
        return MenuVegFilterAndBadgeV2.a(menuVegFilterAndBadgeV2, listM256redactElements, badges != null ? RestaurantBadges.ADAPTER.redact(badges) : null, Internal.m256redactElements(menuVegFilterAndBadgeV2.getAttributes(), RestaurantAttributes.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MenuVegFilterAndBadgeV2 menuVegFilterAndBadgeV2 = (MenuVegFilterAndBadgeV2) obj;
        reverseProtoWriter.writeBytes(menuVegFilterAndBadgeV2.unknownFields());
        if (!Intrinsics.e(menuVegFilterAndBadgeV2.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, menuVegFilterAndBadgeV2.getWidget_type());
        }
        RestaurantAttributes.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, menuVegFilterAndBadgeV2.getAttributes());
        if (menuVegFilterAndBadgeV2.getBadges() != null) {
            RestaurantBadges.ADAPTER.encodeWithTag(reverseProtoWriter, 2, menuVegFilterAndBadgeV2.getBadges());
        }
        Filter.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, menuVegFilterAndBadgeV2.getFilter());
    }
}
