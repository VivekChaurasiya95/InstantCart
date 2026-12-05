package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class q1 extends EnumAdapter {
    public q1(kotlin.jvm.internal.f fVar, Syntax syntax, BottomBar.Options.Type.TYPE_INVALID type_invalid) {
        super(fVar, syntax, type_invalid);
    }

    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<BottomBar.Options.Type> protoAdapter = BottomBar.Options.Type.ADAPTER;
        return BottomBar.Options.Type.Companion.a(i2);
    }
}
