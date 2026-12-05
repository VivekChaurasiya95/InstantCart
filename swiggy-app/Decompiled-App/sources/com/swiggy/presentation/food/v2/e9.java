package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RatingDisposition(iIntValue, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RatingDisposition ratingDisposition = (RatingDisposition) obj;
        if (ratingDisposition.getId() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(ratingDisposition.getId()));
        }
        if (!Intrinsics.e(ratingDisposition.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, ratingDisposition.getName());
        }
        if (!Intrinsics.e(ratingDisposition.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, ratingDisposition.getValue_());
        }
        protoWriter.writeBytes(ratingDisposition.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RatingDisposition ratingDisposition = (RatingDisposition) obj;
        int iE = ratingDisposition.unknownFields().e();
        if (ratingDisposition.getId() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(ratingDisposition.getId()));
        }
        if (!Intrinsics.e(ratingDisposition.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, ratingDisposition.getName());
        }
        return !Intrinsics.e(ratingDisposition.getValue_(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, ratingDisposition.getValue_()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RatingDisposition.a((RatingDisposition) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RatingDisposition ratingDisposition = (RatingDisposition) obj;
        reverseProtoWriter.writeBytes(ratingDisposition.unknownFields());
        if (!Intrinsics.e(ratingDisposition.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, ratingDisposition.getValue_());
        }
        if (!Intrinsics.e(ratingDisposition.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, ratingDisposition.getName());
        }
        if (ratingDisposition.getId() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(ratingDisposition.getId()));
        }
    }
}
