package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class rn extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002b. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        AnyMessage anyMessageDecode = null;
        Cta ctaDecode = null;
        SavingsBreakup savingsBreakupDecode = null;
        String strDecode12 = strDecode11;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode12;
            if (iNextTag == -1) {
                return new SuperSavingsWidget(str, str2, strDecode2, strDecode3, strDecode4, anyMessageDecode, ctaDecode, strDecode5, strDecode6, strDecode7, savingsBreakupDecode, strDecode8, strDecode9, strDecode10, strDecode11, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    break;
                case 2:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 6:
                    anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 7:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 8:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 9:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 10:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 11:
                    savingsBreakupDecode = SavingsBreakup.ADAPTER.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 12:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 13:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 14:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 15:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode12 = str2;
                    strDecode = str;
                    break;
                case 16:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    strDecode = str;
                    strDecode12 = str2;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode12 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SuperSavingsWidget superSavingsWidget = (SuperSavingsWidget) obj;
        if (!Intrinsics.e(superSavingsWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, superSavingsWidget.getTitle());
        }
        if (!Intrinsics.e(superSavingsWidget.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, superSavingsWidget.getSubtitle());
        }
        if (!Intrinsics.e(superSavingsWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, superSavingsWidget.getBackground_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, superSavingsWidget.getTitle_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getSubtitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, superSavingsWidget.getSubtitle_color());
        }
        if (superSavingsWidget.getSavings_comm() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 6, superSavingsWidget.getSavings_comm());
        }
        if (superSavingsWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 7, superSavingsWidget.getCta());
        }
        if (!Intrinsics.e(superSavingsWidget.getAmount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, superSavingsWidget.getAmount());
        }
        if (!Intrinsics.e(superSavingsWidget.getSavings_highlight_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, superSavingsWidget.getSavings_highlight_text());
        }
        if (!Intrinsics.e(superSavingsWidget.getSavings_highlight_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, superSavingsWidget.getSavings_highlight_text_color());
        }
        if (superSavingsWidget.getSavings_breakup() != null) {
            SavingsBreakup.ADAPTER.encodeWithTag(protoWriter, 11, superSavingsWidget.getSavings_breakup());
        }
        if (!Intrinsics.e(superSavingsWidget.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, superSavingsWidget.getBackground_image());
        }
        if (!Intrinsics.e(superSavingsWidget.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, superSavingsWidget.getBorder_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getSavings_highlight_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, superSavingsWidget.getSavings_highlight_background_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getBox_shadow(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, superSavingsWidget.getBox_shadow());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 16, superSavingsWidget.getLifetime_benefits_highlight_text());
        protoWriter.writeBytes(superSavingsWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SuperSavingsWidget superSavingsWidget = (SuperSavingsWidget) obj;
        int iE = superSavingsWidget.unknownFields().e();
        if (!Intrinsics.e(superSavingsWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, superSavingsWidget.getTitle());
        }
        if (!Intrinsics.e(superSavingsWidget.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, superSavingsWidget.getSubtitle());
        }
        if (!Intrinsics.e(superSavingsWidget.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, superSavingsWidget.getBackground_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getTitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, superSavingsWidget.getTitle_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getSubtitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, superSavingsWidget.getSubtitle_color());
        }
        if (superSavingsWidget.getSavings_comm() != null) {
            iE += AnyMessage.ADAPTER.encodedSizeWithTag(6, superSavingsWidget.getSavings_comm());
        }
        if (superSavingsWidget.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(7, superSavingsWidget.getCta());
        }
        if (!Intrinsics.e(superSavingsWidget.getAmount(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, superSavingsWidget.getAmount());
        }
        if (!Intrinsics.e(superSavingsWidget.getSavings_highlight_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, superSavingsWidget.getSavings_highlight_text());
        }
        if (!Intrinsics.e(superSavingsWidget.getSavings_highlight_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, superSavingsWidget.getSavings_highlight_text_color());
        }
        if (superSavingsWidget.getSavings_breakup() != null) {
            iE += SavingsBreakup.ADAPTER.encodedSizeWithTag(11, superSavingsWidget.getSavings_breakup());
        }
        if (!Intrinsics.e(superSavingsWidget.getBackground_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, superSavingsWidget.getBackground_image());
        }
        if (!Intrinsics.e(superSavingsWidget.getBorder_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, superSavingsWidget.getBorder_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getSavings_highlight_background_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(14, superSavingsWidget.getSavings_highlight_background_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getBox_shadow(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(15, superSavingsWidget.getBox_shadow());
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(16, superSavingsWidget.getLifetime_benefits_highlight_text()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SuperSavingsWidget superSavingsWidget = (SuperSavingsWidget) obj;
        AnyMessage savings_comm = superSavingsWidget.getSavings_comm();
        AnyMessage anyMessageRedact = savings_comm != null ? AnyMessage.ADAPTER.redact(savings_comm) : null;
        Cta cta = superSavingsWidget.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        SavingsBreakup savings_breakup = superSavingsWidget.getSavings_breakup();
        return SuperSavingsWidget.a(superSavingsWidget, anyMessageRedact, ctaRedact, savings_breakup != null ? SavingsBreakup.ADAPTER.redact(savings_breakup) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SuperSavingsWidget superSavingsWidget = (SuperSavingsWidget) obj;
        reverseProtoWriter.writeBytes(superSavingsWidget.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 16, superSavingsWidget.getLifetime_benefits_highlight_text());
        if (!Intrinsics.e(superSavingsWidget.getBox_shadow(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 15, superSavingsWidget.getBox_shadow());
        }
        if (!Intrinsics.e(superSavingsWidget.getSavings_highlight_background_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 14, superSavingsWidget.getSavings_highlight_background_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getBorder_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 13, superSavingsWidget.getBorder_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getBackground_image(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 12, superSavingsWidget.getBackground_image());
        }
        if (superSavingsWidget.getSavings_breakup() != null) {
            SavingsBreakup.ADAPTER.encodeWithTag(reverseProtoWriter, 11, superSavingsWidget.getSavings_breakup());
        }
        if (!Intrinsics.e(superSavingsWidget.getSavings_highlight_text_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 10, superSavingsWidget.getSavings_highlight_text_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getSavings_highlight_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 9, superSavingsWidget.getSavings_highlight_text());
        }
        if (!Intrinsics.e(superSavingsWidget.getAmount(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 8, superSavingsWidget.getAmount());
        }
        if (superSavingsWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 7, superSavingsWidget.getCta());
        }
        if (superSavingsWidget.getSavings_comm() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 6, superSavingsWidget.getSavings_comm());
        }
        if (!Intrinsics.e(superSavingsWidget.getSubtitle_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, superSavingsWidget.getSubtitle_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getTitle_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, superSavingsWidget.getTitle_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getBackground_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, superSavingsWidget.getBackground_color());
        }
        if (!Intrinsics.e(superSavingsWidget.getSubtitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, superSavingsWidget.getSubtitle());
        }
        if (Intrinsics.e(superSavingsWidget.getTitle(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, superSavingsWidget.getTitle());
    }
}
