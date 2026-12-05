package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ProgressBarStyle(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        ProgressBarStyle progressBarStyle = (ProgressBarStyle) obj;
        if (!Intrinsics.e(progressBarStyle.getBar_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, progressBarStyle.getBar_color());
        }
        if (!Intrinsics.e(progressBarStyle.getTrack_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, progressBarStyle.getTrack_color());
        }
        protoWriter.writeBytes(progressBarStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ProgressBarStyle progressBarStyle = (ProgressBarStyle) obj;
        int iE = progressBarStyle.unknownFields().e();
        if (!Intrinsics.e(progressBarStyle.getBar_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, progressBarStyle.getBar_color());
        }
        return !Intrinsics.e(progressBarStyle.getTrack_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, progressBarStyle.getTrack_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ProgressBarStyle.a((ProgressBarStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ProgressBarStyle progressBarStyle = (ProgressBarStyle) obj;
        reverseProtoWriter.writeBytes(progressBarStyle.unknownFields());
        if (!Intrinsics.e(progressBarStyle.getTrack_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, progressBarStyle.getTrack_color());
        }
        if (Intrinsics.e(progressBarStyle.getBar_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, progressBarStyle.getBar_color());
    }
}
