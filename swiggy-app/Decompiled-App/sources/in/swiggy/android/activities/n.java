package in.swiggy.android.activities;

import android.content.Context;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import in.swiggy.android.commonapp.databinding.a5;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29858a;
    public final /* synthetic */ HomeActivity b;

    public /* synthetic */ n(HomeActivity homeActivity, int i2) {
        this.f29858a = i2;
        this.b = homeActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f29858a;
        HomeActivity homeActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = HomeActivity.r2;
                in.swiggy.android.commonsui.rv.c cVarD = homeActivity.D();
                if (cVarD != null) {
                    View view = ((in.swiggy.android.commonapp.databinding.f) homeActivity.C0()).f10142e;
                    view.getClass();
                    ViewGroup viewGroup = (ViewGroup) view;
                    dagger.a aVar = homeActivity.y1;
                    if (aVar == null) {
                        Intrinsics.l("swiggyPreFetchViewProvidersV2");
                        throw null;
                    }
                    int iIntValue = ((Number) ((in.swiggy.android.mvvm.o) ((in.swiggy.android.mvvm.g) aVar.get())).G.getF87262a()).intValue();
                    BusinessLine businessLine = BusinessLine.Food;
                    com.moengage.pushamp.internal.e eVar = new com.moengage.pushamp.internal.e(22);
                    in.swiggy.android.commonsui.rv.g gVar = cVarD.f32344a;
                    gVar.getClass();
                    Context context = viewGroup.getContext();
                    context.getClass();
                    ((in.swiggy.android.commonsui.inflater.c) gVar.d(context, businessLine).f87263a).a(iIntValue, viewGroup, new in.swiggy.android.commonsui.rv.f(gVar, iIntValue, eVar));
                    return;
                }
                return;
            case 1:
                int i4 = HomeActivity.r2;
                boolean zCanDrawOverlays = Settings.canDrawOverlays(homeActivity);
                in.swiggy.android.mvvm.home.viewmodel.w wVarV1 = homeActivity.v1();
                Context applicationContext = homeActivity.getApplicationContext();
                applicationContext.getClass();
                wVarV1.k4(applicationContext, zCanDrawOverlays);
                return;
            case 2:
                int i5 = HomeActivity.r2;
                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) homeActivity.f1().get())).a())) {
                    return;
                }
                androidx.compose.runtime.internal.b bVar = homeActivity.w1().p0;
                bVar.getClass();
                if (!bVar.m()) {
                    bVar.o(new r(homeActivity, bVar));
                    return;
                } else {
                    androidx.databinding.z zVar = (androidx.databinding.z) bVar.b;
                    homeActivity.J1(zVar instanceof a5 ? (a5) zVar : null);
                    return;
                }
            case 3:
                int i6 = HomeActivity.r2;
                ObservableBoolean observableBoolean = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).T4().X3().T;
                d0 d0Var = new d0(observableBoolean, homeActivity);
                observableBoolean.z(d0Var);
                homeActivity.z = d0Var;
                return;
            default:
                int i7 = HomeActivity.r2;
                Lifecycle lifecycle = homeActivity.getLifecycle();
                dagger.a aVar2 = homeActivity.X;
                if (aVar2 == null) {
                    Intrinsics.l("overlayUseCase");
                    throw null;
                }
                Object obj = aVar2.get();
                obj.getClass();
                lifecycle.addObserver((LifecycleObserver) obj);
                ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).u = new o(homeActivity, 1);
                ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).v = new o(homeActivity, 2);
                homeActivity.v1().R5();
                homeActivity.v1().Q5();
                return;
        }
    }
}
