package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class sd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LotteInfoLayoutCard.LotteCardInfo.DarkMode(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        LotteInfoLayoutCard.LotteCardInfo.DarkMode darkMode = (LotteInfoLayoutCard.LotteCardInfo.DarkMode) obj;
        if (!Intrinsics.e(darkMode.getLotte_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, darkMode.getLotte_url());
        }
        protoWriter.writeBytes(darkMode.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LotteInfoLayoutCard.LotteCardInfo.DarkMode darkMode = (LotteInfoLayoutCard.LotteCardInfo.DarkMode) obj;
        int iE = darkMode.unknownFields().e();
        return !Intrinsics.e(darkMode.getLotte_url(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, darkMode.getLotte_url()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return LotteInfoLayoutCard.LotteCardInfo.DarkMode.a((LotteInfoLayoutCard.LotteCardInfo.DarkMode) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LotteInfoLayoutCard.LotteCardInfo.DarkMode darkMode = (LotteInfoLayoutCard.LotteCardInfo.DarkMode) obj;
        reverseProtoWriter.writeBytes(darkMode.unknownFields());
        if (Intrinsics.e(darkMode.getLotte_url(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, darkMode.getLotte_url());
    }
}
