package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<EntityInfoWithMasthead.EntityInfoWithMastheadType> protoAdapter = EntityInfoWithMasthead.EntityInfoWithMastheadType.ADAPTER;
        if (i2 == 0) {
            return EntityInfoWithMasthead.EntityInfoWithMastheadType.ENTITY_INFO_WITH_MASTHEAD_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new EntityInfoWithMasthead.EntityInfoWithMastheadType.Unrecognized(i2) : EntityInfoWithMasthead.EntityInfoWithMastheadType.ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V2.INSTANCE;
        }
        return EntityInfoWithMasthead.EntityInfoWithMastheadType.ENTITY_INFO_WITH_MASTHEAD_TYPE_RESTAURANT_V1.INSTANCE;
    }
}
