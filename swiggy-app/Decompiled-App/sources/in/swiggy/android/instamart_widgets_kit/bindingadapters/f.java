package in.swiggy.android.instamart_widgets_kit.bindingadapters;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import androidx.activity.q;
import androidx.compose.foundation.pager.h0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.listingkit.interfaces.s;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.r;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DecelerateInterpolator f54988a = new DecelerateInterpolator();
    public static final in.swiggy.android.commons.utils.interpolator.a b = new in.swiggy.android.commons.utils.interpolator.a();

    public static final boolean a(RecyclerView recyclerView, int i2) {
        Object tag = recyclerView.getTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_generation);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        return num != null && num.intValue() == i2;
    }

    public static final void b(RecyclerView recyclerView, Pair pair) {
        recyclerView.getClass();
        if (pair == null) {
            return;
        }
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) pair.f87263a;
        Integer num = (Integer) pair.b;
        int iIntValue = num != null ? num.intValue() : -1;
        if (iIntValue >= 0 && recyclerView.getAdapter() != null) {
            Object tag = recyclerView.getTag(-201);
            ArrayList arrayList = tag instanceof ArrayList ? (ArrayList) tag : null;
            int i2 = 0;
            if (aVar == null) {
                d(recyclerView);
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i2 = -1;
                            break;
                        } else if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i2 != -1) {
                        arrayList.remove(i2);
                        return;
                    }
                    return;
                }
                return;
            }
            boolean z = aVar instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a;
            in.swiggy.android.instamart_widgets_kit.crossitems.a aVar2 = z ? (in.swiggy.android.instamart_widgets_kit.crossitems.a) aVar : null;
            boolean z2 = aVar2 != null && aVar2.x3();
            boolean z3 = aVar2 != null && aVar2.r2();
            if (arrayList == null) {
                i2 = -1;
                break;
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    i2 = -1;
                    break;
                } else if (((in.swiggy.android.mvvm.base.a) it2.next()) instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 == -1) {
                if (arrayList != null) {
                    try {
                        arrayList.add(iIntValue, aVar);
                    } catch (IndexOutOfBoundsException unused) {
                        arrayList.add(aVar);
                    }
                }
                g(iIntValue, recyclerView, z2, z3);
            } else if (i2 != iIntValue) {
                if (arrayList != null) {
                }
                if (arrayList != null) {
                    try {
                        arrayList.add(iIntValue, aVar);
                    } catch (IndexOutOfBoundsException unused2) {
                        arrayList.add(aVar);
                    }
                }
                g(iIntValue, recyclerView, z2, z3);
            } else {
                in.swiggy.android.mvvm.base.a aVar3 = arrayList != null ? (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iIntValue, arrayList) : null;
                in.swiggy.android.instamart_widgets_kit.crossitems.a aVar4 = aVar3 instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a ? (in.swiggy.android.instamart_widgets_kit.crossitems.a) aVar3 : null;
                in.swiggy.android.instamart_widgets_kit.crossitems.a aVar5 = z ? (in.swiggy.android.instamart_widgets_kit.crossitems.a) aVar : null;
                if (aVar4 != null && aVar5 != null) {
                    if (aVar5.E2()) {
                        aVar4.g3(aVar5);
                    } else {
                        arrayList.set(iIntValue, aVar);
                    }
                }
            }
            if (aVar instanceof s) {
                ((s) aVar).n();
            }
            in.swiggy.android.widget.instamart.item.kit.interfaces.c cVarK = aVar2 != null ? aVar2.K() : null;
            if (!z3 || cVarK == null) {
                d(recyclerView);
                return;
            }
            Object tag2 = recyclerView.getTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_switch_scroll_request);
            l lVar = tag2 instanceof l ? (l) tag2 : null;
            if ((lVar != null ? lVar.b : null) == cVarK) {
                return;
            }
            d(recyclerView);
            l lVar2 = new l(recyclerView, cVarK);
            recyclerView.setTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_switch_scroll_request, lVar2);
            if (recyclerView.getTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_attach_listener) == null) {
                View.OnAttachStateChangeListener fVar = new in.swiggy.android.f(recyclerView, 1);
                recyclerView.setTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_attach_listener, fVar);
                recyclerView.addOnAttachStateChangeListener(fVar);
            }
            cVarK.d();
            lVar2.f55010c = cVarK.e(new in.swiggy.android.feature.collection.compose.b(21, lVar2, recyclerView, cVarK));
        }
    }

    public static final void c(RecyclerView recyclerView) {
        f(recyclerView);
        e(recyclerView);
        Object tag = recyclerView.getTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_animator);
        ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
        if (valueAnimator != null) {
            recyclerView.setTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_animator, null);
            valueAnimator.cancel();
        }
        d(recyclerView);
    }

    public static final void d(RecyclerView recyclerView) {
        Object tag = recyclerView.getTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_switch_scroll_request);
        l lVar = tag instanceof l ? (l) tag : null;
        if (lVar == null) {
            return;
        }
        lVar.a(true);
    }

    public static final void e(RecyclerView recyclerView) {
        Object tag = recyclerView.getTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_predraw_listener);
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = tag instanceof ViewTreeObserver.OnPreDrawListener ? (ViewTreeObserver.OnPreDrawListener) tag : null;
        if (onPreDrawListener == null) {
            return;
        }
        if (recyclerView.getViewTreeObserver().isAlive()) {
            recyclerView.getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
        }
        recyclerView.setTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_predraw_listener, null);
    }

    public static final int f(RecyclerView recyclerView) {
        Object tag = recyclerView.getTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_generation);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = (num != null ? num.intValue() : 0) + 1;
        recyclerView.setTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_generation, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    public static final void g(int i2, RecyclerView recyclerView, boolean z, boolean z2) {
        if (z2) {
            return;
        }
        try {
            if (!z) {
                h(recyclerView, Math.max(i2, 0));
                return;
            }
            h0 h0Var = new h0(recyclerView, i2, 12);
            if (!recyclerView.s) {
                h0Var.invoke();
                return;
            }
            c(recyclerView);
            if (recyclerView.getTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_attach_listener) == null) {
                View.OnAttachStateChangeListener fVar = new in.swiggy.android.f(recyclerView, 1);
                recyclerView.setTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_attach_listener, fVar);
                recyclerView.addOnAttachStateChangeListener(fVar);
            }
            ViewTreeObserver.OnPreDrawListener dVar = new d(recyclerView, f(recyclerView), h0Var, i2);
            e(recyclerView);
            recyclerView.setTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_predraw_listener, dVar);
            recyclerView.getViewTreeObserver().addOnPreDrawListener(dVar);
        } catch (Exception unused) {
            h(recyclerView, Math.max(i2, 0));
        }
    }

    public static final void h(RecyclerView recyclerView, int i2) {
        d1 layoutManager;
        recyclerView.getClass();
        if (i2 >= 0 && (layoutManager = recyclerView.getLayoutManager()) != null) {
            v0 adapter = recyclerView.getAdapter();
            int iE = adapter != null ? adapter.e() : 0;
            if (iE <= 0) {
                return;
            }
            int i3 = iE - 1;
            if (i2 > i3) {
                i2 = i3;
            }
            recyclerView.post(new q(recyclerView, i2, layoutManager, 15));
        }
    }

    public static final boolean i(RecyclerView recyclerView, int i2) {
        w1 w1VarL;
        View view;
        View view2;
        try {
            if (recyclerView.s && i2 >= 0 && (w1VarL = recyclerView.L(i2)) != null && (view = w1VarL.f11577a) != null) {
                r rVar = new r();
                rVar.addLast(view);
                while (true) {
                    if (rVar.isEmpty()) {
                        view2 = null;
                        break;
                    }
                    view2 = (View) rVar.removeFirst();
                    if (view2 instanceof AddItemButtonV2) {
                        break;
                    }
                    if (view2 instanceof ViewGroup) {
                        int childCount = ((ViewGroup) view2).getChildCount();
                        for (int i3 = 0; i3 < childCount; i3++) {
                            View childAt = ((ViewGroup) view2).getChildAt(i3);
                            childAt.getClass();
                            rVar.addLast(childAt);
                        }
                    }
                }
                AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) view2;
                if (addItemButtonV2 != null) {
                    int[] iArr = new int[2];
                    recyclerView.getLocationOnScreen(iArr);
                    int[] iArr2 = new int[2];
                    addItemButtonV2.getLocationOnScreen(iArr2);
                    float height = ((iArr2[1] - iArr[1]) - addItemButtonV2.getHeight()) - in.swiggy.android.menupage.fragment.g.k(recyclerView.getContext(), 8);
                    if (height >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        int i4 = (int) height;
                        int i5 = i4 / 2;
                        recyclerView.w0(0, i4, b, i5 < 300 ? 300 : i5, false);
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static final void j(View view, float f2) {
        view.getClass();
        if (view.getParent() instanceof ConstraintLayout) {
            ViewParent parent = view.getParent();
            parent.getClass();
            ConstraintLayout constraintLayout = (ConstraintLayout) parent;
            androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
            qVar.g(constraintLayout);
            qVar.n(view.getId()).f9491e.x = f2;
            qVar.b(constraintLayout);
        }
    }
}
