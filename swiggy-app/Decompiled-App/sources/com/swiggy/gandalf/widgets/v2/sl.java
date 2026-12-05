package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class sl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SkuSlotInfo(zBooleanValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SkuSlotInfo skuSlotInfo = (SkuSlotInfo) obj;
        if (skuSlotInfo.getIs_avail()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(skuSlotInfo.getIs_avail()));
        }
        if (!Intrinsics.e(skuSlotInfo.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, skuSlotInfo.getMessage());
        }
        protoWriter.writeBytes(skuSlotInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SkuSlotInfo skuSlotInfo = (SkuSlotInfo) obj;
        int iE = skuSlotInfo.unknownFields().e();
        if (skuSlotInfo.getIs_avail()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(skuSlotInfo.getIs_avail()));
        }
        return !Intrinsics.e(skuSlotInfo.getMessage(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, skuSlotInfo.getMessage()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SkuSlotInfo.a((SkuSlotInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SkuSlotInfo skuSlotInfo = (SkuSlotInfo) obj;
        reverseProtoWriter.writeBytes(skuSlotInfo.unknownFields());
        if (!Intrinsics.e(skuSlotInfo.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, skuSlotInfo.getMessage());
        }
        if (skuSlotInfo.getIs_avail()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(skuSlotInfo.getIs_avail()));
        }
    }
}
