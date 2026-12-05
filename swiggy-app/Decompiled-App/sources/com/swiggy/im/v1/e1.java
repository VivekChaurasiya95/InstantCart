package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        StepperConfig stepperConfigDecode = null;
        ToggleConfig toggleConfigDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InlineConfig(strDecode, strDecode3, strDecode2, stepperConfigDecode, toggleConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                stepperConfigDecode = StepperConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                toggleConfigDecode = ToggleConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InlineConfig inlineConfig = (InlineConfig) obj;
        if (!Intrinsics.e(inlineConfig.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, inlineConfig.getId());
        }
        if (!Intrinsics.e(inlineConfig.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, inlineConfig.getTitle());
        }
        if (!Intrinsics.e(inlineConfig.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, inlineConfig.getDescription());
        }
        StepperConfig.ADAPTER.encodeWithTag(protoWriter, 4, inlineConfig.getStepper());
        ToggleConfig.ADAPTER.encodeWithTag(protoWriter, 5, inlineConfig.getToggle());
        protoWriter.writeBytes(inlineConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InlineConfig inlineConfig = (InlineConfig) obj;
        int iE = inlineConfig.unknownFields().e();
        if (!Intrinsics.e(inlineConfig.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, inlineConfig.getId());
        }
        if (!Intrinsics.e(inlineConfig.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, inlineConfig.getTitle());
        }
        if (!Intrinsics.e(inlineConfig.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, inlineConfig.getDescription());
        }
        return ToggleConfig.ADAPTER.encodedSizeWithTag(5, inlineConfig.getToggle()) + StepperConfig.ADAPTER.encodedSizeWithTag(4, inlineConfig.getStepper()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InlineConfig inlineConfig = (InlineConfig) obj;
        StepperConfig stepper = inlineConfig.getStepper();
        StepperConfig stepperConfigRedact = stepper != null ? StepperConfig.ADAPTER.redact(stepper) : null;
        ToggleConfig toggle = inlineConfig.getToggle();
        return InlineConfig.a(inlineConfig, stepperConfigRedact, toggle != null ? ToggleConfig.ADAPTER.redact(toggle) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InlineConfig inlineConfig = (InlineConfig) obj;
        reverseProtoWriter.writeBytes(inlineConfig.unknownFields());
        ToggleConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, inlineConfig.getToggle());
        StepperConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, inlineConfig.getStepper());
        if (!Intrinsics.e(inlineConfig.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, inlineConfig.getDescription());
        }
        if (!Intrinsics.e(inlineConfig.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, inlineConfig.getTitle());
        }
        if (Intrinsics.e(inlineConfig.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, inlineConfig.getId());
    }
}
