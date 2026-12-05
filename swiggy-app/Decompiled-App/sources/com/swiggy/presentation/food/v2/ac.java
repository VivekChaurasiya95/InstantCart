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
public final class ac extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        StackedWidgetWidgetType stackedWidgetWidgetTypeDecode = StackedWidgetWidgetType.STACKED_WIDGET_WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Style styleDecode = null;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetDinersoneRestaurants(arrayList, strDecode2, stackedWidgetWidgetTypeDecode, styleDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(StackedWidgetDinersoneRestaurant.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    stackedWidgetWidgetTypeDecode = StackedWidgetWidgetType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 4) {
                styleDecode = Style.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidgetDinersoneRestaurants stackedWidgetDinersoneRestaurants = (StackedWidgetDinersoneRestaurants) obj;
        StackedWidgetDinersoneRestaurant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, stackedWidgetDinersoneRestaurants.getRestaurants());
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurants.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stackedWidgetDinersoneRestaurants.getTheme());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurants.getWidget_type(), StackedWidgetWidgetType.STACKED_WIDGET_WIDGET_TYPE_INVALID.INSTANCE)) {
            StackedWidgetWidgetType.ADAPTER.encodeWithTag(protoWriter, 3, stackedWidgetDinersoneRestaurants.getWidget_type());
        }
        if (stackedWidgetDinersoneRestaurants.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 4, stackedWidgetDinersoneRestaurants.getStyle());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurants.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, stackedWidgetDinersoneRestaurants.getCollection_id());
        }
        protoWriter.writeBytes(stackedWidgetDinersoneRestaurants.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetDinersoneRestaurants stackedWidgetDinersoneRestaurants = (StackedWidgetDinersoneRestaurants) obj;
        int iEncodedSizeWithTag = StackedWidgetDinersoneRestaurant.ADAPTER.asRepeated().encodedSizeWithTag(1, stackedWidgetDinersoneRestaurants.getRestaurants()) + stackedWidgetDinersoneRestaurants.unknownFields().e();
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurants.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, stackedWidgetDinersoneRestaurants.getTheme());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurants.getWidget_type(), StackedWidgetWidgetType.STACKED_WIDGET_WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += StackedWidgetWidgetType.ADAPTER.encodedSizeWithTag(3, stackedWidgetDinersoneRestaurants.getWidget_type());
        }
        if (stackedWidgetDinersoneRestaurants.getStyle() != null) {
            iEncodedSizeWithTag += Style.ADAPTER.encodedSizeWithTag(4, stackedWidgetDinersoneRestaurants.getStyle());
        }
        return !Intrinsics.e(stackedWidgetDinersoneRestaurants.getCollection_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, stackedWidgetDinersoneRestaurants.getCollection_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidgetDinersoneRestaurants stackedWidgetDinersoneRestaurants = (StackedWidgetDinersoneRestaurants) obj;
        List listM256redactElements = Internal.m256redactElements(stackedWidgetDinersoneRestaurants.getRestaurants(), StackedWidgetDinersoneRestaurant.ADAPTER);
        Style style = stackedWidgetDinersoneRestaurants.getStyle();
        return StackedWidgetDinersoneRestaurants.a(stackedWidgetDinersoneRestaurants, listM256redactElements, style != null ? Style.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetDinersoneRestaurants stackedWidgetDinersoneRestaurants = (StackedWidgetDinersoneRestaurants) obj;
        reverseProtoWriter.writeBytes(stackedWidgetDinersoneRestaurants.unknownFields());
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurants.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, stackedWidgetDinersoneRestaurants.getCollection_id());
        }
        if (stackedWidgetDinersoneRestaurants.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 4, stackedWidgetDinersoneRestaurants.getStyle());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurants.getWidget_type(), StackedWidgetWidgetType.STACKED_WIDGET_WIDGET_TYPE_INVALID.INSTANCE)) {
            StackedWidgetWidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, stackedWidgetDinersoneRestaurants.getWidget_type());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurants.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stackedWidgetDinersoneRestaurants.getTheme());
        }
        StackedWidgetDinersoneRestaurant.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, stackedWidgetDinersoneRestaurants.getRestaurants());
    }
}
