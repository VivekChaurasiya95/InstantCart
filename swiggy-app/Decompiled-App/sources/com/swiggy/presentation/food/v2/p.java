package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends ProtoAdapter {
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
                return new AdsVideo(strDecode, zBooleanValue, zBooleanValue2, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        AdsVideo adsVideo = (AdsVideo) obj;
        if (!Intrinsics.e(adsVideo.getResource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, adsVideo.getResource());
        }
        if (adsVideo.getMute()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(adsVideo.getMute()));
        }
        if (adsVideo.getLoop()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(adsVideo.getLoop()));
        }
        if (!Intrinsics.e(adsVideo.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, adsVideo.getThumbnail());
        }
        protoWriter.writeBytes(adsVideo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AdsVideo adsVideo = (AdsVideo) obj;
        int iE = adsVideo.unknownFields().e();
        if (!Intrinsics.e(adsVideo.getResource(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, adsVideo.getResource());
        }
        if (adsVideo.getMute()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(adsVideo.getMute()));
        }
        if (adsVideo.getLoop()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(adsVideo.getLoop()));
        }
        return !Intrinsics.e(adsVideo.getThumbnail(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, adsVideo.getThumbnail()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AdsVideo.a((AdsVideo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AdsVideo adsVideo = (AdsVideo) obj;
        reverseProtoWriter.writeBytes(adsVideo.unknownFields());
        if (!Intrinsics.e(adsVideo.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, adsVideo.getThumbnail());
        }
        if (adsVideo.getLoop()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(adsVideo.getLoop()));
        }
        if (adsVideo.getMute()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(adsVideo.getMute()));
        }
        if (Intrinsics.e(adsVideo.getResource(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, adsVideo.getResource());
    }
}
