package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class um extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        LinearGradient linearGradientDecode = null;
        LinearGradient linearGradientDecode2 = null;
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoDecode = null;
        StatusCard.HeaderInfo headerInfoDecode = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StatusCard.StatusPill(strDecode, strDecode5, linearGradientDecode, linearGradientDecode2, lotteCardInfoDecode, headerInfoDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    linearGradientDecode2 = LinearGradient.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    lotteCardInfoDecode = LotteInfoLayoutCard.LotteCardInfo.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    headerInfoDecode = StatusCard.HeaderInfo.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard.StatusPill statusPill = (StatusCard.StatusPill) obj;
        if (!Intrinsics.e(statusPill.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, statusPill.getText());
        }
        if (!Intrinsics.e(statusPill.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, statusPill.getSubtext());
        }
        if (statusPill.getBackground_gradient_style() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 3, statusPill.getBackground_gradient_style());
        }
        if (statusPill.getForeground_gradient_style() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 4, statusPill.getForeground_gradient_style());
        }
        if (statusPill.getLottie_info() != null) {
            LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 5, statusPill.getLottie_info());
        }
        if (statusPill.getHeader_details() != null) {
            StatusCard.HeaderInfo.ADAPTER.encodeWithTag(protoWriter, 6, statusPill.getHeader_details());
        }
        if (!Intrinsics.e(statusPill.getAnimation_trigger_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, statusPill.getAnimation_trigger_text());
        }
        if (!Intrinsics.e(statusPill.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, statusPill.getText_color());
        }
        if (!Intrinsics.e(statusPill.getSubtext_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, statusPill.getSubtext_color());
        }
        protoWriter.writeBytes(statusPill.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.StatusPill statusPill = (StatusCard.StatusPill) obj;
        int iE = statusPill.unknownFields().e();
        if (!Intrinsics.e(statusPill.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, statusPill.getText());
        }
        if (!Intrinsics.e(statusPill.getSubtext(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, statusPill.getSubtext());
        }
        if (statusPill.getBackground_gradient_style() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(3, statusPill.getBackground_gradient_style());
        }
        if (statusPill.getForeground_gradient_style() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(4, statusPill.getForeground_gradient_style());
        }
        if (statusPill.getLottie_info() != null) {
            iE += LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodedSizeWithTag(5, statusPill.getLottie_info());
        }
        if (statusPill.getHeader_details() != null) {
            iE += StatusCard.HeaderInfo.ADAPTER.encodedSizeWithTag(6, statusPill.getHeader_details());
        }
        if (!Intrinsics.e(statusPill.getAnimation_trigger_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, statusPill.getAnimation_trigger_text());
        }
        if (!Intrinsics.e(statusPill.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, statusPill.getText_color());
        }
        return !Intrinsics.e(statusPill.getSubtext_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(9, statusPill.getSubtext_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard.StatusPill statusPill = (StatusCard.StatusPill) obj;
        LinearGradient background_gradient_style = statusPill.getBackground_gradient_style();
        LinearGradient linearGradientRedact = background_gradient_style != null ? LinearGradient.ADAPTER.redact(background_gradient_style) : null;
        LinearGradient foreground_gradient_style = statusPill.getForeground_gradient_style();
        LinearGradient linearGradientRedact2 = foreground_gradient_style != null ? LinearGradient.ADAPTER.redact(foreground_gradient_style) : null;
        LotteInfoLayoutCard.LotteCardInfo lottie_info = statusPill.getLottie_info();
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoRedact = lottie_info != null ? LotteInfoLayoutCard.LotteCardInfo.ADAPTER.redact(lottie_info) : null;
        StatusCard.HeaderInfo header_details = statusPill.getHeader_details();
        return StatusCard.StatusPill.a(statusPill, linearGradientRedact, linearGradientRedact2, lotteCardInfoRedact, header_details != null ? StatusCard.HeaderInfo.ADAPTER.redact(header_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.StatusPill statusPill = (StatusCard.StatusPill) obj;
        reverseProtoWriter.writeBytes(statusPill.unknownFields());
        if (!Intrinsics.e(statusPill.getSubtext_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, statusPill.getSubtext_color());
        }
        if (!Intrinsics.e(statusPill.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, statusPill.getText_color());
        }
        if (!Intrinsics.e(statusPill.getAnimation_trigger_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, statusPill.getAnimation_trigger_text());
        }
        if (statusPill.getHeader_details() != null) {
            StatusCard.HeaderInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, statusPill.getHeader_details());
        }
        if (statusPill.getLottie_info() != null) {
            LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, statusPill.getLottie_info());
        }
        if (statusPill.getForeground_gradient_style() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 4, statusPill.getForeground_gradient_style());
        }
        if (statusPill.getBackground_gradient_style() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 3, statusPill.getBackground_gradient_style());
        }
        if (!Intrinsics.e(statusPill.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, statusPill.getSubtext());
        }
        if (Intrinsics.e(statusPill.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, statusPill.getText());
    }
}
