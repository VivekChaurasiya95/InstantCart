package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18666a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f18669e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18670f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f18671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f18672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f18673i;

    public a(String str, int i2, String str2, int i3) {
        this.f18666a = str;
        this.b = i2;
        this.f18667c = str2;
        this.f18668d = i3;
    }

    public final c a() {
        HashMap map = this.f18669e;
        try {
            com.google.android.exoplayer2.util.c.i(map.containsKey("rtpmap"));
            String str = (String) map.get("rtpmap");
            int i2 = com.google.android.exoplayer2.util.x.f19759a;
            return new c(this, ImmutableMap.c(map), b.a(str));
        } catch (ParserException e2) {
            kotlinx.io.a.v(e2);
            return null;
        }
    }
}
