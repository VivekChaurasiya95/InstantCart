package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ReviewInfo.Signal signalDecode = ReviewInfo.Signal.SIGNAL_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        String strDecode = "";
        ReviewInfo.Comms commsDecode = null;
        while (true) {
            float f2 = fFloatValue;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new ReviewInfo(f2, strDecode, commsDecode, signalDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag != 1) {
                    if (iNextTag == 2) {
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                    } else if (iNextTag == 3) {
                        commsDecode = ReviewInfo.Comms.ADAPTER.decode(protoReader);
                    } else if (iNextTag != 4) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        try {
                            signalDecode = ReviewInfo.Signal.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                    }
                }
            }
            fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReviewInfo reviewInfo = (ReviewInfo) obj;
        if (!Float.valueOf(reviewInfo.getRating()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, Float.valueOf(reviewInfo.getRating()));
        }
        if (!Intrinsics.e(reviewInfo.getReview(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, reviewInfo.getReview());
        }
        if (reviewInfo.getComms() != null) {
            ReviewInfo.Comms.ADAPTER.encodeWithTag(protoWriter, 3, reviewInfo.getComms());
        }
        if (!Intrinsics.e(reviewInfo.getSignal(), ReviewInfo.Signal.SIGNAL_INVALID.INSTANCE)) {
            ReviewInfo.Signal.ADAPTER.encodeWithTag(protoWriter, 4, reviewInfo.getSignal());
        }
        protoWriter.writeBytes(reviewInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReviewInfo reviewInfo = (ReviewInfo) obj;
        int iE = reviewInfo.unknownFields().e();
        if (!Float.valueOf(reviewInfo.getRating()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(1, Float.valueOf(reviewInfo.getRating()));
        }
        if (!Intrinsics.e(reviewInfo.getReview(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, reviewInfo.getReview());
        }
        if (reviewInfo.getComms() != null) {
            iE += ReviewInfo.Comms.ADAPTER.encodedSizeWithTag(3, reviewInfo.getComms());
        }
        return !Intrinsics.e(reviewInfo.getSignal(), ReviewInfo.Signal.SIGNAL_INVALID.INSTANCE) ? ReviewInfo.Signal.ADAPTER.encodedSizeWithTag(4, reviewInfo.getSignal()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReviewInfo reviewInfo = (ReviewInfo) obj;
        ReviewInfo.Comms comms = reviewInfo.getComms();
        return ReviewInfo.a(reviewInfo, comms != null ? ReviewInfo.Comms.ADAPTER.redact(comms) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReviewInfo reviewInfo = (ReviewInfo) obj;
        reverseProtoWriter.writeBytes(reviewInfo.unknownFields());
        if (!Intrinsics.e(reviewInfo.getSignal(), ReviewInfo.Signal.SIGNAL_INVALID.INSTANCE)) {
            ReviewInfo.Signal.ADAPTER.encodeWithTag(reverseProtoWriter, 4, reviewInfo.getSignal());
        }
        if (reviewInfo.getComms() != null) {
            ReviewInfo.Comms.ADAPTER.encodeWithTag(reverseProtoWriter, 3, reviewInfo.getComms());
        }
        if (!Intrinsics.e(reviewInfo.getReview(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, reviewInfo.getReview());
        }
        if (Float.valueOf(reviewInfo.getRating()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            return;
        }
        ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 1, Float.valueOf(reviewInfo.getRating()));
    }
}
