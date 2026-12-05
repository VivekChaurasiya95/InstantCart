package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AddToCartCard(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        AddToCartCard addToCartCard = (AddToCartCard) obj;
        if (!Intrinsics.e(addToCartCard.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, addToCartCard.getTitle());
        }
        if (!Intrinsics.e(addToCartCard.getSupertext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, addToCartCard.getSupertext());
        }
        protoWriter.writeBytes(addToCartCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddToCartCard addToCartCard = (AddToCartCard) obj;
        int iE = addToCartCard.unknownFields().e();
        if (!Intrinsics.e(addToCartCard.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, addToCartCard.getTitle());
        }
        return !Intrinsics.e(addToCartCard.getSupertext(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, addToCartCard.getSupertext()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AddToCartCard.a((AddToCartCard) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddToCartCard addToCartCard = (AddToCartCard) obj;
        reverseProtoWriter.writeBytes(addToCartCard.unknownFields());
        if (!Intrinsics.e(addToCartCard.getSupertext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, addToCartCard.getSupertext());
        }
        if (Intrinsics.e(addToCartCard.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, addToCartCard.getTitle());
    }
}
