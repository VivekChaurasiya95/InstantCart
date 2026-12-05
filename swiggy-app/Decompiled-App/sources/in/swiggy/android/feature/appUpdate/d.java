package in.swiggy.android.feature.appUpdate;

import androidx.fragment.app.FragmentActivity;
import androidx.navigation.p0;
import in.swiggy.android.tejas.network.utils.i;
import kotlin.Unit;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47733a;
    public final /* synthetic */ AppUpdateFragment b;

    public /* synthetic */ d(AppUpdateFragment appUpdateFragment, int i2) {
        this.f47733a = i2;
        this.b = appUpdateFragment;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        FragmentActivity activity;
        int i2 = this.f47733a;
        int i3 = 7;
        AppUpdateFragment appUpdateFragment = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.apputils.appUpdate.d dVar2 = (in.swiggy.android.apputils.appUpdate.d) obj;
                if (dVar2 instanceof in.swiggy.android.apputils.appUpdate.c) {
                    com.google.android.play.core.appupdate.a aVar = ((in.swiggy.android.apputils.appUpdate.c) dVar2).f30280a;
                    if (aVar.b == 2 && aVar.a(1)) {
                        appUpdateFragment.V = true;
                        in.swiggy.android.apputils.appUpdate.e eVar = (in.swiggy.android.apputils.appUpdate.e) appUpdateFragment.v1().get();
                        FragmentActivity fragmentActivityRequireActivity = appUpdateFragment.requireActivity();
                        fragmentActivityRequireActivity.getClass();
                        eVar.getClass();
                        eVar.f30284a.a().g(new com.google.firebase.crashlytics.internal.concurrency.b(new p0(i3, eVar, fragmentActivityRequireActivity), 23));
                    } else {
                        FragmentActivity activity2 = appUpdateFragment.getActivity();
                        if (activity2 != null) {
                            i.r(activity2);
                        }
                    }
                } else if ((dVar2 instanceof in.swiggy.android.apputils.appUpdate.b) && (activity = appUpdateFragment.getActivity()) != null) {
                    i.r(activity);
                }
                break;
            default:
                in.swiggy.android.apputils.appUpdate.d dVar3 = (in.swiggy.android.apputils.appUpdate.d) obj;
                if ((dVar3 instanceof in.swiggy.android.apputils.appUpdate.c) && ((in.swiggy.android.apputils.appUpdate.c) dVar3).f30280a.b == 3) {
                    appUpdateFragment.V = true;
                    in.swiggy.android.apputils.appUpdate.e eVar2 = (in.swiggy.android.apputils.appUpdate.e) appUpdateFragment.v1().get();
                    FragmentActivity fragmentActivityRequireActivity2 = appUpdateFragment.requireActivity();
                    fragmentActivityRequireActivity2.getClass();
                    eVar2.getClass();
                    eVar2.f30284a.a().g(new com.google.firebase.crashlytics.internal.concurrency.b(new p0(i3, eVar2, fragmentActivityRequireActivity2), 23));
                }
                break;
        }
        return Unit.f87273a;
    }
}
