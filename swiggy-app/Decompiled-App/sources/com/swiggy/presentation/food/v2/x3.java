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
public final class x3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ExcludeVariantGroupList(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(ExcludeVariantGroup.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ExcludeVariantGroupList excludeVariantGroupList = (ExcludeVariantGroupList) obj;
        ExcludeVariantGroup.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, excludeVariantGroupList.getExclude_group());
        protoWriter.writeBytes(excludeVariantGroupList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ExcludeVariantGroupList excludeVariantGroupList = (ExcludeVariantGroupList) obj;
        return ExcludeVariantGroup.ADAPTER.asRepeated().encodedSizeWithTag(1, excludeVariantGroupList.getExclude_group()) + excludeVariantGroupList.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new ExcludeVariantGroupList(Internal.m256redactElements(((ExcludeVariantGroupList) obj).getExclude_group(), ExcludeVariantGroup.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ExcludeVariantGroupList excludeVariantGroupList = (ExcludeVariantGroupList) obj;
        reverseProtoWriter.writeBytes(excludeVariantGroupList.unknownFields());
        ExcludeVariantGroup.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, excludeVariantGroupList.getExclude_group());
    }
}
