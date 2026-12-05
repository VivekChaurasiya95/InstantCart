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
public final class ha extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        CreativeStyles creativeStylesDecode = null;
        Style styleDecode = null;
        RestaurantInfoWithStyle.Explore exploreDecode = null;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantInfoWithStyle(arrayList, strDecode2, strDecode, widgetTypeDecode, creativeStylesDecode, styleDecode, exploreDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(Restaurant.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    try {
                        widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 5:
                    creativeStylesDecode = CreativeStyles.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    styleDecode = Style.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    exploreDecode = RestaurantInfoWithStyle.Explore.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantInfoWithStyle restaurantInfoWithStyle = (RestaurantInfoWithStyle) obj;
        Restaurant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, restaurantInfoWithStyle.getRestaurants());
        if (!Intrinsics.e(restaurantInfoWithStyle.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantInfoWithStyle.getTheme());
        }
        if (!Intrinsics.e(restaurantInfoWithStyle.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, restaurantInfoWithStyle.getCollection_id());
        }
        if (!Intrinsics.e(restaurantInfoWithStyle.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 4, restaurantInfoWithStyle.getWidget_type());
        }
        if (restaurantInfoWithStyle.getCreative_styles() != null) {
            CreativeStyles.ADAPTER.encodeWithTag(protoWriter, 5, restaurantInfoWithStyle.getCreative_styles());
        }
        if (restaurantInfoWithStyle.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 6, restaurantInfoWithStyle.getStyle());
        }
        if (restaurantInfoWithStyle.getExplore() != null) {
            RestaurantInfoWithStyle.Explore.ADAPTER.encodeWithTag(protoWriter, 7, restaurantInfoWithStyle.getExplore());
        }
        protoWriter.writeBytes(restaurantInfoWithStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantInfoWithStyle restaurantInfoWithStyle = (RestaurantInfoWithStyle) obj;
        int iEncodedSizeWithTag = Restaurant.ADAPTER.asRepeated().encodedSizeWithTag(1, restaurantInfoWithStyle.getRestaurants()) + restaurantInfoWithStyle.unknownFields().e();
        if (!Intrinsics.e(restaurantInfoWithStyle.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantInfoWithStyle.getTheme());
        }
        if (!Intrinsics.e(restaurantInfoWithStyle.getCollection_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, restaurantInfoWithStyle.getCollection_id());
        }
        if (!Intrinsics.e(restaurantInfoWithStyle.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += WidgetType.ADAPTER.encodedSizeWithTag(4, restaurantInfoWithStyle.getWidget_type());
        }
        if (restaurantInfoWithStyle.getCreative_styles() != null) {
            iEncodedSizeWithTag += CreativeStyles.ADAPTER.encodedSizeWithTag(5, restaurantInfoWithStyle.getCreative_styles());
        }
        if (restaurantInfoWithStyle.getStyle() != null) {
            iEncodedSizeWithTag += Style.ADAPTER.encodedSizeWithTag(6, restaurantInfoWithStyle.getStyle());
        }
        return restaurantInfoWithStyle.getExplore() != null ? RestaurantInfoWithStyle.Explore.ADAPTER.encodedSizeWithTag(7, restaurantInfoWithStyle.getExplore()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantInfoWithStyle restaurantInfoWithStyle = (RestaurantInfoWithStyle) obj;
        List listM256redactElements = Internal.m256redactElements(restaurantInfoWithStyle.getRestaurants(), Restaurant.ADAPTER);
        CreativeStyles creative_styles = restaurantInfoWithStyle.getCreative_styles();
        CreativeStyles creativeStylesRedact = creative_styles != null ? CreativeStyles.ADAPTER.redact(creative_styles) : null;
        Style style = restaurantInfoWithStyle.getStyle();
        Style styleRedact = style != null ? Style.ADAPTER.redact(style) : null;
        RestaurantInfoWithStyle.Explore explore = restaurantInfoWithStyle.getExplore();
        return RestaurantInfoWithStyle.a(restaurantInfoWithStyle, listM256redactElements, creativeStylesRedact, styleRedact, explore != null ? RestaurantInfoWithStyle.Explore.ADAPTER.redact(explore) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantInfoWithStyle restaurantInfoWithStyle = (RestaurantInfoWithStyle) obj;
        reverseProtoWriter.writeBytes(restaurantInfoWithStyle.unknownFields());
        if (restaurantInfoWithStyle.getExplore() != null) {
            RestaurantInfoWithStyle.Explore.ADAPTER.encodeWithTag(reverseProtoWriter, 7, restaurantInfoWithStyle.getExplore());
        }
        if (restaurantInfoWithStyle.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 6, restaurantInfoWithStyle.getStyle());
        }
        if (restaurantInfoWithStyle.getCreative_styles() != null) {
            CreativeStyles.ADAPTER.encodeWithTag(reverseProtoWriter, 5, restaurantInfoWithStyle.getCreative_styles());
        }
        if (!Intrinsics.e(restaurantInfoWithStyle.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, restaurantInfoWithStyle.getWidget_type());
        }
        if (!Intrinsics.e(restaurantInfoWithStyle.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, restaurantInfoWithStyle.getCollection_id());
        }
        if (!Intrinsics.e(restaurantInfoWithStyle.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantInfoWithStyle.getTheme());
        }
        Restaurant.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, restaurantInfoWithStyle.getRestaurants());
    }
}
