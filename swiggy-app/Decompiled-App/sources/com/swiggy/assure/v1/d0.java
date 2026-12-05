package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VariantAttributesInfo(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(VariantAttributePresentationInfo.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VariantAttributesInfo variantAttributesInfo = (VariantAttributesInfo) obj;
        if (!Intrinsics.e(variantAttributesInfo.getSelected_variant_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, variantAttributesInfo.getSelected_variant_text());
        }
        VariantAttributePresentationInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, variantAttributesInfo.getPresentation_info());
        protoWriter.writeBytes(variantAttributesInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VariantAttributesInfo variantAttributesInfo = (VariantAttributesInfo) obj;
        int iE = variantAttributesInfo.unknownFields().e();
        if (!Intrinsics.e(variantAttributesInfo.getSelected_variant_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, variantAttributesInfo.getSelected_variant_text());
        }
        return VariantAttributePresentationInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, variantAttributesInfo.getPresentation_info()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VariantAttributesInfo variantAttributesInfo = (VariantAttributesInfo) obj;
        return VariantAttributesInfo.a(variantAttributesInfo, Internal.m256redactElements(variantAttributesInfo.getPresentation_info(), VariantAttributePresentationInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VariantAttributesInfo variantAttributesInfo = (VariantAttributesInfo) obj;
        reverseProtoWriter.writeBytes(variantAttributesInfo.unknownFields());
        VariantAttributePresentationInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, variantAttributesInfo.getPresentation_info());
        if (Intrinsics.e(variantAttributesInfo.getSelected_variant_text(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, variantAttributesInfo.getSelected_variant_text());
    }
}
