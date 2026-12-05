package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class qd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VariantGroup(strDecode, strDecode2, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(VariantVariation.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VariantGroup variantGroup = (VariantGroup) obj;
        if (!Intrinsics.e(variantGroup.getGroup_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, variantGroup.getGroup_id());
        }
        if (!Intrinsics.e(variantGroup.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, variantGroup.getName());
        }
        VariantVariation.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, variantGroup.getVariations());
        protoWriter.writeBytes(variantGroup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VariantGroup variantGroup = (VariantGroup) obj;
        int iE = variantGroup.unknownFields().e();
        if (!Intrinsics.e(variantGroup.getGroup_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, variantGroup.getGroup_id());
        }
        if (!Intrinsics.e(variantGroup.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, variantGroup.getName());
        }
        return VariantVariation.ADAPTER.asRepeated().encodedSizeWithTag(3, variantGroup.getVariations()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VariantGroup variantGroup = (VariantGroup) obj;
        return VariantGroup.a(variantGroup, Internal.m256redactElements(variantGroup.getVariations(), VariantVariation.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VariantGroup variantGroup = (VariantGroup) obj;
        reverseProtoWriter.writeBytes(variantGroup.unknownFields());
        VariantVariation.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, variantGroup.getVariations());
        if (!Intrinsics.e(variantGroup.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, variantGroup.getName());
        }
        if (Intrinsics.e(variantGroup.getGroup_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, variantGroup.getGroup_id());
    }
}
