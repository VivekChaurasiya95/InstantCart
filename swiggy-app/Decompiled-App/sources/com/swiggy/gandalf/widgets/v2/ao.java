package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ao extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        AnyMessage anyMessageDecode = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SwiggyOnePotentialSavingsWidget(strDecode, strDecode5, strDecode2, strDecode3, strDecode4, anyMessageDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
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
                    anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SwiggyOnePotentialSavingsWidget swiggyOnePotentialSavingsWidget = (SwiggyOnePotentialSavingsWidget) obj;
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getIcon_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, swiggyOnePotentialSavingsWidget.getIcon_image_id());
        }
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, swiggyOnePotentialSavingsWidget.getText());
        }
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, swiggyOnePotentialSavingsWidget.getText_color());
        }
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getHighlighted_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, swiggyOnePotentialSavingsWidget.getHighlighted_text_color());
        }
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, swiggyOnePotentialSavingsWidget.getBackground_color());
        }
        if (swiggyOnePotentialSavingsWidget.getSavings_breakup() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 6, swiggyOnePotentialSavingsWidget.getSavings_breakup());
        }
        protoWriter.writeBytes(swiggyOnePotentialSavingsWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SwiggyOnePotentialSavingsWidget swiggyOnePotentialSavingsWidget = (SwiggyOnePotentialSavingsWidget) obj;
        int iE = swiggyOnePotentialSavingsWidget.unknownFields().e();
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getIcon_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, swiggyOnePotentialSavingsWidget.getIcon_image_id());
        }
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, swiggyOnePotentialSavingsWidget.getText());
        }
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, swiggyOnePotentialSavingsWidget.getText_color());
        }
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getHighlighted_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, swiggyOnePotentialSavingsWidget.getHighlighted_text_color());
        }
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, swiggyOnePotentialSavingsWidget.getBackground_color());
        }
        return swiggyOnePotentialSavingsWidget.getSavings_breakup() != null ? AnyMessage.ADAPTER.encodedSizeWithTag(6, swiggyOnePotentialSavingsWidget.getSavings_breakup()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SwiggyOnePotentialSavingsWidget swiggyOnePotentialSavingsWidget = (SwiggyOnePotentialSavingsWidget) obj;
        AnyMessage savings_breakup = swiggyOnePotentialSavingsWidget.getSavings_breakup();
        return SwiggyOnePotentialSavingsWidget.a(swiggyOnePotentialSavingsWidget, savings_breakup != null ? AnyMessage.ADAPTER.redact(savings_breakup) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SwiggyOnePotentialSavingsWidget swiggyOnePotentialSavingsWidget = (SwiggyOnePotentialSavingsWidget) obj;
        reverseProtoWriter.writeBytes(swiggyOnePotentialSavingsWidget.unknownFields());
        if (swiggyOnePotentialSavingsWidget.getSavings_breakup() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 6, swiggyOnePotentialSavingsWidget.getSavings_breakup());
        }
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, swiggyOnePotentialSavingsWidget.getBackground_color());
        }
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getHighlighted_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, swiggyOnePotentialSavingsWidget.getHighlighted_text_color());
        }
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, swiggyOnePotentialSavingsWidget.getText_color());
        }
        if (!Intrinsics.e(swiggyOnePotentialSavingsWidget.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, swiggyOnePotentialSavingsWidget.getText());
        }
        if (Intrinsics.e(swiggyOnePotentialSavingsWidget.getIcon_image_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, swiggyOnePotentialSavingsWidget.getIcon_image_id());
    }
}
