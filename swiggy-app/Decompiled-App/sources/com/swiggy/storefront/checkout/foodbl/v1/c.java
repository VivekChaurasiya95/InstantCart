package com.swiggy.storefront.checkout.foodbl.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Presentation(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Presentation presentation = (Presentation) obj;
        if (!Intrinsics.e(presentation.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, presentation.getIcon_id());
        }
        if (!Intrinsics.e(presentation.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, presentation.getMessage());
        }
        protoWriter.writeBytes(presentation.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Presentation presentation = (Presentation) obj;
        int iE = presentation.unknownFields().e();
        if (!Intrinsics.e(presentation.getIcon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, presentation.getIcon_id());
        }
        return !Intrinsics.e(presentation.getMessage(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, presentation.getMessage()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Presentation.a((Presentation) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Presentation presentation = (Presentation) obj;
        reverseProtoWriter.writeBytes(presentation.unknownFields());
        if (!Intrinsics.e(presentation.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, presentation.getMessage());
        }
        if (Intrinsics.e(presentation.getIcon_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, presentation.getIcon_id());
    }
}
