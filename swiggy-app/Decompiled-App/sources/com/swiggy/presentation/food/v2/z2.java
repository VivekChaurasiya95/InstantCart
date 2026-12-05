package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        DishCollectionType.DISH_COLLECTION_TYPE_INVALID dish_collection_type_invalid = DishCollectionType.DISH_COLLECTION_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        Style styleDecode = null;
        DishCollectionType dishCollectionTypeDecode = dish_collection_type_invalid;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DishCollection(arrayList, widgetTypeDecode, strDecode3, strDecode, styleDecode, dishCollectionTypeDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(Dish.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    try {
                        widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    styleDecode = Style.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    try {
                        dishCollectionTypeDecode = DishCollectionType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DishCollection dishCollection = (DishCollection) obj;
        Dish.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, dishCollection.getDishes());
        if (!Intrinsics.e(dishCollection.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 2, dishCollection.getWidget_type());
        }
        if (!Intrinsics.e(dishCollection.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dishCollection.getTheme());
        }
        if (!Intrinsics.e(dishCollection.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dishCollection.getCollection_id());
        }
        if (dishCollection.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 5, dishCollection.getStyle());
        }
        if (!Intrinsics.e(dishCollection.getType(), DishCollectionType.DISH_COLLECTION_TYPE_INVALID.INSTANCE)) {
            DishCollectionType.ADAPTER.encodeWithTag(protoWriter, 6, dishCollection.getType());
        }
        if (!Intrinsics.e(dishCollection.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, dishCollection.getScroll_identifier());
        }
        protoWriter.writeBytes(dishCollection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DishCollection dishCollection = (DishCollection) obj;
        int iEncodedSizeWithTag = Dish.ADAPTER.asRepeated().encodedSizeWithTag(1, dishCollection.getDishes()) + dishCollection.unknownFields().e();
        if (!Intrinsics.e(dishCollection.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += WidgetType.ADAPTER.encodedSizeWithTag(2, dishCollection.getWidget_type());
        }
        if (!Intrinsics.e(dishCollection.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, dishCollection.getTheme());
        }
        if (!Intrinsics.e(dishCollection.getCollection_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, dishCollection.getCollection_id());
        }
        if (dishCollection.getStyle() != null) {
            iEncodedSizeWithTag += Style.ADAPTER.encodedSizeWithTag(5, dishCollection.getStyle());
        }
        if (!Intrinsics.e(dishCollection.getType(), DishCollectionType.DISH_COLLECTION_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += DishCollectionType.ADAPTER.encodedSizeWithTag(6, dishCollection.getType());
        }
        return !Intrinsics.e(dishCollection.getScroll_identifier(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, dishCollection.getScroll_identifier()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DishCollection dishCollection = (DishCollection) obj;
        List listM256redactElements = Internal.m256redactElements(dishCollection.getDishes(), Dish.ADAPTER);
        Style style = dishCollection.getStyle();
        return DishCollection.a(dishCollection, listM256redactElements, style != null ? Style.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DishCollection dishCollection = (DishCollection) obj;
        reverseProtoWriter.writeBytes(dishCollection.unknownFields());
        if (!Intrinsics.e(dishCollection.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, dishCollection.getScroll_identifier());
        }
        if (!Intrinsics.e(dishCollection.getType(), DishCollectionType.DISH_COLLECTION_TYPE_INVALID.INSTANCE)) {
            DishCollectionType.ADAPTER.encodeWithTag(reverseProtoWriter, 6, dishCollection.getType());
        }
        if (dishCollection.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 5, dishCollection.getStyle());
        }
        if (!Intrinsics.e(dishCollection.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, dishCollection.getCollection_id());
        }
        if (!Intrinsics.e(dishCollection.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, dishCollection.getTheme());
        }
        if (!Intrinsics.e(dishCollection.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, dishCollection.getWidget_type());
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, dishCollection.getDishes());
    }
}
