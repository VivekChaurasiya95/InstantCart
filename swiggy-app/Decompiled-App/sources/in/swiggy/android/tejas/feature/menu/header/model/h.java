package in.swiggy.android.tejas.feature.menu.header.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    @NotNull
    private final List<g> tokenList;

    public h(ArrayList arrayList) {
        this.tokenList = arrayList;
    }

    public final List a() {
        return this.tokenList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.tokenList, ((h) obj).tokenList);
    }

    public final int hashCode() {
        return this.tokenList.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("TokenText(tokenList=", ")", this.tokenList);
    }
}
