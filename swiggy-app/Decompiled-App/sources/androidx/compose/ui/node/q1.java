package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.snapshots.v f7864a;
    public final Function1 b = OwnerSnapshotObserver$onCommitAffectingLookaheadMeasure$1.b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f7865c = OwnerSnapshotObserver$onCommitAffectingMeasure$1.b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f7866d = OwnerSnapshotObserver$onCommitAffectingSemantics$1.b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f7867e = OwnerSnapshotObserver$onCommitAffectingLayout$1.b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f7868f = OwnerSnapshotObserver$onCommitAffectingLayoutModifier$1.b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f7869g = OwnerSnapshotObserver$onCommitAffectingLayoutModifierInLookahead$1.b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f7870h = OwnerSnapshotObserver$onCommitAffectingLookahead$1.b;

    public q1(Function1 function1) {
        this.f7864a = new androidx.compose.runtime.snapshots.v(function1);
    }

    public final void a() {
        androidx.compose.runtime.snapshots.v vVar = this.f7864a;
        OwnerSnapshotObserver$clearInvalidObservations$1 ownerSnapshotObserver$clearInvalidObservations$1 = OwnerSnapshotObserver$clearInvalidObservations$1.b;
        synchronized (vVar.f6783g) {
            try {
                androidx.compose.runtime.collection.c cVar = vVar.f6782f;
                int i2 = cVar.f6311c;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    Object[] objArr = cVar.f6310a;
                    if (i3 < i2) {
                        androidx.compose.runtime.snapshots.u uVar = (androidx.compose.runtime.snapshots.u) objArr[i3];
                        uVar.d(ownerSnapshotObserver$clearInvalidObservations$1);
                        if (!uVar.f6770f.j()) {
                            i4++;
                        } else if (i4 > 0) {
                            Object[] objArr2 = cVar.f6310a;
                            objArr2[i3 - i4] = objArr2[i3];
                        }
                        i3++;
                    } else {
                        int i5 = i2 - i4;
                        Arrays.fill(objArr, i5, i2, (Object) null);
                        cVar.f6311c = i5;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
