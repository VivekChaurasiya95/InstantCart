package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ja extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        HelpCardButton helpCardButtonDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HelpCard(strDecode, strDecode4, strDecode2, strDecode3, arrayList, helpCardButtonDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 6:
                    helpCardButtonDecode = HelpCardButton.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HelpCard helpCard = (HelpCard) obj;
        if (!Intrinsics.e(helpCard.getHelp_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, helpCard.getHelp_image());
        }
        if (!Intrinsics.e(helpCard.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, helpCard.getTitle());
        }
        if (!Intrinsics.e(helpCard.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, helpCard.getSubtitle());
        }
        if (!Intrinsics.e(helpCard.getCall_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, helpCard.getCall_image());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 5, helpCard.getPhone_no());
        if (helpCard.getHelp_card_button() != null) {
            HelpCardButton.ADAPTER.encodeWithTag(protoWriter, 6, helpCard.getHelp_card_button());
        }
        protoWriter.writeBytes(helpCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HelpCard helpCard = (HelpCard) obj;
        int iE = helpCard.unknownFields().e();
        if (!Intrinsics.e(helpCard.getHelp_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, helpCard.getHelp_image());
        }
        if (!Intrinsics.e(helpCard.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, helpCard.getTitle());
        }
        if (!Intrinsics.e(helpCard.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, helpCard.getSubtitle());
        }
        if (!Intrinsics.e(helpCard.getCall_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, helpCard.getCall_image());
        }
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(5, helpCard.getPhone_no()) + iE;
        return helpCard.getHelp_card_button() != null ? HelpCardButton.ADAPTER.encodedSizeWithTag(6, helpCard.getHelp_card_button()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        HelpCard helpCard = (HelpCard) obj;
        HelpCardButton help_card_button = helpCard.getHelp_card_button();
        return HelpCard.a(helpCard, help_card_button != null ? HelpCardButton.ADAPTER.redact(help_card_button) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HelpCard helpCard = (HelpCard) obj;
        reverseProtoWriter.writeBytes(helpCard.unknownFields());
        if (helpCard.getHelp_card_button() != null) {
            HelpCardButton.ADAPTER.encodeWithTag(reverseProtoWriter, 6, helpCard.getHelp_card_button());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 5, helpCard.getPhone_no());
        if (!Intrinsics.e(helpCard.getCall_image(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, helpCard.getCall_image());
        }
        if (!Intrinsics.e(helpCard.getSubtitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, helpCard.getSubtitle());
        }
        if (!Intrinsics.e(helpCard.getTitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, helpCard.getTitle());
        }
        if (Intrinsics.e(helpCard.getHelp_image(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, helpCard.getHelp_image());
    }
}
