package in.swiggy.android.widget.entity.masthead.compose;

import androidx.compose.runtime.c0;
import com.google.android.exoplayer2.r;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71357a;
    public final /* synthetic */ r b;

    public /* synthetic */ n(r rVar, int i2) {
        this.f71357a = i2;
        this.b = rVar;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        int i2 = this.f71357a;
        r rVar = this.b;
        switch (i2) {
            case 0:
                if (rVar != null) {
                    rVar.release();
                }
                break;
            default:
                if (rVar != null) {
                    rVar.release();
                }
                break;
        }
    }
}
