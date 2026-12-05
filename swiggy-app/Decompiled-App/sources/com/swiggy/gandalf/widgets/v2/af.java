package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class af extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<MenuImages.MenuImagesType> protoAdapter = MenuImages.MenuImagesType.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new MenuImages.MenuImagesType.Unrecognized(i2) : MenuImages.MenuImagesType.MENU_IMAGES_TYPE_DINEOUT_RESTAURANT.INSTANCE;
        }
        return MenuImages.MenuImagesType.MENU_IMAGES_TYPE_INVALID.INSTANCE;
    }
}
