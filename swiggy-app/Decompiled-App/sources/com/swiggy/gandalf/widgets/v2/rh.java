package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class rh extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        int iIntValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PeriodicFrequencyCappingConfig(iIntValue, iIntValue2, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PeriodicFrequencyCappingConfig periodicFrequencyCappingConfig = (PeriodicFrequencyCappingConfig) obj;
        if (periodicFrequencyCappingConfig.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(periodicFrequencyCappingConfig.getCount()));
        }
        if (periodicFrequencyCappingConfig.getDays() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(periodicFrequencyCappingConfig.getDays()));
        }
        if (!Intrinsics.e(periodicFrequencyCappingConfig.getEnd_timestamp(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, periodicFrequencyCappingConfig.getEnd_timestamp());
        }
        protoWriter.writeBytes(periodicFrequencyCappingConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PeriodicFrequencyCappingConfig periodicFrequencyCappingConfig = (PeriodicFrequencyCappingConfig) obj;
        int iE = periodicFrequencyCappingConfig.unknownFields().e();
        if (periodicFrequencyCappingConfig.getCount() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(periodicFrequencyCappingConfig.getCount()));
        }
        if (periodicFrequencyCappingConfig.getDays() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(periodicFrequencyCappingConfig.getDays()));
        }
        return !Intrinsics.e(periodicFrequencyCappingConfig.getEnd_timestamp(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, periodicFrequencyCappingConfig.getEnd_timestamp()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PeriodicFrequencyCappingConfig.a((PeriodicFrequencyCappingConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PeriodicFrequencyCappingConfig periodicFrequencyCappingConfig = (PeriodicFrequencyCappingConfig) obj;
        reverseProtoWriter.writeBytes(periodicFrequencyCappingConfig.unknownFields());
        if (!Intrinsics.e(periodicFrequencyCappingConfig.getEnd_timestamp(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, periodicFrequencyCappingConfig.getEnd_timestamp());
        }
        if (periodicFrequencyCappingConfig.getDays() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(periodicFrequencyCappingConfig.getDays()));
        }
        if (periodicFrequencyCappingConfig.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(periodicFrequencyCappingConfig.getCount()));
        }
    }
}
