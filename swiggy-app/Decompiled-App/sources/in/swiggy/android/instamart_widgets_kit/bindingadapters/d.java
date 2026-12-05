package in.swiggy.android.instamart_widgets_kit.bindingadapters;

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.compose.foundation.pager.h0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f54983a;
    public final /* synthetic */ RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f54984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f54985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f54986e;

    public d(RecyclerView recyclerView, int i2, h0 h0Var, int i3) {
        this.b = recyclerView;
        this.f54984c = i2;
        this.f54985d = h0Var;
        this.f54986e = i3;
    }

    public final void a() {
        int i2 = in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_predraw_listener;
        RecyclerView recyclerView = this.b;
        if (recyclerView.getTag(i2) == this) {
            f.e(recyclerView);
        } else if (recyclerView.getViewTreeObserver().isAlive()) {
            recyclerView.getViewTreeObserver().removeOnPreDrawListener(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i2 = this.f54984c;
        RecyclerView recyclerView = this.b;
        if (!f.a(recyclerView, i2) || !recyclerView.s) {
            a();
            return true;
        }
        v0 adapter = recyclerView.getAdapter();
        int iE = adapter != null ? adapter.e() : 0;
        final h0 h0Var = this.f54985d;
        if (iE <= 0) {
            a();
            h0Var.invoke();
            return true;
        }
        int iD = r.d(this.f54986e, 0, iE - 1);
        w1 w1VarL = recyclerView.L(iD);
        final View view = w1VarL != null ? w1VarL.f11577a : null;
        if (view == null) {
            if (this.f54983a) {
                a();
                h0Var.invoke();
                return true;
            }
            int height = recyclerView.getHeight();
            if (height > 0) {
                d1 layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.t1(iD, height - 1);
                } else {
                    recyclerView.u0(iD);
                }
            }
            this.f54983a = true;
            return false;
        }
        final int height2 = view.getHeight();
        if (height2 <= 0) {
            if (!view.isAttachedToWindow()) {
                a();
                h0Var.invoke();
            }
            return true;
        }
        a();
        final ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        final LayoutTransition layoutTransition = viewGroup != null ? viewGroup.getLayoutTransition() : null;
        if (viewGroup != null) {
            viewGroup.setLayoutTransition(null);
        }
        final ArrayList arrayList = new ArrayList();
        if (viewGroup != null) {
            kotlin.collections.r rVar = new kotlin.collections.r();
            rVar.addLast(viewGroup);
            while (!rVar.isEmpty()) {
                ViewGroup viewGroup2 = (ViewGroup) rVar.removeFirst();
                int childCount = viewGroup2.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup2.getChildAt(i3);
                    if (childAt instanceof RecyclerView) {
                        RecyclerView recyclerView2 = (RecyclerView) childAt;
                        int height3 = recyclerView2.getHeight();
                        if (height3 > 0) {
                            recyclerView2.getLayoutParams().height = height3;
                            arrayList.add(recyclerView2);
                        }
                    } else if (childAt instanceof ViewGroup) {
                        rVar.addLast(childAt);
                    }
                }
            }
        }
        final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = 0;
        view.requestLayout();
        final RecyclerView recyclerView3 = this.b;
        final int i4 = this.f54984c;
        recyclerView3.post(new Runnable() { // from class: in.swiggy.android.instamart_widgets_kit.bindingadapters.a
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView4 = recyclerView3;
                int i5 = i4;
                boolean zA = f.a(recyclerView4, i5);
                ViewGroup.LayoutParams layoutParams2 = layoutParams;
                ArrayList arrayList2 = arrayList;
                ViewGroup viewGroup3 = viewGroup;
                LayoutTransition layoutTransition2 = layoutTransition;
                if (!zA) {
                    layoutParams2.height = -2;
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((RecyclerView) it.next()).getLayoutParams().height = -2;
                    }
                    if (viewGroup3 != null) {
                        viewGroup3.setLayoutTransition(layoutTransition2);
                        return;
                    }
                    return;
                }
                boolean z = recyclerView4.s;
                h0 h0Var2 = h0Var;
                if (z) {
                    View view2 = view;
                    if (view2.isAttachedToWindow()) {
                        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                        ref$BooleanRef.f87424a = true;
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, height2);
                        valueAnimatorOfInt.setDuration(300L);
                        valueAnimatorOfInt.setInterpolator(f.f54988a);
                        valueAnimatorOfInt.addUpdateListener(new b(i5, view2, layoutParams2, recyclerView4));
                        valueAnimatorOfInt.addListener(new c(ref$BooleanRef, recyclerView4, layoutParams2, view2, arrayList2, viewGroup3, layoutTransition2, i5, h0Var2));
                        recyclerView4.setTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_reveal_animator, valueAnimatorOfInt);
                        valueAnimatorOfInt.start();
                        return;
                    }
                }
                layoutParams2.height = -2;
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((RecyclerView) it2.next()).getLayoutParams().height = -2;
                }
                if (viewGroup3 != null) {
                    viewGroup3.setLayoutTransition(layoutTransition2);
                }
                h0Var2.invoke();
            }
        });
        return false;
    }
}
