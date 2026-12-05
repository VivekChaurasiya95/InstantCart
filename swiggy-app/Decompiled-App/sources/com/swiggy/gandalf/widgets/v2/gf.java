package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class gf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        MultiTypeCreativeInfoWithStyle.CalloutType calloutTypeDecode = MultiTypeCreativeInfoWithStyle.CalloutType.CALLOUT_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LeftToRightLinearGradient leftToRightLinearGradientDecode = null;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiTypeCreativeInfoWithStyle.Callout(strDecode2, calloutTypeDecode, leftToRightLinearGradientDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    calloutTypeDecode = MultiTypeCreativeInfoWithStyle.CalloutType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 3) {
                leftToRightLinearGradientDecode = LeftToRightLinearGradient.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiTypeCreativeInfoWithStyle.Callout callout = (MultiTypeCreativeInfoWithStyle.Callout) obj;
        if (!Intrinsics.e(callout.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, callout.getText());
        }
        if (!Intrinsics.e(callout.getType(), MultiTypeCreativeInfoWithStyle.CalloutType.CALLOUT_TYPE_INVALID.INSTANCE)) {
            MultiTypeCreativeInfoWithStyle.CalloutType.ADAPTER.encodeWithTag(protoWriter, 2, callout.getType());
        }
        if (callout.getBackground_gradient() != null) {
            LeftToRightLinearGradient.ADAPTER.encodeWithTag(protoWriter, 3, callout.getBackground_gradient());
        }
        if (!Intrinsics.e(callout.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, callout.getText_color());
        }
        protoWriter.writeBytes(callout.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiTypeCreativeInfoWithStyle.Callout callout = (MultiTypeCreativeInfoWithStyle.Callout) obj;
        int iE = callout.unknownFields().e();
        if (!Intrinsics.e(callout.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, callout.getText());
        }
        if (!Intrinsics.e(callout.getType(), MultiTypeCreativeInfoWithStyle.CalloutType.CALLOUT_TYPE_INVALID.INSTANCE)) {
            iE += MultiTypeCreativeInfoWithStyle.CalloutType.ADAPTER.encodedSizeWithTag(2, callout.getType());
        }
        if (callout.getBackground_gradient() != null) {
            iE += LeftToRightLinearGradient.ADAPTER.encodedSizeWithTag(3, callout.getBackground_gradient());
        }
        return !Intrinsics.e(callout.getText_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, callout.getText_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MultiTypeCreativeInfoWithStyle.Callout callout = (MultiTypeCreativeInfoWithStyle.Callout) obj;
        LeftToRightLinearGradient background_gradient = callout.getBackground_gradient();
        return MultiTypeCreativeInfoWithStyle.Callout.a(callout, background_gradient != null ? LeftToRightLinearGradient.ADAPTER.redact(background_gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiTypeCreativeInfoWithStyle.Callout callout = (MultiTypeCreativeInfoWithStyle.Callout) obj;
        reverseProtoWriter.writeBytes(callout.unknownFields());
        if (!Intrinsics.e(callout.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, callout.getText_color());
        }
        if (callout.getBackground_gradient() != null) {
            LeftToRightLinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 3, callout.getBackground_gradient());
        }
        if (!Intrinsics.e(callout.getType(), MultiTypeCreativeInfoWithStyle.CalloutType.CALLOUT_TYPE_INVALID.INSTANCE)) {
            MultiTypeCreativeInfoWithStyle.CalloutType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, callout.getType());
        }
        if (Intrinsics.e(callout.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, callout.getText());
    }
}
