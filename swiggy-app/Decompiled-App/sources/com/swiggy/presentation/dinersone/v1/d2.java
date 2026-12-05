package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.DotScrollBar;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.TooltipV2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        DotScrollBar dotScrollBarDecode = null;
        Layout.AutoScrollConfig autoScrollConfigDecode = null;
        Nudge nudgeDecode = null;
        TooltipV2 tooltipV2Decode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OffersInfo(strDecode, arrayList, dotScrollBarDecode, autoScrollConfigDecode, nudgeDecode, tooltipV2Decode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    arrayList.add(DineoutOffer.ADAPTER.decode(protoReader));
                    break;
                case 3:
                    dotScrollBarDecode = DotScrollBar.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    autoScrollConfigDecode = Layout.AutoScrollConfig.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    nudgeDecode = Nudge.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    tooltipV2Decode = TooltipV2.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OffersInfo offersInfo = (OffersInfo) obj;
        if (!Intrinsics.e(offersInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offersInfo.getTitle());
        }
        DineoutOffer.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, offersInfo.getOffers());
        if (offersInfo.getDot_scroll_bar() != null) {
            DotScrollBar.ADAPTER.encodeWithTag(protoWriter, 3, offersInfo.getDot_scroll_bar());
        }
        if (offersInfo.getAuto_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(protoWriter, 4, offersInfo.getAuto_scroll_config());
        }
        if (offersInfo.getNudge() != null) {
            Nudge.ADAPTER.encodeWithTag(protoWriter, 5, offersInfo.getNudge());
        }
        if (offersInfo.getOffer_tooltip() != null) {
            TooltipV2.ADAPTER.encodeWithTag(protoWriter, 6, offersInfo.getOffer_tooltip());
        }
        protoWriter.writeBytes(offersInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OffersInfo offersInfo = (OffersInfo) obj;
        int iE = offersInfo.unknownFields().e();
        if (!Intrinsics.e(offersInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offersInfo.getTitle());
        }
        int iEncodedSizeWithTag = DineoutOffer.ADAPTER.asRepeated().encodedSizeWithTag(2, offersInfo.getOffers()) + iE;
        if (offersInfo.getDot_scroll_bar() != null) {
            iEncodedSizeWithTag += DotScrollBar.ADAPTER.encodedSizeWithTag(3, offersInfo.getDot_scroll_bar());
        }
        if (offersInfo.getAuto_scroll_config() != null) {
            iEncodedSizeWithTag += Layout.AutoScrollConfig.ADAPTER.encodedSizeWithTag(4, offersInfo.getAuto_scroll_config());
        }
        if (offersInfo.getNudge() != null) {
            iEncodedSizeWithTag += Nudge.ADAPTER.encodedSizeWithTag(5, offersInfo.getNudge());
        }
        return offersInfo.getOffer_tooltip() != null ? TooltipV2.ADAPTER.encodedSizeWithTag(6, offersInfo.getOffer_tooltip()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OffersInfo offersInfo = (OffersInfo) obj;
        List listM256redactElements = Internal.m256redactElements(offersInfo.getOffers(), DineoutOffer.ADAPTER);
        DotScrollBar dot_scroll_bar = offersInfo.getDot_scroll_bar();
        DotScrollBar dotScrollBarRedact = dot_scroll_bar != null ? DotScrollBar.ADAPTER.redact(dot_scroll_bar) : null;
        Layout.AutoScrollConfig auto_scroll_config = offersInfo.getAuto_scroll_config();
        Layout.AutoScrollConfig autoScrollConfigRedact = auto_scroll_config != null ? Layout.AutoScrollConfig.ADAPTER.redact(auto_scroll_config) : null;
        Nudge nudge = offersInfo.getNudge();
        Nudge nudgeRedact = nudge != null ? Nudge.ADAPTER.redact(nudge) : null;
        TooltipV2 offer_tooltip = offersInfo.getOffer_tooltip();
        return OffersInfo.a(offersInfo, listM256redactElements, dotScrollBarRedact, autoScrollConfigRedact, nudgeRedact, offer_tooltip != null ? TooltipV2.ADAPTER.redact(offer_tooltip) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OffersInfo offersInfo = (OffersInfo) obj;
        reverseProtoWriter.writeBytes(offersInfo.unknownFields());
        if (offersInfo.getOffer_tooltip() != null) {
            TooltipV2.ADAPTER.encodeWithTag(reverseProtoWriter, 6, offersInfo.getOffer_tooltip());
        }
        if (offersInfo.getNudge() != null) {
            Nudge.ADAPTER.encodeWithTag(reverseProtoWriter, 5, offersInfo.getNudge());
        }
        if (offersInfo.getAuto_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, offersInfo.getAuto_scroll_config());
        }
        if (offersInfo.getDot_scroll_bar() != null) {
            DotScrollBar.ADAPTER.encodeWithTag(reverseProtoWriter, 3, offersInfo.getDot_scroll_bar());
        }
        DineoutOffer.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, offersInfo.getOffers());
        if (Intrinsics.e(offersInfo.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offersInfo.getTitle());
    }
}
