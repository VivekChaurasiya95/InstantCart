package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class wp extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        FrequencyCapping frequencyCappingDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TooltipV2.TooltipFrequency(strDecode, iIntValue, frequencyCappingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.UINT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TooltipV2.TooltipFrequency tooltipFrequency = (TooltipV2.TooltipFrequency) obj;
        if (!Intrinsics.e(tooltipFrequency.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tooltipFrequency.getEntity_id());
        }
        if (tooltipFrequency.getMax_count() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 2, Integer.valueOf(tooltipFrequency.getMax_count()));
        }
        if (tooltipFrequency.getCapping_info() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 3, tooltipFrequency.getCapping_info());
        }
        protoWriter.writeBytes(tooltipFrequency.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TooltipV2.TooltipFrequency tooltipFrequency = (TooltipV2.TooltipFrequency) obj;
        int iE = tooltipFrequency.unknownFields().e();
        if (!Intrinsics.e(tooltipFrequency.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tooltipFrequency.getEntity_id());
        }
        if (tooltipFrequency.getMax_count() != 0) {
            iE += ProtoAdapter.UINT32.encodedSizeWithTag(2, Integer.valueOf(tooltipFrequency.getMax_count()));
        }
        return tooltipFrequency.getCapping_info() != null ? FrequencyCapping.ADAPTER.encodedSizeWithTag(3, tooltipFrequency.getCapping_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TooltipV2.TooltipFrequency tooltipFrequency = (TooltipV2.TooltipFrequency) obj;
        FrequencyCapping capping_info = tooltipFrequency.getCapping_info();
        return TooltipV2.TooltipFrequency.a(tooltipFrequency, capping_info != null ? FrequencyCapping.ADAPTER.redact(capping_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TooltipV2.TooltipFrequency tooltipFrequency = (TooltipV2.TooltipFrequency) obj;
        reverseProtoWriter.writeBytes(tooltipFrequency.unknownFields());
        if (tooltipFrequency.getCapping_info() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 3, tooltipFrequency.getCapping_info());
        }
        if (tooltipFrequency.getMax_count() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(tooltipFrequency.getMax_count()));
        }
        if (Intrinsics.e(tooltipFrequency.getEntity_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tooltipFrequency.getEntity_id());
    }
}
