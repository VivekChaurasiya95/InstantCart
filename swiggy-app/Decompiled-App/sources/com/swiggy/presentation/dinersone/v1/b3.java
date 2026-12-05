package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ContainerStyle containerStyleDecode = null;
        AccessInfo accessInfoDecode = null;
        AccessInfo accessInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ScanBox(containerStyleDecode, accessInfoDecode, accessInfoDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                accessInfoDecode = AccessInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                accessInfoDecode2 = AccessInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ScanBox scanBox = (ScanBox) obj;
        if (scanBox.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 1, scanBox.getContainer_style());
        }
        if (scanBox.getCamera_access() != null) {
            AccessInfo.ADAPTER.encodeWithTag(protoWriter, 2, scanBox.getCamera_access());
        }
        if (scanBox.getCamera_access_v2() != null) {
            AccessInfo.ADAPTER.encodeWithTag(protoWriter, 3, scanBox.getCamera_access_v2());
        }
        protoWriter.writeBytes(scanBox.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ScanBox scanBox = (ScanBox) obj;
        int iE = scanBox.unknownFields().e();
        if (scanBox.getContainer_style() != null) {
            iE += ContainerStyle.ADAPTER.encodedSizeWithTag(1, scanBox.getContainer_style());
        }
        if (scanBox.getCamera_access() != null) {
            iE += AccessInfo.ADAPTER.encodedSizeWithTag(2, scanBox.getCamera_access());
        }
        return scanBox.getCamera_access_v2() != null ? AccessInfo.ADAPTER.encodedSizeWithTag(3, scanBox.getCamera_access_v2()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ScanBox scanBox = (ScanBox) obj;
        ContainerStyle container_style = scanBox.getContainer_style();
        ContainerStyle containerStyleRedact = container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null;
        AccessInfo camera_access = scanBox.getCamera_access();
        AccessInfo accessInfoRedact = camera_access != null ? AccessInfo.ADAPTER.redact(camera_access) : null;
        AccessInfo camera_access_v2 = scanBox.getCamera_access_v2();
        return new ScanBox(containerStyleRedact, accessInfoRedact, camera_access_v2 != null ? AccessInfo.ADAPTER.redact(camera_access_v2) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ScanBox scanBox = (ScanBox) obj;
        reverseProtoWriter.writeBytes(scanBox.unknownFields());
        if (scanBox.getCamera_access_v2() != null) {
            AccessInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, scanBox.getCamera_access_v2());
        }
        if (scanBox.getCamera_access() != null) {
            AccessInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, scanBox.getCamera_access());
        }
        if (scanBox.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 1, scanBox.getContainer_style());
        }
    }
}
