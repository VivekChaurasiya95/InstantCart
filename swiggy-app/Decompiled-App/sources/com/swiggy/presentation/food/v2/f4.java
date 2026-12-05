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
public final class f4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Style styleDecode = null;
        CreativeStyles creativeStylesDecode = null;
        FavouriteRestaurantInfoWithStyle.Explore exploreDecode = null;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FavouriteRestaurantInfoWithStyle(arrayList, strDecode2, widgetTypeDecode, styleDecode, strDecode, creativeStylesDecode, exploreDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(Restaurant.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    try {
                        widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 4:
                    styleDecode = Style.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    creativeStylesDecode = CreativeStyles.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    exploreDecode = FavouriteRestaurantInfoWithStyle.Explore.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle = (FavouriteRestaurantInfoWithStyle) obj;
        Restaurant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, favouriteRestaurantInfoWithStyle.getRestaurants());
        if (!Intrinsics.e(favouriteRestaurantInfoWithStyle.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, favouriteRestaurantInfoWithStyle.getTheme());
        }
        if (!Intrinsics.e(favouriteRestaurantInfoWithStyle.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 3, favouriteRestaurantInfoWithStyle.getWidget_type());
        }
        if (favouriteRestaurantInfoWithStyle.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 4, favouriteRestaurantInfoWithStyle.getStyle());
        }
        if (!Intrinsics.e(favouriteRestaurantInfoWithStyle.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, favouriteRestaurantInfoWithStyle.getCollection_id());
        }
        if (favouriteRestaurantInfoWithStyle.getCreative_styles() != null) {
            CreativeStyles.ADAPTER.encodeWithTag(protoWriter, 6, favouriteRestaurantInfoWithStyle.getCreative_styles());
        }
        if (favouriteRestaurantInfoWithStyle.getExplore() != null) {
            FavouriteRestaurantInfoWithStyle.Explore.ADAPTER.encodeWithTag(protoWriter, 7, favouriteRestaurantInfoWithStyle.getExplore());
        }
        protoWriter.writeBytes(favouriteRestaurantInfoWithStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle = (FavouriteRestaurantInfoWithStyle) obj;
        int iEncodedSizeWithTag = Restaurant.ADAPTER.asRepeated().encodedSizeWithTag(1, favouriteRestaurantInfoWithStyle.getRestaurants()) + favouriteRestaurantInfoWithStyle.unknownFields().e();
        if (!Intrinsics.e(favouriteRestaurantInfoWithStyle.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, favouriteRestaurantInfoWithStyle.getTheme());
        }
        if (!Intrinsics.e(favouriteRestaurantInfoWithStyle.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += WidgetType.ADAPTER.encodedSizeWithTag(3, favouriteRestaurantInfoWithStyle.getWidget_type());
        }
        if (favouriteRestaurantInfoWithStyle.getStyle() != null) {
            iEncodedSizeWithTag += Style.ADAPTER.encodedSizeWithTag(4, favouriteRestaurantInfoWithStyle.getStyle());
        }
        if (!Intrinsics.e(favouriteRestaurantInfoWithStyle.getCollection_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, favouriteRestaurantInfoWithStyle.getCollection_id());
        }
        if (favouriteRestaurantInfoWithStyle.getCreative_styles() != null) {
            iEncodedSizeWithTag += CreativeStyles.ADAPTER.encodedSizeWithTag(6, favouriteRestaurantInfoWithStyle.getCreative_styles());
        }
        return favouriteRestaurantInfoWithStyle.getExplore() != null ? FavouriteRestaurantInfoWithStyle.Explore.ADAPTER.encodedSizeWithTag(7, favouriteRestaurantInfoWithStyle.getExplore()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle = (FavouriteRestaurantInfoWithStyle) obj;
        List listM256redactElements = Internal.m256redactElements(favouriteRestaurantInfoWithStyle.getRestaurants(), Restaurant.ADAPTER);
        Style style = favouriteRestaurantInfoWithStyle.getStyle();
        Style styleRedact = style != null ? Style.ADAPTER.redact(style) : null;
        CreativeStyles creative_styles = favouriteRestaurantInfoWithStyle.getCreative_styles();
        CreativeStyles creativeStylesRedact = creative_styles != null ? CreativeStyles.ADAPTER.redact(creative_styles) : null;
        FavouriteRestaurantInfoWithStyle.Explore explore = favouriteRestaurantInfoWithStyle.getExplore();
        return FavouriteRestaurantInfoWithStyle.a(favouriteRestaurantInfoWithStyle, listM256redactElements, styleRedact, creativeStylesRedact, explore != null ? FavouriteRestaurantInfoWithStyle.Explore.ADAPTER.redact(explore) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle = (FavouriteRestaurantInfoWithStyle) obj;
        reverseProtoWriter.writeBytes(favouriteRestaurantInfoWithStyle.unknownFields());
        if (favouriteRestaurantInfoWithStyle.getExplore() != null) {
            FavouriteRestaurantInfoWithStyle.Explore.ADAPTER.encodeWithTag(reverseProtoWriter, 7, favouriteRestaurantInfoWithStyle.getExplore());
        }
        if (favouriteRestaurantInfoWithStyle.getCreative_styles() != null) {
            CreativeStyles.ADAPTER.encodeWithTag(reverseProtoWriter, 6, favouriteRestaurantInfoWithStyle.getCreative_styles());
        }
        if (!Intrinsics.e(favouriteRestaurantInfoWithStyle.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, favouriteRestaurantInfoWithStyle.getCollection_id());
        }
        if (favouriteRestaurantInfoWithStyle.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 4, favouriteRestaurantInfoWithStyle.getStyle());
        }
        if (!Intrinsics.e(favouriteRestaurantInfoWithStyle.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, favouriteRestaurantInfoWithStyle.getWidget_type());
        }
        if (!Intrinsics.e(favouriteRestaurantInfoWithStyle.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, favouriteRestaurantInfoWithStyle.getTheme());
        }
        Restaurant.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, favouriteRestaurantInfoWithStyle.getRestaurants());
    }
}
