package in.swiggy.android.track.addressUpdate.usecase;

import com.appsflyer.internal.k;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f66249a;

    public d(ArrayList arrayList) {
        this.f66249a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f66249a.equals(((d) obj).f66249a);
    }

    public final int hashCode() {
        return this.f66249a.hashCode();
    }

    public final String toString() {
        return k.i("Local(addresses=", ")", this.f66249a);
    }
}
