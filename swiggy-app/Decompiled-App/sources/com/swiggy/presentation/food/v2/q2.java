package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DisabledInfo(zBooleanValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DisabledInfo disabledInfo = (DisabledInfo) obj;
        if (disabledInfo.getIs_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(disabledInfo.getIs_disabled()));
        }
        if (!Intrinsics.e(disabledInfo.getDisabled_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, disabledInfo.getDisabled_description());
        }
        protoWriter.writeBytes(disabledInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DisabledInfo disabledInfo = (DisabledInfo) obj;
        int iE = disabledInfo.unknownFields().e();
        if (disabledInfo.getIs_disabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(disabledInfo.getIs_disabled()));
        }
        return !Intrinsics.e(disabledInfo.getDisabled_description(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, disabledInfo.getDisabled_description()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DisabledInfo.a((DisabledInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DisabledInfo disabledInfo = (DisabledInfo) obj;
        reverseProtoWriter.writeBytes(disabledInfo.unknownFields());
        if (!Intrinsics.e(disabledInfo.getDisabled_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, disabledInfo.getDisabled_description());
        }
        if (disabledInfo.getIs_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(disabledInfo.getIs_disabled()));
        }
    }
}
