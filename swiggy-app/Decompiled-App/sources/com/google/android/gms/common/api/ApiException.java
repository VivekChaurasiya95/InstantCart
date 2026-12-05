package com.google.android.gms.common.api;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes.dex */
public class ApiException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Status f20577a;

    public ApiException(Status status) {
        int i2 = status.f20591a;
        String str = status.b;
        str = str == null ? "" : str;
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 2 + String.valueOf(str).length());
        sb.append(i2);
        sb.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
        sb.append(str);
        super(sb.toString());
        this.f20577a = status;
    }
}
