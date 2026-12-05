package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemInfoTag(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        ItemInfoTag itemInfoTag = (ItemInfoTag) obj;
        if (!Intrinsics.e(itemInfoTag.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, itemInfoTag.getTitle());
        }
        if (!Intrinsics.e(itemInfoTag.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, itemInfoTag.getSubtitle());
        }
        protoWriter.writeBytes(itemInfoTag.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemInfoTag itemInfoTag = (ItemInfoTag) obj;
        int iE = itemInfoTag.unknownFields().e();
        if (!Intrinsics.e(itemInfoTag.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, itemInfoTag.getTitle());
        }
        return !Intrinsics.e(itemInfoTag.getSubtitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, itemInfoTag.getSubtitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ItemInfoTag.a((ItemInfoTag) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemInfoTag itemInfoTag = (ItemInfoTag) obj;
        reverseProtoWriter.writeBytes(itemInfoTag.unknownFields());
        if (!Intrinsics.e(itemInfoTag.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, itemInfoTag.getSubtitle());
        }
        if (Intrinsics.e(itemInfoTag.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, itemInfoTag.getTitle());
    }
}
