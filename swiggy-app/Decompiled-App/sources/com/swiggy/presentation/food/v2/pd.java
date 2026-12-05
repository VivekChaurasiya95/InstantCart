package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class pd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VariantCombination(strDecode, strDecode2, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VariantCombination variantCombination = (VariantCombination) obj;
        if (!Intrinsics.e(variantCombination.getGroup_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, variantCombination.getGroup_id());
        }
        if (!Intrinsics.e(variantCombination.getVariant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, variantCombination.getVariant_id());
        }
        if (variantCombination.getIs_available()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(variantCombination.getIs_available()));
        }
        protoWriter.writeBytes(variantCombination.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VariantCombination variantCombination = (VariantCombination) obj;
        int iE = variantCombination.unknownFields().e();
        if (!Intrinsics.e(variantCombination.getGroup_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, variantCombination.getGroup_id());
        }
        if (!Intrinsics.e(variantCombination.getVariant_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, variantCombination.getVariant_id());
        }
        return variantCombination.getIs_available() ? ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(variantCombination.getIs_available())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return VariantCombination.a((VariantCombination) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VariantCombination variantCombination = (VariantCombination) obj;
        reverseProtoWriter.writeBytes(variantCombination.unknownFields());
        if (variantCombination.getIs_available()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(variantCombination.getIs_available()));
        }
        if (!Intrinsics.e(variantCombination.getVariant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, variantCombination.getVariant_id());
        }
        if (Intrinsics.e(variantCombination.getGroup_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, variantCombination.getGroup_id());
    }
}
