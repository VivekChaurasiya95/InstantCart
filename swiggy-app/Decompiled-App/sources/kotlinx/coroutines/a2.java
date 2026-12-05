package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes3.dex */
public final class a2 extends kotlinx.coroutines.internal.q implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f87710e;

    public a2(long j2, ContinuationImpl continuationImpl) {
        super(continuationImpl, continuationImpl.getContext());
        this.f87710e = j2;
    }

    @Override // kotlinx.coroutines.m1
    public final String Y() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.Y());
        sb.append("(timeMillis=");
        return androidx.activity.a.n(sb, this.f87710e, ')');
    }

    @Override // java.lang.Runnable
    public final void run() {
        CoroutineContext coroutineContext = this.f87707c;
        n.q(coroutineContext);
        c0 c0Var = (c0) coroutineContext.get(c0.b);
        String str = c0Var != null ? c0Var.f87723a : null;
        String strH = defpackage.w.h(this.f87710e, "Timed out waiting for ", " ms");
        if (str != null) {
            StringBuilder sbV = defpackage.w.v("Coroutine \"", str, "\" ");
            if (strH.length() > 0) {
                strH = Character.toLowerCase(strH.charAt(0)) + strH.substring(1);
            }
            sbV.append(strH);
            strH = sbV.toString();
        }
        x(new TimeoutCancellationException(strH, this));
    }
}
