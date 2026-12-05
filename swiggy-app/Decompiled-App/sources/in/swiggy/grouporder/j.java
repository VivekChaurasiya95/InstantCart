package in.swiggy.grouporder;

import com.google.android.exoplayer2.m1;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f84512a;

    public j(k kVar) {
        this.f84512a = kVar;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerStateChanged(boolean z, int i2) {
        if (i2 == 3) {
            q0 q0Var = this.f84512a.G;
            Boolean bool = Boolean.FALSE;
            q0Var.getClass();
            q0Var.l(null, bool);
        }
    }
}
