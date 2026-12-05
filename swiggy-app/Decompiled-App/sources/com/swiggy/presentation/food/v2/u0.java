package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class u0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Category.CategoryType> protoAdapter = Category.CategoryType.ADAPTER;
        if (i2 == 0) {
            return Category.CategoryType.CATEGORY_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Category.CategoryType.Unrecognized(i2) : Category.CategoryType.CATEGORY_TYPE_DINECASH_OFFER.INSTANCE;
        }
        return Category.CategoryType.CATEGORY_TYPE_FOOD.INSTANCE;
    }
}
