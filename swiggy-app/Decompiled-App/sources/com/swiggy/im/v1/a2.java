package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a2 extends ProtoAdapter {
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
                return new ItemInfo(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        ItemInfo itemInfo = (ItemInfo) obj;
        if (!Intrinsics.e(itemInfo.getSku_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, itemInfo.getSku_id());
        }
        if (!Intrinsics.e(itemInfo.getSpin_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, itemInfo.getSpin_id());
        }
        if (!Intrinsics.e(itemInfo.getProduct_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, itemInfo.getProduct_id());
        }
        if (!Intrinsics.e(itemInfo.getPod_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, itemInfo.getPod_id());
        }
        protoWriter.writeBytes(itemInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemInfo itemInfo = (ItemInfo) obj;
        int iE = itemInfo.unknownFields().e();
        if (!Intrinsics.e(itemInfo.getSku_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, itemInfo.getSku_id());
        }
        if (!Intrinsics.e(itemInfo.getSpin_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, itemInfo.getSpin_id());
        }
        if (!Intrinsics.e(itemInfo.getProduct_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, itemInfo.getProduct_id());
        }
        return !Intrinsics.e(itemInfo.getPod_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, itemInfo.getPod_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ItemInfo.a((ItemInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemInfo itemInfo = (ItemInfo) obj;
        reverseProtoWriter.writeBytes(itemInfo.unknownFields());
        if (!Intrinsics.e(itemInfo.getPod_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, itemInfo.getPod_id());
        }
        if (!Intrinsics.e(itemInfo.getProduct_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, itemInfo.getProduct_id());
        }
        if (!Intrinsics.e(itemInfo.getSpin_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, itemInfo.getSpin_id());
        }
        if (Intrinsics.e(itemInfo.getSku_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, itemInfo.getSku_id());
    }
}
