package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AccountDetails(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        AccountDetails accountDetails = (AccountDetails) obj;
        if (!Intrinsics.e(accountDetails.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, accountDetails.getName());
        }
        if (!Intrinsics.e(accountDetails.getPhone(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, accountDetails.getPhone());
        }
        protoWriter.writeBytes(accountDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AccountDetails accountDetails = (AccountDetails) obj;
        int iE = accountDetails.unknownFields().e();
        if (!Intrinsics.e(accountDetails.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, accountDetails.getName());
        }
        return !Intrinsics.e(accountDetails.getPhone(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, accountDetails.getPhone()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AccountDetails.a((AccountDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AccountDetails accountDetails = (AccountDetails) obj;
        reverseProtoWriter.writeBytes(accountDetails.unknownFields());
        if (!Intrinsics.e(accountDetails.getPhone(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, accountDetails.getPhone());
        }
        if (Intrinsics.e(accountDetails.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, accountDetails.getName());
    }
}
