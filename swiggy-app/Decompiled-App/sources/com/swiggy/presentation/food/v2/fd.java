package com.swiggy.presentation.food.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class fd extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<TokenType> protoAdapter = TokenType.ADAPTER;
        if (i2 == 0) {
            return TokenType.TOKEN_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new TokenType.Unrecognized(i2) : TokenType.TOKEN_TYPE_IMAGE.INSTANCE;
        }
        return TokenType.TOKEN_TYPE_TEXT.INSTANCE;
    }
}
