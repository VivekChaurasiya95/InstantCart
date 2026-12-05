package in.swiggy.android.nudgeFramework;

import com.appsflyer.internal.k;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f60507a;

    public b(ArrayList arrayList) {
        this.f60507a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f60507a.equals(((b) obj).f60507a);
    }

    public final int hashCode() {
        return this.f60507a.hashCode();
    }

    public final String toString() {
        return k.i("NudgeList(list=", ")", this.f60507a);
    }
}
