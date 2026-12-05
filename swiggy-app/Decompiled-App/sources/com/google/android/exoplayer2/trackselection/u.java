package com.google.android.exoplayer2.trackselection;

import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements com.google.android.exoplayer2.g {
    public static final u b = new u(ImmutableMap.k());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableMap f19289a;

    public u(Map map) {
        this.f19289a = ImmutableMap.c(map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        return this.f19289a.equals(((u) obj).f19289a);
    }

    public final int hashCode() {
        return this.f19289a.hashCode();
    }
}
