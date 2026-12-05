package androidx.navigation3.scene;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends androidx.navigationevent.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f11141a;

    public c(b bVar) {
        this.f11141a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.e(this.f11141a, ((c) obj).f11141a);
    }

    public final int hashCode() {
        return this.f11141a.hashCode();
    }

    public final String toString() {
        return "SceneInfo(scene=" + this.f11141a + ')';
    }
}
