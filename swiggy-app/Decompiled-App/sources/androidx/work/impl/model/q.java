package androidx.work.impl.model;

import androidx.work.WorkInfo$State;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12641a;
    public WorkInfo$State b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f12641a, qVar.f12641a) && this.b == qVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f12641a.hashCode() * 31);
    }

    public final String toString() {
        return "IdAndState(id=" + this.f12641a + ", state=" + this.b + ')';
    }
}
