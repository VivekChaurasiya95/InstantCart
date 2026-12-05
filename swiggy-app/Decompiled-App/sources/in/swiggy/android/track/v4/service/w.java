package in.swiggy.android.track.v4.service;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.track.databinding.f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class w implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67303a;
    public final /* synthetic */ d0 b;

    public /* synthetic */ w(d0 d0Var, int i2) {
        this.f67303a = i2;
        this.b = d0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67303a;
        d0 d0Var = this.b;
        switch (i2) {
            case 0:
                return (in.swiggy.android.track.databinding.h) d0Var.f67151c.t1();
            case 1:
                return com.airbnb.lottie.compose.a.h((IFeatureFlags) d0Var.e().get(), "dynamic_immersive_ads_height_v2", false);
            case 2:
                in.swiggy.android.cappingsdk.b bVar = d0Var.t;
                if (bVar == null) {
                    Intrinsics.l("frequencyCappingHelper");
                    throw null;
                }
                dagger.a aVar = d0Var.u;
                if (aVar == null) {
                    Intrinsics.l("periodicFrequencyCappingHelper");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                return new in.swiggy.android.mxn.feature.floatingwidget.capping.a(bVar, (in.swiggy.android.cappingsdk.periodic.b) obj);
            case 3:
                return (f0) androidx.databinding.h.d(LayoutInflater.from(d0Var.d().f10142e.getContext()), in.swiggy.android.track.k.track_tab_tooltip, null, false, null);
            case 4:
                Context context = d0Var.h().f10142e.getContext();
                context.getClass();
                View view = d0Var.h().f10142e;
                view.getClass();
                ColorDrawable colorDrawable = new ColorDrawable(0);
                PopupWindow popupWindow = new PopupWindow(context);
                popupWindow.setContentView(view);
                popupWindow.setOutsideTouchable(true);
                popupWindow.setWidth(-2);
                popupWindow.setHeight(-2);
                popupWindow.setAnimationStyle(R.style.Animation.Dialog);
                popupWindow.setBackgroundDrawable(colorDrawable);
                return popupWindow;
            default:
                ((in.swiggy.android.imCart.y) d0Var.f67158j.get()).o(new in.swiggy.android.imCart.operations.d(false));
                return Unit.f87273a;
        }
    }
}
