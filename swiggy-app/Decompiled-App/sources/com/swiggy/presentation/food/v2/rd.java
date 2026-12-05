package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class rd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VariantIdentifier(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        VariantIdentifier variantIdentifier = (VariantIdentifier) obj;
        if (!Intrinsics.e(variantIdentifier.getGroup_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, variantIdentifier.getGroup_id());
        }
        if (!Intrinsics.e(variantIdentifier.getVariation_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, variantIdentifier.getVariation_id());
        }
        protoWriter.writeBytes(variantIdentifier.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VariantIdentifier variantIdentifier = (VariantIdentifier) obj;
        int iE = variantIdentifier.unknownFields().e();
        if (!Intrinsics.e(variantIdentifier.getGroup_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, variantIdentifier.getGroup_id());
        }
        return !Intrinsics.e(variantIdentifier.getVariation_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, variantIdentifier.getVariation_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return VariantIdentifier.a((VariantIdentifier) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VariantIdentifier variantIdentifier = (VariantIdentifier) obj;
        reverseProtoWriter.writeBytes(variantIdentifier.unknownFields());
        if (!Intrinsics.e(variantIdentifier.getVariation_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, variantIdentifier.getVariation_id());
        }
        if (Intrinsics.e(variantIdentifier.getGroup_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, variantIdentifier.getGroup_id());
    }
}
