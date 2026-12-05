package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        int iIntValue = 0;
        LinearGradient linearGradientDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BorderAnimationConfig(fFloatValue, iIntValue, linearGradientDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BorderAnimationConfig borderAnimationConfig = (BorderAnimationConfig) obj;
        if (!Float.valueOf(borderAnimationConfig.getDuration()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, Float.valueOf(borderAnimationConfig.getDuration()));
        }
        if (borderAnimationConfig.getRepeat_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(borderAnimationConfig.getRepeat_count()));
        }
        if (borderAnimationConfig.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 3, borderAnimationConfig.getGradient());
        }
        protoWriter.writeBytes(borderAnimationConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BorderAnimationConfig borderAnimationConfig = (BorderAnimationConfig) obj;
        int iE = borderAnimationConfig.unknownFields().e();
        if (!Float.valueOf(borderAnimationConfig.getDuration()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(1, Float.valueOf(borderAnimationConfig.getDuration()));
        }
        if (borderAnimationConfig.getRepeat_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(borderAnimationConfig.getRepeat_count()));
        }
        return borderAnimationConfig.getGradient() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(3, borderAnimationConfig.getGradient()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BorderAnimationConfig borderAnimationConfig = (BorderAnimationConfig) obj;
        LinearGradient gradient = borderAnimationConfig.getGradient();
        return BorderAnimationConfig.a(borderAnimationConfig, gradient != null ? LinearGradient.ADAPTER.redact(gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BorderAnimationConfig borderAnimationConfig = (BorderAnimationConfig) obj;
        reverseProtoWriter.writeBytes(borderAnimationConfig.unknownFields());
        if (borderAnimationConfig.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 3, borderAnimationConfig.getGradient());
        }
        if (borderAnimationConfig.getRepeat_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(borderAnimationConfig.getRepeat_count()));
        }
        if (Float.valueOf(borderAnimationConfig.getDuration()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            return;
        }
        ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 1, Float.valueOf(borderAnimationConfig.getDuration()));
    }
}
