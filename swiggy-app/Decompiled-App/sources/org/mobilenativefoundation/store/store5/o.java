package org.mobilenativefoundation.store.store5;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f90624a;

    public o(String str) {
        this.f90624a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Intrinsics.e(this.f90624a, ((o) obj).f90624a);
    }

    public final int hashCode() {
        String str = this.f90624a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("Fetcher(name=", this.f90624a, ")");
    }
}
