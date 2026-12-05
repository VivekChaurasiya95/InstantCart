package in.swiggy.android.reels.view;

import androidx.recyclerview.widget.w1;
import com.google.android.exoplayer2.r;
import defpackage.b0;
import in.swiggy.android.reels.databinding.d;
import in.swiggy.dls.componentkit.reels.ReelView;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends w1 implements b0 {
    public final d u;
    public final /* synthetic */ c v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, d dVar) {
        super(dVar.f10142e);
        dVar.getClass();
        this.v = cVar;
        this.u = dVar;
    }

    @Override // defpackage.b0
    public final void a(boolean z) {
        this.u.w.setMuteIcon(z);
    }

    @Override // defpackage.b0
    public final void b(r rVar) {
        this.u.w.org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String.f80814k.setPlayer(rVar);
    }

    @Override // defpackage.b0
    public final void c() {
        ReelView reelView = this.u.w;
        reelView.isVisible = false;
        reelView.autoScrollHandler.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.b0
    public final void e() {
        ReelView reelView = this.u.w;
        reelView.isVisible = true;
        reelView.autoScrollHandler.postDelayed(reelView.n, 3000L);
    }
}
