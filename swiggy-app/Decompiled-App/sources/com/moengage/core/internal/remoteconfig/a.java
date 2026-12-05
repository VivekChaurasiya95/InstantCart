package com.moengage.core.internal.remoteconfig;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24492a;

    public a(String str) {
        this.f24492a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f24492a, ((a) obj).f24492a);
    }

    public final int hashCode() {
        String str = this.f24492a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return l.t(new StringBuilder("DataCenterConfig(host="), this.f24492a, ')');
    }
}
