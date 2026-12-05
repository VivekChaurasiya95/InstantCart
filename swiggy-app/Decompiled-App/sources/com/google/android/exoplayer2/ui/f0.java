package com.google.android.exoplayer2.ui;

import android.view.View;
import in.swiggy.android.bottombar.DynamicBottomBar;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.dls.im.componentkit.stackedWidget.ThemedImageWithTextBelowTabStrip;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19403a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19404c;

    public /* synthetic */ f0(Object obj, int i2, int i3) {
        this.f19403a = i3;
        this.f19404c = obj;
        this.b = i2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        in.swiggy.android.bottombar.k kVar;
        int i2 = this.f19403a;
        int i3 = this.b;
        Object obj = this.f19404c;
        switch (i2) {
            case 0:
                g0 g0Var = (g0) obj;
                o0 o0Var = (o0) g0Var.f19410h;
                if (i3 != g0Var.f19407e) {
                    o0Var.setPlaybackSpeed(((float[]) g0Var.f19409g)[i3]);
                }
                o0Var.e1.dismiss();
                break;
            case 1:
                DynamicBottomBar dynamicBottomBar = (DynamicBottomBar) obj;
                int i4 = DynamicBottomBar.f30774h;
                in.swiggy.android.widget.grid.meals.view.di.a.C(dynamicBottomBar, Haptic.Neutral);
                in.swiggy.android.bottombar.e eVar = dynamicBottomBar.f30775a;
                if (eVar == null || (kVar = eVar.f30801d) == null) {
                    dynamicBottomBar.d(i3, false);
                } else {
                    kVar.d(i3, new androidx.compose.foundation.lazy.b0(dynamicBottomBar, i3, 5));
                }
                break;
            case 2:
                ((in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.b) ((g0) obj).f19410h).invoke(Integer.valueOf(i3));
                break;
            default:
                ThemedImageWithTextBelowTabStrip themedImageWithTextBelowTabStrip = (ThemedImageWithTextBelowTabStrip) obj;
                float f2 = ThemedImageWithTextBelowTabStrip.w;
                themedImageWithTextBelowTabStrip.performHapticFeedback(4);
                if (i3 != themedImageWithTextBelowTabStrip.r) {
                    themedImageWithTextBelowTabStrip.r = i3;
                    themedImageWithTextBelowTabStrip.a(true);
                    in.swiggy.dls.im.componentkit.stackedWidget.m mVar = themedImageWithTextBelowTabStrip.q;
                    if (mVar != null) {
                        mVar.b.invoke(Integer.valueOf(i3));
                    }
                } else {
                    in.swiggy.dls.im.componentkit.stackedWidget.m mVar2 = themedImageWithTextBelowTabStrip.q;
                    if (mVar2 != null) {
                        mVar2.b.invoke(Integer.valueOf(i3));
                    }
                    themedImageWithTextBelowTabStrip.e(i3, 0, true);
                }
                break;
        }
    }
}
