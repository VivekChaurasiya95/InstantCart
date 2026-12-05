package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        BlPathwaysWidget.ViewType viewTypeDecode = BlPathwaysWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        String strDecode2 = strDecode;
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BlPathwaysWidget(strDecode2, arrayList, iIntValue, iIntValue2, viewTypeDecode, zBooleanValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    arrayList.add(BlPathwaysWidgetItem.ADAPTER.decode(protoReader));
                    break;
                case 3:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    try {
                        viewTypeDecode = BlPathwaysWidget.ViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BlPathwaysWidget blPathwaysWidget = (BlPathwaysWidget) obj;
        if (!Intrinsics.e(blPathwaysWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, blPathwaysWidget.getWidget_id());
        }
        BlPathwaysWidgetItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, blPathwaysWidget.getItems());
        if (blPathwaysWidget.getMax_text_length() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(blPathwaysWidget.getMax_text_length()));
        }
        if (blPathwaysWidget.getMin_tabs_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(blPathwaysWidget.getMin_tabs_count()));
        }
        if (!Intrinsics.e(blPathwaysWidget.getView_type(), BlPathwaysWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            BlPathwaysWidget.ViewType.ADAPTER.encodeWithTag(protoWriter, 5, blPathwaysWidget.getView_type());
        }
        if (blPathwaysWidget.getDefault_landing()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(blPathwaysWidget.getDefault_landing()));
        }
        if (!Intrinsics.e(blPathwaysWidget.getReason(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, blPathwaysWidget.getReason());
        }
        protoWriter.writeBytes(blPathwaysWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BlPathwaysWidget blPathwaysWidget = (BlPathwaysWidget) obj;
        int iE = blPathwaysWidget.unknownFields().e();
        if (!Intrinsics.e(blPathwaysWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, blPathwaysWidget.getWidget_id());
        }
        int iEncodedSizeWithTag = BlPathwaysWidgetItem.ADAPTER.asRepeated().encodedSizeWithTag(2, blPathwaysWidget.getItems()) + iE;
        if (blPathwaysWidget.getMax_text_length() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(blPathwaysWidget.getMax_text_length()));
        }
        if (blPathwaysWidget.getMin_tabs_count() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(blPathwaysWidget.getMin_tabs_count()));
        }
        if (!Intrinsics.e(blPathwaysWidget.getView_type(), BlPathwaysWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += BlPathwaysWidget.ViewType.ADAPTER.encodedSizeWithTag(5, blPathwaysWidget.getView_type());
        }
        if (blPathwaysWidget.getDefault_landing()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(blPathwaysWidget.getDefault_landing()));
        }
        return !Intrinsics.e(blPathwaysWidget.getReason(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, blPathwaysWidget.getReason()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BlPathwaysWidget blPathwaysWidget = (BlPathwaysWidget) obj;
        return BlPathwaysWidget.a(blPathwaysWidget, Internal.m256redactElements(blPathwaysWidget.getItems(), BlPathwaysWidgetItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BlPathwaysWidget blPathwaysWidget = (BlPathwaysWidget) obj;
        reverseProtoWriter.writeBytes(blPathwaysWidget.unknownFields());
        if (!Intrinsics.e(blPathwaysWidget.getReason(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, blPathwaysWidget.getReason());
        }
        if (blPathwaysWidget.getDefault_landing()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(blPathwaysWidget.getDefault_landing()));
        }
        if (!Intrinsics.e(blPathwaysWidget.getView_type(), BlPathwaysWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            BlPathwaysWidget.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, blPathwaysWidget.getView_type());
        }
        if (blPathwaysWidget.getMin_tabs_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(blPathwaysWidget.getMin_tabs_count()));
        }
        if (blPathwaysWidget.getMax_text_length() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(blPathwaysWidget.getMax_text_length()));
        }
        BlPathwaysWidgetItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, blPathwaysWidget.getItems());
        if (Intrinsics.e(blPathwaysWidget.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, blPathwaysWidget.getWidget_id());
    }
}
