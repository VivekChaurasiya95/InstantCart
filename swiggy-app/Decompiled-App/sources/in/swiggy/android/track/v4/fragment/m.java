package in.swiggy.android.track.v4.fragment;

import android.content.Intent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.n;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.v4.navigation.i1;
import in.swiggy.android.track.v4.navigation.p0;
import in.swiggy.android.track.v4.viewmodels.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66843a;
    public final /* synthetic */ TrackQuickActionHalfCardFragment b;

    public /* synthetic */ m(TrackQuickActionHalfCardFragment trackQuickActionHalfCardFragment, int i2) {
        this.f66843a = i2;
        this.b = trackQuickActionHalfCardFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f66843a;
        TrackQuickActionHalfCardFragment trackQuickActionHalfCardFragment = this.b;
        switch (i2) {
            case 0:
                p0 p0Var = (p0) obj;
                int i3 = TrackQuickActionHalfCardFragment.f2;
                p0Var.getClass();
                if (p0Var instanceof i1) {
                    in.swiggy.android.track.v4.deeplink.impl.f fVar = trackQuickActionHalfCardFragment.d2;
                    if (fVar == null) {
                        Intrinsics.l("trackDeeplinkNavigator");
                        throw null;
                    }
                    i1 i1Var = (i1) p0Var;
                    fVar.a(i1Var.f66874a, i1Var.b, i1Var.f66875c);
                }
                return Unit.f87273a;
            case 1:
                p0 p0Var2 = (p0) obj;
                int i4 = TrackQuickActionHalfCardFragment.f2;
                p0Var2.getClass();
                if (p0Var2 instanceof in.swiggy.android.track.v4.navigation.d) {
                    ((r) trackQuickActionHalfCardFragment.E1()).f67618l.setValue(Boolean.valueOf(((in.swiggy.android.track.v4.navigation.d) p0Var2).f66858a));
                    trackQuickActionHalfCardFragment.setCancelable(false);
                } else if (p0Var2 instanceof in.swiggy.android.track.v4.navigation.e) {
                    ((r) trackQuickActionHalfCardFragment.E1()).f67618l.setValue(Boolean.FALSE);
                    in.swiggy.android.track.v4.service.d dVar = trackQuickActionHalfCardFragment.b2;
                    if (dVar == null) {
                        Intrinsics.l("trackActivityService");
                        throw null;
                    }
                    String str = ((in.swiggy.android.track.v4.navigation.e) p0Var2).f66861a;
                    in.swiggy.android.navigation.a aVar = dVar.b;
                    TrackOrderActivity trackOrderActivity = dVar.f67141a;
                    aVar.getClass();
                    trackOrderActivity.getClass();
                    LynxData lynxData = new LynxData(androidx.camera.camera2.internal.l.o(aVar.f60181a.n, str), false, 0, null, null, null, false, null, 254, null);
                    int requestCode = lynxData.getRequestCode();
                    Intent intent = new Intent(trackOrderActivity, (Class<?>) LynxActivity.class);
                    intent.putExtras(new n(lynxData, false, null, null, null, null, null, 126).b());
                    if (requestCode == -9) {
                        trackOrderActivity.startActivity(intent, null);
                    } else {
                        trackOrderActivity.startActivityForResult(intent, requestCode, null);
                    }
                    trackQuickActionHalfCardFragment.setCancelable(true);
                    trackQuickActionHalfCardFragment.dismiss();
                } else if (p0Var2 instanceof in.swiggy.android.track.v4.navigation.c) {
                    trackQuickActionHalfCardFragment.setCancelable(true);
                    ((r) trackQuickActionHalfCardFragment.E1()).f67618l.setValue(Boolean.FALSE);
                    in.swiggy.dls.componentkit.snackbar.helpers.e eVar = trackQuickActionHalfCardFragment.e2;
                    if (eVar != null) {
                        eVar.b();
                    }
                    String str2 = ((in.swiggy.android.track.v4.navigation.c) p0Var2).f66855a;
                    in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(str2, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 2750L, false, new in.swiggy.android.dls.a(str2, "close"), 86);
                    CoordinatorLayout coordinatorLayout = ((in.swiggy.android.track.databinding.i) trackQuickActionHalfCardFragment.D1()).w;
                    coordinatorLayout.getClass();
                    in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(coordinatorLayout, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
                    trackQuickActionHalfCardFragment.e2 = eVarE;
                    eVarE.c();
                }
                return Unit.f87273a;
            default:
                int i5 = TrackQuickActionHalfCardFragment.f2;
                if (((Boolean) obj).booleanValue()) {
                    trackQuickActionHalfCardFragment.dismiss();
                }
                return Unit.f87273a;
        }
    }
}
