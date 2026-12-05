package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class za extends ProtoAdapter {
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
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ServeSize(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, strDecode7, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ServeSize serveSize = (ServeSize) obj;
        if (!Intrinsics.e(serveSize.getVariant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, serveSize.getVariant_id());
        }
        if (!Intrinsics.e(serveSize.getVariant_group_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, serveSize.getVariant_group_id());
        }
        if (!Intrinsics.e(serveSize.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, serveSize.getText());
        }
        if (!Intrinsics.e(serveSize.getText_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, serveSize.getText_style());
        }
        if (!Intrinsics.e(serveSize.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, serveSize.getText_color());
        }
        if (!Intrinsics.e(serveSize.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, serveSize.getBackground_color());
        }
        if (!Intrinsics.e(serveSize.getTail_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, serveSize.getTail_image_id());
        }
        protoWriter.writeBytes(serveSize.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ServeSize serveSize = (ServeSize) obj;
        int iE = serveSize.unknownFields().e();
        if (!Intrinsics.e(serveSize.getVariant_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, serveSize.getVariant_id());
        }
        if (!Intrinsics.e(serveSize.getVariant_group_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, serveSize.getVariant_group_id());
        }
        if (!Intrinsics.e(serveSize.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, serveSize.getText());
        }
        if (!Intrinsics.e(serveSize.getText_style(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, serveSize.getText_style());
        }
        if (!Intrinsics.e(serveSize.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, serveSize.getText_color());
        }
        if (!Intrinsics.e(serveSize.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, serveSize.getBackground_color());
        }
        return !Intrinsics.e(serveSize.getTail_image_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, serveSize.getTail_image_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ServeSize.a((ServeSize) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ServeSize serveSize = (ServeSize) obj;
        reverseProtoWriter.writeBytes(serveSize.unknownFields());
        if (!Intrinsics.e(serveSize.getTail_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, serveSize.getTail_image_id());
        }
        if (!Intrinsics.e(serveSize.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, serveSize.getBackground_color());
        }
        if (!Intrinsics.e(serveSize.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, serveSize.getText_color());
        }
        if (!Intrinsics.e(serveSize.getText_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, serveSize.getText_style());
        }
        if (!Intrinsics.e(serveSize.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, serveSize.getText());
        }
        if (!Intrinsics.e(serveSize.getVariant_group_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, serveSize.getVariant_group_id());
        }
        if (Intrinsics.e(serveSize.getVariant_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, serveSize.getVariant_id());
    }
}
