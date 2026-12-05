package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UserPassDetails(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(UserPass.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UserPassDetails userPassDetails = (UserPassDetails) obj;
        UserPass.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, userPassDetails.getUser_pass());
        protoWriter.writeBytes(userPassDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UserPassDetails userPassDetails = (UserPassDetails) obj;
        return UserPass.ADAPTER.asRepeated().encodedSizeWithTag(1, userPassDetails.getUser_pass()) + userPassDetails.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new UserPassDetails(Internal.m256redactElements(((UserPassDetails) obj).getUser_pass(), UserPass.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UserPassDetails userPassDetails = (UserPassDetails) obj;
        reverseProtoWriter.writeBytes(userPassDetails.unknownFields());
        UserPass.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, userPassDetails.getUser_pass());
    }
}
