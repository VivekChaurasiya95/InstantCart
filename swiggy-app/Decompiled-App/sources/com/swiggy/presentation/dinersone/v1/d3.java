package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Analytics analyticsDecode = null;
        boolean zBooleanValue = false;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SegmentInfo(strDecode, strDecode2, zBooleanValue, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SegmentInfo segmentInfo = (SegmentInfo) obj;
        if (!Intrinsics.e(segmentInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, segmentInfo.getId());
        }
        if (!Intrinsics.e(segmentInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, segmentInfo.getTitle());
        }
        if (segmentInfo.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(segmentInfo.getIs_selected()));
        }
        if (segmentInfo.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 4, segmentInfo.getAnalytics_info());
        }
        protoWriter.writeBytes(segmentInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SegmentInfo segmentInfo = (SegmentInfo) obj;
        int iE = segmentInfo.unknownFields().e();
        if (!Intrinsics.e(segmentInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, segmentInfo.getId());
        }
        if (!Intrinsics.e(segmentInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, segmentInfo.getTitle());
        }
        if (segmentInfo.getIs_selected()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(segmentInfo.getIs_selected()));
        }
        return segmentInfo.getAnalytics_info() != null ? Analytics.ADAPTER.encodedSizeWithTag(4, segmentInfo.getAnalytics_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SegmentInfo segmentInfo = (SegmentInfo) obj;
        Analytics analytics_info = segmentInfo.getAnalytics_info();
        return SegmentInfo.a(segmentInfo, analytics_info != null ? Analytics.ADAPTER.redact(analytics_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SegmentInfo segmentInfo = (SegmentInfo) obj;
        reverseProtoWriter.writeBytes(segmentInfo.unknownFields());
        if (segmentInfo.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 4, segmentInfo.getAnalytics_info());
        }
        if (segmentInfo.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(segmentInfo.getIs_selected()));
        }
        if (!Intrinsics.e(segmentInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, segmentInfo.getTitle());
        }
        if (Intrinsics.e(segmentInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, segmentInfo.getId());
    }
}
