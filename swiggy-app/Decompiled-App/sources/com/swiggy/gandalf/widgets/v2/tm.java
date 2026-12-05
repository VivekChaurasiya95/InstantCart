package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class tm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StatusCard.ScalingLottie(lotteCardInfoDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                lotteCardInfoDecode = LotteInfoLayoutCard.LotteCardInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard.ScalingLottie scalingLottie = (StatusCard.ScalingLottie) obj;
        if (scalingLottie.getLottie_info() != null) {
            LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 1, scalingLottie.getLottie_info());
        }
        if (!Intrinsics.e(scalingLottie.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, scalingLottie.getImage());
        }
        protoWriter.writeBytes(scalingLottie.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.ScalingLottie scalingLottie = (StatusCard.ScalingLottie) obj;
        int iE = scalingLottie.unknownFields().e();
        if (scalingLottie.getLottie_info() != null) {
            iE += LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodedSizeWithTag(1, scalingLottie.getLottie_info());
        }
        return !Intrinsics.e(scalingLottie.getImage(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, scalingLottie.getImage()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard.ScalingLottie scalingLottie = (StatusCard.ScalingLottie) obj;
        LotteInfoLayoutCard.LotteCardInfo lottie_info = scalingLottie.getLottie_info();
        return StatusCard.ScalingLottie.a(scalingLottie, lottie_info != null ? LotteInfoLayoutCard.LotteCardInfo.ADAPTER.redact(lottie_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.ScalingLottie scalingLottie = (StatusCard.ScalingLottie) obj;
        reverseProtoWriter.writeBytes(scalingLottie.unknownFields());
        if (!Intrinsics.e(scalingLottie.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, scalingLottie.getImage());
        }
        if (scalingLottie.getLottie_info() != null) {
            LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, scalingLottie.getLottie_info());
        }
    }
}
