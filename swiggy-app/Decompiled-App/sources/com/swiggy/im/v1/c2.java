package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemPassDetails.ToastComms(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        ItemPassDetails.ToastComms toastComms = (ItemPassDetails.ToastComms) obj;
        if (!Intrinsics.e(toastComms.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, toastComms.getMessage());
        }
        protoWriter.writeBytes(toastComms.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemPassDetails.ToastComms toastComms = (ItemPassDetails.ToastComms) obj;
        int iE = toastComms.unknownFields().e();
        return !Intrinsics.e(toastComms.getMessage(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, toastComms.getMessage()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ItemPassDetails.ToastComms.a((ItemPassDetails.ToastComms) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemPassDetails.ToastComms toastComms = (ItemPassDetails.ToastComms) obj;
        reverseProtoWriter.writeBytes(toastComms.unknownFields());
        if (Intrinsics.e(toastComms.getMessage(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, toastComms.getMessage());
    }
}
