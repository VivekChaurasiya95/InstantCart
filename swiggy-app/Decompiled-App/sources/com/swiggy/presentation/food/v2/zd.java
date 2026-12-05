package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class zd extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<VendorInfo.VendorType> protoAdapter = VendorInfo.VendorType.ADAPTER;
        switch (i2) {
            case 0:
                return VendorInfo.VendorType.VENDOR_TYPE_INVALID.INSTANCE;
            case 1:
                return VendorInfo.VendorType.VENDOR_TYPE_RX_BRAND.INSTANCE;
            case 2:
                return VendorInfo.VendorType.VENDOR_TYPE_RX.INSTANCE;
            case 3:
                return VendorInfo.VendorType.VENDOR_TYPE_DINEOUT_BL.INSTANCE;
            case 4:
                return VendorInfo.VendorType.VENDOR_TYPE_FOOD_BL.INSTANCE;
            case 5:
                return VendorInfo.VendorType.VENDOR_TYPE_THIRD_PARTY.INSTANCE;
            case 6:
                return VendorInfo.VendorType.VENDOR_TYPE_RX_CATEGORY.INSTANCE;
            default:
                return new VendorInfo.VendorType.Unrecognized(i2);
        }
    }
}
