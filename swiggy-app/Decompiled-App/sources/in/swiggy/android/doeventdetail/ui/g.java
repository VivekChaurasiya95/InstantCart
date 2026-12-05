package in.swiggy.android.doeventdetail.ui;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.m;
import androidx.databinding.n;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EventsDetailFragment f47053a;

    public g(EventsDetailFragment eventsDetailFragment) {
        this.f47053a = eventsDetailFragment;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        ObservableBoolean observableBoolean = nVar instanceof ObservableBoolean ? (ObservableBoolean) nVar : null;
        boolean z = observableBoolean != null ? observableBoolean.b : false;
        EventsDetailFragment eventsDetailFragment = this.f47053a;
        if (z) {
            eventsDetailFragment.B1(true);
        } else {
            if (eventsDetailFragment.c1) {
                eventsDetailFragment.B1(false);
                return;
            }
            LifecycleOwner viewLifecycleOwner = eventsDetailFragment.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new EventsDetailFragment$onViewCreated$3$onPropertyChanged$1(eventsDetailFragment, null), 3);
        }
    }
}
