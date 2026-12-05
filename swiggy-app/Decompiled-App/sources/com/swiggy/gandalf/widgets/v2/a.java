package com.swiggy.gandalf.widgets.v2;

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
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AccountIcon(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        AccountIcon accountIcon = (AccountIcon) obj;
        if (!Intrinsics.e(accountIcon.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, accountIcon.getIcon());
        }
        protoWriter.writeBytes(accountIcon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AccountIcon accountIcon = (AccountIcon) obj;
        int iE = accountIcon.unknownFields().e();
        return !Intrinsics.e(accountIcon.getIcon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, accountIcon.getIcon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AccountIcon.a((AccountIcon) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AccountIcon accountIcon = (AccountIcon) obj;
        reverseProtoWriter.writeBytes(accountIcon.unknownFields());
        if (Intrinsics.e(accountIcon.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, accountIcon.getIcon());
    }
}
