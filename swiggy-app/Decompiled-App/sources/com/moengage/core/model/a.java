package com.moengage.core.model;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24610a;

    public a(String str) {
        str.getClass();
        this.f24610a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f24610a, ((a) obj).f24610a);
    }

    public final int hashCode() {
        return this.f24610a.hashCode();
    }

    public final String toString() {
        return l.t(new StringBuilder("AccountMeta(appId="), this.f24610a, ')');
    }
}
