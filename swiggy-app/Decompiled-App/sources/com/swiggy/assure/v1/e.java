package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Badge.Icon(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Badge.Icon icon = (Badge.Icon) obj;
        if (!Intrinsics.e(icon.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, icon.getCreative_id());
        }
        if (!Intrinsics.e(icon.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, icon.getText());
        }
        protoWriter.writeBytes(icon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Badge.Icon icon = (Badge.Icon) obj;
        int iE = icon.unknownFields().e();
        if (!Intrinsics.e(icon.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, icon.getCreative_id());
        }
        return !Intrinsics.e(icon.getText(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, icon.getText()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Badge.Icon.a((Badge.Icon) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Badge.Icon icon = (Badge.Icon) obj;
        reverseProtoWriter.writeBytes(icon.unknownFields());
        if (!Intrinsics.e(icon.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, icon.getText());
        }
        if (Intrinsics.e(icon.getCreative_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, icon.getCreative_id());
    }
}
