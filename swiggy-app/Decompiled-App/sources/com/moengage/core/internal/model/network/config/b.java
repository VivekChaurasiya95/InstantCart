package com.moengage.core.internal.model.network.config;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24364a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return Intrinsics.e(this.f24364a, ((b) obj).f24364a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f24364a.hashCode();
    }

    public final String toString() {
        return w.e(')', "ConfigApiResponseData(data=", this.f24364a);
    }
}
