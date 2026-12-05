package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class qp extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        EndAction endActionDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TimerInfo(strDecode, endActionDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                endActionDecode = EndAction.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TimerInfo timerInfo = (TimerInfo) obj;
        if (!Intrinsics.e(timerInfo.getEnd_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, timerInfo.getEnd_time());
        }
        if (timerInfo.getEnd_action() != null) {
            EndAction.ADAPTER.encodeWithTag(protoWriter, 2, timerInfo.getEnd_action());
        }
        protoWriter.writeBytes(timerInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TimerInfo timerInfo = (TimerInfo) obj;
        int iE = timerInfo.unknownFields().e();
        if (!Intrinsics.e(timerInfo.getEnd_time(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, timerInfo.getEnd_time());
        }
        return timerInfo.getEnd_action() != null ? EndAction.ADAPTER.encodedSizeWithTag(2, timerInfo.getEnd_action()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TimerInfo timerInfo = (TimerInfo) obj;
        EndAction end_action = timerInfo.getEnd_action();
        return TimerInfo.a(timerInfo, end_action != null ? EndAction.ADAPTER.redact(end_action) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TimerInfo timerInfo = (TimerInfo) obj;
        reverseProtoWriter.writeBytes(timerInfo.unknownFields());
        if (timerInfo.getEnd_action() != null) {
            EndAction.ADAPTER.encodeWithTag(reverseProtoWriter, 2, timerInfo.getEnd_action());
        }
        if (Intrinsics.e(timerInfo.getEnd_time(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, timerInfo.getEnd_time());
    }
}
