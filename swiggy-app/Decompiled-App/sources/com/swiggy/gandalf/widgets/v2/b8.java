package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FloatingProgressButton.StrokeConfig(strDecode, strDecode2, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FloatingProgressButton.StrokeConfig strokeConfig = (FloatingProgressButton.StrokeConfig) obj;
        if (!Intrinsics.e(strokeConfig.getStroke_default_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, strokeConfig.getStroke_default_color());
        }
        if (!Intrinsics.e(strokeConfig.getStroke_progress_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, strokeConfig.getStroke_progress_color());
        }
        if (strokeConfig.getStroke_width() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(strokeConfig.getStroke_width()));
        }
        protoWriter.writeBytes(strokeConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FloatingProgressButton.StrokeConfig strokeConfig = (FloatingProgressButton.StrokeConfig) obj;
        int iE = strokeConfig.unknownFields().e();
        if (!Intrinsics.e(strokeConfig.getStroke_default_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, strokeConfig.getStroke_default_color());
        }
        if (!Intrinsics.e(strokeConfig.getStroke_progress_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, strokeConfig.getStroke_progress_color());
        }
        return strokeConfig.getStroke_width() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(strokeConfig.getStroke_width())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FloatingProgressButton.StrokeConfig.a((FloatingProgressButton.StrokeConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FloatingProgressButton.StrokeConfig strokeConfig = (FloatingProgressButton.StrokeConfig) obj;
        reverseProtoWriter.writeBytes(strokeConfig.unknownFields());
        if (strokeConfig.getStroke_width() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(strokeConfig.getStroke_width()));
        }
        if (!Intrinsics.e(strokeConfig.getStroke_progress_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, strokeConfig.getStroke_progress_color());
        }
        if (Intrinsics.e(strokeConfig.getStroke_default_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, strokeConfig.getStroke_default_color());
    }
}
