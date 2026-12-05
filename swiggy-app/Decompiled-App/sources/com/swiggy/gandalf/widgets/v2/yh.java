package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class yh extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        AnyMessage anyMessageDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PollingWidget(strDecode, iIntValue, anyMessageDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PollingWidget pollingWidget = (PollingWidget) obj;
        if (!Intrinsics.e(pollingWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, pollingWidget.getId());
        }
        if (pollingWidget.getUpdate_interval_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(pollingWidget.getUpdate_interval_seconds()));
        }
        if (pollingWidget.getInfo() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 3, pollingWidget.getInfo());
        }
        protoWriter.writeBytes(pollingWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PollingWidget pollingWidget = (PollingWidget) obj;
        int iE = pollingWidget.unknownFields().e();
        if (!Intrinsics.e(pollingWidget.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, pollingWidget.getId());
        }
        if (pollingWidget.getUpdate_interval_seconds() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(pollingWidget.getUpdate_interval_seconds()));
        }
        return pollingWidget.getInfo() != null ? AnyMessage.ADAPTER.encodedSizeWithTag(3, pollingWidget.getInfo()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PollingWidget pollingWidget = (PollingWidget) obj;
        AnyMessage info = pollingWidget.getInfo();
        return PollingWidget.a(pollingWidget, info != null ? AnyMessage.ADAPTER.redact(info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PollingWidget pollingWidget = (PollingWidget) obj;
        reverseProtoWriter.writeBytes(pollingWidget.unknownFields());
        if (pollingWidget.getInfo() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 3, pollingWidget.getInfo());
        }
        if (pollingWidget.getUpdate_interval_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(pollingWidget.getUpdate_interval_seconds()));
        }
        if (Intrinsics.e(pollingWidget.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, pollingWidget.getId());
    }
}
