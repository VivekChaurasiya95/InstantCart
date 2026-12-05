package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Usage usageDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Benefit(strDecode, usageDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                usageDecode = Usage.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Benefit benefit = (Benefit) obj;
        if (!Intrinsics.e(benefit.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, benefit.getTitle());
        }
        if (benefit.getUsage() != null) {
            Usage.ADAPTER.encodeWithTag(protoWriter, 2, benefit.getUsage());
        }
        protoWriter.writeBytes(benefit.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Benefit benefit = (Benefit) obj;
        int iE = benefit.unknownFields().e();
        if (!Intrinsics.e(benefit.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, benefit.getTitle());
        }
        return benefit.getUsage() != null ? Usage.ADAPTER.encodedSizeWithTag(2, benefit.getUsage()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Benefit benefit = (Benefit) obj;
        Usage usage = benefit.getUsage();
        return Benefit.a(benefit, usage != null ? Usage.ADAPTER.redact(usage) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Benefit benefit = (Benefit) obj;
        reverseProtoWriter.writeBytes(benefit.unknownFields());
        if (benefit.getUsage() != null) {
            Usage.ADAPTER.encodeWithTag(reverseProtoWriter, 2, benefit.getUsage());
        }
        if (Intrinsics.e(benefit.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, benefit.getTitle());
    }
}
