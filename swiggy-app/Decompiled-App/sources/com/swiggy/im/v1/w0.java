package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InfoCard.Styling(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InfoCard.Styling styling = (InfoCard.Styling) obj;
        if (!Intrinsics.e(styling.getTitle_font_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, styling.getTitle_font_name());
        }
        if (!Intrinsics.e(styling.getDescription_font_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, styling.getDescription_font_name());
        }
        protoWriter.writeBytes(styling.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InfoCard.Styling styling = (InfoCard.Styling) obj;
        int iE = styling.unknownFields().e();
        if (!Intrinsics.e(styling.getTitle_font_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, styling.getTitle_font_name());
        }
        return !Intrinsics.e(styling.getDescription_font_name(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, styling.getDescription_font_name()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return InfoCard.Styling.a((InfoCard.Styling) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InfoCard.Styling styling = (InfoCard.Styling) obj;
        reverseProtoWriter.writeBytes(styling.unknownFields());
        if (!Intrinsics.e(styling.getDescription_font_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, styling.getDescription_font_name());
        }
        if (Intrinsics.e(styling.getTitle_font_name(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, styling.getTitle_font_name());
    }
}
