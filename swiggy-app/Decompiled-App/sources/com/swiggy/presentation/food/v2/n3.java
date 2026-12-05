package com.swiggy.presentation.food.v2;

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
public final class n3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Style styleDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DynamicContentList(arrayList, strDecode, styleDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(DynamicContent.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                styleDecode = Style.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DynamicContentList dynamicContentList = (DynamicContentList) obj;
        DynamicContent.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, dynamicContentList.getContent_list());
        if (!Intrinsics.e(dynamicContentList.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dynamicContentList.getTheme());
        }
        if (dynamicContentList.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 3, dynamicContentList.getStyle());
        }
        if (!Intrinsics.e(dynamicContentList.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dynamicContentList.getWidget_id());
        }
        protoWriter.writeBytes(dynamicContentList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DynamicContentList dynamicContentList = (DynamicContentList) obj;
        int iEncodedSizeWithTag = DynamicContent.ADAPTER.asRepeated().encodedSizeWithTag(1, dynamicContentList.getContent_list()) + dynamicContentList.unknownFields().e();
        if (!Intrinsics.e(dynamicContentList.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, dynamicContentList.getTheme());
        }
        if (dynamicContentList.getStyle() != null) {
            iEncodedSizeWithTag += Style.ADAPTER.encodedSizeWithTag(3, dynamicContentList.getStyle());
        }
        return !Intrinsics.e(dynamicContentList.getWidget_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, dynamicContentList.getWidget_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DynamicContentList dynamicContentList = (DynamicContentList) obj;
        List listM256redactElements = Internal.m256redactElements(dynamicContentList.getContent_list(), DynamicContent.ADAPTER);
        Style style = dynamicContentList.getStyle();
        return DynamicContentList.a(dynamicContentList, listM256redactElements, style != null ? Style.ADAPTER.redact(style) : null, ByteString.f88811d, 10);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DynamicContentList dynamicContentList = (DynamicContentList) obj;
        reverseProtoWriter.writeBytes(dynamicContentList.unknownFields());
        if (!Intrinsics.e(dynamicContentList.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, dynamicContentList.getWidget_id());
        }
        if (dynamicContentList.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dynamicContentList.getStyle());
        }
        if (!Intrinsics.e(dynamicContentList.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dynamicContentList.getTheme());
        }
        DynamicContent.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, dynamicContentList.getContent_list());
    }
}
