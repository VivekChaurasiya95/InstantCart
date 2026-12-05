package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ac extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Cta ctaDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new IrctcHeaderAction(strDecode, strDecode2, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 7) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        IrctcHeaderAction irctcHeaderAction = (IrctcHeaderAction) obj;
        if (!Intrinsics.e(irctcHeaderAction.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, irctcHeaderAction.getTitle());
        }
        if (!Intrinsics.e(irctcHeaderAction.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, irctcHeaderAction.getImage_id());
        }
        if (irctcHeaderAction.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 7, irctcHeaderAction.getCta());
        }
        protoWriter.writeBytes(irctcHeaderAction.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        IrctcHeaderAction irctcHeaderAction = (IrctcHeaderAction) obj;
        int iE = irctcHeaderAction.unknownFields().e();
        if (!Intrinsics.e(irctcHeaderAction.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, irctcHeaderAction.getTitle());
        }
        if (!Intrinsics.e(irctcHeaderAction.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, irctcHeaderAction.getImage_id());
        }
        return irctcHeaderAction.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(7, irctcHeaderAction.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        IrctcHeaderAction irctcHeaderAction = (IrctcHeaderAction) obj;
        Cta cta = irctcHeaderAction.getCta();
        return IrctcHeaderAction.a(irctcHeaderAction, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        IrctcHeaderAction irctcHeaderAction = (IrctcHeaderAction) obj;
        reverseProtoWriter.writeBytes(irctcHeaderAction.unknownFields());
        if (irctcHeaderAction.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 7, irctcHeaderAction.getCta());
        }
        if (!Intrinsics.e(irctcHeaderAction.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, irctcHeaderAction.getImage_id());
        }
        if (Intrinsics.e(irctcHeaderAction.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, irctcHeaderAction.getTitle());
    }
}
