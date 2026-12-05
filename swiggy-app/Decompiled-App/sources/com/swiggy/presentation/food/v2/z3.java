package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        ExpectationNotifierIcon expectationNotifierIconDecode = null;
        ExpectationNotifierPopup expectationNotifierPopupDecode = null;
        HalfCardPopUpInfo halfCardPopUpInfoDecode = null;
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoDecode = null;
        ExpectationNotifierIcon expectationNotifierIconDecode2 = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ExpectationNotifier(strDecode, expectationNotifierIconDecode, expectationNotifierPopupDecode, strDecode3, strDecode2, halfCardPopUpInfoDecode, lotteCardInfoDecode, expectationNotifierIconDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    expectationNotifierIconDecode = ExpectationNotifierIcon.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    expectationNotifierPopupDecode = ExpectationNotifierPopup.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    halfCardPopUpInfoDecode = HalfCardPopUpInfo.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    lotteCardInfoDecode = LotteInfoLayoutCard.LotteCardInfo.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    expectationNotifierIconDecode2 = ExpectationNotifierIcon.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ExpectationNotifier expectationNotifier = (ExpectationNotifier) obj;
        if (!Intrinsics.e(expectationNotifier.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, expectationNotifier.getText());
        }
        if (expectationNotifier.getIcon() != null) {
            ExpectationNotifierIcon.ADAPTER.encodeWithTag(protoWriter, 2, expectationNotifier.getIcon());
        }
        if (expectationNotifier.getPopup() != null) {
            ExpectationNotifierPopup.ADAPTER.encodeWithTag(protoWriter, 3, expectationNotifier.getPopup());
        }
        if (!Intrinsics.e(expectationNotifier.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, expectationNotifier.getType());
        }
        if (!Intrinsics.e(expectationNotifier.getEnriched_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, expectationNotifier.getEnriched_text());
        }
        if (expectationNotifier.getHalf_card_popup() != null) {
            HalfCardPopUpInfo.ADAPTER.encodeWithTag(protoWriter, 6, expectationNotifier.getHalf_card_popup());
        }
        if (expectationNotifier.getLotte() != null) {
            LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 7, expectationNotifier.getLotte());
        }
        if (expectationNotifier.getTrailing_icon() != null) {
            ExpectationNotifierIcon.ADAPTER.encodeWithTag(protoWriter, 8, expectationNotifier.getTrailing_icon());
        }
        protoWriter.writeBytes(expectationNotifier.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ExpectationNotifier expectationNotifier = (ExpectationNotifier) obj;
        int iE = expectationNotifier.unknownFields().e();
        if (!Intrinsics.e(expectationNotifier.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, expectationNotifier.getText());
        }
        if (expectationNotifier.getIcon() != null) {
            iE += ExpectationNotifierIcon.ADAPTER.encodedSizeWithTag(2, expectationNotifier.getIcon());
        }
        if (expectationNotifier.getPopup() != null) {
            iE += ExpectationNotifierPopup.ADAPTER.encodedSizeWithTag(3, expectationNotifier.getPopup());
        }
        if (!Intrinsics.e(expectationNotifier.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, expectationNotifier.getType());
        }
        if (!Intrinsics.e(expectationNotifier.getEnriched_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, expectationNotifier.getEnriched_text());
        }
        if (expectationNotifier.getHalf_card_popup() != null) {
            iE += HalfCardPopUpInfo.ADAPTER.encodedSizeWithTag(6, expectationNotifier.getHalf_card_popup());
        }
        if (expectationNotifier.getLotte() != null) {
            iE += LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodedSizeWithTag(7, expectationNotifier.getLotte());
        }
        return expectationNotifier.getTrailing_icon() != null ? ExpectationNotifierIcon.ADAPTER.encodedSizeWithTag(8, expectationNotifier.getTrailing_icon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ExpectationNotifier expectationNotifier = (ExpectationNotifier) obj;
        ExpectationNotifierIcon icon = expectationNotifier.getIcon();
        ExpectationNotifierIcon expectationNotifierIconRedact = icon != null ? ExpectationNotifierIcon.ADAPTER.redact(icon) : null;
        ExpectationNotifierPopup popup = expectationNotifier.getPopup();
        ExpectationNotifierPopup expectationNotifierPopupRedact = popup != null ? ExpectationNotifierPopup.ADAPTER.redact(popup) : null;
        HalfCardPopUpInfo half_card_popup = expectationNotifier.getHalf_card_popup();
        HalfCardPopUpInfo halfCardPopUpInfoRedact = half_card_popup != null ? HalfCardPopUpInfo.ADAPTER.redact(half_card_popup) : null;
        LotteInfoLayoutCard.LotteCardInfo lotte = expectationNotifier.getLotte();
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoRedact = lotte != null ? LotteInfoLayoutCard.LotteCardInfo.ADAPTER.redact(lotte) : null;
        ExpectationNotifierIcon trailing_icon = expectationNotifier.getTrailing_icon();
        return ExpectationNotifier.a(expectationNotifier, expectationNotifierIconRedact, expectationNotifierPopupRedact, halfCardPopUpInfoRedact, lotteCardInfoRedact, trailing_icon != null ? ExpectationNotifierIcon.ADAPTER.redact(trailing_icon) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ExpectationNotifier expectationNotifier = (ExpectationNotifier) obj;
        reverseProtoWriter.writeBytes(expectationNotifier.unknownFields());
        if (expectationNotifier.getTrailing_icon() != null) {
            ExpectationNotifierIcon.ADAPTER.encodeWithTag(reverseProtoWriter, 8, expectationNotifier.getTrailing_icon());
        }
        if (expectationNotifier.getLotte() != null) {
            LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 7, expectationNotifier.getLotte());
        }
        if (expectationNotifier.getHalf_card_popup() != null) {
            HalfCardPopUpInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, expectationNotifier.getHalf_card_popup());
        }
        if (!Intrinsics.e(expectationNotifier.getEnriched_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, expectationNotifier.getEnriched_text());
        }
        if (!Intrinsics.e(expectationNotifier.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, expectationNotifier.getType());
        }
        if (expectationNotifier.getPopup() != null) {
            ExpectationNotifierPopup.ADAPTER.encodeWithTag(reverseProtoWriter, 3, expectationNotifier.getPopup());
        }
        if (expectationNotifier.getIcon() != null) {
            ExpectationNotifierIcon.ADAPTER.encodeWithTag(reverseProtoWriter, 2, expectationNotifier.getIcon());
        }
        if (Intrinsics.e(expectationNotifier.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, expectationNotifier.getText());
    }
}
