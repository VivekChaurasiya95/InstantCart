package in.swiggy.android.track.v4.fragment;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f66841a;
    public final /* synthetic */ TrackOrderFragmentV4 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f66842c;

    public l(View view, TrackOrderFragmentV4 trackOrderFragmentV4, j jVar) {
        this.f66841a = view;
        this.b = trackOrderFragmentV4;
        this.f66842c = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.b;
        if (trackOrderFragmentV4.getView() != null) {
            LifecycleOwner viewLifecycleOwner = trackOrderFragmentV4.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new TrackOrderFragmentV4$runAfterFirstDraw$1$1(this.f66842c, null), 3);
        }
    }
}
