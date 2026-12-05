package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CreatorDetails(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CreatorDetails creatorDetails = (CreatorDetails) obj;
        if (!Intrinsics.e(creatorDetails.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, creatorDetails.getName());
        }
        if (!Intrinsics.e(creatorDetails.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, creatorDetails.getImage());
        }
        if (!Intrinsics.e(creatorDetails.getFollower_count_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, creatorDetails.getFollower_count_string());
        }
        protoWriter.writeBytes(creatorDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CreatorDetails creatorDetails = (CreatorDetails) obj;
        int iE = creatorDetails.unknownFields().e();
        if (!Intrinsics.e(creatorDetails.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, creatorDetails.getName());
        }
        if (!Intrinsics.e(creatorDetails.getImage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, creatorDetails.getImage());
        }
        return !Intrinsics.e(creatorDetails.getFollower_count_string(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, creatorDetails.getFollower_count_string()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CreatorDetails.a((CreatorDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CreatorDetails creatorDetails = (CreatorDetails) obj;
        reverseProtoWriter.writeBytes(creatorDetails.unknownFields());
        if (!Intrinsics.e(creatorDetails.getFollower_count_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, creatorDetails.getFollower_count_string());
        }
        if (!Intrinsics.e(creatorDetails.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, creatorDetails.getImage());
        }
        if (Intrinsics.e(creatorDetails.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, creatorDetails.getName());
    }
}
