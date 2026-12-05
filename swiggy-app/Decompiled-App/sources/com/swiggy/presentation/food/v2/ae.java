package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ae extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VideoItem(strDecode, zBooleanValue, zBooleanValue2, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 3) {
                zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VideoItem videoItem = (VideoItem) obj;
        if (!Intrinsics.e(videoItem.getResource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, videoItem.getResource());
        }
        if (videoItem.getMute()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(videoItem.getMute()));
        }
        if (videoItem.getLoop()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(videoItem.getLoop()));
        }
        if (!Intrinsics.e(videoItem.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, videoItem.getThumbnail());
        }
        protoWriter.writeBytes(videoItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VideoItem videoItem = (VideoItem) obj;
        int iE = videoItem.unknownFields().e();
        if (!Intrinsics.e(videoItem.getResource(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, videoItem.getResource());
        }
        if (videoItem.getMute()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(videoItem.getMute()));
        }
        if (videoItem.getLoop()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(videoItem.getLoop()));
        }
        return !Intrinsics.e(videoItem.getThumbnail(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, videoItem.getThumbnail()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return VideoItem.a((VideoItem) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VideoItem videoItem = (VideoItem) obj;
        reverseProtoWriter.writeBytes(videoItem.unknownFields());
        if (!Intrinsics.e(videoItem.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, videoItem.getThumbnail());
        }
        if (videoItem.getLoop()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(videoItem.getLoop()));
        }
        if (videoItem.getMute()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(videoItem.getMute()));
        }
        if (Intrinsics.e(videoItem.getResource(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, videoItem.getResource());
    }
}
