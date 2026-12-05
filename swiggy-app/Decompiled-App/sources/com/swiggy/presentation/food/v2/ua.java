package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ua extends ProtoAdapter {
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
                return new ReviewsSummary(iIntValue, strDecode, strDecode2, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReviewsSummary reviewsSummary = (ReviewsSummary) obj;
        if (reviewsSummary.getReview_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(reviewsSummary.getReview_count()));
        }
        if (!Intrinsics.e(reviewsSummary.getSummary_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, reviewsSummary.getSummary_title());
        }
        if (!Intrinsics.e(reviewsSummary.getSummary_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, reviewsSummary.getSummary_text());
        }
        if (reviewsSummary.getDisable_rating()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(reviewsSummary.getDisable_rating()));
        }
        protoWriter.writeBytes(reviewsSummary.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReviewsSummary reviewsSummary = (ReviewsSummary) obj;
        int iE = reviewsSummary.unknownFields().e();
        if (reviewsSummary.getReview_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(reviewsSummary.getReview_count()));
        }
        if (!Intrinsics.e(reviewsSummary.getSummary_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, reviewsSummary.getSummary_title());
        }
        if (!Intrinsics.e(reviewsSummary.getSummary_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, reviewsSummary.getSummary_text());
        }
        return reviewsSummary.getDisable_rating() ? ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(reviewsSummary.getDisable_rating())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ReviewsSummary.a((ReviewsSummary) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReviewsSummary reviewsSummary = (ReviewsSummary) obj;
        reverseProtoWriter.writeBytes(reviewsSummary.unknownFields());
        if (reviewsSummary.getDisable_rating()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(reviewsSummary.getDisable_rating()));
        }
        if (!Intrinsics.e(reviewsSummary.getSummary_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, reviewsSummary.getSummary_text());
        }
        if (!Intrinsics.e(reviewsSummary.getSummary_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, reviewsSummary.getSummary_title());
        }
        if (reviewsSummary.getReview_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(reviewsSummary.getReview_count()));
        }
    }
}
