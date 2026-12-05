package com.swiggy.gandalf.widgets.v2;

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
public final class ek extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReorderCTAMeta(arrayList, arrayList2, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(OrderItem.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                arrayList2.add(MealItem.ADAPTER.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReorderCTAMeta reorderCTAMeta = (ReorderCTAMeta) obj;
        OrderItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, reorderCTAMeta.getOrder_items());
        MealItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, reorderCTAMeta.getMeal_items());
        if (!Intrinsics.e(reorderCTAMeta.getRestaurant_cover_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, reorderCTAMeta.getRestaurant_cover_image_id());
        }
        protoWriter.writeBytes(reorderCTAMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReorderCTAMeta reorderCTAMeta = (ReorderCTAMeta) obj;
        int iEncodedSizeWithTag = MealItem.ADAPTER.asRepeated().encodedSizeWithTag(2, reorderCTAMeta.getMeal_items()) + OrderItem.ADAPTER.asRepeated().encodedSizeWithTag(1, reorderCTAMeta.getOrder_items()) + reorderCTAMeta.unknownFields().e();
        return !Intrinsics.e(reorderCTAMeta.getRestaurant_cover_image_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, reorderCTAMeta.getRestaurant_cover_image_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReorderCTAMeta reorderCTAMeta = (ReorderCTAMeta) obj;
        return ReorderCTAMeta.a(reorderCTAMeta, Internal.m256redactElements(reorderCTAMeta.getOrder_items(), OrderItem.ADAPTER), Internal.m256redactElements(reorderCTAMeta.getMeal_items(), MealItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReorderCTAMeta reorderCTAMeta = (ReorderCTAMeta) obj;
        reverseProtoWriter.writeBytes(reorderCTAMeta.unknownFields());
        if (!Intrinsics.e(reorderCTAMeta.getRestaurant_cover_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, reorderCTAMeta.getRestaurant_cover_image_id());
        }
        MealItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, reorderCTAMeta.getMeal_items());
        OrderItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, reorderCTAMeta.getOrder_items());
    }
}
