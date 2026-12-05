package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class b1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.VariationTag.Icon(strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.VariationTag.Icon icon = (Variation.VariationTag.Icon) obj;
        if (!Intrinsics.e(icon.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, icon.getCreative_id());
        }
        protoWriter.writeBytes(icon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.VariationTag.Icon icon = (Variation.VariationTag.Icon) obj;
        int iE = icon.unknownFields().e();
        return !Intrinsics.e(icon.getCreative_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(1, icon.getCreative_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Variation.VariationTag.Icon.a((Variation.VariationTag.Icon) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.VariationTag.Icon icon = (Variation.VariationTag.Icon) obj;
        reverseProtoWriter.writeBytes(icon.unknownFields());
        if (Intrinsics.e(icon.getCreative_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, icon.getCreative_id());
    }
}
