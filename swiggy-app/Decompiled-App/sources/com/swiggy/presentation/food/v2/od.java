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
public final class od extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variant(arrayList, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(ExcludeVariantGroupList.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList2.add(VariantGroup.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variant variant = (Variant) obj;
        ExcludeVariantGroupList.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, variant.getExclude_list());
        VariantGroup.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, variant.getVariant_groups());
        protoWriter.writeBytes(variant.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variant variant = (Variant) obj;
        return VariantGroup.ADAPTER.asRepeated().encodedSizeWithTag(2, variant.getVariant_groups()) + ExcludeVariantGroupList.ADAPTER.asRepeated().encodedSizeWithTag(1, variant.getExclude_list()) + variant.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variant variant = (Variant) obj;
        return new Variant(Internal.m256redactElements(variant.getExclude_list(), ExcludeVariantGroupList.ADAPTER), Internal.m256redactElements(variant.getVariant_groups(), VariantGroup.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variant variant = (Variant) obj;
        reverseProtoWriter.writeBytes(variant.unknownFields());
        VariantGroup.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, variant.getVariant_groups());
        ExcludeVariantGroupList.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, variant.getExclude_list());
    }
}
