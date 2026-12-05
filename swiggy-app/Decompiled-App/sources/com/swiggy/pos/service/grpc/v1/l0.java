package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        ThankYouCard thankYouCardDecode = null;
        TipWarnMessage tipWarnMessageDecode = null;
        String strDecode10 = strDecode9;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str = strDecode;
            if (iNextTag == -1) {
                return new TipMessages(str, strDecode10, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, strDecode7, strDecode8, strDecode9, thankYouCardDecode, tipWarnMessageDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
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
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    thankYouCardDecode = ThankYouCard.ADAPTER.decode(protoReader);
                    break;
                case 12:
                    tipWarnMessageDecode = TipWarnMessage.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode = str;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TipMessages tipMessages = (TipMessages) obj;
        if (!Intrinsics.e(tipMessages.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tipMessages.getTitle());
        }
        if (!Intrinsics.e(tipMessages.getRating_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tipMessages.getRating_text());
        }
        if (!Intrinsics.e(tipMessages.getPre_amount_select_lottie_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tipMessages.getPre_amount_select_lottie_id());
        }
        if (!Intrinsics.e(tipMessages.getPost_amount_select_lottie_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, tipMessages.getPost_amount_select_lottie_id());
        }
        if (!Intrinsics.e(tipMessages.getEmpathy_head_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, tipMessages.getEmpathy_head_message());
        }
        if (!Intrinsics.e(tipMessages.getEmpathy_long_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, tipMessages.getEmpathy_long_message());
        }
        if (!Intrinsics.e(tipMessages.getNot_now_button_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, tipMessages.getNot_now_button_name());
        }
        if (!Intrinsics.e(tipMessages.getMost_tipped_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, tipMessages.getMost_tipped_text());
        }
        if (!Intrinsics.e(tipMessages.getManual_amount_button_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, tipMessages.getManual_amount_button_name());
        }
        if (!Intrinsics.e(tipMessages.getOpt_in_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, tipMessages.getOpt_in_message());
        }
        if (tipMessages.getThank_you_card() != null) {
            ThankYouCard.ADAPTER.encodeWithTag(protoWriter, 11, tipMessages.getThank_you_card());
        }
        if (tipMessages.getTip_warn_message() != null) {
            TipWarnMessage.ADAPTER.encodeWithTag(protoWriter, 12, tipMessages.getTip_warn_message());
        }
        protoWriter.writeBytes(tipMessages.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TipMessages tipMessages = (TipMessages) obj;
        int iE = tipMessages.unknownFields().e();
        if (!Intrinsics.e(tipMessages.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tipMessages.getTitle());
        }
        if (!Intrinsics.e(tipMessages.getRating_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tipMessages.getRating_text());
        }
        if (!Intrinsics.e(tipMessages.getPre_amount_select_lottie_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tipMessages.getPre_amount_select_lottie_id());
        }
        if (!Intrinsics.e(tipMessages.getPost_amount_select_lottie_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, tipMessages.getPost_amount_select_lottie_id());
        }
        if (!Intrinsics.e(tipMessages.getEmpathy_head_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, tipMessages.getEmpathy_head_message());
        }
        if (!Intrinsics.e(tipMessages.getEmpathy_long_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, tipMessages.getEmpathy_long_message());
        }
        if (!Intrinsics.e(tipMessages.getNot_now_button_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, tipMessages.getNot_now_button_name());
        }
        if (!Intrinsics.e(tipMessages.getMost_tipped_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, tipMessages.getMost_tipped_text());
        }
        if (!Intrinsics.e(tipMessages.getManual_amount_button_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, tipMessages.getManual_amount_button_name());
        }
        if (!Intrinsics.e(tipMessages.getOpt_in_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, tipMessages.getOpt_in_message());
        }
        if (tipMessages.getThank_you_card() != null) {
            iE += ThankYouCard.ADAPTER.encodedSizeWithTag(11, tipMessages.getThank_you_card());
        }
        return tipMessages.getTip_warn_message() != null ? TipWarnMessage.ADAPTER.encodedSizeWithTag(12, tipMessages.getTip_warn_message()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TipMessages tipMessages = (TipMessages) obj;
        ThankYouCard thank_you_card = tipMessages.getThank_you_card();
        ThankYouCard thankYouCardRedact = thank_you_card != null ? ThankYouCard.ADAPTER.redact(thank_you_card) : null;
        TipWarnMessage tip_warn_message = tipMessages.getTip_warn_message();
        return TipMessages.a(tipMessages, thankYouCardRedact, tip_warn_message != null ? TipWarnMessage.ADAPTER.redact(tip_warn_message) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TipMessages tipMessages = (TipMessages) obj;
        reverseProtoWriter.writeBytes(tipMessages.unknownFields());
        if (tipMessages.getTip_warn_message() != null) {
            TipWarnMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 12, tipMessages.getTip_warn_message());
        }
        if (tipMessages.getThank_you_card() != null) {
            ThankYouCard.ADAPTER.encodeWithTag(reverseProtoWriter, 11, tipMessages.getThank_you_card());
        }
        if (!Intrinsics.e(tipMessages.getOpt_in_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, tipMessages.getOpt_in_message());
        }
        if (!Intrinsics.e(tipMessages.getManual_amount_button_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, tipMessages.getManual_amount_button_name());
        }
        if (!Intrinsics.e(tipMessages.getMost_tipped_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, tipMessages.getMost_tipped_text());
        }
        if (!Intrinsics.e(tipMessages.getNot_now_button_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, tipMessages.getNot_now_button_name());
        }
        if (!Intrinsics.e(tipMessages.getEmpathy_long_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, tipMessages.getEmpathy_long_message());
        }
        if (!Intrinsics.e(tipMessages.getEmpathy_head_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, tipMessages.getEmpathy_head_message());
        }
        if (!Intrinsics.e(tipMessages.getPost_amount_select_lottie_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, tipMessages.getPost_amount_select_lottie_id());
        }
        if (!Intrinsics.e(tipMessages.getPre_amount_select_lottie_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tipMessages.getPre_amount_select_lottie_id());
        }
        if (!Intrinsics.e(tipMessages.getRating_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, tipMessages.getRating_text());
        }
        if (Intrinsics.e(tipMessages.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tipMessages.getTitle());
    }
}
