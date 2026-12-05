package com.swiggy.assure.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class a1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Variation.VariationTag.TagType tagTypeDecode = Variation.VariationTag.TagType.TAG_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Variation.VariationTag.Icon iconDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.VariationTag(tagTypeDecode, strDecode, iconDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    tagTypeDecode = Variation.VariationTag.TagType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iconDecode = Variation.VariationTag.Icon.ADAPTER.decode(protoReader);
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
        return variationTag.getIcon() != null ? Variation.VariationTag.Icon.ADAPTER.encodedSizeWithTag(3, variationTag.getIcon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.VariationTag variationTag = (Variation.VariationTag) obj;
        Variation.VariationTag.Icon icon = variationTag.getIcon();
        return Variation.VariationTag.a(variationTag, icon != null ? Variation.VariationTag.Icon.ADAPTER.redact(icon) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.VariationTag variationTag = (Variation.VariationTag) obj;
        reverseProtoWriter.writeBytes(variationTag.unknownFields());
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
