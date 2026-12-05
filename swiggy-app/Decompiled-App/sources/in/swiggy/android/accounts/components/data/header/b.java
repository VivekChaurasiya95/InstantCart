package in.swiggy.android.accounts.components.data.header;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f29303a;

    public b(ArrayList arrayList) {
        this.f29303a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f29303a.equals(((b) obj).f29303a);
    }

    public final int hashCode() {
        return this.f29303a.hashCode();
    }

    public final String toString() {
        return com.appsflyer.internal.k.i("CombinedNameHeaderState(nameHeaderStateList=", ")", this.f29303a);
    }
}
