package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AutoHide(zBooleanValue, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.UINT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AutoHide autoHide = (AutoHide) obj;
        if (autoHide.getHide()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(autoHide.getHide()));
        }
        if (autoHide.getDuration() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 2, Integer.valueOf(autoHide.getDuration()));
        }
        protoWriter.writeBytes(autoHide.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AutoHide autoHide = (AutoHide) obj;
        int iE = autoHide.unknownFields().e();
        if (autoHide.getHide()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(autoHide.getHide()));
        }
        return autoHide.getDuration() != 0 ? ProtoAdapter.UINT32.encodedSizeWithTag(2, Integer.valueOf(autoHide.getDuration())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AutoHide.a((AutoHide) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AutoHide autoHide = (AutoHide) obj;
        reverseProtoWriter.writeBytes(autoHide.unknownFields());
        if (autoHide.getDuration() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(autoHide.getDuration()));
        }
        if (autoHide.getHide()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(autoHide.getHide()));
        }
    }
}
