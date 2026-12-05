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
public final class yp extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrackOrderItemsSummary(strDecode, arrayList, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(OrderItemGroup.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackOrderItemsSummary trackOrderItemsSummary = (TrackOrderItemsSummary) obj;
        if (!Intrinsics.e(trackOrderItemsSummary.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, trackOrderItemsSummary.getTitle());
        }
        OrderItemGroup.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, trackOrderItemsSummary.getOrder_item_group());
        if (!Intrinsics.e(trackOrderItemsSummary.getLeft_footer_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, trackOrderItemsSummary.getLeft_footer_text());
        }
        if (!Intrinsics.e(trackOrderItemsSummary.getRight_footer_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, trackOrderItemsSummary.getRight_footer_text());
        }
        protoWriter.writeBytes(trackOrderItemsSummary.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackOrderItemsSummary trackOrderItemsSummary = (TrackOrderItemsSummary) obj;
        int iE = trackOrderItemsSummary.unknownFields().e();
        if (!Intrinsics.e(trackOrderItemsSummary.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, trackOrderItemsSummary.getTitle());
        }
        int iEncodedSizeWithTag = OrderItemGroup.ADAPTER.asRepeated().encodedSizeWithTag(2, trackOrderItemsSummary.getOrder_item_group()) + iE;
        if (!Intrinsics.e(trackOrderItemsSummary.getLeft_footer_text(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, trackOrderItemsSummary.getLeft_footer_text());
        }
        return !Intrinsics.e(trackOrderItemsSummary.getRight_footer_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, trackOrderItemsSummary.getRight_footer_text()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TrackOrderItemsSummary trackOrderItemsSummary = (TrackOrderItemsSummary) obj;
        return TrackOrderItemsSummary.a(trackOrderItemsSummary, Internal.m256redactElements(trackOrderItemsSummary.getOrder_item_group(), OrderItemGroup.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackOrderItemsSummary trackOrderItemsSummary = (TrackOrderItemsSummary) obj;
        reverseProtoWriter.writeBytes(trackOrderItemsSummary.unknownFields());
        if (!Intrinsics.e(trackOrderItemsSummary.getRight_footer_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, trackOrderItemsSummary.getRight_footer_text());
        }
        if (!Intrinsics.e(trackOrderItemsSummary.getLeft_footer_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, trackOrderItemsSummary.getLeft_footer_text());
        }
        OrderItemGroup.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, trackOrderItemsSummary.getOrder_item_group());
        if (Intrinsics.e(trackOrderItemsSummary.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, trackOrderItemsSummary.getTitle());
    }
}
