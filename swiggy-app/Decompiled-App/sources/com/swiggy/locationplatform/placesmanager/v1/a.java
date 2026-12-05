package com.swiggy.locationplatform.placesmanager.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<PlaceType> protoAdapter = PlaceType.ADAPTER;
        return PlaceType.Companion.a(i2);
    }
}
