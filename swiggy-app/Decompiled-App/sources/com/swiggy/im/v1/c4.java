package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RadioInput(strDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RadioInput radioInput = (RadioInput) obj;
        if (!Intrinsics.e(radioInput.getLabel(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, radioInput.getLabel());
        }
        if (radioInput.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(radioInput.getIs_selected()));
        }
        protoWriter.writeBytes(radioInput.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RadioInput radioInput = (RadioInput) obj;
        int iE = radioInput.unknownFields().e();
        if (!Intrinsics.e(radioInput.getLabel(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, radioInput.getLabel());
        }
        return radioInput.getIs_selected() ? ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(radioInput.getIs_selected())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RadioInput.a((RadioInput) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RadioInput radioInput = (RadioInput) obj;
        reverseProtoWriter.writeBytes(radioInput.unknownFields());
        if (radioInput.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(radioInput.getIs_selected()));
        }
        if (Intrinsics.e(radioInput.getLabel(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, radioInput.getLabel());
    }
}
