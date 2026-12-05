package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class qc implements id {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f35480a;

    public qc(List list) {
        list.getClass();
        this.f35480a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qc) && Intrinsics.e(this.f35480a, ((qc) obj).f35480a);
    }

    public final int hashCode() {
        return this.f35480a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("DialHelp(phoneNumbers=", ")", this.f35480a);
    }
}
