package com.swiggy.sf.foundation.gateway.v1;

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
public final class s extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        OrderInfo orderInfoDecode = null;
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MetaInfoResponseV2(arrayList, orderInfoDecode, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(ModuleV2.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                orderInfoDecode = OrderInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MetaInfoResponseV2 metaInfoResponseV2 = (MetaInfoResponseV2) obj;
        ModuleV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, metaInfoResponseV2.getModules());
        if (metaInfoResponseV2.getOrder_info() != null) {
            OrderInfo.ADAPTER.encodeWithTag(protoWriter, 2, metaInfoResponseV2.getOrder_info());
        }
        if (!Intrinsics.e(metaInfoResponseV2.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, metaInfoResponseV2.getTitle());
        }
        if (!Intrinsics.e(metaInfoResponseV2.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, metaInfoResponseV2.getDescription());
        }
        protoWriter.writeBytes(metaInfoResponseV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MetaInfoResponseV2 metaInfoResponseV2 = (MetaInfoResponseV2) obj;
        int iEncodedSizeWithTag = ModuleV2.ADAPTER.asRepeated().encodedSizeWithTag(1, metaInfoResponseV2.getModules()) + metaInfoResponseV2.unknownFields().e();
        if (metaInfoResponseV2.getOrder_info() != null) {
            iEncodedSizeWithTag += OrderInfo.ADAPTER.encodedSizeWithTag(2, metaInfoResponseV2.getOrder_info());
        }
        if (!Intrinsics.e(metaInfoResponseV2.getTitle(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, metaInfoResponseV2.getTitle());
        }
        return !Intrinsics.e(metaInfoResponseV2.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, metaInfoResponseV2.getDescription()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MetaInfoResponseV2 metaInfoResponseV2 = (MetaInfoResponseV2) obj;
        List listM256redactElements = Internal.m256redactElements(metaInfoResponseV2.getModules(), ModuleV2.ADAPTER);
        OrderInfo order_info = metaInfoResponseV2.getOrder_info();
        return MetaInfoResponseV2.a(metaInfoResponseV2, listM256redactElements, order_info != null ? OrderInfo.ADAPTER.redact(order_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MetaInfoResponseV2 metaInfoResponseV2 = (MetaInfoResponseV2) obj;
        reverseProtoWriter.writeBytes(metaInfoResponseV2.unknownFields());
        if (!Intrinsics.e(metaInfoResponseV2.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, metaInfoResponseV2.getDescription());
        }
        if (!Intrinsics.e(metaInfoResponseV2.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, metaInfoResponseV2.getTitle());
        }
        if (metaInfoResponseV2.getOrder_info() != null) {
            OrderInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, metaInfoResponseV2.getOrder_info());
        }
        ModuleV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, metaInfoResponseV2.getModules());
    }
}
