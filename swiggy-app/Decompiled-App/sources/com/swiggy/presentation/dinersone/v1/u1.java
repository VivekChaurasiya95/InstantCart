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
public final class u1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        Style styleDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NearByDinersoneRestaurants(arrayList, strDecode3, widgetTypeDecode, styleDecode, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(DinersoneRestaurant.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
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
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NearByDinersoneRestaurants nearByDinersoneRestaurants = (NearByDinersoneRestaurants) obj;
        DinersoneRestaurant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, nearByDinersoneRestaurants.getRestaurants());
        if (!Intrinsics.e(nearByDinersoneRestaurants.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, nearByDinersoneRestaurants.getTheme());
        }
        if (!Intrinsics.e(nearByDinersoneRestaurants.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 3, nearByDinersoneRestaurants.getWidget_type());
        }
        if (nearByDinersoneRestaurants.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 4, nearByDinersoneRestaurants.getStyle());
        }
        if (!Intrinsics.e(nearByDinersoneRestaurants.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, nearByDinersoneRestaurants.getCollection_id());
        }
        if (!Intrinsics.e(nearByDinersoneRestaurants.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, nearByDinersoneRestaurants.getWidget_id());
        }
        protoWriter.writeBytes(nearByDinersoneRestaurants.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NearByDinersoneRestaurants nearByDinersoneRestaurants = (NearByDinersoneRestaurants) obj;
        int iEncodedSizeWithTag = DinersoneRestaurant.ADAPTER.asRepeated().encodedSizeWithTag(1, nearByDinersoneRestaurants.getRestaurants()) + nearByDinersoneRestaurants.unknownFields().e();
        if (!Intrinsics.e(nearByDinersoneRestaurants.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, nearByDinersoneRestaurants.getTheme());
        }
        if (!Intrinsics.e(nearByDinersoneRestaurants.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += WidgetType.ADAPTER.encodedSizeWithTag(3, nearByDinersoneRestaurants.getWidget_type());
        }
        if (nearByDinersoneRestaurants.getStyle() != null) {
            iEncodedSizeWithTag += Style.ADAPTER.encodedSizeWithTag(4, nearByDinersoneRestaurants.getStyle());
        }
        if (!Intrinsics.e(nearByDinersoneRestaurants.getCollection_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, nearByDinersoneRestaurants.getCollection_id());
        }
        return !Intrinsics.e(nearByDinersoneRestaurants.getWidget_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, nearByDinersoneRestaurants.getWidget_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NearByDinersoneRestaurants nearByDinersoneRestaurants = (NearByDinersoneRestaurants) obj;
        List listM256redactElements = Internal.m256redactElements(nearByDinersoneRestaurants.getRestaurants(), DinersoneRestaurant.ADAPTER);
        Style style = nearByDinersoneRestaurants.getStyle();
        return NearByDinersoneRestaurants.a(nearByDinersoneRestaurants, listM256redactElements, style != null ? Style.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NearByDinersoneRestaurants nearByDinersoneRestaurants = (NearByDinersoneRestaurants) obj;
        reverseProtoWriter.writeBytes(nearByDinersoneRestaurants.unknownFields());
        if (!Intrinsics.e(nearByDinersoneRestaurants.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, nearByDinersoneRestaurants.getWidget_id());
        }
        if (!Intrinsics.e(nearByDinersoneRestaurants.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, nearByDinersoneRestaurants.getCollection_id());
        }
        if (nearByDinersoneRestaurants.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 4, nearByDinersoneRestaurants.getStyle());
        }
        if (!Intrinsics.e(nearByDinersoneRestaurants.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, nearByDinersoneRestaurants.getWidget_type());
        }
        if (!Intrinsics.e(nearByDinersoneRestaurants.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, nearByDinersoneRestaurants.getTheme());
        }
        DinersoneRestaurant.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, nearByDinersoneRestaurants.getRestaurants());
    }
}
