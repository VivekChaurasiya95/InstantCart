package in.swiggy.android.compose.search.presearch;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36472a;

    public h(String str) {
        str.getClass();
        this.f36472a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.f36472a, ((h) obj).f36472a);
    }

    public final int hashCode() {
        return this.f36472a.hashCode();
    }

    public final String toString() {
        return w.D("ContentReady(launchId=", this.f36472a, ")");
    }
}
