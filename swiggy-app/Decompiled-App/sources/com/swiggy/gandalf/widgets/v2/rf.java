package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class rf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Label.Alignment.ALIGNMENT_INVALID alignment_invalid = Label.Alignment.ALIGNMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        LotteCardInfo lotteCardInfoDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        Label.Alignment alignmentDecode = alignment_invalid;
        LotteCardInfo lotteCardInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MxNFlipTextCardInfo.FlipTextCardInfo(lotteCardInfoDecode2, strDecode, strDecode2, strDecode3, strDecode4, ctaDecode, strDecode5, lotteCardInfoDecode, strDecode6, alignmentDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    lotteCardInfoDecode2 = LotteCardInfo.ADAPTER.decode(protoReader);
                    continue;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 6:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    continue;
                case 7:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 8:
                    lotteCardInfoDecode = LotteCardInfo.ADAPTER.decode(protoReader);
                    continue;
                case 9:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 10:
                    try {
                        alignmentDecode = Label.Alignment.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        lotteCardInfoDecode2 = lotteCardInfoDecode2;
                        alignmentDecode = alignmentDecode;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            lotteCardInfoDecode2 = lotteCardInfoDecode2;
            alignmentDecode = alignmentDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MxNFlipTextCardInfo.FlipTextCardInfo flipTextCardInfo = (MxNFlipTextCardInfo.FlipTextCardInfo) obj;
        if (flipTextCardInfo.getLogo_lottie() != null) {
            LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 1, flipTextCardInfo.getLogo_lottie());
        }
        if (!Intrinsics.e(flipTextCardInfo.getLogo_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, flipTextCardInfo.getLogo_image());
        }
        if (!Intrinsics.e(flipTextCardInfo.getBg_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, flipTextCardInfo.getBg_image());
        }
        if (!Intrinsics.e(flipTextCardInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, flipTextCardInfo.getText());
        }
        if (!Intrinsics.e(flipTextCardInfo.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, flipTextCardInfo.getText_color());
        }
        if (flipTextCardInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 6, flipTextCardInfo.getCta());
        }
        if (!Intrinsics.e(flipTextCardInfo.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, flipTextCardInfo.getBanner_id());
        }
        if (flipTextCardInfo.getSecondary_logo_lottie() != null) {
            LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 8, flipTextCardInfo.getSecondary_logo_lottie());
        }
        if (!Intrinsics.e(flipTextCardInfo.getSecondary_logo_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, flipTextCardInfo.getSecondary_logo_image());
        }
        if (!Intrinsics.e(flipTextCardInfo.getText_alignment(), Label.Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Label.Alignment.ADAPTER.encodeWithTag(protoWriter, 10, flipTextCardInfo.getText_alignment());
        }
        protoWriter.writeBytes(flipTextCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MxNFlipTextCardInfo.FlipTextCardInfo flipTextCardInfo = (MxNFlipTextCardInfo.FlipTextCardInfo) obj;
        int iE = flipTextCardInfo.unknownFields().e();
        if (flipTextCardInfo.getLogo_lottie() != null) {
            iE += LotteCardInfo.ADAPTER.encodedSizeWithTag(1, flipTextCardInfo.getLogo_lottie());
        }
        if (!Intrinsics.e(flipTextCardInfo.getLogo_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, flipTextCardInfo.getLogo_image());
        }
        if (!Intrinsics.e(flipTextCardInfo.getBg_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, flipTextCardInfo.getBg_image());
        }
        if (!Intrinsics.e(flipTextCardInfo.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, flipTextCardInfo.getText());
        }
        if (!Intrinsics.e(flipTextCardInfo.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, flipTextCardInfo.getText_color());
        }
        if (flipTextCardInfo.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(6, flipTextCardInfo.getCta());
        }
        if (!Intrinsics.e(flipTextCardInfo.getBanner_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, flipTextCardInfo.getBanner_id());
        }
        if (flipTextCardInfo.getSecondary_logo_lottie() != null) {
            iE += LotteCardInfo.ADAPTER.encodedSizeWithTag(8, flipTextCardInfo.getSecondary_logo_lottie());
        }
        if (!Intrinsics.e(flipTextCardInfo.getSecondary_logo_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, flipTextCardInfo.getSecondary_logo_image());
        }
        return !Intrinsics.e(flipTextCardInfo.getText_alignment(), Label.Alignment.ALIGNMENT_INVALID.INSTANCE) ? Label.Alignment.ADAPTER.encodedSizeWithTag(10, flipTextCardInfo.getText_alignment()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MxNFlipTextCardInfo.FlipTextCardInfo flipTextCardInfo = (MxNFlipTextCardInfo.FlipTextCardInfo) obj;
        LotteCardInfo logo_lottie = flipTextCardInfo.getLogo_lottie();
        LotteCardInfo lotteCardInfoRedact = logo_lottie != null ? LotteCardInfo.ADAPTER.redact(logo_lottie) : null;
        Cta cta = flipTextCardInfo.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        LotteCardInfo secondary_logo_lottie = flipTextCardInfo.getSecondary_logo_lottie();
        return MxNFlipTextCardInfo.FlipTextCardInfo.a(flipTextCardInfo, lotteCardInfoRedact, ctaRedact, secondary_logo_lottie != null ? LotteCardInfo.ADAPTER.redact(secondary_logo_lottie) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MxNFlipTextCardInfo.FlipTextCardInfo flipTextCardInfo = (MxNFlipTextCardInfo.FlipTextCardInfo) obj;
        reverseProtoWriter.writeBytes(flipTextCardInfo.unknownFields());
        if (!Intrinsics.e(flipTextCardInfo.getText_alignment(), Label.Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Label.Alignment.ADAPTER.encodeWithTag(reverseProtoWriter, 10, flipTextCardInfo.getText_alignment());
        }
        if (!Intrinsics.e(flipTextCardInfo.getSecondary_logo_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, flipTextCardInfo.getSecondary_logo_image());
        }
        if (flipTextCardInfo.getSecondary_logo_lottie() != null) {
            LotteCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 8, flipTextCardInfo.getSecondary_logo_lottie());
        }
        if (!Intrinsics.e(flipTextCardInfo.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, flipTextCardInfo.getBanner_id());
        }
        if (flipTextCardInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, flipTextCardInfo.getCta());
        }
        if (!Intrinsics.e(flipTextCardInfo.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, flipTextCardInfo.getText_color());
        }
        if (!Intrinsics.e(flipTextCardInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, flipTextCardInfo.getText());
        }
        if (!Intrinsics.e(flipTextCardInfo.getBg_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, flipTextCardInfo.getBg_image());
        }
        if (!Intrinsics.e(flipTextCardInfo.getLogo_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, flipTextCardInfo.getLogo_image());
        }
        if (flipTextCardInfo.getLogo_lottie() != null) {
            LotteCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, flipTextCardInfo.getLogo_lottie());
        }
    }
}
