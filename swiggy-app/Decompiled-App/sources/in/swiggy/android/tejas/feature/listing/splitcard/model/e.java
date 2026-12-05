package in.swiggy.android.tejas.feature.listing.splitcard.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    private final List<f> tabs;

    public e(ArrayList arrayList) {
        this.tabs = arrayList;
    }

    public final List a() {
        return this.tabs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.tabs, ((e) obj).tabs);
    }

    public final int hashCode() {
        return this.tabs.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("SplitCardTabData(tabs=", ")", this.tabs);
    }
}
