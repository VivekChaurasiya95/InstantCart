package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.presentation.food.v2.Style;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        Style styleDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SimilarDinersoneRestaurants(arrayList, strDecode4, widgetTypeDecode, styleDecode, strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(DinersoneRestaurant.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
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
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SimilarDinersoneRestaurants similarDinersoneRestaurants = (SimilarDinersoneRestaurants) obj;
        DinersoneRestaurant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, similarDinersoneRestaurants.getRestaurants());
        if (!Intrinsics.e(similarDinersoneRestaurants.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, similarDinersoneRestaurants.getTheme());
        }
        if (!Intrinsics.e(similarDinersoneRestaurants.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 3, similarDinersoneRestaurants.getWidget_type());
        }
        if (similarDinersoneRestaurants.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 4, similarDinersoneRestaurants.getStyle());
        }
        if (!Intrinsics.e(similarDinersoneRestaurants.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, similarDinersoneRestaurants.getCollection_id());
        }
        if (!Intrinsics.e(similarDinersoneRestaurants.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, similarDinersoneRestaurants.getWidget_id());
        }
        if (!Intrinsics.e(similarDinersoneRestaurants.getReference_restaurant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, similarDinersoneRestaurants.getReference_restaurant_id());
        }
        protoWriter.writeBytes(similarDinersoneRestaurants.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SimilarDinersoneRestaurants similarDinersoneRestaurants = (SimilarDinersoneRestaurants) obj;
        int iEncodedSizeWithTag = DinersoneRestaurant.ADAPTER.asRepeated().encodedSizeWithTag(1, similarDinersoneRestaurants.getRestaurants()) + similarDinersoneRestaurants.unknownFields().e();
        if (!Intrinsics.e(similarDinersoneRestaurants.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, similarDinersoneRestaurants.getTheme());
        }
        if (!Intrinsics.e(similarDinersoneRestaurants.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += WidgetType.ADAPTER.encodedSizeWithTag(3, similarDinersoneRestaurants.getWidget_type());
        }
        if (similarDinersoneRestaurants.getStyle() != null) {
            iEncodedSizeWithTag += Style.ADAPTER.encodedSizeWithTag(4, similarDinersoneRestaurants.getStyle());
        }
        if (!Intrinsics.e(similarDinersoneRestaurants.getCollection_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, similarDinersoneRestaurants.getCollection_id());
        }
        if (!Intrinsics.e(similarDinersoneRestaurants.getWidget_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, similarDinersoneRestaurants.getWidget_id());
        }
        return !Intrinsics.e(similarDinersoneRestaurants.getReference_restaurant_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, similarDinersoneRestaurants.getReference_restaurant_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SimilarDinersoneRestaurants similarDinersoneRestaurants = (SimilarDinersoneRestaurants) obj;
        List listM256redactElements = Internal.m256redactElements(similarDinersoneRestaurants.getRestaurants(), DinersoneRestaurant.ADAPTER);
        Style style = similarDinersoneRestaurants.getStyle();
        return SimilarDinersoneRestaurants.a(similarDinersoneRestaurants, listM256redactElements, style != null ? Style.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SimilarDinersoneRestaurants similarDinersoneRestaurants = (SimilarDinersoneRestaurants) obj;
        reverseProtoWriter.writeBytes(similarDinersoneRestaurants.unknownFields());
        if (!Intrinsics.e(similarDinersoneRestaurants.getReference_restaurant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, similarDinersoneRestaurants.getReference_restaurant_id());
        }
        if (!Intrinsics.e(similarDinersoneRestaurants.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, similarDinersoneRestaurants.getWidget_id());
        }
        if (!Intrinsics.e(similarDinersoneRestaurants.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, similarDinersoneRestaurants.getCollection_id());
        }
        if (similarDinersoneRestaurants.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 4, similarDinersoneRestaurants.getStyle());
        }
        if (!Intrinsics.e(similarDinersoneRestaurants.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, similarDinersoneRestaurants.getWidget_type());
        }
        if (!Intrinsics.e(similarDinersoneRestaurants.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, similarDinersoneRestaurants.getTheme());
        }
        DinersoneRestaurant.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, similarDinersoneRestaurants.getRestaurants());
    }
}
