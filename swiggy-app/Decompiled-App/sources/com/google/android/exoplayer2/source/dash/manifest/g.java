package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.firebase.sessions.settings.RemoteSettings;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EventMessage[] f18356a;
    public final long[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18358d;

    public g(String str, String str2, long[] jArr, EventMessage[] eventMessageArr) {
        this.f18357c = str;
        this.f18358d = str2;
        this.b = jArr;
        this.f18356a = eventMessageArr;
    }

    public final String a() {
        String str = this.f18357c;
        int iB = com.appsflyer.internal.k.b(1, str);
        String str2 = this.f18358d;
        StringBuilder sb = new StringBuilder(str2.length() + iB);
        sb.append(str);
        sb.append(RemoteSettings.FORWARD_SLASH_STRING);
        sb.append(str2);
        return sb.toString();
    }
}
