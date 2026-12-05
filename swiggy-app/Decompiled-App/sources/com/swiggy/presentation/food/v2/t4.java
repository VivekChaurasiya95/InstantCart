package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        Recordings recordingsDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GeneralPurposeInnerInfo(strDecode, strDecode3, strDecode2, recordingsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                recordingsDecode = Recordings.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GeneralPurposeInnerInfo generalPurposeInnerInfo = (GeneralPurposeInnerInfo) obj;
        if (!Intrinsics.e(generalPurposeInnerInfo.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, generalPurposeInnerInfo.getType());
        }
        if (!Intrinsics.e(generalPurposeInnerInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, generalPurposeInnerInfo.getTitle());
        }
        if (!Intrinsics.e(generalPurposeInnerInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, generalPurposeInnerInfo.getSubtitle());
        }
        if (generalPurposeInnerInfo.getRecordings() != null) {
            Recordings.ADAPTER.encodeWithTag(protoWriter, 4, generalPurposeInnerInfo.getRecordings());
        }
        protoWriter.writeBytes(generalPurposeInnerInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GeneralPurposeInnerInfo generalPurposeInnerInfo = (GeneralPurposeInnerInfo) obj;
        int iE = generalPurposeInnerInfo.unknownFields().e();
        if (!Intrinsics.e(generalPurposeInnerInfo.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, generalPurposeInnerInfo.getType());
        }
        if (!Intrinsics.e(generalPurposeInnerInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, generalPurposeInnerInfo.getTitle());
        }
        if (!Intrinsics.e(generalPurposeInnerInfo.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, generalPurposeInnerInfo.getSubtitle());
        }
        return generalPurposeInnerInfo.getRecordings() != null ? Recordings.ADAPTER.encodedSizeWithTag(4, generalPurposeInnerInfo.getRecordings()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GeneralPurposeInnerInfo generalPurposeInnerInfo = (GeneralPurposeInnerInfo) obj;
        Recordings recordings = generalPurposeInnerInfo.getRecordings();
        return GeneralPurposeInnerInfo.a(generalPurposeInnerInfo, recordings != null ? Recordings.ADAPTER.redact(recordings) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GeneralPurposeInnerInfo generalPurposeInnerInfo = (GeneralPurposeInnerInfo) obj;
        reverseProtoWriter.writeBytes(generalPurposeInnerInfo.unknownFields());
        if (generalPurposeInnerInfo.getRecordings() != null) {
            Recordings.ADAPTER.encodeWithTag(reverseProtoWriter, 4, generalPurposeInnerInfo.getRecordings());
        }
        if (!Intrinsics.e(generalPurposeInnerInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, generalPurposeInnerInfo.getSubtitle());
        }
        if (!Intrinsics.e(generalPurposeInnerInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, generalPurposeInnerInfo.getTitle());
        }
        if (Intrinsics.e(generalPurposeInnerInfo.getType(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, generalPurposeInnerInfo.getType());
    }
}
