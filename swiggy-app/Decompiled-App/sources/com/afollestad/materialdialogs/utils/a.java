package com.afollestad.materialdialogs.utils;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.a1;
import androidx.core.view.b1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import in.swiggy.android.commonsui.analytics.d;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dash.e;
import in.swiggy.android.dash.timeline.TimeLineFragment;
import in.swiggy.android.dash.tracking.TrackingFragment;
import in.swiggy.android.dash.view.GenericTooltipLayout;
import in.swiggy.android.discovery.services.o;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
import in.swiggy.dls.componentkit.tabs.TabsComponent;
import in.swiggy.dls.componentkit.tabs.h;
import in.swiggy.dls.componentkit.tabs.k;
import in.swiggy.dls.componentkit.tabs.n;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.SideNavigationMenuBarWidget;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13947a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13949d;

    public /* synthetic */ a(int i2, Object obj, Object obj2, Object obj3) {
        this.f13947a = i2;
        this.b = obj;
        this.f13948c = obj2;
        this.f13949d = obj3;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        GenericTooltipLayout genericTooltipLayout;
        View actionView;
        GenericTooltipLayout genericTooltipLayout2;
        View actionView2;
        int i2 = this.f13947a;
        Integer numValueOf = null;
        Object obj = this.f13948c;
        Object obj2 = this.f13949d;
        switch (i2) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) obj;
                Integer num = (Integer) this.b;
                if (num != null) {
                    if (num.intValue() == viewGroup.getMeasuredWidth()) {
                        viewGroup.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                }
                if (viewGroup.getMeasuredWidth() > 0 && viewGroup.getMeasuredHeight() > 0) {
                    Integer num2 = (Integer) this.b;
                    int measuredWidth = viewGroup.getMeasuredWidth();
                    if (num2 == null || num2.intValue() != measuredWidth) {
                        this.b = Integer.valueOf(viewGroup.getMeasuredWidth());
                        ((Function1) obj2).invoke(viewGroup);
                        break;
                    }
                }
                break;
            case 1:
                RecyclerView recyclerView = (RecyclerView) obj2;
                View view = (View) this.b;
                if (view.getMeasuredWidth() > 0 && view.getMeasuredHeight() > 0) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    if (in.swiggy.android.dovoucher.di.a.v((RecyclerView) view)) {
                        ((d) obj).f(recyclerView);
                        u.z(recyclerView, true);
                    }
                    break;
                }
                break;
            case 2:
                View view2 = (View) this.b;
                if (view2.getMeasuredWidth() > 0 && view2.getMeasuredHeight() > 0) {
                    view2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    Context context = view2.getContext();
                    if (context != null && (genericTooltipLayout = (GenericTooltipLayout) obj) != null) {
                        genericTooltipLayout.setArrowColor(context.getColor(e.share_tooltip_gradient_end_color));
                        genericTooltipLayout.setOutsideClickListner(new in.swiggy.android.dash.timeline.e(genericTooltipLayout, 0));
                        MenuItem menuItem = ((TimeLineFragment) obj2).U;
                        if (menuItem != null && (actionView = menuItem.getActionView()) != null) {
                            genericTooltipLayout.c(actionView, -view2.getResources().getDimension(g.dimen_2dp), -view2.getResources().getDimension(g.dimen_6dp));
                            genericTooltipLayout.a(view2.getResources().getDimension(g.dimen_8dp));
                        }
                        genericTooltipLayout.setVisibility(0);
                        break;
                    }
                }
                break;
            case 3:
                View view3 = (View) this.b;
                if (view3.getMeasuredWidth() > 0 && view3.getMeasuredHeight() > 0) {
                    view3.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    Context context2 = view3.getContext();
                    if (context2 != null && (genericTooltipLayout2 = (GenericTooltipLayout) obj) != null) {
                        genericTooltipLayout2.setArrowColor(context2.getColor(e.share_tooltip_gradient_end_color));
                        genericTooltipLayout2.setOutsideClickListner(new in.swiggy.android.dash.timeline.e(genericTooltipLayout2, 1));
                        MenuItem menuItem2 = ((TrackingFragment) obj2).T;
                        if (menuItem2 != null && (actionView2 = menuItem2.getActionView()) != null) {
                            genericTooltipLayout2.c(actionView2, -view3.getResources().getDimension(g.dimen_2dp), -view3.getResources().getDimension(g.dimen_6dp));
                            genericTooltipLayout2.a(view3.getResources().getDimension(g.dimen_8dp));
                        }
                        genericTooltipLayout2.setVisibility(0);
                        break;
                    }
                }
                break;
            case 4:
                View view4 = (View) obj;
                View view5 = (View) this.b;
                if (view5.getMeasuredWidth() > 0 && view5.getMeasuredHeight() > 0) {
                    view5.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    Function1 function1 = (Function1) obj2;
                    if (view4.getVisibility() != 8) {
                        function1.invoke(Integer.valueOf(view4.getHeight()));
                    } else {
                        function1.invoke(0);
                    }
                    break;
                }
                break;
            case 5:
                View view6 = (View) obj;
                if (!((o) this.b).m()) {
                    view6.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    break;
                } else if (view6.getVisibility() != 0) {
                    view6.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    ((Function0) obj2).invoke();
                    break;
                }
                break;
            case 6:
                SideNavigationMenuBarWidget sideNavigationMenuBarWidget = (SideNavigationMenuBarWidget) this.b;
                if (sideNavigationMenuBarWidget.m465getDataModel() != null) {
                    sideNavigationMenuBarWidget.d((String) obj);
                    ((DoDigitalMenuFragment) obj2).C0 = null;
                    sideNavigationMenuBarWidget.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
                break;
            case 7:
                View view7 = (View) this.b;
                if (view7.getMeasuredWidth() > 0 && view7.getMeasuredHeight() > 0) {
                    view7.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    if (((in.swiggy.android.foodcart.partialcart.a) obj).f51165l) {
                        ((in.swiggy.android.feature.home.b) obj2).invoke();
                    }
                } else {
                    view7.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
                break;
            default:
                ArrayList arrayList = ((h) obj2).f82138a;
                TabsComponent tabsComponent = (TabsComponent) obj;
                in.swiggy.android.dls.databinding.e eVar = tabsComponent.f82115d;
                View view8 = (View) this.b;
                if (view8.getMeasuredWidth() > 0 && view8.getMeasuredHeight() > 0) {
                    view8.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int measuredWidth2 = ((ConstraintLayout) eVar.f44987f).getMeasuredWidth() - (tabsComponent.f82116e * 2);
                    b1 b1Var = (b1) new a1((RecyclerView) eVar.f44985d).iterator();
                    if (b1Var.hasNext()) {
                        numValueOf = Integer.valueOf(((View) b1Var.next()).getWidth());
                        while (b1Var.hasNext()) {
                            Integer numValueOf2 = Integer.valueOf(((View) b1Var.next()).getWidth());
                            if (numValueOf.compareTo(numValueOf2) < 0) {
                                numValueOf = numValueOf2;
                            }
                        }
                    }
                    int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                    Iterator it = new a1((RecyclerView) eVar.f44985d).iterator();
                    int width = 0;
                    while (true) {
                        b1 b1Var2 = (b1) it;
                        if (b1Var2.hasNext()) {
                            width += ((View) b1Var2.next()).getWidth();
                        } else if (measuredWidth2 < arrayList.size() * iIntValue && width >= measuredWidth2) {
                            tabsComponent.f82119h = false;
                        } else {
                            v0 adapter = ((RecyclerView) eVar.f44985d).getAdapter();
                            adapter.getClass();
                            n nVar = (n) adapter;
                            int size = measuredWidth2 / arrayList.size();
                            Iterator it2 = nVar.f82164d.iterator();
                            while (it2.hasNext()) {
                                ((k) it2.next()).f82156a = size;
                            }
                            nVar.h();
                            tabsComponent.f82119h = true;
                        }
                        break;
                    }
                }
                break;
        }
    }

    public a(ViewGroup viewGroup, Function1 function1) {
        this.f13947a = 0;
        this.f13948c = viewGroup;
        this.f13949d = function1;
    }
}
