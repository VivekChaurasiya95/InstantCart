package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FloatingCTAWidget.Icon(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FloatingCTAWidget.Icon icon = (FloatingCTAWidget.Icon) obj;
        if (!Intrinsics.e(icon.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, icon.getId());
        }
        if (!Intrinsics.e(icon.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, icon.getColor());
        }
        if (!Intrinsics.e(icon.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, icon.getLottie_url());
        }
        if (!Intrinsics.e(icon.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, icon.getImage_url());
        }
        protoWriter.writeBytes(icon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FloatingCTAWidget.Icon icon = (FloatingCTAWidget.Icon) obj;
        int iE = icon.unknownFields().e();
        if (!Intrinsics.e(icon.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, icon.getId());
        }
        if (!Intrinsics.e(icon.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, icon.getColor());
        }
        if (!Intrinsics.e(icon.getLottie_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, icon.getLottie_url());
        }
        return !Intrinsics.e(icon.getImage_url(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, icon.getImage_url()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FloatingCTAWidget.Icon.a((FloatingCTAWidget.Icon) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FloatingCTAWidget.Icon icon = (FloatingCTAWidget.Icon) obj;
        reverseProtoWriter.writeBytes(icon.unknownFields());
        if (!Intrinsics.e(icon.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, icon.getImage_url());
        }
        if (!Intrinsics.e(icon.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, icon.getLottie_url());
        }
        if (!Intrinsics.e(icon.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, icon.getColor());
        }
        if (Intrinsics.e(icon.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, icon.getId());
    }
}
