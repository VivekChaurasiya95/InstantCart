package androidx.datastore.preferences.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10382a;

    public e(String str) {
        str.getClass();
        this.f10382a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        return Intrinsics.e(this.f10382a, ((e) obj).f10382a);
    }

    public final int hashCode() {
        return this.f10382a.hashCode();
    }

    public final String toString() {
        return this.f10382a;
    }
}
