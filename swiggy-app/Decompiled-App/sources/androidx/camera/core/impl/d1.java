package androidx.camera.core.impl;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1439a;
    public final Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f1440c;

    public d1(boolean z, HashSet hashSet, HashSet hashSet2) {
        this.f1439a = z;
        this.b = hashSet == null ? Collections.EMPTY_SET : new HashSet(hashSet);
        this.f1440c = hashSet2 == null ? Collections.EMPTY_SET : new HashSet(hashSet2);
    }

    public final boolean a(Class cls, boolean z) {
        if (this.b.contains(cls)) {
            return true;
        }
        return !this.f1440c.contains(cls) && this.f1439a && z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d1)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        d1 d1Var = (d1) obj;
        return this.f1439a == d1Var.f1439a && Objects.equals(this.b, d1Var.b) && Objects.equals(this.f1440c, d1Var.f1440c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f1439a), this.b, this.f1440c);
    }

    public final String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f1439a + ", forceEnabledQuirks=" + this.b + ", forceDisabledQuirks=" + this.f1440c + '}';
    }
}
