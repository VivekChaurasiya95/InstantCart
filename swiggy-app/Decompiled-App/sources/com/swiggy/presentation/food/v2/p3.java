package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Eatlist(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Eatlist eatlist = (Eatlist) obj;
        if (!Intrinsics.e(eatlist.getEatlist_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, eatlist.getEatlist_id());
        }
        protoWriter.writeBytes(eatlist.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Eatlist eatlist = (Eatlist) obj;
        int iE = eatlist.unknownFields().e();
        return !Intrinsics.e(eatlist.getEatlist_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, eatlist.getEatlist_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Eatlist.a((Eatlist) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Eatlist eatlist = (Eatlist) obj;
        reverseProtoWriter.writeBytes(eatlist.unknownFields());
        if (Intrinsics.e(eatlist.getEatlist_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, eatlist.getEatlist_id());
    }
}
