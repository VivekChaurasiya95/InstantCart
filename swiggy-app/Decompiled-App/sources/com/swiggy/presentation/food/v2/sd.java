package com.swiggy.presentation.food.v2;

import com.google.type.Money;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class sd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Money moneyDecode = null;
        while (true) {
            float f2 = fFloatValue;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new VariantPricing(arrayList, f2, arrayList2, moneyDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    arrayList.add(VariantIdentifier.ADAPTER.decode(protoReader));
                } else if (iNextTag != 2) {
                    if (iNextTag == 3) {
                        arrayList2.add(AddonCombination.ADAPTER.decode(protoReader));
                    } else if (iNextTag != 4) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        moneyDecode = Money.ADAPTER.decode(protoReader);
                    }
                }
            }
            fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VariantPricing variantPricing = (VariantPricing) obj;
        VariantIdentifier.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, variantPricing.getVariations());
        if (!Float.valueOf(variantPricing.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(variantPricing.getPrice()));
        }
        AddonCombination.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, variantPricing.getAddon_combinations());
        if (variantPricing.getFinal_price() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 4, variantPricing.getFinal_price());
        }
        protoWriter.writeBytes(variantPricing.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VariantPricing variantPricing = (VariantPricing) obj;
        int iEncodedSizeWithTag = VariantIdentifier.ADAPTER.asRepeated().encodedSizeWithTag(1, variantPricing.getVariations()) + variantPricing.unknownFields().e();
        if (!Float.valueOf(variantPricing.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(variantPricing.getPrice()));
        }
        int iEncodedSizeWithTag2 = AddonCombination.ADAPTER.asRepeated().encodedSizeWithTag(3, variantPricing.getAddon_combinations()) + iEncodedSizeWithTag;
        return variantPricing.getFinal_price() != null ? Money.ADAPTER.encodedSizeWithTag(4, variantPricing.getFinal_price()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VariantPricing variantPricing = (VariantPricing) obj;
        List listM256redactElements = Internal.m256redactElements(variantPricing.getVariations(), VariantIdentifier.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(variantPricing.getAddon_combinations(), AddonCombination.ADAPTER);
        Money final_price = variantPricing.getFinal_price();
        return VariantPricing.a(variantPricing, listM256redactElements, listM256redactElements2, final_price != null ? Money.ADAPTER.redact(final_price) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VariantPricing variantPricing = (VariantPricing) obj;
        reverseProtoWriter.writeBytes(variantPricing.unknownFields());
        if (variantPricing.getFinal_price() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 4, variantPricing.getFinal_price());
        }
        AddonCombination.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, variantPricing.getAddon_combinations());
        if (!Float.valueOf(variantPricing.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(variantPricing.getPrice()));
        }
        VariantIdentifier.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, variantPricing.getVariations());
    }
}
