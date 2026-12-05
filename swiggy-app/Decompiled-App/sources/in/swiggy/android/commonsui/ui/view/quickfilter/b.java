package in.swiggy.android.commonsui.ui.view.quickfilter;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.PopupWindow;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.discovery.views.EventsDropDownFilter;
import in.swiggy.android.fragmentservices.impl.l;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.dls.componentkit.restaurantcard.RestaurantCardItem;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantListItem;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32534a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f32534a = i2;
        this.b = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        View view;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        int i2 = this.f32534a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                QuickFilterChip quickFilterChip = (QuickFilterChip) obj;
                int i3 = QuickFilterChip.f32529e;
                quickFilterChip.measure(0, 0);
                QuickFilterChip.l(quickFilterChip, quickFilterChip, quickFilterChip.getMeasuredWidth());
                break;
            case 1:
                EventsDropDownFilter eventsDropDownFilter = (EventsDropDownFilter) obj;
                in.swiggy.android.dinersone.dataModels.a aVar = eventsDropDownFilter.f43330c;
                if (aVar != null) {
                    aVar.f41540i.f(false);
                }
                in.swiggy.android.dinersone.dataModels.a aVar2 = eventsDropDownFilter.f43330c;
                if (aVar2 != null) {
                    aVar2.f41538g.invoke(Boolean.FALSE);
                }
                eventsDropDownFilter.p(Boolean.FALSE, eventsDropDownFilter.f43329a);
                break;
            case 2:
                in.swiggy.android.dodigitalmenu.bindings.d.f45837a.remove((View) obj);
                break;
            case 3:
                l lVar = (l) obj;
                z2 z2Var = lVar.f51575f;
                m mVar = (m) lVar.f12629a;
                if (z2Var != null && (view = (View) z2Var.f40679g) != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (duration = viewPropertyAnimatorAnimate.setDuration(100L)) != null && (viewPropertyAnimatorAlpha = duration.alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) != null && (viewPropertyAnimatorWithEndAction = viewPropertyAnimatorAlpha.withEndAction(new in.swiggy.android.fragmentservices.impl.g(lVar, 1))) != null) {
                    viewPropertyAnimatorWithEndAction.start();
                }
                mVar.getActivity().getWindow().setStatusBarColor(mVar.getActivity().getColor(in.swiggy.android.commonsui.ui.f.white100));
                break;
            case 4:
                int i4 = RestaurantCardItem.s;
                ((RestaurantCardItem) obj).g();
                break;
            default:
                int i5 = RestaurantListItem.t;
                ((RestaurantListItem) obj).A();
                break;
        }
    }
}
