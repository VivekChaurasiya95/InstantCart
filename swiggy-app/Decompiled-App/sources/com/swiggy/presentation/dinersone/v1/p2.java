package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        int iIntValue = 0;
        int iIntValue2 = 0;
        float fFloatValue = 0.0f;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PollingConfig(zBooleanValue, fFloatValue, iIntValue, iIntValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PollingConfig pollingConfig = (PollingConfig) obj;
        if (pollingConfig.getExponential_backoff()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(pollingConfig.getExponential_backoff()));
        }
        if (!Float.valueOf(pollingConfig.getExponential_backoff_factor()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(pollingConfig.getExponential_backoff_factor()));
        }
        if (pollingConfig.getPolling_interval_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(pollingConfig.getPolling_interval_seconds()));
        }
        if (pollingConfig.getMax_attempts() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(pollingConfig.getMax_attempts()));
        }
        protoWriter.writeBytes(pollingConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PollingConfig pollingConfig = (PollingConfig) obj;
        int iE = pollingConfig.unknownFields().e();
        if (pollingConfig.getExponential_backoff()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(pollingConfig.getExponential_backoff()));
        }
        if (!Float.valueOf(pollingConfig.getExponential_backoff_factor()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(pollingConfig.getExponential_backoff_factor()));
        }
        if (pollingConfig.getPolling_interval_seconds() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(pollingConfig.getPolling_interval_seconds()));
        }
        return pollingConfig.getMax_attempts() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(pollingConfig.getMax_attempts())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PollingConfig.a((PollingConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PollingConfig pollingConfig = (PollingConfig) obj;
        reverseProtoWriter.writeBytes(pollingConfig.unknownFields());
        if (pollingConfig.getMax_attempts() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(pollingConfig.getMax_attempts()));
        }
        if (pollingConfig.getPolling_interval_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(pollingConfig.getPolling_interval_seconds()));
        }
        if (!Float.valueOf(pollingConfig.getExponential_backoff_factor()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(pollingConfig.getExponential_backoff_factor()));
        }
        if (pollingConfig.getExponential_backoff()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(pollingConfig.getExponential_backoff()));
        }
    }
}
