package in.swiggy.android.feature.address.dormantNudges;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof e);
    }

    public final int hashCode() {
        return Integer.hashCode(2) + l.b(4, l.b(1, l.b(1, Boolean.hashCode(true) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "DormantNudgeCappingConfig(enabled=true, dailyNudgeLimit=1, dailyAddressLevelLimit=1, weeklyNudgeLimit=4, weeklyAddressLevelLimit=2)";
    }
}
