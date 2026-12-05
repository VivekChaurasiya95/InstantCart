package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f18522l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImmutableList f18523m;

    public g(String str, g gVar, String str2, long j2, int i2, long j3, DrmInitData drmInitData, String str3, String str4, long j4, long j5, boolean z, List list) {
        super(str, gVar, j2, i2, j3, drmInitData, str3, str4, j4, j5, z);
        this.f18522l = str2;
        this.f18523m = ImmutableList.j(list);
    }

    public g(String str, String str2, long j2, String str3, long j3) {
        this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j2, j3, false, ImmutableList.m());
    }
}
