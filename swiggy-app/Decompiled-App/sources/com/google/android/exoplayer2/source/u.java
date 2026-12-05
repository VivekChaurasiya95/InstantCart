package com.google.android.exoplayer2.source;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicLong f18918d = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f18919a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18920c;

    public u(com.google.android.exoplayer2.upstream.m mVar) {
        this(mVar.f19612a, Collections.EMPTY_MAP, 0L);
    }

    public u(Uri uri, Map map, long j2) {
        this.f18919a = uri;
        this.b = map;
        this.f18920c = j2;
    }
}
