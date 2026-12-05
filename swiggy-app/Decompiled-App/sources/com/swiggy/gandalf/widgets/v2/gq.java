package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class gq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrackToolbarWidget.ToolTip(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackToolbarWidget.ToolTip toolTip = (TrackToolbarWidget.ToolTip) obj;
        if (!Intrinsics.e(toolTip.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, toolTip.getImage_id());
        }
        if (!Intrinsics.e(toolTip.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, toolTip.getStatus_message());
        }
        protoWriter.writeBytes(toolTip.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackToolbarWidget.ToolTip toolTip = (TrackToolbarWidget.ToolTip) obj;
        int iE = toolTip.unknownFields().e();
        if (!Intrinsics.e(toolTip.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, toolTip.getImage_id());
        }
        return !Intrinsics.e(toolTip.getStatus_message(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, toolTip.getStatus_message()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TrackToolbarWidget.ToolTip.a((TrackToolbarWidget.ToolTip) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackToolbarWidget.ToolTip toolTip = (TrackToolbarWidget.ToolTip) obj;
        reverseProtoWriter.writeBytes(toolTip.unknownFields());
        if (!Intrinsics.e(toolTip.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, toolTip.getStatus_message());
        }
        if (Intrinsics.e(toolTip.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, toolTip.getImage_id());
    }
}
