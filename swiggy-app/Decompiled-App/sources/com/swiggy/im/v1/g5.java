package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        GradientStyle gradientStyleDecode = null;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StressComms(strDecode, strDecode2, strDecode3, iIntValue, gradientStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                gradientStyleDecode = GradientStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StressComms stressComms = (StressComms) obj;
        if (!Intrinsics.e(stressComms.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stressComms.getText());
        }
        if (!Intrinsics.e(stressComms.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stressComms.getText_color());
        }
        if (!Intrinsics.e(stressComms.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, stressComms.getIcon_id());
        }
        if (stressComms.getAuto_close_time_in_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(stressComms.getAuto_close_time_in_seconds()));
        }
        if (stressComms.getBackground_gradient_style() != null) {
            GradientStyle.ADAPTER.encodeWithTag(protoWriter, 5, stressComms.getBackground_gradient_style());
        }
        protoWriter.writeBytes(stressComms.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StressComms stressComms = (StressComms) obj;
        int iE = stressComms.unknownFields().e();
        if (!Intrinsics.e(stressComms.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stressComms.getText());
        }
        if (!Intrinsics.e(stressComms.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, stressComms.getText_color());
        }
        if (!Intrinsics.e(stressComms.getIcon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, stressComms.getIcon_id());
        }
        if (stressComms.getAuto_close_time_in_seconds() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(stressComms.getAuto_close_time_in_seconds()));
        }
        return stressComms.getBackground_gradient_style() != null ? GradientStyle.ADAPTER.encodedSizeWithTag(5, stressComms.getBackground_gradient_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StressComms stressComms = (StressComms) obj;
        GradientStyle background_gradient_style = stressComms.getBackground_gradient_style();
        return StressComms.a(stressComms, background_gradient_style != null ? GradientStyle.ADAPTER.redact(background_gradient_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StressComms stressComms = (StressComms) obj;
        reverseProtoWriter.writeBytes(stressComms.unknownFields());
        if (stressComms.getBackground_gradient_style() != null) {
            GradientStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, stressComms.getBackground_gradient_style());
        }
        if (stressComms.getAuto_close_time_in_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(stressComms.getAuto_close_time_in_seconds()));
        }
        if (!Intrinsics.e(stressComms.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, stressComms.getIcon_id());
        }
        if (!Intrinsics.e(stressComms.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stressComms.getText_color());
        }
        if (Intrinsics.e(stressComms.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stressComms.getText());
    }
}
