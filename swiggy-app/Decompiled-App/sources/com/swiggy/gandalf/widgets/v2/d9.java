package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class d9 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<GlobalPmmWidget.AnimationSequence> protoAdapter = GlobalPmmWidget.AnimationSequence.ADAPTER;
        return GlobalPmmWidget.AnimationSequence.Companion.a(i2);
    }
}
