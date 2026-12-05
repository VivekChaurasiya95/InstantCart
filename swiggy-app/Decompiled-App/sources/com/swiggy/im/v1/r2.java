package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MetaInfo(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        MetaInfo metaInfo = (MetaInfo) obj;
        if (!Intrinsics.e(metaInfo.getCampaign_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, metaInfo.getCampaign_id());
        }
        protoWriter.writeBytes(metaInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MetaInfo metaInfo = (MetaInfo) obj;
        int iE = metaInfo.unknownFields().e();
        return !Intrinsics.e(metaInfo.getCampaign_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, metaInfo.getCampaign_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return MetaInfo.a((MetaInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MetaInfo metaInfo = (MetaInfo) obj;
        reverseProtoWriter.writeBytes(metaInfo.unknownFields());
        if (Intrinsics.e(metaInfo.getCampaign_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, metaInfo.getCampaign_id());
    }
}
