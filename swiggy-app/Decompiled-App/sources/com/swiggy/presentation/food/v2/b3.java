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
public final class b3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DishCustomisation(arrayList, arrayList2, zBooleanValue, strDecode, iIntValue, iIntValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(VariantCombination.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    arrayList2.add(AddonCombination.ADAPTER.decode(protoReader));
                    break;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DishCustomisation dishCustomisation = (DishCustomisation) obj;
        VariantCombination.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, dishCustomisation.getVariants());
        AddonCombination.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, dishCustomisation.getAddons());
        if (dishCustomisation.getIs_available()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(dishCustomisation.getIs_available()));
        }
        if (!Intrinsics.e(dishCustomisation.getVeg_classifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dishCustomisation.getVeg_classifier());
        }
        if (dishCustomisation.getTotal_price_in_paise() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(dishCustomisation.getTotal_price_in_paise()));
        }
        if (dishCustomisation.getQuantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(dishCustomisation.getQuantity()));
        }
        protoWriter.writeBytes(dishCustomisation.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DishCustomisation dishCustomisation = (DishCustomisation) obj;
        int iEncodedSizeWithTag = AddonCombination.ADAPTER.asRepeated().encodedSizeWithTag(2, dishCustomisation.getAddons()) + VariantCombination.ADAPTER.asRepeated().encodedSizeWithTag(1, dishCustomisation.getVariants()) + dishCustomisation.unknownFields().e();
        if (dishCustomisation.getIs_available()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(dishCustomisation.getIs_available()));
        }
        if (!Intrinsics.e(dishCustomisation.getVeg_classifier(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, dishCustomisation.getVeg_classifier());
        }
        if (dishCustomisation.getTotal_price_in_paise() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(dishCustomisation.getTotal_price_in_paise()));
        }
        return dishCustomisation.getQuantity() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(dishCustomisation.getQuantity())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DishCustomisation dishCustomisation = (DishCustomisation) obj;
        return DishCustomisation.a(dishCustomisation, Internal.m256redactElements(dishCustomisation.getVariants(), VariantCombination.ADAPTER), Internal.m256redactElements(dishCustomisation.getAddons(), AddonCombination.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DishCustomisation dishCustomisation = (DishCustomisation) obj;
        reverseProtoWriter.writeBytes(dishCustomisation.unknownFields());
        if (dishCustomisation.getQuantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(dishCustomisation.getQuantity()));
        }
        if (dishCustomisation.getTotal_price_in_paise() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(dishCustomisation.getTotal_price_in_paise()));
        }
        if (!Intrinsics.e(dishCustomisation.getVeg_classifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, dishCustomisation.getVeg_classifier());
        }
        if (dishCustomisation.getIs_available()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(dishCustomisation.getIs_available()));
        }
        AddonCombination.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, dishCustomisation.getAddons());
        VariantCombination.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, dishCustomisation.getVariants());
    }
}
