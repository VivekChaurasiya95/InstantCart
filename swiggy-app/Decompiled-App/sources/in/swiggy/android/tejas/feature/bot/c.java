package in.swiggy.android.tejas.feature.bot;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.home.model.AutoscrollType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final AutoscrollType autoscrollType;

    @NotNull
    private final String id;

    @NotNull
    private final List<f> nudges;
    private final int rows;

    public c(AutoscrollType autoscrollType, int i2, ArrayList arrayList, String str) {
        autoscrollType.getClass();
        str.getClass();
        this.autoscrollType = autoscrollType;
        this.rows = i2;
        this.nudges = arrayList;
        this.id = str;
    }

    public final List a() {
        return this.nudges;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.autoscrollType == cVar.autoscrollType && this.rows == cVar.rows && Intrinsics.e(this.nudges, cVar.nudges) && Intrinsics.e(this.id, cVar.id);
    }

    public final int hashCode() {
        return this.id.hashCode() + l.d(l.b(this.rows, this.autoscrollType.hashCode() * 31, 31), 31, this.nudges);
    }

    public final String toString() {
        return "FollowUpNudges(autoscrollType=" + this.autoscrollType + ", rows=" + this.rows + ", nudges=" + this.nudges + ", id=" + this.id + ")";
    }
}
