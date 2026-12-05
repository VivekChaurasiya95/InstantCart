package in.swiggy.android.perfmetrics;

import defpackage.w;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class c extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62113a;

    public c(String str) {
        this.f62113a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f62113a.equals(((c) obj).f62113a);
    }

    public final int hashCode() {
        return this.f62113a.hashCode();
    }

    public final String toString() {
        return w.D("CustomEventEnd(eventName=", this.f62113a, ")");
    }
}
