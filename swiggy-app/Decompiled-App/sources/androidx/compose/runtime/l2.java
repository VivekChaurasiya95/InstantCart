package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f6608a;

    public final boolean equals(Object obj) {
        if (obj instanceof l2) {
            return Intrinsics.e(this.f6608a, ((l2) obj).f6608a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6608a.hashCode();
    }

    public final String toString() {
        return "SkippableUpdater(composer=" + this.f6608a + ')';
    }
}
