package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        MenuItem menuItemDecode = null;
        Dish dishDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCategory.ItemCategoryItem(menuItemDecode, dishDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                menuItemDecode = MenuItem.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dishDecode = Dish.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCategory.ItemCategoryItem itemCategoryItem = (ItemCategory.ItemCategoryItem) obj;
        MenuItem.ADAPTER.encodeWithTag(protoWriter, 1, itemCategoryItem.getDish());
        Dish.ADAPTER.encodeWithTag(protoWriter, 2, itemCategoryItem.getRegular_dish());
        protoWriter.writeBytes(itemCategoryItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCategory.ItemCategoryItem itemCategoryItem = (ItemCategory.ItemCategoryItem) obj;
        return Dish.ADAPTER.encodedSizeWithTag(2, itemCategoryItem.getRegular_dish()) + MenuItem.ADAPTER.encodedSizeWithTag(1, itemCategoryItem.getDish()) + itemCategoryItem.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCategory.ItemCategoryItem itemCategoryItem = (ItemCategory.ItemCategoryItem) obj;
        MenuItem dish = itemCategoryItem.getDish();
        MenuItem menuItemRedact = dish != null ? MenuItem.ADAPTER.redact(dish) : null;
        Dish regular_dish = itemCategoryItem.getRegular_dish();
        return new ItemCategory.ItemCategoryItem(menuItemRedact, regular_dish != null ? Dish.ADAPTER.redact(regular_dish) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCategory.ItemCategoryItem itemCategoryItem = (ItemCategory.ItemCategoryItem) obj;
        reverseProtoWriter.writeBytes(itemCategoryItem.unknownFields());
        Dish.ADAPTER.encodeWithTag(reverseProtoWriter, 2, itemCategoryItem.getRegular_dish());
        MenuItem.ADAPTER.encodeWithTag(reverseProtoWriter, 1, itemCategoryItem.getDish());
    }
}
