package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class fi extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        PopUpWidget.CrossButtonPosition.Companion companion = PopUpWidget.CrossButtonPosition.b;
        return PopUpWidget.CrossButtonPosition.Companion.a(i2);
    }
}
