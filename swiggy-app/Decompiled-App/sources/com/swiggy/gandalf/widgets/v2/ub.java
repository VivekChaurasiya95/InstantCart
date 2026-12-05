package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ub extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InstamartUnserviceableBanner(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InstamartUnserviceableBanner instamartUnserviceableBanner = (InstamartUnserviceableBanner) obj;
        if (!Intrinsics.e(instamartUnserviceableBanner.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, instamartUnserviceableBanner.getImage_id());
        }
        if (!Intrinsics.e(instamartUnserviceableBanner.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, instamartUnserviceableBanner.getTitle());
        }
        if (!Intrinsics.e(instamartUnserviceableBanner.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, instamartUnserviceableBanner.getSubtitle());
        }
        if (!Intrinsics.e(instamartUnserviceableBanner.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, instamartUnserviceableBanner.getDescription());
        }
        protoWriter.writeBytes(instamartUnserviceableBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InstamartUnserviceableBanner instamartUnserviceableBanner = (InstamartUnserviceableBanner) obj;
        int iE = instamartUnserviceableBanner.unknownFields().e();
        if (!Intrinsics.e(instamartUnserviceableBanner.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, instamartUnserviceableBanner.getImage_id());
        }
        if (!Intrinsics.e(instamartUnserviceableBanner.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, instamartUnserviceableBanner.getTitle());
        }
        if (!Intrinsics.e(instamartUnserviceableBanner.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, instamartUnserviceableBanner.getSubtitle());
        }
        return !Intrinsics.e(instamartUnserviceableBanner.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, instamartUnserviceableBanner.getDescription()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return InstamartUnserviceableBanner.a((InstamartUnserviceableBanner) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InstamartUnserviceableBanner instamartUnserviceableBanner = (InstamartUnserviceableBanner) obj;
        reverseProtoWriter.writeBytes(instamartUnserviceableBanner.unknownFields());
        if (!Intrinsics.e(instamartUnserviceableBanner.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, instamartUnserviceableBanner.getDescription());
        }
        if (!Intrinsics.e(instamartUnserviceableBanner.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, instamartUnserviceableBanner.getSubtitle());
        }
        if (!Intrinsics.e(instamartUnserviceableBanner.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, instamartUnserviceableBanner.getTitle());
        }
        if (Intrinsics.e(instamartUnserviceableBanner.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, instamartUnserviceableBanner.getImage_id());
    }
}
