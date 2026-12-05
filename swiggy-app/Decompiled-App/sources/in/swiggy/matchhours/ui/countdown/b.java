package in.swiggy.matchhours.ui.countdown;

import com.wibmo.threeds2.sdk.ui.g;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.time.f;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DlsTextView f85297a;
    public final in.swiggy.matchhours.ui.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f85298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u1 f85299d;

    public b(DlsTextView dlsTextView, in.swiggy.matchhours.ui.a aVar) {
        this.f85297a = dlsTextView;
        this.b = aVar;
    }

    public final void a(a aVar) {
        g gVar = this.f85298c;
        if (gVar != null) {
            gVar.cancel();
        }
        u1 u1Var = this.f85299d;
        if (u1Var != null) {
            u1Var.e(null);
        }
        long jP = in.swiggy.android.dovoucher.di.a.p(aVar.f85296a);
        f.b.getClass();
        if (f.c(jP, 0L) <= 0) {
            return;
        }
        String strJ = in.swiggy.android.dovoucher.di.a.j(f.e(jP));
        DlsTextView dlsTextView = this.f85297a;
        dlsTextView.setText(strJ);
        this.f85298c = new g(this, f.e(jP), 5);
        this.f85299d = n.w(in.swiggy.android.widget.griddishfirst.view.di.a.E(dlsTextView), null, null, new OfferCountdownHandler$startCountdown$2(this, null), 3);
    }

    public final void b() {
        g gVar = this.f85298c;
        if (gVar != null) {
            gVar.cancel();
        }
        u1 u1Var = this.f85299d;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }
}
