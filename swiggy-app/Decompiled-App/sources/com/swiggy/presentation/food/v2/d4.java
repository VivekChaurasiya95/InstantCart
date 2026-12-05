package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        AggregatedRating aggregatedRatingDecode = null;
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ExternalRatings(aggregatedRatingDecode, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                aggregatedRatingDecode = AggregatedRating.ADAPTER.decode(protoReader);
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
        ExternalRatings externalRatings = (ExternalRatings) obj;
        if (externalRatings.getAggregated_rating() != null) {
            AggregatedRating.ADAPTER.encodeWithTag(protoWriter, 1, externalRatings.getAggregated_rating());
        }
        if (!Intrinsics.e(externalRatings.getSource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, externalRatings.getSource());
        }
        if (!Intrinsics.e(externalRatings.getSource_icon_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, externalRatings.getSource_icon_image_id());
        }
        protoWriter.writeBytes(externalRatings.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ExternalRatings externalRatings = (ExternalRatings) obj;
        int iE = externalRatings.unknownFields().e();
        if (externalRatings.getAggregated_rating() != null) {
            iE += AggregatedRating.ADAPTER.encodedSizeWithTag(1, externalRatings.getAggregated_rating());
        }
        if (!Intrinsics.e(externalRatings.getSource(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, externalRatings.getSource());
        }
        return !Intrinsics.e(externalRatings.getSource_icon_image_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, externalRatings.getSource_icon_image_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ExternalRatings externalRatings = (ExternalRatings) obj;
        AggregatedRating aggregated_rating = externalRatings.getAggregated_rating();
        return ExternalRatings.a(externalRatings, aggregated_rating != null ? AggregatedRating.ADAPTER.redact(aggregated_rating) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ExternalRatings externalRatings = (ExternalRatings) obj;
        reverseProtoWriter.writeBytes(externalRatings.unknownFields());
        if (!Intrinsics.e(externalRatings.getSource_icon_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, externalRatings.getSource_icon_image_id());
        }
        if (!Intrinsics.e(externalRatings.getSource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, externalRatings.getSource());
        }
        if (externalRatings.getAggregated_rating() != null) {
            AggregatedRating.ADAPTER.encodeWithTag(reverseProtoWriter, 1, externalRatings.getAggregated_rating());
        }
    }
}
