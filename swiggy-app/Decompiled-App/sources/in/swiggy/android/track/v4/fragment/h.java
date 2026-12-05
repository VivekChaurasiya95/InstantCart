package in.swiggy.android.track.v4.fragment;

import android.view.View;
import android.view.ViewStub;
import androidx.databinding.z;
import in.swiggy.android.mxn.databinding.t1;
import in.swiggy.android.track.databinding.g0;
import in.swiggy.android.track.databinding.h0;
import in.swiggy.android.track.v4.viewmodels.p;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class h implements ViewStub.OnInflateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66836a;
    public final /* synthetic */ in.swiggy.android.track.databinding.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TrackOrderFragmentV4 f66837c;

    public /* synthetic */ h(TrackOrderFragmentV4 trackOrderFragmentV4, in.swiggy.android.track.databinding.h hVar) {
        this.f66836a = 0;
        this.f66837c = trackOrderFragmentV4;
        this.b = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        int i2 = this.f66836a;
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.f66837c;
        in.swiggy.android.track.databinding.h hVar = this.b;
        switch (i2) {
            case 0:
                int i3 = TrackOrderFragmentV4.i2;
                org.slf4j.helpers.g.E(trackOrderFragmentV4, (z) hVar.w.b, (in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.b) trackOrderFragmentV4.u1(), trackOrderFragmentV4.B1());
                break;
            case 1:
                int i4 = TrackOrderFragmentV4.i2;
                z zVar = (z) hVar.M.b;
                in.swiggy.android.crosspollination.databinding.c cVar = zVar instanceof in.swiggy.android.crosspollination.databinding.c ? (in.swiggy.android.crosspollination.databinding.c) zVar : null;
                if (cVar != null) {
                    cVar.J(trackOrderFragmentV4);
                    cVar.Z((p) trackOrderFragmentV4.u1());
                }
                break;
            case 2:
                int i5 = TrackOrderFragmentV4.i2;
                z zVar2 = (z) hVar.C.b;
                t1 t1Var = zVar2 instanceof t1 ? (t1) zVar2 : null;
                if (t1Var != null) {
                    t1Var.J(trackOrderFragmentV4);
                    t1Var.Z((p) trackOrderFragmentV4.u1());
                }
                break;
            case 3:
                int i6 = TrackOrderFragmentV4.i2;
                z zVar3 = (z) hVar.A.b;
                h0 h0Var = zVar3 instanceof h0 ? (h0) zVar3 : null;
                if (h0Var != null) {
                    h0Var.Z((p) trackOrderFragmentV4.u1());
                }
                break;
            default:
                int i7 = TrackOrderFragmentV4.i2;
                z zVar4 = (z) hVar.x.b;
                g0 g0Var = zVar4 instanceof g0 ? (g0) zVar4 : null;
                if (g0Var != null) {
                    g0Var.J(trackOrderFragmentV4.getViewLifecycleOwner());
                    g0Var.Z(((p) trackOrderFragmentV4.u1()).X3());
                }
                break;
        }
    }

    public /* synthetic */ h(in.swiggy.android.track.databinding.h hVar, TrackOrderFragmentV4 trackOrderFragmentV4, int i2) {
        this.f66836a = i2;
        this.b = hVar;
        this.f66837c = trackOrderFragmentV4;
    }
}
