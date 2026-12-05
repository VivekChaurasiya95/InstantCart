package in.swiggy.android.food.utils;

import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.mndutils.datamodel.LabelViewAttributes;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51076a;
    public final /* synthetic */ View b;

    public /* synthetic */ a(View view, int i2) {
        this.f51076a = i2;
        this.b = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f51076a;
        View view = this.b;
        switch (i2) {
            case 0:
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return null;
                }
                layoutParams.height = -2;
                view.setLayoutParams(layoutParams);
                return Unit.f87273a;
            case 1:
                in.swiggy.android.commonsui.model.e eVarQ = in.swiggy.android.dovoucher.di.a.q(view);
                return new LabelViewAttributes(eVarQ.f32302a, eVarQ.b, eVarQ.f32303c, eVarQ.f32304d);
            case 2:
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int i3 = iArr[0];
                if (i3 < 1) {
                    i3 = 1;
                }
                int i4 = iArr[1];
                if (i4 < 1) {
                    i4 = 1;
                }
                int width = view.getWidth();
                if (width < 1) {
                    width = 1;
                }
                int height = view.getHeight();
                return new LabelViewAttributes(i3, i4, width, height >= 1 ? height : 1);
            case 3:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                return Unit.f87273a;
            case 4:
                in.swiggy.android.commonsui.model.e eVarQ2 = in.swiggy.android.dovoucher.di.a.q(view);
                return new LabelViewAttributes(eVarQ2.f32302a, eVarQ2.b, eVarQ2.f32303c, eVarQ2.f32304d);
            default:
                int i5 = InstamartCartCroutonV2.M;
                view.performClick();
                return Unit.f87273a;
        }
    }
}
