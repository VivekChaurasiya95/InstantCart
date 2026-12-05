package com.swiggy.assure.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        VariantAttributePresentationInfo.DisplayStyle displayStyleDecode = VariantAttributePresentationInfo.DisplayStyle.DISPLAY_STYLE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        Cta ctaDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VariantAttributePresentationInfo(strDecode3, strDecode, displayStyleDecode, strDecode2, ctaDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    try {
                        displayStyleDecode = VariantAttributePresentationInfo.DisplayStyle.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    arrayList.add(VariantAttributeOption.ADAPTER.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VariantAttributePresentationInfo variantAttributePresentationInfo = (VariantAttributePresentationInfo) obj;
        if (!Intrinsics.e(variantAttributePresentationInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, variantAttributePresentationInfo.getName());
        }
        if (!Intrinsics.e(variantAttributePresentationInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, variantAttributePresentationInfo.getTitle());
        }
        if (!Intrinsics.e(variantAttributePresentationInfo.getDisplay_style(), VariantAttributePresentationInfo.DisplayStyle.DISPLAY_STYLE_INVALID.INSTANCE)) {
            VariantAttributePresentationInfo.DisplayStyle.ADAPTER.encodeWithTag(protoWriter, 3, variantAttributePresentationInfo.getDisplay_style());
        }
        if (!Intrinsics.e(variantAttributePresentationInfo.getSelected_option_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, variantAttributePresentationInfo.getSelected_option_id());
        }
        if (variantAttributePresentationInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, variantAttributePresentationInfo.getCta());
        }
        VariantAttributeOption.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, variantAttributePresentationInfo.getOptions());
        protoWriter.writeBytes(variantAttributePresentationInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VariantAttributePresentationInfo variantAttributePresentationInfo = (VariantAttributePresentationInfo) obj;
        int iE = variantAttributePresentationInfo.unknownFields().e();
        if (!Intrinsics.e(variantAttributePresentationInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, variantAttributePresentationInfo.getName());
        }
        if (!Intrinsics.e(variantAttributePresentationInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, variantAttributePresentationInfo.getTitle());
        }
        if (!Intrinsics.e(variantAttributePresentationInfo.getDisplay_style(), VariantAttributePresentationInfo.DisplayStyle.DISPLAY_STYLE_INVALID.INSTANCE)) {
            iE += VariantAttributePresentationInfo.DisplayStyle.ADAPTER.encodedSizeWithTag(3, variantAttributePresentationInfo.getDisplay_style());
        }
        if (!Intrinsics.e(variantAttributePresentationInfo.getSelected_option_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, variantAttributePresentationInfo.getSelected_option_id());
        }
        if (variantAttributePresentationInfo.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, variantAttributePresentationInfo.getCta());
        }
        return VariantAttributeOption.ADAPTER.asRepeated().encodedSizeWithTag(6, variantAttributePresentationInfo.getOptions()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VariantAttributePresentationInfo variantAttributePresentationInfo = (VariantAttributePresentationInfo) obj;
        Cta cta = variantAttributePresentationInfo.getCta();
        return VariantAttributePresentationInfo.a(variantAttributePresentationInfo, cta != null ? Cta.ADAPTER.redact(cta) : null, Internal.m256redactElements(variantAttributePresentationInfo.getOptions(), VariantAttributeOption.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VariantAttributePresentationInfo variantAttributePresentationInfo = (VariantAttributePresentationInfo) obj;
        reverseProtoWriter.writeBytes(variantAttributePresentationInfo.unknownFields());
        VariantAttributeOption.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, variantAttributePresentationInfo.getOptions());
        if (variantAttributePresentationInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, variantAttributePresentationInfo.getCta());
        }
        if (!Intrinsics.e(variantAttributePresentationInfo.getSelected_option_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, variantAttributePresentationInfo.getSelected_option_id());
        }
        if (!Intrinsics.e(variantAttributePresentationInfo.getDisplay_style(), VariantAttributePresentationInfo.DisplayStyle.DISPLAY_STYLE_INVALID.INSTANCE)) {
            VariantAttributePresentationInfo.DisplayStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, variantAttributePresentationInfo.getDisplay_style());
        }
        if (!Intrinsics.e(variantAttributePresentationInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, variantAttributePresentationInfo.getTitle());
        }
        if (Intrinsics.e(variantAttributePresentationInfo.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, variantAttributePresentationInfo.getName());
    }
}
