package in.swiggy.android.dash.tracking;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.maps.MapView;
import in.swiggy.android.dash.fragment.MapDataBindingFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/dash/tracking/ExpandedMapFragment;", "Lin/swiggy/android/dash/fragment/MapDataBindingFragment;", "Lin/swiggy/android/dash/databinding/l;", "Lin/swiggy/android/dash/tracking/f;", "Lin/swiggy/android/dash/fragment/behavior/b;", "", "<init>", "()V", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExpandedMapFragment extends MapDataBindingFragment<in.swiggy.android.dash.databinding.l, f> implements in.swiggy.android.dash.fragment.behavior.b {
    public int Q;
    public final int R = in.swiggy.android.commonsui.ui.f.white100;
    public f S;
    public io.reactivex.disposables.a T;

    @Override // in.swiggy.android.dash.fragment.behavior.b
    /* JADX INFO: renamed from: U0, reason: from getter */
    public final int getQ() {
        return this.Q;
    }

    @Override // in.swiggy.android.dash.fragment.behavior.b
    public final void W0(int i2) {
        this.Q = i2;
    }

    @Override // in.swiggy.android.dash.fragment.behavior.b
    /* JADX INFO: renamed from: i1, reason: from getter */
    public final int getR() {
        return this.R;
    }

    @Override // dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        super.onAttach(context);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        y1().x = System.currentTimeMillis();
        return viewOnCreateView;
    }

    @Override // in.swiggy.android.dash.fragment.MapDataBindingFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        io.reactivex.disposables.a aVar = this.T;
        if (aVar != null) {
            aVar.e();
        } else {
            Intrinsics.l("subscriptions");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        super.onDetach();
    }

    @Override // in.swiggy.android.dash.fragment.MapDataBindingFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        y1().l();
    }

    @Override // in.swiggy.android.dash.fragment.MapDataBindingFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        y1().m();
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final int u1() {
        return in.swiggy.android.dash.i.fragment_expanded_map;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final Object v1() {
        return y1();
    }

    @Override // in.swiggy.android.dash.fragment.MapDataBindingFragment
    public final MapView w1() {
        MapView mapView = ((in.swiggy.android.dash.databinding.l) t1()).y;
        mapView.getClass();
        return mapView;
    }

    @Override // in.swiggy.android.dash.fragment.MapDataBindingFragment
    public final void x1(com.google.android.gms.maps.g gVar) {
        f fVarY1 = y1();
        fVarY1.C.j(gVar);
        fVarY1.K = true;
        fVarY1.o();
    }

    public final f y1() {
        f fVar = this.S;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("vm");
        throw null;
    }
}
