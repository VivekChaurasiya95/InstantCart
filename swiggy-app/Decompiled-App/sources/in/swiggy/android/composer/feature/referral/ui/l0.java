package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38462a;
    public final /* synthetic */ SnapshotStateList b;

    public /* synthetic */ l0(SnapshotStateList snapshotStateList, int i2) {
        this.f38462a = i2;
        this.b = snapshotStateList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f38462a;
        SnapshotStateList snapshotStateList = this.b;
        switch (i2) {
            case 0:
                return snapshotStateList;
            default:
                int i3 = 0;
                if (snapshotStateList == null || !snapshotStateList.isEmpty()) {
                    Iterator it = snapshotStateList.iterator();
                    while (it.hasNext()) {
                        if (((Boolean) ((Pair) it.next()).b).booleanValue() && (i3 = i3 + 1) < 0) {
                            kotlin.collections.a0.o();
                            throw null;
                        }
                    }
                }
                return Integer.valueOf(i3);
        }
    }
}
