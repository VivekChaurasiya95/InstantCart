package in.swiggy.android.compose.instamart.print.viewmodel;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f33667a;

    public c(ArrayList arrayList) {
        this.f33667a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f33667a.equals(((c) obj).f33667a);
    }

    public final int hashCode() {
        return this.f33667a.hashCode();
    }

    public final String toString() {
        return com.appsflyer.internal.k.i("Options(options=", ")", this.f33667a);
    }
}
