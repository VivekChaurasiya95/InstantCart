package com.google.android.datatransport.cct.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f16675a;

    public n(ArrayList arrayList) {
        this.f16675a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        return this.f16675a.equals(((n) ((y) obj)).f16675a);
    }

    public final int hashCode() {
        return this.f16675a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return androidx.activity.a.l("}", new StringBuilder("BatchedLogRequest{logRequests="), this.f16675a);
    }
}
