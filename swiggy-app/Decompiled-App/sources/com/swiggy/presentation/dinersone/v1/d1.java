package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class d1 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<EntityType> protoAdapter = EntityType.ADAPTER;
        switch (i2) {
            case 0:
                return EntityType.ENTITY_TYPE_INVALID.INSTANCE;
            case 1:
                return EntityType.ENTITY_TYPE_RESTAURANT.INSTANCE;
            case 2:
                return EntityType.ENTITY_TYPE_EVENT.INSTANCE;
            case 3:
                return EntityType.ENTITY_TYPE_RX_MENU.INSTANCE;
            case 4:
                return EntityType.ENTITY_TYPE_EVENT_V2.INSTANCE;
            case 5:
                return EntityType.ENTITY_TYPE_EVENT_V3.INSTANCE;
            case 6:
                return EntityType.ENTITY_TYPE_RESTAURANT_VOUCHER.INSTANCE;
            default:
                return new EntityType.Unrecognized(i2);
        }
    }
}
