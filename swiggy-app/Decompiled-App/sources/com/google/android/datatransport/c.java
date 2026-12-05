package com.google.android.datatransport;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16610a;

    public c(String str) {
        if (str != null) {
            this.f16610a = str;
        } else {
            com.google.gson.internal.c.s("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f16610a.equals(((c) obj).f16610a);
    }

    public final int hashCode() {
        return this.f16610a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return l.v(new StringBuilder("Encoding{name=\""), this.f16610a, "\"}");
    }
}
