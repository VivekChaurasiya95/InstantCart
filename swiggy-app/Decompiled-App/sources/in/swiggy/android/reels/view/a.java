package in.swiggy.android.reels.view;

import androidx.recyclerview.widget.w1;
import com.google.android.exoplayer2.r;
import defpackage.b0;
import in.swiggy.dls.componentkit.reels.v2.FoodReelView;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends w1 implements b0 {
    public final in.swiggy.android.reels.databinding.c u;
    public final /* synthetic */ c v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, in.swiggy.android.reels.databinding.c cVar2) {
        super(cVar2.f10142e);
        cVar2.getClass();
        this.v = cVar;
        this.u = cVar2;
    }

    @Override // defpackage.b0
    public final void a(boolean z) {
        this.u.w.setMuteIcon(z);
    }

    @Override // defpackage.b0
    public final void b(r rVar) {
        this.u.w.org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String.f80669l.setPlayer(rVar);
    }

    @Override // defpackage.b0
    public final void c() {
        this.u.w.autoScrollHandler.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.b0
    public final void e() {
        FoodReelView foodReelView = this.u.w;
        foodReelView.autoScrollHandler.postDelayed(foodReelView.f81701e, 3000L);
    }
}
