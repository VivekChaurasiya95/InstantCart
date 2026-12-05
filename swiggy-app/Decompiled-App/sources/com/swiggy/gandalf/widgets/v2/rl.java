package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final class rl extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<SkeletonAPISuccessResponse.UXVersion> protoAdapter = SkeletonAPISuccessResponse.UXVersion.ADAPTER;
        if (i2 == 0) {
            return SkeletonAPISuccessResponse.UXVersion.UX_VERSION_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new SkeletonAPISuccessResponse.UXVersion.Unrecognized(i2) : SkeletonAPISuccessResponse.UXVersion.UX_VERSION_UX4.INSTANCE;
        }
        return SkeletonAPISuccessResponse.UXVersion.UX_VERSION_UX3.INSTANCE;
    }
}
