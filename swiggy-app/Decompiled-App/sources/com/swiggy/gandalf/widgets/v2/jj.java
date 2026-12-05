package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class jj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        boolean zBooleanValue = false;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RatingCTAMeta(strDecode, iIntValue, zBooleanValue, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RatingCTAMeta ratingCTAMeta = (RatingCTAMeta) obj;
        if (!Intrinsics.e(ratingCTAMeta.getRating_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, ratingCTAMeta.getRating_type());
        }
        if (ratingCTAMeta.getRating() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(ratingCTAMeta.getRating()));
        }
        if (ratingCTAMeta.getRate_all()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(ratingCTAMeta.getRate_all()));
        }
        if (!Intrinsics.e(ratingCTAMeta.getRating_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, ratingCTAMeta.getRating_title());
        }
        protoWriter.writeBytes(ratingCTAMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RatingCTAMeta ratingCTAMeta = (RatingCTAMeta) obj;
        int iE = ratingCTAMeta.unknownFields().e();
        if (!Intrinsics.e(ratingCTAMeta.getRating_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, ratingCTAMeta.getRating_type());
        }
        if (ratingCTAMeta.getRating() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(ratingCTAMeta.getRating()));
        }
        if (ratingCTAMeta.getRate_all()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(ratingCTAMeta.getRate_all()));
        }
        return !Intrinsics.e(ratingCTAMeta.getRating_title(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, ratingCTAMeta.getRating_title()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RatingCTAMeta.a((RatingCTAMeta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RatingCTAMeta ratingCTAMeta = (RatingCTAMeta) obj;
        reverseProtoWriter.writeBytes(ratingCTAMeta.unknownFields());
        if (!Intrinsics.e(ratingCTAMeta.getRating_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, ratingCTAMeta.getRating_title());
        }
        if (ratingCTAMeta.getRate_all()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(ratingCTAMeta.getRate_all()));
        }
        if (ratingCTAMeta.getRating() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(ratingCTAMeta.getRating()));
        }
        if (Intrinsics.e(ratingCTAMeta.getRating_type(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, ratingCTAMeta.getRating_type());
    }
}
