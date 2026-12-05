package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ol extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Shimmer(strDecode, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Shimmer shimmer = (Shimmer) obj;
        if (!Intrinsics.e(shimmer.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, shimmer.getColor());
        }
        if (shimmer.getRepeat_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(shimmer.getRepeat_count()));
        }
        protoWriter.writeBytes(shimmer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Shimmer shimmer = (Shimmer) obj;
        int iE = shimmer.unknownFields().e();
        if (!Intrinsics.e(shimmer.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, shimmer.getColor());
        }
        return shimmer.getRepeat_count() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(shimmer.getRepeat_count())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Shimmer.a((Shimmer) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Shimmer shimmer = (Shimmer) obj;
        reverseProtoWriter.writeBytes(shimmer.unknownFields());
        if (shimmer.getRepeat_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(shimmer.getRepeat_count()));
        }
        if (Intrinsics.e(shimmer.getColor(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, shimmer.getColor());
    }
}
