package in.swiggy.koordinates.compass.core.dataModels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Exception f84858a;

    public c(Exception exc) {
        this.f84858a = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f84858a, ((c) obj).f84858a);
    }

    public final int hashCode() {
        Exception exc = this.f84858a;
        if (exc == null) {
            return 0;
        }
        return exc.hashCode();
    }

    public final String toString() {
        return "Error(exception=" + this.f84858a + ')';
    }
}
