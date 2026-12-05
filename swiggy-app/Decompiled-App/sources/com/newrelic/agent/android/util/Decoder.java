package com.newrelic.agent.android.util;

/* JADX INFO: loaded from: classes.dex */
public interface Decoder {
    byte[] decode(String str);

    byte[] decodeNoWrap(String str);
}
