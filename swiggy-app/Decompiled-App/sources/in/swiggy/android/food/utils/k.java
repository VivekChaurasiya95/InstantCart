package in.swiggy.android.food.utils;

import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.databinding.ObservableField;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.view.filtergroup.FilterGroup;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f51094a;
    public in.swiggy.android.controllerservices.impl.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f51095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f51096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f51097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.controllerservices.impl.a f51098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.discovery.viewmodels.e f51099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f51100h;

    public k(y yVar) {
        yVar.getClass();
        this.f51094a = yVar;
        this.f51100h = -1;
    }

    public static void b(k kVar) {
        kVar.d();
        kVar.f51094a.o5().h(false);
        kVar.f51100h = -1;
    }

    public static FilterGroup e(View view) {
        if (view instanceof FilterGroup) {
            return (FilterGroup) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            childAt.getClass();
            FilterGroup filterGroupE = e(childAt);
            if (filterGroupE != null) {
                return filterGroupE;
            }
        }
        return null;
    }

    public final void a(RecyclerView recyclerView, in.swiggy.android.feature.home.b bVar) {
        recyclerView.getClass();
        d();
        this.f51100h = -1;
        in.swiggy.android.controllerservices.impl.a aVar = new in.swiggy.android.controllerservices.impl.a(2, this, recyclerView, bVar);
        y yVar = this.f51094a;
        ((in.swiggy.android.smart_filters.localsearch.c) yVar.C4().get()).f64489h.z(aVar);
        this.b = aVar;
        if (((in.swiggy.android.smart_filters.localsearch.c) yVar.C4().get()).f64489h.b) {
            i(recyclerView, bVar);
        }
        yVar.F4 = new in.swiggy.android.dls.span.d(15, this, recyclerView);
        yVar.n5().s = new in.swiggy.android.customisationsheets.sheets.viewmodels.h(19, this, recyclerView);
    }

    public final void c() {
        in.swiggy.android.discovery.viewmodels.e eVar;
        ObservableField observableField;
        in.swiggy.android.controllerservices.impl.a aVar = this.f51098f;
        if (aVar != null && (eVar = this.f51099g) != null && (observableField = eVar.e2) != null) {
            observableField.y3(aVar);
        }
        this.f51098f = null;
        this.f51099g = null;
    }

    public final void d() {
        in.swiggy.android.controllerservices.impl.a aVar = this.b;
        y yVar = this.f51094a;
        if (aVar != null) {
            ((in.swiggy.android.smart_filters.localsearch.c) yVar.C4().get()).f64489h.y3(aVar);
        }
        h();
        c();
        this.b = null;
        this.f51095c = null;
        yVar.F4 = null;
        yVar.n5().s = null;
    }

    public final View f(RecyclerView recyclerView) {
        ViewGroup viewGroup;
        View viewFindViewWithTag;
        y yVar = this.f51094a;
        int i2 = yVar.T4;
        if (i2 == -1 || i2 < 0 || (viewGroup = (ViewGroup) recyclerView.getRootView().findViewWithTag(yVar.n5().f42227c)) == null || viewGroup.getVisibility() != 0 || (viewFindViewWithTag = viewGroup.findViewWithTag(Integer.valueOf(i2))) == null || viewFindViewWithTag.getVisibility() != 0) {
            return null;
        }
        return viewFindViewWithTag;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0076  */
    public final void g(RecyclerView recyclerView, View view) {
        View viewFindViewWithTag;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        View rootView = recyclerView.getRootView();
        y yVar = this.f51094a;
        ViewGroup viewGroup = (ViewGroup) rootView.findViewWithTag(yVar.n5().f42227c);
        List listE0 = CollectionsKt.E0(yVar.t3);
        listE0.getClass();
        Iterator it = listE0.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
            if (aVar instanceof in.swiggy.android.discovery.viewmodels.e) {
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar = ((in.swiggy.android.discovery.viewmodels.e) aVar).l2;
                if (((bVar == null || (aVarA = bVar.a()) == null) ? null : aVarA.o()) == UIType.SWIGGY_AI) {
                    break;
                }
            }
            i3++;
        }
        Integer numValueOf = Integer.valueOf(i3);
        if (i3 == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (viewGroup == null || viewGroup.getVisibility() != 0 || (viewFindViewWithTag = viewGroup.findViewWithTag(Integer.valueOf(iIntValue))) == null || viewFindViewWithTag.getVisibility() != 0) {
                viewFindViewWithTag = null;
            }
        } else {
            viewFindViewWithTag = null;
        }
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (viewFindViewWithTag != null && view2 != null) {
            int[] iArr = new int[2];
            viewFindViewWithTag.getLocationInWindow(iArr);
            int[] iArr2 = new int[2];
            view2.getLocationInWindow(iArr2);
            int height = (viewFindViewWithTag.getHeight() + iArr[1]) - iArr2[1];
            if (height >= 0) {
                i2 = height;
            }
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null || marginLayoutParams.topMargin == i2) {
            return;
        }
        marginLayoutParams.topMargin = i2;
        view.setLayoutParams(marginLayoutParams);
    }

    public final void h() {
        View view;
        ViewTreeObserver viewTreeObserver;
        j jVar = this.f51096d;
        if (jVar != null && (view = this.f51097e) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(jVar);
            }
        }
        this.f51096d = null;
        this.f51097e = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.ViewTreeObserver$OnPreDrawListener, in.swiggy.android.food.utils.j] */
    public final void i(final RecyclerView recyclerView, in.swiggy.android.feature.home.b bVar) {
        IBinder windowToken;
        if (!((in.swiggy.android.smart_filters.localsearch.c) this.f51094a.C4().get()).f64489h.b) {
            h();
            View view = this.f51095c;
            if (view != null) {
                View viewFindFocus = recyclerView.getRootView().findFocus();
                if ((viewFindFocus == null || (windowToken = viewFindFocus.getWindowToken()) == null) && (windowToken = view.getWindowToken()) == null) {
                    windowToken = recyclerView.getWindowToken();
                }
                if (viewFindFocus != null) {
                    viewFindFocus.clearFocus();
                }
                com.facebook.appevents.internal.e.F(view.getContext(), windowToken);
                return;
            }
            return;
        }
        final View view2 = this.f51095c;
        if (view2 == null) {
            view2 = (View) bVar.invoke();
            if (view2 != null) {
                this.f51095c = view2;
            } else {
                view2 = null;
            }
        }
        if (view2 == null || this.f51096d != null) {
            return;
        }
        ?? r4 = new ViewTreeObserver.OnPreDrawListener() { // from class: in.swiggy.android.food.utils.j
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                this.f51092a.g(recyclerView, view2);
                return true;
            }
        };
        view2.getViewTreeObserver().addOnPreDrawListener(r4);
        this.f51096d = r4;
        this.f51097e = view2;
        view2.post(new com.moengage.pushbase.activities.d(21, this, recyclerView, view2));
    }
}
