package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class pm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        LinearGradient linearGradientDecode = null;
        StatusCard.ScalingLottie scalingLottieDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        StatusCard.BodyMessage bodyMessageDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StatusCard.HeaderSection(linearGradientDecode, strDecode, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, bodyMessageDecode, scalingLottieDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    bodyMessageDecode = StatusCard.BodyMessage.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    scalingLottieDecode = StatusCard.ScalingLottie.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard.HeaderSection headerSection = (StatusCard.HeaderSection) obj;
        if (headerSection.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 1, headerSection.getGradient());
        }
        if (!Intrinsics.e(headerSection.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, headerSection.getText());
        }
        if (!Intrinsics.e(headerSection.getText_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, headerSection.getText_colour());
        }
        if (!Intrinsics.e(headerSection.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, headerSection.getSubtext());
        }
        if (!Intrinsics.e(headerSection.getSubtext_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, headerSection.getSubtext_colour());
        }
        if (!Intrinsics.e(headerSection.getSubtext_end_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, headerSection.getSubtext_end_icon_id());
        }
        if (!Intrinsics.e(headerSection.getStart_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, headerSection.getStart_icon_id());
        }
        if (headerSection.getCallout() != null) {
            StatusCard.BodyMessage.ADAPTER.encodeWithTag(protoWriter, 8, headerSection.getCallout());
        }
        if (headerSection.getStamp_animation() != null) {
            StatusCard.ScalingLottie.ADAPTER.encodeWithTag(protoWriter, 9, headerSection.getStamp_animation());
        }
        protoWriter.writeBytes(headerSection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.HeaderSection headerSection = (StatusCard.HeaderSection) obj;
        int iE = headerSection.unknownFields().e();
        if (headerSection.getGradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(1, headerSection.getGradient());
        }
        if (!Intrinsics.e(headerSection.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, headerSection.getText());
        }
        if (!Intrinsics.e(headerSection.getText_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, headerSection.getText_colour());
        }
        if (!Intrinsics.e(headerSection.getSubtext(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, headerSection.getSubtext());
        }
        if (!Intrinsics.e(headerSection.getSubtext_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, headerSection.getSubtext_colour());
        }
        if (!Intrinsics.e(headerSection.getSubtext_end_icon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, headerSection.getSubtext_end_icon_id());
        }
        if (!Intrinsics.e(headerSection.getStart_icon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, headerSection.getStart_icon_id());
        }
        if (headerSection.getCallout() != null) {
            iE += StatusCard.BodyMessage.ADAPTER.encodedSizeWithTag(8, headerSection.getCallout());
        }
        return headerSection.getStamp_animation() != null ? StatusCard.ScalingLottie.ADAPTER.encodedSizeWithTag(9, headerSection.getStamp_animation()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard.HeaderSection headerSection = (StatusCard.HeaderSection) obj;
        LinearGradient gradient = headerSection.getGradient();
        LinearGradient linearGradientRedact = gradient != null ? LinearGradient.ADAPTER.redact(gradient) : null;
        StatusCard.BodyMessage callout = headerSection.getCallout();
        StatusCard.BodyMessage bodyMessageRedact = callout != null ? StatusCard.BodyMessage.ADAPTER.redact(callout) : null;
        StatusCard.ScalingLottie stamp_animation = headerSection.getStamp_animation();
        return StatusCard.HeaderSection.a(headerSection, linearGradientRedact, bodyMessageRedact, stamp_animation != null ? StatusCard.ScalingLottie.ADAPTER.redact(stamp_animation) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.HeaderSection headerSection = (StatusCard.HeaderSection) obj;
        reverseProtoWriter.writeBytes(headerSection.unknownFields());
        if (headerSection.getStamp_animation() != null) {
            StatusCard.ScalingLottie.ADAPTER.encodeWithTag(reverseProtoWriter, 9, headerSection.getStamp_animation());
        }
        if (headerSection.getCallout() != null) {
            StatusCard.BodyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 8, headerSection.getCallout());
        }
        if (!Intrinsics.e(headerSection.getStart_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, headerSection.getStart_icon_id());
        }
        if (!Intrinsics.e(headerSection.getSubtext_end_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, headerSection.getSubtext_end_icon_id());
        }
        if (!Intrinsics.e(headerSection.getSubtext_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, headerSection.getSubtext_colour());
        }
        if (!Intrinsics.e(headerSection.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, headerSection.getSubtext());
        }
        if (!Intrinsics.e(headerSection.getText_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, headerSection.getText_colour());
        }
        if (!Intrinsics.e(headerSection.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, headerSection.getText());
        }
        if (headerSection.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 1, headerSection.getGradient());
        }
    }
}
