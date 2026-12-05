package com.swiggy.assure.v1;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<VariantAttributePresentationInfo.DisplayStyle> protoAdapter = VariantAttributePresentationInfo.DisplayStyle.ADAPTER;
        return VariantAttributePresentationInfo.DisplayStyle.Companion.a(i2);
    }
}
