package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        FrequencyCapping frequencyCappingDecode = null;
        int iIntValue = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Nudge.NudgeFrequency(strDecode, strDecode2, iIntValue, frequencyCappingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.UINT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Nudge.NudgeFrequency nudgeFrequency = (Nudge.NudgeFrequency) obj;
        if (!Intrinsics.e(nudgeFrequency.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, nudgeFrequency.getEntity_id());
        }
        if (!Intrinsics.e(nudgeFrequency.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, nudgeFrequency.getEntity_type());
        }
        if (nudgeFrequency.getMax_count() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 3, Integer.valueOf(nudgeFrequency.getMax_count()));
        }
        if (nudgeFrequency.getCapping_info() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 4, nudgeFrequency.getCapping_info());
        }
        protoWriter.writeBytes(nudgeFrequency.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Nudge.NudgeFrequency nudgeFrequency = (Nudge.NudgeFrequency) obj;
        int iE = nudgeFrequency.unknownFields().e();
        if (!Intrinsics.e(nudgeFrequency.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, nudgeFrequency.getEntity_id());
        }
        if (!Intrinsics.e(nudgeFrequency.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, nudgeFrequency.getEntity_type());
        }
        if (nudgeFrequency.getMax_count() != 0) {
            iE += ProtoAdapter.UINT32.encodedSizeWithTag(3, Integer.valueOf(nudgeFrequency.getMax_count()));
        }
        return nudgeFrequency.getCapping_info() != null ? FrequencyCapping.ADAPTER.encodedSizeWithTag(4, nudgeFrequency.getCapping_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Nudge.NudgeFrequency nudgeFrequency = (Nudge.NudgeFrequency) obj;
        FrequencyCapping capping_info = nudgeFrequency.getCapping_info();
        return Nudge.NudgeFrequency.a(nudgeFrequency, capping_info != null ? FrequencyCapping.ADAPTER.redact(capping_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Nudge.NudgeFrequency nudgeFrequency = (Nudge.NudgeFrequency) obj;
        reverseProtoWriter.writeBytes(nudgeFrequency.unknownFields());
        if (nudgeFrequency.getCapping_info() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 4, nudgeFrequency.getCapping_info());
        }
        if (nudgeFrequency.getMax_count() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(nudgeFrequency.getMax_count()));
        }
        if (!Intrinsics.e(nudgeFrequency.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, nudgeFrequency.getEntity_type());
        }
        if (Intrinsics.e(nudgeFrequency.getEntity_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, nudgeFrequency.getEntity_id());
    }
}
