package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AggregatedRating(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        AggregatedRating aggregatedRating = (AggregatedRating) obj;
        if (!Intrinsics.e(aggregatedRating.getRating(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, aggregatedRating.getRating());
        }
        if (!Intrinsics.e(aggregatedRating.getRating_count(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, aggregatedRating.getRating_count());
        }
        if (!Intrinsics.e(aggregatedRating.getRating_count_v2(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, aggregatedRating.getRating_count_v2());
        }
        protoWriter.writeBytes(aggregatedRating.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AggregatedRating aggregatedRating = (AggregatedRating) obj;
        int iE = aggregatedRating.unknownFields().e();
        if (!Intrinsics.e(aggregatedRating.getRating(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, aggregatedRating.getRating());
        }
        if (!Intrinsics.e(aggregatedRating.getRating_count(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, aggregatedRating.getRating_count());
        }
        return !Intrinsics.e(aggregatedRating.getRating_count_v2(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, aggregatedRating.getRating_count_v2()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AggregatedRating.a((AggregatedRating) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AggregatedRating aggregatedRating = (AggregatedRating) obj;
        reverseProtoWriter.writeBytes(aggregatedRating.unknownFields());
        if (!Intrinsics.e(aggregatedRating.getRating_count_v2(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, aggregatedRating.getRating_count_v2());
        }
        if (!Intrinsics.e(aggregatedRating.getRating_count(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, aggregatedRating.getRating_count());
        }
        if (Intrinsics.e(aggregatedRating.getRating(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, aggregatedRating.getRating());
    }
}
