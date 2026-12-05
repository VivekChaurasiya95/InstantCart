package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class md extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrainOrderDetails(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrainOrderDetails trainOrderDetails = (TrainOrderDetails) obj;
        if (!Intrinsics.e(trainOrderDetails.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, trainOrderDetails.getIcon_id());
        }
        if (!Intrinsics.e(trainOrderDetails.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, trainOrderDetails.getTitle());
        }
        if (!Intrinsics.e(trainOrderDetails.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, trainOrderDetails.getSubtitle());
        }
        protoWriter.writeBytes(trainOrderDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrainOrderDetails trainOrderDetails = (TrainOrderDetails) obj;
        int iE = trainOrderDetails.unknownFields().e();
        if (!Intrinsics.e(trainOrderDetails.getIcon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, trainOrderDetails.getIcon_id());
        }
        if (!Intrinsics.e(trainOrderDetails.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, trainOrderDetails.getTitle());
        }
        return !Intrinsics.e(trainOrderDetails.getSubtitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, trainOrderDetails.getSubtitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TrainOrderDetails.a((TrainOrderDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrainOrderDetails trainOrderDetails = (TrainOrderDetails) obj;
        reverseProtoWriter.writeBytes(trainOrderDetails.unknownFields());
        if (!Intrinsics.e(trainOrderDetails.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, trainOrderDetails.getSubtitle());
        }
        if (!Intrinsics.e(trainOrderDetails.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, trainOrderDetails.getTitle());
        }
        if (Intrinsics.e(trainOrderDetails.getIcon_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, trainOrderDetails.getIcon_id());
    }
}
