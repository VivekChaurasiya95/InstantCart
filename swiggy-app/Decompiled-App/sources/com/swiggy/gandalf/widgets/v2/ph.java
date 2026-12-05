package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ph extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        GridElements gridElementsDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PathwaysWidget(strDecode, gridElementsDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                gridElementsDecode = GridElements.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PathwaysWidget pathwaysWidget = (PathwaysWidget) obj;
        if (!Intrinsics.e(pathwaysWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, pathwaysWidget.getId());
        }
        if (pathwaysWidget.getGrid_elements() != null) {
            GridElements.ADAPTER.encodeWithTag(protoWriter, 2, pathwaysWidget.getGrid_elements());
        }
        if (pathwaysWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, pathwaysWidget.getAnalytics());
        }
        protoWriter.writeBytes(pathwaysWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PathwaysWidget pathwaysWidget = (PathwaysWidget) obj;
        int iE = pathwaysWidget.unknownFields().e();
        if (!Intrinsics.e(pathwaysWidget.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, pathwaysWidget.getId());
        }
        if (pathwaysWidget.getGrid_elements() != null) {
            iE += GridElements.ADAPTER.encodedSizeWithTag(2, pathwaysWidget.getGrid_elements());
        }
        return pathwaysWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(3, pathwaysWidget.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PathwaysWidget pathwaysWidget = (PathwaysWidget) obj;
        GridElements grid_elements = pathwaysWidget.getGrid_elements();
        GridElements gridElementsRedact = grid_elements != null ? GridElements.ADAPTER.redact(grid_elements) : null;
        Analytics analytics = pathwaysWidget.getAnalytics();
        return PathwaysWidget.a(pathwaysWidget, gridElementsRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PathwaysWidget pathwaysWidget = (PathwaysWidget) obj;
        reverseProtoWriter.writeBytes(pathwaysWidget.unknownFields());
        if (pathwaysWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, pathwaysWidget.getAnalytics());
        }
        if (pathwaysWidget.getGrid_elements() != null) {
            GridElements.ADAPTER.encodeWithTag(reverseProtoWriter, 2, pathwaysWidget.getGrid_elements());
        }
        if (Intrinsics.e(pathwaysWidget.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, pathwaysWidget.getId());
    }
}
