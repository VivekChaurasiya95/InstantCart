package in.swiggy.android.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.q1;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.feature.appUpdate.AppUpdateFragment;
import in.swiggy.android.feature.appUpdate.data.AppUpdateCtaType;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29848a;
    public final /* synthetic */ DaggerAppCompatActivity b;

    public /* synthetic */ j(DaggerAppCompatActivity daggerAppCompatActivity, int i2) {
        this.f29848a = i2;
        this.b = daggerAppCompatActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f29848a;
        DaggerAppCompatActivity daggerAppCompatActivity = this.b;
        switch (i2) {
            case 0:
                ForceUpdateActivity forceUpdateActivity = (ForceUpdateActivity) daggerAppCompatActivity;
                in.swiggy.android.mvvm.viewmodels.forceupdate.c cVar = (in.swiggy.android.mvvm.viewmodels.forceupdate.c) obj;
                String str = ForceUpdateActivity.x;
                in.swiggy.android.commons.utils.w.e("Perfkit", "AppUpdateEvent: " + cVar);
                int i3 = 0;
                if (!(cVar instanceof in.swiggy.android.mvvm.viewmodels.forceupdate.b)) {
                    if (!(cVar instanceof in.swiggy.android.mvvm.viewmodels.forceupdate.a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    try {
                        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                        executorServiceNewSingleThreadExecutor.submit(new k(forceUpdateActivity, i3));
                        executorServiceNewSingleThreadExecutor.shutdown();
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("ForceUpdateActivity", e2);
                        RelativeLayout relativeLayout = forceUpdateActivity.u;
                        if (relativeLayout != null) {
                            androidx.work.impl.utils.a.f(relativeLayout, false);
                        }
                    }
                    break;
                } else {
                    forceUpdateActivity.o = ((in.swiggy.android.mvvm.viewmodels.forceupdate.b) cVar).f58119a;
                    if (forceUpdateActivity.w) {
                        View viewFindViewById = forceUpdateActivity.findViewById(in.swiggy.android.commonapp.h.force_update_full_screen_fragment_container);
                        viewFindViewById.getClass();
                        androidx.work.impl.utils.a.q(viewFindViewById, false);
                        AppUpdateCtaType appUpdateCtaType = AppUpdateCtaType.IN_APP_UPDATE;
                        appUpdateCtaType.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("is_optional_app_update", false);
                        bundle.putString("app_update_cta_type", appUpdateCtaType.name());
                        bundle.putString("app_update_screen_name", "force_update");
                        AppUpdateFragment appUpdateFragment = new AppUpdateFragment();
                        appUpdateFragment.setArguments(bundle);
                        q1 q1VarBeginTransaction = forceUpdateActivity.getSupportFragmentManager().beginTransaction();
                        q1VarBeginTransaction.g(in.swiggy.android.commonapp.h.force_update_full_screen_fragment_container, appUpdateFragment, "AppUpdateFragment", 1);
                        ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
                    }
                    RelativeLayout relativeLayout2 = forceUpdateActivity.u;
                    if (relativeLayout2 != null) {
                        androidx.work.impl.utils.a.f(relativeLayout2, false);
                    }
                }
                return Unit.f87273a;
            default:
                ((Boolean) obj).getClass();
                int i4 = HomeActivity.r2;
                ((HomeActivity) daggerAppCompatActivity).S1(null);
                return Unit.f87273a;
        }
    }
}
