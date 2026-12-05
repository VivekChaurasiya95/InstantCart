package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class cl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Padding paddingDecode = null;
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ScrollStyling(paddingDecode, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ScrollStyling scrollStyling = (ScrollStyling) obj;
        if (scrollStyling.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 1, scrollStyling.getPadding());
        }
        if (!Float.valueOf(scrollStyling.getOffset()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(scrollStyling.getOffset()));
        }
        protoWriter.writeBytes(scrollStyling.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ScrollStyling scrollStyling = (ScrollStyling) obj;
        int iE = scrollStyling.unknownFields().e();
        if (scrollStyling.getPadding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(1, scrollStyling.getPadding());
        }
        return !Float.valueOf(scrollStyling.getOffset()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(scrollStyling.getOffset())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ScrollStyling scrollStyling = (ScrollStyling) obj;
        Padding padding = scrollStyling.getPadding();
        return ScrollStyling.a(scrollStyling, padding != null ? Padding.ADAPTER.redact(padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ScrollStyling scrollStyling = (ScrollStyling) obj;
        reverseProtoWriter.writeBytes(scrollStyling.unknownFields());
        if (!Float.valueOf(scrollStyling.getOffset()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(scrollStyling.getOffset()));
        }
        if (scrollStyling.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 1, scrollStyling.getPadding());
        }
    }
}
