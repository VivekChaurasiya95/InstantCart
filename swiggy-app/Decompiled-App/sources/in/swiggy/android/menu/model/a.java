package in.swiggy.android.menu.model;

import com.appsflyer.internal.k;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f56024a;

    public a(ArrayList arrayList) {
        this.f56024a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f56024a, ((a) obj).f56024a);
    }

    public final int hashCode() {
        ArrayList arrayList = this.f56024a;
        return (-59340343) + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        return k.i("DOFavoriteDigitalMenuDataModel(screenName=screenName, viewModels=", ")", this.f56024a);
    }
}
