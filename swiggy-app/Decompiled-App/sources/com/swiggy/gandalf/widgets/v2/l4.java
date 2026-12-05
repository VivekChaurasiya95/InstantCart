package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Copy(strDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Copy copy = (Copy) obj;
        if (!Intrinsics.e(copy.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, copy.getText());
        }
        if (copy.getIs_icon_required()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(copy.getIs_icon_required()));
        }
        protoWriter.writeBytes(copy.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Copy copy = (Copy) obj;
        int iE = copy.unknownFields().e();
        if (!Intrinsics.e(copy.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, copy.getText());
        }
        return copy.getIs_icon_required() ? ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(copy.getIs_icon_required())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Copy.a((Copy) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Copy copy = (Copy) obj;
        reverseProtoWriter.writeBytes(copy.unknownFields());
        if (copy.getIs_icon_required()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(copy.getIs_icon_required()));
        }
        if (Intrinsics.e(copy.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, copy.getText());
    }
}
