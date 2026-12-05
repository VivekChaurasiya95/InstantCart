package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class jb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new IncludedItems(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        IncludedItems includedItems = (IncludedItems) obj;
        if (!Intrinsics.e(includedItems.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, includedItems.getTitle());
        }
        if (!Intrinsics.e(includedItems.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, includedItems.getDescription());
        }
        protoWriter.writeBytes(includedItems.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        IncludedItems includedItems = (IncludedItems) obj;
        int iE = includedItems.unknownFields().e();
        if (!Intrinsics.e(includedItems.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, includedItems.getTitle());
        }
        return !Intrinsics.e(includedItems.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, includedItems.getDescription()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return IncludedItems.a((IncludedItems) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        IncludedItems includedItems = (IncludedItems) obj;
        reverseProtoWriter.writeBytes(includedItems.unknownFields());
        if (!Intrinsics.e(includedItems.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, includedItems.getDescription());
        }
        if (Intrinsics.e(includedItems.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, includedItems.getTitle());
    }
}
