package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class zf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NavCollectionWidget.SlaPill(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode5 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NavCollectionWidget.SlaPill slaPill = (NavCollectionWidget.SlaPill) obj;
        if (!Intrinsics.e(slaPill.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, slaPill.getText());
        }
        if (!Intrinsics.e(slaPill.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, slaPill.getText_color());
        }
        if (!Intrinsics.e(slaPill.getSuffix_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, slaPill.getSuffix_text());
        }
        if (!Intrinsics.e(slaPill.getSuffix_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, slaPill.getSuffix_text_color());
        }
        if (!Intrinsics.e(slaPill.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, slaPill.getBorder_color());
        }
        protoWriter.writeBytes(slaPill.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NavCollectionWidget.SlaPill slaPill = (NavCollectionWidget.SlaPill) obj;
        int iE = slaPill.unknownFields().e();
        if (!Intrinsics.e(slaPill.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, slaPill.getText());
        }
        if (!Intrinsics.e(slaPill.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, slaPill.getText_color());
        }
        if (!Intrinsics.e(slaPill.getSuffix_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, slaPill.getSuffix_text());
        }
        if (!Intrinsics.e(slaPill.getSuffix_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, slaPill.getSuffix_text_color());
        }
        return !Intrinsics.e(slaPill.getBorder_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, slaPill.getBorder_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return NavCollectionWidget.SlaPill.a((NavCollectionWidget.SlaPill) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NavCollectionWidget.SlaPill slaPill = (NavCollectionWidget.SlaPill) obj;
        reverseProtoWriter.writeBytes(slaPill.unknownFields());
        if (!Intrinsics.e(slaPill.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, slaPill.getBorder_color());
        }
        if (!Intrinsics.e(slaPill.getSuffix_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, slaPill.getSuffix_text_color());
        }
        if (!Intrinsics.e(slaPill.getSuffix_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, slaPill.getSuffix_text());
        }
        if (!Intrinsics.e(slaPill.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, slaPill.getText_color());
        }
        if (Intrinsics.e(slaPill.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, slaPill.getText());
    }
}
