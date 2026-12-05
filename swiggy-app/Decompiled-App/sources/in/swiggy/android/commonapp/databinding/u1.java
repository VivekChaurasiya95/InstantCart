package in.swiggy.android.commonapp.databinding;

import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.fragments.p004dynamicwidget.DynamicWidgetDismissType;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class u1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31329a;
    public in.swiggy.android.mvvm.viewmodels.dynamicWidget.a b;

    public /* synthetic */ u1(int i2) {
        this.f31329a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SwiggyLynxWebView swiggyLynxWebViewV1;
        String name;
        switch (this.f31329a) {
            case 0:
                in.swiggy.android.mvvm.viewmodels.dynamicWidget.a aVar = this.b;
                LynxFragment lynxFragment = ((DynamicWidgetFragment) aVar.V3()).C2;
                if (lynxFragment != null && (swiggyLynxWebViewV1 = lynxFragment.v1()) != null) {
                    try {
                        swiggyLynxWebViewV1.evaluateJavascript("javascript:try{onHalfCardBackgroundTap()}catch(error){}", null);
                    } catch (Exception e2) {
                        if (in.swiggy.android.swiggylynx.ui.w.class.isAnonymousClass()) {
                            name = in.swiggy.android.swiggylynx.ui.w.class.getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        } else {
                            name = in.swiggy.android.swiggylynx.ui.w.class.getSimpleName();
                            if (name.length() > 23) {
                                name = name.substring(0, 23);
                            }
                        }
                        in.swiggy.android.commons.utils.w.l(name, e2);
                    }
                }
                if (Intrinsics.e(aVar.f58100i.b, Boolean.TRUE)) {
                    ((DynamicWidgetFragment) aVar.V3()).x1(DynamicWidgetDismissType.OUTSIDE_CLICK);
                }
                break;
            case 1:
                this.b.f4();
                break;
            case 2:
                ((DynamicWidgetFragment) this.b.V3()).x1(DynamicWidgetDismissType.CLOSE_BUTTON);
                break;
            case 3:
                in.swiggy.android.mvvm.viewmodels.dynamicWidget.a aVar2 = this.b;
                ((DynamicWidgetFragment) aVar2.V3()).Q1();
                aVar2.h4(CappingMode.CLICK);
                break;
            case 4:
                this.b.f4();
                break;
            case 5:
                ((DynamicWidgetFragment) this.b.V3()).x1(DynamicWidgetDismissType.CLOSE_BUTTON);
                break;
            case 6:
                this.b.f4();
                break;
            default:
                ((DynamicWidgetFragment) this.b.V3()).x1(DynamicWidgetDismissType.CLOSE_BUTTON);
                break;
        }
        return null;
    }
}
