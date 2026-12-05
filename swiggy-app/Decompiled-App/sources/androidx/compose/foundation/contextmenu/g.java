package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.y1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SnapshotStateList f2991a = new SnapshotStateList();

    public static void b(g gVar, Function2 function2, androidx.compose.runtime.internal.f fVar, Function0 function0, int i2) {
        if ((i2 & 8) != 0) {
            fVar = null;
        }
        gVar.f2991a.add(new androidx.compose.runtime.internal.f(new e(function2, gVar, fVar, function0), true, -1789283891));
    }

    public final void a(d dVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-798501095);
        int i3 = (i0Var.g(dVar) ? 4 : 2) | i2 | (i0Var.g(this) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            SnapshotStateList snapshotStateList = this.f2991a;
            int size = snapshotStateList.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((kotlin.jvm.functions.c) snapshotStateList.get(i4)).invoke(dVar, i0Var, Integer.valueOf(i3 & 14));
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(this, dVar, i2, 0);
        }
    }
}
