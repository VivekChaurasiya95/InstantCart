package in.swiggy.android.search.navigation.tabs.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.collections.immutable.b f63401a;

    public e(kotlinx.collections.immutable.b bVar) {
        bVar.getClass();
        this.f63401a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f63401a, ((e) obj).f63401a);
    }

    public final int hashCode() {
        return this.f63401a.hashCode();
    }

    public final String toString() {
        return "SettledTabsVisible(rawTabIds=" + this.f63401a + ")";
    }
}
