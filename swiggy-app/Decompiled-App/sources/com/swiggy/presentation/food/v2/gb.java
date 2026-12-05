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
public final class gb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        CreativeStyles creativeStylesDecode = null;
        Style styleDecode = null;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SimilarRestaurantsInfoWithStyle(arrayList, strDecode2, strDecode, widgetTypeDecode, creativeStylesDecode, styleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SimilarRestaurantsInfoWithStyle similarRestaurantsInfoWithStyle = (SimilarRestaurantsInfoWithStyle) obj;
        Restaurant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, similarRestaurantsInfoWithStyle.getRestaurants());
        if (!Intrinsics.e(similarRestaurantsInfoWithStyle.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, similarRestaurantsInfoWithStyle.getTheme());
        }
        if (!Intrinsics.e(similarRestaurantsInfoWithStyle.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, similarRestaurantsInfoWithStyle.getCollection_id());
        }
        if (!Intrinsics.e(similarRestaurantsInfoWithStyle.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 4, similarRestaurantsInfoWithStyle.getWidget_type());
        }
        if (similarRestaurantsInfoWithStyle.getCreative_styles() != null) {
            CreativeStyles.ADAPTER.encodeWithTag(protoWriter, 5, similarRestaurantsInfoWithStyle.getCreative_styles());
        }
        if (similarRestaurantsInfoWithStyle.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 6, similarRestaurantsInfoWithStyle.getStyle());
        }
        protoWriter.writeBytes(similarRestaurantsInfoWithStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SimilarRestaurantsInfoWithStyle similarRestaurantsInfoWithStyle = (SimilarRestaurantsInfoWithStyle) obj;
        int iEncodedSizeWithTag = Restaurant.ADAPTER.asRepeated().encodedSizeWithTag(1, similarRestaurantsInfoWithStyle.getRestaurants()) + similarRestaurantsInfoWithStyle.unknownFields().e();
        if (!Intrinsics.e(similarRestaurantsInfoWithStyle.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, similarRestaurantsInfoWithStyle.getTheme());
        }
        if (!Intrinsics.e(similarRestaurantsInfoWithStyle.getCollection_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, similarRestaurantsInfoWithStyle.getCollection_id());
        }
        if (!Intrinsics.e(similarRestaurantsInfoWithStyle.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += WidgetType.ADAPTER.encodedSizeWithTag(4, similarRestaurantsInfoWithStyle.getWidget_type());
        }
        if (similarRestaurantsInfoWithStyle.getCreative_styles() != null) {
            iEncodedSizeWithTag += CreativeStyles.ADAPTER.encodedSizeWithTag(5, similarRestaurantsInfoWithStyle.getCreative_styles());
        }
        return similarRestaurantsInfoWithStyle.getStyle() != null ? Style.ADAPTER.encodedSizeWithTag(6, similarRestaurantsInfoWithStyle.getStyle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SimilarRestaurantsInfoWithStyle similarRestaurantsInfoWithStyle = (SimilarRestaurantsInfoWithStyle) obj;
        List listM256redactElements = Internal.m256redactElements(similarRestaurantsInfoWithStyle.getRestaurants(), Restaurant.ADAPTER);
        CreativeStyles creative_styles = similarRestaurantsInfoWithStyle.getCreative_styles();
        CreativeStyles creativeStylesRedact = creative_styles != null ? CreativeStyles.ADAPTER.redact(creative_styles) : null;
        Style style = similarRestaurantsInfoWithStyle.getStyle();
        return SimilarRestaurantsInfoWithStyle.a(similarRestaurantsInfoWithStyle, listM256redactElements, creativeStylesRedact, style != null ? Style.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SimilarRestaurantsInfoWithStyle similarRestaurantsInfoWithStyle = (SimilarRestaurantsInfoWithStyle) obj;
        reverseProtoWriter.writeBytes(similarRestaurantsInfoWithStyle.unknownFields());
        if (similarRestaurantsInfoWithStyle.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 6, similarRestaurantsInfoWithStyle.getStyle());
        }
        if (similarRestaurantsInfoWithStyle.getCreative_styles() != null) {
            CreativeStyles.ADAPTER.encodeWithTag(reverseProtoWriter, 5, similarRestaurantsInfoWithStyle.getCreative_styles());
        }
        if (!Intrinsics.e(similarRestaurantsInfoWithStyle.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, similarRestaurantsInfoWithStyle.getWidget_type());
        }
        if (!Intrinsics.e(similarRestaurantsInfoWithStyle.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, similarRestaurantsInfoWithStyle.getCollection_id());
        }
        if (!Intrinsics.e(similarRestaurantsInfoWithStyle.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, similarRestaurantsInfoWithStyle.getTheme());
        }
        Restaurant.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, similarRestaurantsInfoWithStyle.getRestaurants());
    }
}
