package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ka extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        Cta ctaDecode = null;
        boolean zBooleanValue = false;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HelpCardButton(strDecode, strDecode3, ctaDecode, strDecode4, strDecode2, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HelpCardButton helpCardButton = (HelpCardButton) obj;
        if (!Intrinsics.e(helpCardButton.getButton_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, helpCardButton.getButton_text());
        }
        if (!Intrinsics.e(helpCardButton.getCallout_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, helpCardButton.getCallout_text());
        }
        if (helpCardButton.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, helpCardButton.getCta());
        }
        if (!Intrinsics.e(helpCardButton.getButton_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, helpCardButton.getButton_text_color());
        }
        if (!Intrinsics.e(helpCardButton.getButton_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, helpCardButton.getButton_color());
        }
        if (helpCardButton.getEnabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(helpCardButton.getEnabled()));
        }
        protoWriter.writeBytes(helpCardButton.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HelpCardButton helpCardButton = (HelpCardButton) obj;
        int iE = helpCardButton.unknownFields().e();
        if (!Intrinsics.e(helpCardButton.getButton_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, helpCardButton.getButton_text());
        }
        if (!Intrinsics.e(helpCardButton.getCallout_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, helpCardButton.getCallout_text());
        }
        if (helpCardButton.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, helpCardButton.getCta());
        }
        if (!Intrinsics.e(helpCardButton.getButton_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, helpCardButton.getButton_text_color());
        }
        if (!Intrinsics.e(helpCardButton.getButton_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, helpCardButton.getButton_color());
        }
        return helpCardButton.getEnabled() ? ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(helpCardButton.getEnabled())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        HelpCardButton helpCardButton = (HelpCardButton) obj;
        Cta cta = helpCardButton.getCta();
        return HelpCardButton.a(helpCardButton, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HelpCardButton helpCardButton = (HelpCardButton) obj;
        reverseProtoWriter.writeBytes(helpCardButton.unknownFields());
        if (helpCardButton.getEnabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(helpCardButton.getEnabled()));
        }
        if (!Intrinsics.e(helpCardButton.getButton_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, helpCardButton.getButton_color());
        }
        if (!Intrinsics.e(helpCardButton.getButton_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, helpCardButton.getButton_text_color());
        }
        if (helpCardButton.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, helpCardButton.getCta());
        }
        if (!Intrinsics.e(helpCardButton.getCallout_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, helpCardButton.getCallout_text());
        }
        if (Intrinsics.e(helpCardButton.getButton_text(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, helpCardButton.getButton_text());
    }
}
