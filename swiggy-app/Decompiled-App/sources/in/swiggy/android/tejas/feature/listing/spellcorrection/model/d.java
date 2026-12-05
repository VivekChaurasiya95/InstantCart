package in.swiggy.android.tejas.feature.listing.spellcorrection.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final List<c> splits;

    public d(ArrayList arrayList) {
        this.splits = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.splits, ((d) obj).splits);
    }

    public final int hashCode() {
        return this.splits.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("SpellCorrectionItem(splits=", ")", this.splits);
    }
}
