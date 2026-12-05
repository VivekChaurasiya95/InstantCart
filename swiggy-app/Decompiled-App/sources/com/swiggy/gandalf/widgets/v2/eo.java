package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class eo extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Tab.ImageItem(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Tab.ImageItem imageItem = (Tab.ImageItem) obj;
        if (!Intrinsics.e(imageItem.getResource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, imageItem.getResource());
        }
        protoWriter.writeBytes(imageItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Tab.ImageItem imageItem = (Tab.ImageItem) obj;
        int iE = imageItem.unknownFields().e();
        return !Intrinsics.e(imageItem.getResource(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, imageItem.getResource()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Tab.ImageItem.a((Tab.ImageItem) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Tab.ImageItem imageItem = (Tab.ImageItem) obj;
        reverseProtoWriter.writeBytes(imageItem.unknownFields());
        if (Intrinsics.e(imageItem.getResource(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, imageItem.getResource());
    }
}
