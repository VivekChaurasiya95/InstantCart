package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class bq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        HalfCardSectionInfo halfCardSectionInfoDecode = null;
        FrequencyCappingInfo frequencyCappingInfoDecode = null;
        long jLongValue = 0;
        SubHeaderInfo subHeaderInfoDecode = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrackPageHalfCardInfo(halfCardSectionInfoDecode, subHeaderInfoDecode, ctaDecode, jLongValue, frequencyCappingInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                halfCardSectionInfoDecode = HalfCardSectionInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                subHeaderInfoDecode = SubHeaderInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                frequencyCappingInfoDecode = FrequencyCappingInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackPageHalfCardInfo trackPageHalfCardInfo = (TrackPageHalfCardInfo) obj;
        if (trackPageHalfCardInfo.getHeader_info() != null) {
            HalfCardSectionInfo.ADAPTER.encodeWithTag(protoWriter, 1, trackPageHalfCardInfo.getHeader_info());
        }
        if (trackPageHalfCardInfo.getSub_header_info() != null) {
            SubHeaderInfo.ADAPTER.encodeWithTag(protoWriter, 2, trackPageHalfCardInfo.getSub_header_info());
        }
        if (trackPageHalfCardInfo.getButton_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, trackPageHalfCardInfo.getButton_cta());
        }
        if (trackPageHalfCardInfo.getDelay_timer() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(trackPageHalfCardInfo.getDelay_timer()));
        }
        if (trackPageHalfCardInfo.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 5, trackPageHalfCardInfo.getFrequency_capping_info());
        }
        protoWriter.writeBytes(trackPageHalfCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackPageHalfCardInfo trackPageHalfCardInfo = (TrackPageHalfCardInfo) obj;
        int iE = trackPageHalfCardInfo.unknownFields().e();
        if (trackPageHalfCardInfo.getHeader_info() != null) {
            iE += HalfCardSectionInfo.ADAPTER.encodedSizeWithTag(1, trackPageHalfCardInfo.getHeader_info());
        }
        if (trackPageHalfCardInfo.getSub_header_info() != null) {
            iE += SubHeaderInfo.ADAPTER.encodedSizeWithTag(2, trackPageHalfCardInfo.getSub_header_info());
        }
        if (trackPageHalfCardInfo.getButton_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, trackPageHalfCardInfo.getButton_cta());
        }
        if (trackPageHalfCardInfo.getDelay_timer() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(trackPageHalfCardInfo.getDelay_timer()));
        }
        return trackPageHalfCardInfo.getFrequency_capping_info() != null ? FrequencyCappingInfo.ADAPTER.encodedSizeWithTag(5, trackPageHalfCardInfo.getFrequency_capping_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TrackPageHalfCardInfo trackPageHalfCardInfo = (TrackPageHalfCardInfo) obj;
        HalfCardSectionInfo header_info = trackPageHalfCardInfo.getHeader_info();
        HalfCardSectionInfo halfCardSectionInfoRedact = header_info != null ? HalfCardSectionInfo.ADAPTER.redact(header_info) : null;
        SubHeaderInfo sub_header_info = trackPageHalfCardInfo.getSub_header_info();
        SubHeaderInfo subHeaderInfoRedact = sub_header_info != null ? SubHeaderInfo.ADAPTER.redact(sub_header_info) : null;
        Cta button_cta = trackPageHalfCardInfo.getButton_cta();
        Cta ctaRedact = button_cta != null ? Cta.ADAPTER.redact(button_cta) : null;
        FrequencyCappingInfo frequency_capping_info = trackPageHalfCardInfo.getFrequency_capping_info();
        return TrackPageHalfCardInfo.a(trackPageHalfCardInfo, halfCardSectionInfoRedact, subHeaderInfoRedact, ctaRedact, frequency_capping_info != null ? FrequencyCappingInfo.ADAPTER.redact(frequency_capping_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackPageHalfCardInfo trackPageHalfCardInfo = (TrackPageHalfCardInfo) obj;
        reverseProtoWriter.writeBytes(trackPageHalfCardInfo.unknownFields());
        if (trackPageHalfCardInfo.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, trackPageHalfCardInfo.getFrequency_capping_info());
        }
        if (trackPageHalfCardInfo.getDelay_timer() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 4, Long.valueOf(trackPageHalfCardInfo.getDelay_timer()));
        }
        if (trackPageHalfCardInfo.getButton_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, trackPageHalfCardInfo.getButton_cta());
        }
        if (trackPageHalfCardInfo.getSub_header_info() != null) {
            SubHeaderInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, trackPageHalfCardInfo.getSub_header_info());
        }
        if (trackPageHalfCardInfo.getHeader_info() != null) {
            HalfCardSectionInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, trackPageHalfCardInfo.getHeader_info());
        }
    }
}
