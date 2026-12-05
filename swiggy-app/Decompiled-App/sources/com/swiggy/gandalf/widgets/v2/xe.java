package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xe extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MediaStyle(fFloatValue, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MediaStyle mediaStyle = (MediaStyle) obj;
        if (!Float.valueOf(mediaStyle.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, Float.valueOf(mediaStyle.getAspect_ratio()));
        }
        if (mediaStyle.getShow_bottom_arc()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(mediaStyle.getShow_bottom_arc()));
        }
        protoWriter.writeBytes(mediaStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MediaStyle mediaStyle = (MediaStyle) obj;
        int iE = mediaStyle.unknownFields().e();
        if (!Float.valueOf(mediaStyle.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(1, Float.valueOf(mediaStyle.getAspect_ratio()));
        }
        return mediaStyle.getShow_bottom_arc() ? ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(mediaStyle.getShow_bottom_arc())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return MediaStyle.a((MediaStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MediaStyle mediaStyle = (MediaStyle) obj;
        reverseProtoWriter.writeBytes(mediaStyle.unknownFields());
        if (mediaStyle.getShow_bottom_arc()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(mediaStyle.getShow_bottom_arc()));
        }
        if (Float.valueOf(mediaStyle.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            return;
        }
        ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 1, Float.valueOf(mediaStyle.getAspect_ratio()));
    }
}
