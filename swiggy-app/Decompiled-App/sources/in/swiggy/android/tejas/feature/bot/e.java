package in.swiggy.android.tejas.feature.bot;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomePopup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends HomePopup {

    @NotNull
    private final c data;

    public e(c cVar) {
        this.data = cVar;
    }

    public final c b() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.data, ((e) obj).data);
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return "FollowUpNudgesEntityV2(data=" + this.data + ")";
    }
}
