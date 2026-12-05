package in.swiggy.android.instamartcommons.imReels.adapter;

import android.view.View;
import androidx.recyclerview.widget.w1;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import in.swiggy.android.instamartcommons.imReels.view.ImReelItemView;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends w1 {
    public final in.swiggy.android.instamartcommons.databinding.f u;
    public final /* synthetic */ c v;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(c cVar, in.swiggy.android.instamartcommons.databinding.f fVar) {
        fVar.getClass();
        this.v = cVar;
        View view = fVar.f10142e;
        super(view);
        this.u = fVar;
        view.getClass();
        ((ImReelItemView) view).setNavigationBarSpacing(cVar.f55125e);
    }

    public final void Q(r rVar) {
        View view = this.u.f10142e;
        view.getClass();
        ((StyledPlayerView) ((ImReelItemView) view).f55241a.f32421d).setPlayer(rVar);
    }
}
