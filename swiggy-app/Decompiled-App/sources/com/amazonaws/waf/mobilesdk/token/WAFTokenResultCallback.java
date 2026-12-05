package com.amazonaws.waf.mobilesdk.token;

import com.amazonaws.waf.mobilesdk.publicmodel.SDKError;
import com.amazonaws.waf.mobilesdk.publicmodel.WAFToken;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface WAFTokenResultCallback {
    void onTokenResult(WAFToken wAFToken, SDKError sDKError);
}
