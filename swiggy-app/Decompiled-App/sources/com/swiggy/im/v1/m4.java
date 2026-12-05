package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReelsCollectionCard.VideoItem.BorderConfig(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        ReelsCollectionCard.VideoItem.BorderConfig borderConfig = (ReelsCollectionCard.VideoItem.BorderConfig) obj;
        if (!Intrinsics.e(borderConfig.getSeen_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, borderConfig.getSeen_color());
        }
        if (!Intrinsics.e(borderConfig.getUnseen_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, borderConfig.getUnseen_color());
        }
        protoWriter.writeBytes(borderConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReelsCollectionCard.VideoItem.BorderConfig borderConfig = (ReelsCollectionCard.VideoItem.BorderConfig) obj;
        int iE = borderConfig.unknownFields().e();
        if (!Intrinsics.e(borderConfig.getSeen_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, borderConfig.getSeen_color());
        }
        return !Intrinsics.e(borderConfig.getUnseen_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, borderConfig.getUnseen_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ReelsCollectionCard.VideoItem.BorderConfig.a((ReelsCollectionCard.VideoItem.BorderConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReelsCollectionCard.VideoItem.BorderConfig borderConfig = (ReelsCollectionCard.VideoItem.BorderConfig) obj;
        reverseProtoWriter.writeBytes(borderConfig.unknownFields());
        if (!Intrinsics.e(borderConfig.getUnseen_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, borderConfig.getUnseen_color());
        }
        if (Intrinsics.e(borderConfig.getSeen_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, borderConfig.getSeen_color());
    }
}
