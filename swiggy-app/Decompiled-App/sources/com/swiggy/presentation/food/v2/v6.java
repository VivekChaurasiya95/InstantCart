package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        MealCollectionType mealCollectionTypeDecode = MealCollectionType.MEAL_COLLECTION_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Style styleDecode = null;
        Cta ctaDecode = null;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MealsCollection(arrayList, strDecode2, strDecode, styleDecode, mealCollectionTypeDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Meal.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 5) {
                styleDecode = Style.ADAPTER.decode(protoReader);
            } else if (iNextTag == 6) {
                try {
                    mealCollectionTypeDecode = MealCollectionType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 7) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MealsCollection mealsCollection = (MealsCollection) obj;
        Meal.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, mealsCollection.getMeals());
        if (!Intrinsics.e(mealsCollection.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, mealsCollection.getTheme());
        }
        if (!Intrinsics.e(mealsCollection.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, mealsCollection.getCollection_id());
        }
        if (mealsCollection.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 5, mealsCollection.getStyle());
        }
        if (!Intrinsics.e(mealsCollection.getType(), MealCollectionType.MEAL_COLLECTION_TYPE_INVALID.INSTANCE)) {
            MealCollectionType.ADAPTER.encodeWithTag(protoWriter, 6, mealsCollection.getType());
        }
        if (mealsCollection.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 7, mealsCollection.getCta());
        }
        protoWriter.writeBytes(mealsCollection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MealsCollection mealsCollection = (MealsCollection) obj;
        int iEncodedSizeWithTag = Meal.ADAPTER.asRepeated().encodedSizeWithTag(1, mealsCollection.getMeals()) + mealsCollection.unknownFields().e();
        if (!Intrinsics.e(mealsCollection.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, mealsCollection.getTheme());
        }
        if (!Intrinsics.e(mealsCollection.getCollection_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, mealsCollection.getCollection_id());
        }
        if (mealsCollection.getStyle() != null) {
            iEncodedSizeWithTag += Style.ADAPTER.encodedSizeWithTag(5, mealsCollection.getStyle());
        }
        if (!Intrinsics.e(mealsCollection.getType(), MealCollectionType.MEAL_COLLECTION_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += MealCollectionType.ADAPTER.encodedSizeWithTag(6, mealsCollection.getType());
        }
        return mealsCollection.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(7, mealsCollection.getCta()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MealsCollection mealsCollection = (MealsCollection) obj;
        List listM256redactElements = Internal.m256redactElements(mealsCollection.getMeals(), Meal.ADAPTER);
        Style style = mealsCollection.getStyle();
        Style styleRedact = style != null ? Style.ADAPTER.redact(style) : null;
        Cta cta = mealsCollection.getCta();
        return MealsCollection.a(mealsCollection, listM256redactElements, styleRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MealsCollection mealsCollection = (MealsCollection) obj;
        reverseProtoWriter.writeBytes(mealsCollection.unknownFields());
        if (mealsCollection.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 7, mealsCollection.getCta());
        }
        if (!Intrinsics.e(mealsCollection.getType(), MealCollectionType.MEAL_COLLECTION_TYPE_INVALID.INSTANCE)) {
            MealCollectionType.ADAPTER.encodeWithTag(reverseProtoWriter, 6, mealsCollection.getType());
        }
        if (mealsCollection.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 5, mealsCollection.getStyle());
        }
        if (!Intrinsics.e(mealsCollection.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, mealsCollection.getCollection_id());
        }
        if (!Intrinsics.e(mealsCollection.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, mealsCollection.getTheme());
        }
        Meal.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, mealsCollection.getMeals());
    }
}
