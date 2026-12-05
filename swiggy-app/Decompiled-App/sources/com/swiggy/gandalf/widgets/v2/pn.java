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
public final class pn extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Label.Alignment alignmentDecode = Label.Alignment.ALIGNMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            Label.Alignment alignment = alignmentDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new SuperPlanValidityWidget(strDecode, strDecode2, strDecode3, strDecode4, alignment, strDecode5, strDecode6, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        try {
                            alignmentDecode = Label.Alignment.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 6:
                        strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SuperPlanValidityWidget superPlanValidityWidget = (SuperPlanValidityWidget) obj;
        if (!Intrinsics.e(superPlanValidityWidget.getSuper_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, superPlanValidityWidget.getSuper_status());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getValidity_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, superPlanValidityWidget.getValidity_message());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, superPlanValidityWidget.getBackground_color());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, superPlanValidityWidget.getText_color());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getAlignment(), Label.Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Label.Alignment.ADAPTER.encodeWithTag(protoWriter, 5, superPlanValidityWidget.getAlignment());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getSuper_status_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, superPlanValidityWidget.getSuper_status_text_color());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getSuper_status_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, superPlanValidityWidget.getSuper_status_background_color());
        }
        protoWriter.writeBytes(superPlanValidityWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SuperPlanValidityWidget superPlanValidityWidget = (SuperPlanValidityWidget) obj;
        int iE = superPlanValidityWidget.unknownFields().e();
        if (!Intrinsics.e(superPlanValidityWidget.getSuper_status(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, superPlanValidityWidget.getSuper_status());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getValidity_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, superPlanValidityWidget.getValidity_message());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, superPlanValidityWidget.getBackground_color());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, superPlanValidityWidget.getText_color());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getAlignment(), Label.Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            iE += Label.Alignment.ADAPTER.encodedSizeWithTag(5, superPlanValidityWidget.getAlignment());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getSuper_status_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, superPlanValidityWidget.getSuper_status_text_color());
        }
        return !Intrinsics.e(superPlanValidityWidget.getSuper_status_background_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, superPlanValidityWidget.getSuper_status_background_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SuperPlanValidityWidget.a((SuperPlanValidityWidget) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SuperPlanValidityWidget superPlanValidityWidget = (SuperPlanValidityWidget) obj;
        reverseProtoWriter.writeBytes(superPlanValidityWidget.unknownFields());
        if (!Intrinsics.e(superPlanValidityWidget.getSuper_status_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, superPlanValidityWidget.getSuper_status_background_color());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getSuper_status_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, superPlanValidityWidget.getSuper_status_text_color());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getAlignment(), Label.Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Label.Alignment.ADAPTER.encodeWithTag(reverseProtoWriter, 5, superPlanValidityWidget.getAlignment());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, superPlanValidityWidget.getText_color());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, superPlanValidityWidget.getBackground_color());
        }
        if (!Intrinsics.e(superPlanValidityWidget.getValidity_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, superPlanValidityWidget.getValidity_message());
        }
        if (Intrinsics.e(superPlanValidityWidget.getSuper_status(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, superPlanValidityWidget.getSuper_status());
    }
}
