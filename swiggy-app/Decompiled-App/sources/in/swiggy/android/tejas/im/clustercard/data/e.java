package in.swiggy.android.tejas.im.clustercard.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends g {

    @NotNull
    private final in.swiggy.android.tejas.im.topPicks.c topPicksSection;

    public e(in.swiggy.android.tejas.im.topPicks.c cVar) {
        super(0);
        this.topPicksSection = cVar;
    }

    public final in.swiggy.android.tejas.im.topPicks.c a() {
        return this.topPicksSection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.topPicksSection, ((e) obj).topPicksSection);
    }

    public final int hashCode() {
        return this.topPicksSection.hashCode();
    }

    public final String toString() {
        return "StandaloneOIC(topPicksSection=" + this.topPicksSection + ")";
    }
}
