package in.swiggy.android.feature.collection.titleBar.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f48231a;

    public b(a aVar) {
        aVar.getClass();
        this.f48231a = aVar;
    }

    @Override // in.swiggy.android.feature.collection.titleBar.models.e
    public final a a() {
        return this.f48231a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f48231a, ((b) obj).f48231a);
    }

    public final int hashCode() {
        return this.f48231a.hashCode();
    }

    public final String toString() {
        return "Error(config=" + this.f48231a + ")";
    }
}
