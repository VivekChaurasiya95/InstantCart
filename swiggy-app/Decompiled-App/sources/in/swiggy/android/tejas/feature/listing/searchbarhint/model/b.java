package in.swiggy.android.tejas.feature.listing.searchbarhint.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final List<a> data;
    private final String hintPreText;

    public b(String str, List list) {
        list.getClass();
        this.hintPreText = str;
        this.data = list;
    }

    public final List a() {
        return this.data;
    }

    public final String b() {
        return this.hintPreText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.hintPreText, bVar.hintPreText) && Intrinsics.e(this.data, bVar.data);
    }

    public final int hashCode() {
        String str = this.hintPreText;
        return this.data.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("SearchBarHintData(hintPreText=", this.hintPreText, ", data=", this.data, ")");
    }
}
