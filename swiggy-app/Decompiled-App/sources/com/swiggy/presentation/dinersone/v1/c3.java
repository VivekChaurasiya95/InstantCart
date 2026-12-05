package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        ScanBox scanBoxDecode = null;
        AccessInfo accessInfoDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ScanWidget(textInfoDecode, textInfoDecode2, scanBoxDecode, accessInfoDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                scanBoxDecode = ScanBox.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                accessInfoDecode = AccessInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ScanWidget scanWidget = (ScanWidget) obj;
        if (scanWidget.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, scanWidget.getText());
        }
        if (scanWidget.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, scanWidget.getSubtext());
        }
        if (scanWidget.getScan_box() != null) {
            ScanBox.ADAPTER.encodeWithTag(protoWriter, 3, scanWidget.getScan_box());
        }
        if (scanWidget.getError_state() != null) {
            AccessInfo.ADAPTER.encodeWithTag(protoWriter, 4, scanWidget.getError_state());
        }
        if (scanWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, scanWidget.getAnalytics());
        }
        protoWriter.writeBytes(scanWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ScanWidget scanWidget = (ScanWidget) obj;
        int iE = scanWidget.unknownFields().e();
        if (scanWidget.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, scanWidget.getText());
        }
        if (scanWidget.getSubtext() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, scanWidget.getSubtext());
        }
        if (scanWidget.getScan_box() != null) {
            iE += ScanBox.ADAPTER.encodedSizeWithTag(3, scanWidget.getScan_box());
        }
        if (scanWidget.getError_state() != null) {
            iE += AccessInfo.ADAPTER.encodedSizeWithTag(4, scanWidget.getError_state());
        }
        return scanWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, scanWidget.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ScanWidget scanWidget = (ScanWidget) obj;
        TextInfo text = scanWidget.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        TextInfo subtext = scanWidget.getSubtext();
        TextInfo textInfoRedact2 = subtext != null ? TextInfo.ADAPTER.redact(subtext) : null;
        ScanBox scan_box = scanWidget.getScan_box();
        ScanBox scanBoxRedact = scan_box != null ? ScanBox.ADAPTER.redact(scan_box) : null;
        AccessInfo error_state = scanWidget.getError_state();
        AccessInfo accessInfoRedact = error_state != null ? AccessInfo.ADAPTER.redact(error_state) : null;
        Analytics analytics = scanWidget.getAnalytics();
        return new ScanWidget(textInfoRedact, textInfoRedact2, scanBoxRedact, accessInfoRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ScanWidget scanWidget = (ScanWidget) obj;
        reverseProtoWriter.writeBytes(scanWidget.unknownFields());
        if (scanWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, scanWidget.getAnalytics());
        }
        if (scanWidget.getError_state() != null) {
            AccessInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, scanWidget.getError_state());
        }
        if (scanWidget.getScan_box() != null) {
            ScanBox.ADAPTER.encodeWithTag(reverseProtoWriter, 3, scanWidget.getScan_box());
        }
        if (scanWidget.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, scanWidget.getSubtext());
        }
        if (scanWidget.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, scanWidget.getText());
        }
    }
}
