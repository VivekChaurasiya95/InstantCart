package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.selection.p0;
import androidx.compose.ui.text.a1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements CancellationSignal.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4807a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i2) {
        this.f4807a = i2;
        this.b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        int i2 = this.f4807a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                p0 p0Var = (p0) obj;
                if (p0Var != null) {
                    i1 i1Var = p0Var.f5195d;
                    if (i1Var != null) {
                        i1Var.e(a1.b);
                    }
                    i1 i1Var2 = p0Var.f5195d;
                    if (i1Var2 != null) {
                        i1Var2.f(a1.b);
                    }
                }
                break;
            default:
                ((u1) obj).e(null);
                break;
        }
    }
}
