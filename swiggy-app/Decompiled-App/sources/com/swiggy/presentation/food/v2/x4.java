package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class x4 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<GroupUserType> protoAdapter = GroupUserType.ADAPTER;
        if (i2 == 0) {
            return GroupUserType.GROUP_USER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new GroupUserType.Unrecognized(i2) : GroupUserType.GROUP_USER_TYPE_GUEST.INSTANCE;
        }
        return GroupUserType.GROUP_USER_TYPE_HOST.INSTANCE;
    }
}
