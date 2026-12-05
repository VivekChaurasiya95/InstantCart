package in.swiggy.android.dash.tracking.map;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import in.swiggy.android.commonsui.ui.j;
import in.swiggy.android.dash.tracking.bottomsheet.CalloutBottomSheetFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements com.google.android.gms.maps.b, com.google.android.gms.maps.c, com.google.android.gms.maps.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MapViewModel f41323a;

    public /* synthetic */ d(MapViewModel mapViewModel) {
        this.f41323a = mapViewModel;
    }

    @Override // com.google.android.gms.maps.c
    public void a() {
        this.f41323a.t.onNext(f.f41325a);
    }

    @Override // com.google.android.gms.maps.b
    public void c() {
        MapViewModel mapViewModel = this.f41323a;
        mapViewModel.f41305k.f(true);
        com.google.android.gms.maps.g gVar = mapViewModel.f41301g;
        if (gVar != null) {
            gVar.l(null);
        }
    }

    @Override // com.google.android.gms.maps.f
    public boolean f(com.google.android.gms.maps.model.e eVar) {
        FragmentActivity activity;
        MapViewModel mapViewModel = this.f41323a;
        if (mapViewModel.s.contains(eVar)) {
            Object objB = eVar.b();
            String str = objB instanceof String ? (String) objB : null;
            if (((Intrinsics.e(str, "BATCHING_NO_RUSH") || Intrinsics.e(str, "BATCHING_ON_DEMAND")) ? in.swiggy.android.dash.b.f40762a : null) != null && (activity = mapViewModel.f41297c.f41308a.getActivity()) != null) {
                q1 q1VarBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
                q1VarBeginTransaction.getClass();
                if (activity.getSupportFragmentManager().findFragmentByTag("CalloutBottomSheet") == null) {
                    CalloutBottomSheetFragment calloutBottomSheetFragment = new CalloutBottomSheetFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("arg_callout_type", str);
                    calloutBottomSheetFragment.setArguments(bundle);
                    q1VarBeginTransaction.g(j.container, calloutBottomSheetFragment, "CalloutBottomSheet", 1);
                    q1VarBeginTransaction.d("CalloutBottomSheet");
                } else {
                    activity.getSupportFragmentManager().popBackStack("CalloutBottomSheet", 0);
                }
                ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
            }
        }
        return false;
    }
}
