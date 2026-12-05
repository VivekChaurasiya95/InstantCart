package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class sh extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        PeriodicFrequencyCapping periodicFrequencyCappingDecode = null;
        FrequencyCappingInfo frequencyCappingInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PeriodicFrequencyCappingInfo(periodicFrequencyCappingDecode, frequencyCappingInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                periodicFrequencyCappingDecode = PeriodicFrequencyCapping.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                frequencyCappingInfoDecode = FrequencyCappingInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = (PeriodicFrequencyCappingInfo) obj;
        if (periodicFrequencyCappingInfo.getPeriodic_frequency_capping() != null) {
            PeriodicFrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 1, periodicFrequencyCappingInfo.getPeriodic_frequency_capping());
        }
        if (periodicFrequencyCappingInfo.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 2, periodicFrequencyCappingInfo.getFrequency_capping_info());
        }
        protoWriter.writeBytes(periodicFrequencyCappingInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = (PeriodicFrequencyCappingInfo) obj;
        int iE = periodicFrequencyCappingInfo.unknownFields().e();
        if (periodicFrequencyCappingInfo.getPeriodic_frequency_capping() != null) {
            iE += PeriodicFrequencyCapping.ADAPTER.encodedSizeWithTag(1, periodicFrequencyCappingInfo.getPeriodic_frequency_capping());
        }
        return periodicFrequencyCappingInfo.getFrequency_capping_info() != null ? FrequencyCappingInfo.ADAPTER.encodedSizeWithTag(2, periodicFrequencyCappingInfo.getFrequency_capping_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = (PeriodicFrequencyCappingInfo) obj;
        PeriodicFrequencyCapping periodic_frequency_capping = periodicFrequencyCappingInfo.getPeriodic_frequency_capping();
        PeriodicFrequencyCapping periodicFrequencyCappingRedact = periodic_frequency_capping != null ? PeriodicFrequencyCapping.ADAPTER.redact(periodic_frequency_capping) : null;
        FrequencyCappingInfo frequency_capping_info = periodicFrequencyCappingInfo.getFrequency_capping_info();
        return new PeriodicFrequencyCappingInfo(periodicFrequencyCappingRedact, frequency_capping_info != null ? FrequencyCappingInfo.ADAPTER.redact(frequency_capping_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = (PeriodicFrequencyCappingInfo) obj;
        reverseProtoWriter.writeBytes(periodicFrequencyCappingInfo.unknownFields());
        if (periodicFrequencyCappingInfo.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, periodicFrequencyCappingInfo.getFrequency_capping_info());
        }
        if (periodicFrequencyCappingInfo.getPeriodic_frequency_capping() != null) {
            PeriodicFrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 1, periodicFrequencyCappingInfo.getPeriodic_frequency_capping());
        }
    }
}
