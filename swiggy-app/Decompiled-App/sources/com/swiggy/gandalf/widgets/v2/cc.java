package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class cc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new IrctcOrderMetaInfo.IrctcOrderDetails(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        IrctcOrderMetaInfo.IrctcOrderDetails irctcOrderDetails = (IrctcOrderMetaInfo.IrctcOrderDetails) obj;
        if (!Intrinsics.e(irctcOrderDetails.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, irctcOrderDetails.getImage_id());
        }
        if (!Intrinsics.e(irctcOrderDetails.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, irctcOrderDetails.getTitle());
        }
        protoWriter.writeBytes(irctcOrderDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        IrctcOrderMetaInfo.IrctcOrderDetails irctcOrderDetails = (IrctcOrderMetaInfo.IrctcOrderDetails) obj;
        int iE = irctcOrderDetails.unknownFields().e();
        if (!Intrinsics.e(irctcOrderDetails.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, irctcOrderDetails.getImage_id());
        }
        return !Intrinsics.e(irctcOrderDetails.getTitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, irctcOrderDetails.getTitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return IrctcOrderMetaInfo.IrctcOrderDetails.a((IrctcOrderMetaInfo.IrctcOrderDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        IrctcOrderMetaInfo.IrctcOrderDetails irctcOrderDetails = (IrctcOrderMetaInfo.IrctcOrderDetails) obj;
        reverseProtoWriter.writeBytes(irctcOrderDetails.unknownFields());
        if (!Intrinsics.e(irctcOrderDetails.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, irctcOrderDetails.getTitle());
        }
        if (Intrinsics.e(irctcOrderDetails.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, irctcOrderDetails.getImage_id());
    }
}
