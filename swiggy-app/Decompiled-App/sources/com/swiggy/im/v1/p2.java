package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p2 extends ProtoAdapter {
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
                return new Marker(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Marker marker = (Marker) obj;
        if (!Intrinsics.e(marker.getSelected_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, marker.getSelected_icon());
        }
        if (!Intrinsics.e(marker.getUnselected_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, marker.getUnselected_icon());
        }
        if (!Intrinsics.e(marker.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, marker.getText());
        }
        if (!Intrinsics.e(marker.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, marker.getSubtext());
        }
        if (!Intrinsics.e(marker.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, marker.getDescription());
        }
        protoWriter.writeBytes(marker.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Marker marker = (Marker) obj;
        int iE = marker.unknownFields().e();
        if (!Intrinsics.e(marker.getSelected_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, marker.getSelected_icon());
        }
        if (!Intrinsics.e(marker.getUnselected_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, marker.getUnselected_icon());
        }
        if (!Intrinsics.e(marker.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, marker.getText());
        }
        if (!Intrinsics.e(marker.getSubtext(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, marker.getSubtext());
        }
        return !Intrinsics.e(marker.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, marker.getDescription()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Marker.a((Marker) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Marker marker = (Marker) obj;
        reverseProtoWriter.writeBytes(marker.unknownFields());
        if (!Intrinsics.e(marker.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, marker.getDescription());
        }
        if (!Intrinsics.e(marker.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, marker.getSubtext());
        }
        if (!Intrinsics.e(marker.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, marker.getText());
        }
        if (!Intrinsics.e(marker.getUnselected_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, marker.getUnselected_icon());
        }
        if (Intrinsics.e(marker.getSelected_icon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, marker.getSelected_icon());
    }
}
