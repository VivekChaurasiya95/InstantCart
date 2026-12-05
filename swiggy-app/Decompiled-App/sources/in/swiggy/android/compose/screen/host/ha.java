package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f35013a;

    public ha() {
        List listJ = kotlin.collections.a0.j(Float.valueOf(0.25f), Float.valueOf(0.75f));
        listJ.getClass();
        this.f35013a = listJ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ha) && Intrinsics.e(this.f35013a, ((ha) obj).f35013a);
    }

    public final int hashCode() {
        return this.f35013a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("MenuComposeLocalSearchConfig(rankingGroupsDividers=", ")", this.f35013a);
    }
}
