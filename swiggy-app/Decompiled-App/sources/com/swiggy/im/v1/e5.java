package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StepperConfig(iIntValue, iIntValue2, iIntValue3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StepperConfig stepperConfig = (StepperConfig) obj;
        if (stepperConfig.getCurrent_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(stepperConfig.getCurrent_value()));
        }
        if (stepperConfig.getMin_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(stepperConfig.getMin_value()));
        }
        if (stepperConfig.getMax_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(stepperConfig.getMax_value()));
        }
        protoWriter.writeBytes(stepperConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StepperConfig stepperConfig = (StepperConfig) obj;
        int iE = stepperConfig.unknownFields().e();
        if (stepperConfig.getCurrent_value() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(stepperConfig.getCurrent_value()));
        }
        if (stepperConfig.getMin_value() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(stepperConfig.getMin_value()));
        }
        return stepperConfig.getMax_value() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(stepperConfig.getMax_value())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return StepperConfig.a((StepperConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StepperConfig stepperConfig = (StepperConfig) obj;
        reverseProtoWriter.writeBytes(stepperConfig.unknownFields());
        if (stepperConfig.getMax_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(stepperConfig.getMax_value()));
        }
        if (stepperConfig.getMin_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(stepperConfig.getMin_value()));
        }
        if (stepperConfig.getCurrent_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(stepperConfig.getCurrent_value()));
        }
    }
}
