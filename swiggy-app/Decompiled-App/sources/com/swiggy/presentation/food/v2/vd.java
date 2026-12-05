package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class vd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VariantsV2(arrayList, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(VariantGroup.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList2.add(VariantPricing.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VariantsV2 variantsV2 = (VariantsV2) obj;
        VariantGroup.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, variantsV2.getVariant_groups());
        VariantPricing.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, variantsV2.getPricing_models());
        protoWriter.writeBytes(variantsV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VariantsV2 variantsV2 = (VariantsV2) obj;
        return VariantPricing.ADAPTER.asRepeated().encodedSizeWithTag(2, variantsV2.getPricing_models()) + VariantGroup.ADAPTER.asRepeated().encodedSizeWithTag(1, variantsV2.getVariant_groups()) + variantsV2.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VariantsV2 variantsV2 = (VariantsV2) obj;
        return new VariantsV2(Internal.m256redactElements(variantsV2.getVariant_groups(), VariantGroup.ADAPTER), Internal.m256redactElements(variantsV2.getPricing_models(), VariantPricing.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VariantsV2 variantsV2 = (VariantsV2) obj;
        reverseProtoWriter.writeBytes(variantsV2.unknownFields());
        VariantPricing.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, variantsV2.getPricing_models());
        VariantGroup.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, variantsV2.getVariant_groups());
    }
}
