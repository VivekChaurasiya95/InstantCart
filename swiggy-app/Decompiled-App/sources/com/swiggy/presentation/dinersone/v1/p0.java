package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.presentation.food.v2.Style;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        Style styleDecode = null;
        Cta ctaDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DinersoneRestaurants(arrayList, strDecode4, widgetTypeDecode, styleDecode, strDecode, strDecode2, strDecode3, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                case 8:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DinersoneRestaurants dinersoneRestaurants = (DinersoneRestaurants) obj;
        DinersoneRestaurant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, dinersoneRestaurants.getRestaurants());
        if (!Intrinsics.e(dinersoneRestaurants.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dinersoneRestaurants.getTheme());
        }
        if (!Intrinsics.e(dinersoneRestaurants.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 3, dinersoneRestaurants.getWidget_type());
        }
        if (dinersoneRestaurants.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 4, dinersoneRestaurants.getStyle());
        }
        if (!Intrinsics.e(dinersoneRestaurants.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, dinersoneRestaurants.getCollection_id());
        }
        if (!Intrinsics.e(dinersoneRestaurants.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, dinersoneRestaurants.getWidget_id());
        }
        if (!Intrinsics.e(dinersoneRestaurants.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, dinersoneRestaurants.getBackground_image());
        }
        if (dinersoneRestaurants.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 8, dinersoneRestaurants.getCta());
        }
        protoWriter.writeBytes(dinersoneRestaurants.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DinersoneRestaurants dinersoneRestaurants = (DinersoneRestaurants) obj;
        int iEncodedSizeWithTag = DinersoneRestaurant.ADAPTER.asRepeated().encodedSizeWithTag(1, dinersoneRestaurants.getRestaurants()) + dinersoneRestaurants.unknownFields().e();
        if (!Intrinsics.e(dinersoneRestaurants.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, dinersoneRestaurants.getTheme());
        }
        if (!Intrinsics.e(dinersoneRestaurants.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += WidgetType.ADAPTER.encodedSizeWithTag(3, dinersoneRestaurants.getWidget_type());
        }
        if (dinersoneRestaurants.getStyle() != null) {
            iEncodedSizeWithTag += Style.ADAPTER.encodedSizeWithTag(4, dinersoneRestaurants.getStyle());
        }
        if (!Intrinsics.e(dinersoneRestaurants.getCollection_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, dinersoneRestaurants.getCollection_id());
        }
        if (!Intrinsics.e(dinersoneRestaurants.getWidget_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, dinersoneRestaurants.getWidget_id());
        }
        if (!Intrinsics.e(dinersoneRestaurants.getBackground_image(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, dinersoneRestaurants.getBackground_image());
        }
        return dinersoneRestaurants.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(8, dinersoneRestaurants.getCta()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DinersoneRestaurants dinersoneRestaurants = (DinersoneRestaurants) obj;
        List listM256redactElements = Internal.m256redactElements(dinersoneRestaurants.getRestaurants(), DinersoneRestaurant.ADAPTER);
        Style style = dinersoneRestaurants.getStyle();
        Style styleRedact = style != null ? Style.ADAPTER.redact(style) : null;
        Cta cta = dinersoneRestaurants.getCta();
        return DinersoneRestaurants.a(dinersoneRestaurants, listM256redactElements, styleRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DinersoneRestaurants dinersoneRestaurants = (DinersoneRestaurants) obj;
        reverseProtoWriter.writeBytes(dinersoneRestaurants.unknownFields());
        if (dinersoneRestaurants.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 8, dinersoneRestaurants.getCta());
        }
        if (!Intrinsics.e(dinersoneRestaurants.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, dinersoneRestaurants.getBackground_image());
        }
        if (!Intrinsics.e(dinersoneRestaurants.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, dinersoneRestaurants.getWidget_id());
        }
        if (!Intrinsics.e(dinersoneRestaurants.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, dinersoneRestaurants.getCollection_id());
        }
        if (dinersoneRestaurants.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 4, dinersoneRestaurants.getStyle());
        }
        if (!Intrinsics.e(dinersoneRestaurants.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dinersoneRestaurants.getWidget_type());
        }
        if (!Intrinsics.e(dinersoneRestaurants.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dinersoneRestaurants.getTheme());
        }
        DinersoneRestaurant.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, dinersoneRestaurants.getRestaurants());
    }
}
