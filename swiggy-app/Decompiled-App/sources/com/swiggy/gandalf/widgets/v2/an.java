package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class an extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Dimension dimensionDecode = null;
        String strDecode = "";
        LinearGradient linearGradientDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StrokeStyle(dimensionDecode, strDecode, linearGradientDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dimensionDecode = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StrokeStyle strokeStyle = (StrokeStyle) obj;
        if (strokeStyle.getStroke_width() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 1, strokeStyle.getStroke_width());
        }
        if (!Intrinsics.e(strokeStyle.getStroke_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, strokeStyle.getStroke_color());
        }
        if (strokeStyle.getStroke_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 3, strokeStyle.getStroke_gradient());
        }
        protoWriter.writeBytes(strokeStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StrokeStyle strokeStyle = (StrokeStyle) obj;
        int iE = strokeStyle.unknownFields().e();
        if (strokeStyle.getStroke_width() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(1, strokeStyle.getStroke_width());
        }
        if (!Intrinsics.e(strokeStyle.getStroke_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, strokeStyle.getStroke_color());
        }
        return strokeStyle.getStroke_gradient() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(3, strokeStyle.getStroke_gradient()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StrokeStyle strokeStyle = (StrokeStyle) obj;
        Dimension stroke_width = strokeStyle.getStroke_width();
        Dimension dimensionRedact = stroke_width != null ? Dimension.ADAPTER.redact(stroke_width) : null;
        LinearGradient stroke_gradient = strokeStyle.getStroke_gradient();
        return StrokeStyle.a(strokeStyle, dimensionRedact, stroke_gradient != null ? LinearGradient.ADAPTER.redact(stroke_gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StrokeStyle strokeStyle = (StrokeStyle) obj;
        reverseProtoWriter.writeBytes(strokeStyle.unknownFields());
        if (strokeStyle.getStroke_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 3, strokeStyle.getStroke_gradient());
        }
        if (!Intrinsics.e(strokeStyle.getStroke_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, strokeStyle.getStroke_color());
        }
        if (strokeStyle.getStroke_width() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 1, strokeStyle.getStroke_width());
        }
    }
}
