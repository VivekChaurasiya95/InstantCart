package com.newrelic.agent.android.util;

import android.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public class AndroidDecoder implements Decoder {
    @Override // com.newrelic.agent.android.util.Decoder
    public byte[] decode(String str) {
        return Base64.decode(str, 0);
    }

    @Override // com.newrelic.agent.android.util.Decoder
    public byte[] decodeNoWrap(String str) {
        return Base64.decode(str, 2);
    }
}
