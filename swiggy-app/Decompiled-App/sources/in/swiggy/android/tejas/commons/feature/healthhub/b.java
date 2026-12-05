package in.swiggy.android.tejas.commons.feature.healthhub;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final c header;

    @NotNull
    private final List<a> nutrientInfos;

    public b(c cVar, ArrayList arrayList) {
        this.header = cVar;
        this.nutrientInfos = arrayList;
    }

    public final c a() {
        return this.header;
    }

    public final List b() {
        return this.nutrientInfos;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.header, bVar.header) && Intrinsics.e(this.nutrientInfos, bVar.nutrientInfos);
    }

    public final int hashCode() {
        return this.nutrientInfos.hashCode() + (this.header.hashCode() * 31);
    }

    public final String toString() {
        return "NutrientMacro(header=" + this.header + ", nutrientInfos=" + this.nutrientInfos + ")";
    }
}
