package com.swiggy.just.v1;

import com.squareup.wire.FieldEncoding;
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
public final class l1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Variation.VariationTag.TagType tagTypeDecode = Variation.VariationTag.TagType.TAG_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        Variation.VariationTag.Icon iconDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.VariationTag(tagTypeDecode, strDecode4, iconDecode, strDecode, strDecode2, strDecode3, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    try {
                        tagTypeDecode = Variation.VariationTag.TagType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    iconDecode = Variation.VariationTag.Icon.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    arrayList.add(Variation.VariationTag.Label.ADAPTER.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.VariationTag variationTag = (Variation.VariationTag) obj;
        if (!Intrinsics.e(variationTag.getType(), Variation.VariationTag.TagType.TAG_TYPE_INVALID.INSTANCE)) {
            Variation.VariationTag.TagType.ADAPTER.encodeWithTag(protoWriter, 1, variationTag.getType());
        }
        if (!Intrinsics.e(variationTag.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, variationTag.getDescription());
        }
        if (variationTag.getIcon() != null) {
            Variation.VariationTag.Icon.ADAPTER.encodeWithTag(protoWriter, 3, variationTag.getIcon());
        }
        if (!Intrinsics.e(variationTag.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, variationTag.getText_color());
        }
        if (!Intrinsics.e(variationTag.getText_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, variationTag.getText_style());
        }
        if (!Intrinsics.e(variationTag.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, variationTag.getBackground_color());
        }
        Variation.VariationTag.Label.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, variationTag.getLabels());
        protoWriter.writeBytes(variationTag.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.VariationTag variationTag = (Variation.VariationTag) obj;
        int iE = variationTag.unknownFields().e();
        if (!Intrinsics.e(variationTag.getType(), Variation.VariationTag.TagType.TAG_TYPE_INVALID.INSTANCE)) {
            iE += Variation.VariationTag.TagType.ADAPTER.encodedSizeWithTag(1, variationTag.getType());
        }
        if (!Intrinsics.e(variationTag.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, variationTag.getDescription());
        }
        if (variationTag.getIcon() != null) {
            iE += Variation.VariationTag.Icon.ADAPTER.encodedSizeWithTag(3, variationTag.getIcon());
        }
        if (!Intrinsics.e(variationTag.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, variationTag.getText_color());
        }
        if (!Intrinsics.e(variationTag.getText_style(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, variationTag.getText_style());
        }
        if (!Intrinsics.e(variationTag.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, variationTag.getBackground_color());
        }
        return Variation.VariationTag.Label.ADAPTER.asRepeated().encodedSizeWithTag(7, variationTag.getLabels()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.VariationTag variationTag = (Variation.VariationTag) obj;
        Variation.VariationTag.Icon icon = variationTag.getIcon();
        return Variation.VariationTag.a(variationTag, icon != null ? Variation.VariationTag.Icon.ADAPTER.redact(icon) : null, Internal.m256redactElements(variationTag.getLabels(), Variation.VariationTag.Label.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.VariationTag variationTag = (Variation.VariationTag) obj;
        reverseProtoWriter.writeBytes(variationTag.unknownFields());
        Variation.VariationTag.Label.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, variationTag.getLabels());
        if (!Intrinsics.e(variationTag.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, variationTag.getBackground_color());
        }
        if (!Intrinsics.e(variationTag.getText_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, variationTag.getText_style());
        }
        if (!Intrinsics.e(variationTag.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, variationTag.getText_color());
        }
        if (variationTag.getIcon() != null) {
            Variation.VariationTag.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 3, variationTag.getIcon());
        }
        if (!Intrinsics.e(variationTag.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, variationTag.getDescription());
        }
        if (Intrinsics.e(variationTag.getType(), Variation.VariationTag.TagType.TAG_TYPE_INVALID.INSTANCE)) {
            return;
        }
        Variation.VariationTag.TagType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, variationTag.getType());
    }
}
