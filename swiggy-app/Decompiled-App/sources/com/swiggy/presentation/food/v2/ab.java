package com.swiggy.presentation.food.v2;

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
public final class ab extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ShimmerCommsWidget(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(ShimmerCommsWidget.ShimmerComm.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ShimmerCommsWidget shimmerCommsWidget = (ShimmerCommsWidget) obj;
        if (!Intrinsics.e(shimmerCommsWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, shimmerCommsWidget.getId());
        }
        ShimmerCommsWidget.ShimmerComm.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, shimmerCommsWidget.getShimmer_comms());
        protoWriter.writeBytes(shimmerCommsWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ShimmerCommsWidget shimmerCommsWidget = (ShimmerCommsWidget) obj;
        int iE = shimmerCommsWidget.unknownFields().e();
        if (!Intrinsics.e(shimmerCommsWidget.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, shimmerCommsWidget.getId());
        }
        return ShimmerCommsWidget.ShimmerComm.ADAPTER.asRepeated().encodedSizeWithTag(2, shimmerCommsWidget.getShimmer_comms()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ShimmerCommsWidget shimmerCommsWidget = (ShimmerCommsWidget) obj;
        return ShimmerCommsWidget.a(shimmerCommsWidget, Internal.m256redactElements(shimmerCommsWidget.getShimmer_comms(), ShimmerCommsWidget.ShimmerComm.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ShimmerCommsWidget shimmerCommsWidget = (ShimmerCommsWidget) obj;
        reverseProtoWriter.writeBytes(shimmerCommsWidget.unknownFields());
        ShimmerCommsWidget.ShimmerComm.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, shimmerCommsWidget.getShimmer_comms());
        if (Intrinsics.e(shimmerCommsWidget.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, shimmerCommsWidget.getId());
    }
}
