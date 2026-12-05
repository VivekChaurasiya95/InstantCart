package in.swiggy.android.blpathways.view;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.core.view.z;
import com.swiggy.gandalf.widgets.v2.BlPathwaysWidget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends HorizontalScrollView implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f30729a;
    public final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LayoutInflater f30730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.databinding.q f30731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f30732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f30733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashSet f30734g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ValueAnimator f30735h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f30736i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f30737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f30738k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public n f30739l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f30740m;
    public final b n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context, int i2) {
        super(context, null, 0);
        boolean z = (i2 & 8) == 0;
        context.getClass();
        this.f30729a = z;
        p pVar = new p(context);
        pVar.setOrientation(0);
        pVar.setBaselineAligned(false);
        pVar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.b = pVar;
        this.f30730c = LayoutInflater.from(context);
        this.f30732e = new ArrayList();
        this.f30733f = new ArrayList();
        this.f30734g = new LinkedHashSet();
        this.f30736i = new ArrayList(4);
        this.n = new b(this, 2);
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setClipToPadding(false);
        setClipChildren(false);
        addView(pVar);
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final void a(f fVar) {
        fVar.getClass();
        this.f30734g.add(fVar);
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final void b(int i2) {
        View viewJ;
        int right;
        if (this.f30740m || d(i2) || (viewJ = j(i2)) == null) {
            return;
        }
        int iQ = q();
        int iS = s() + getScrollX();
        int scrollX = getScrollX() + iQ;
        if (viewJ.getLeft() < iS) {
            right = viewJ.getLeft();
        } else if (viewJ.getRight() <= scrollX) {
            return;
        } else {
            right = viewJ.getRight() - iQ;
        }
        scrollTo(kotlin.ranges.r.d(right, 0, u()), 0);
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final void c(int i2, TimeInterpolator timeInterpolator, long j2) {
        timeInterpolator.getClass();
        ValueAnimator valueAnimator = this.f30735h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.f30740m || i2 == 0) {
            return;
        }
        int scrollX = getScrollX();
        int iD = kotlin.ranges.r.d(i2 + scrollX, 0, u());
        if (iD == scrollX) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(scrollX, iD);
        valueAnimatorOfInt.setDuration(j2);
        valueAnimatorOfInt.setInterpolator(timeInterpolator);
        valueAnimatorOfInt.addUpdateListener(new d(this, 1));
        valueAnimatorOfInt.start();
        this.f30735h = valueAnimatorOfInt;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final boolean d(int i2) {
        q qVar;
        return this.f30738k && (qVar = (q) CollectionsKt.firstOrNull(this.f30732e)) != null && qVar.f30727a == i2;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final void e(l lVar) {
        z.a(this, new c(this, lVar, 1));
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final View f(int i2) {
        return v(i2, -1);
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final boolean g(int i2) {
        if (d(i2)) {
            return true;
        }
        View viewJ = j(i2);
        if (viewJ == null) {
            return false;
        }
        return viewJ.getRight() > s() + getScrollX() && viewJ.getLeft() < q() + getScrollX();
    }

    @Override // in.swiggy.android.blpathways.view.s
    public /* bridge */ boolean getCenterIndicatorOnTab() {
        return false;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public int getContentPaddingEnd() {
        return getPaddingEnd();
    }

    @Override // in.swiggy.android.blpathways.view.s
    public int getContentPaddingStart() {
        return getPaddingStart();
    }

    @Override // in.swiggy.android.blpathways.view.s
    public float getFadeStartX() {
        View view = this.f30737j;
        if (view == null) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if (!this.f30738k) {
            view = null;
        }
        return view != null ? this.b.getLeft() + view.getRight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // in.swiggy.android.blpathways.view.s
    @NotNull
    public View getRowView() {
        return this;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public int getTabCount() {
        return this.f30732e.size();
    }

    @Override // in.swiggy.android.blpathways.view.s
    public int getViewportWidth() {
        return getWidth();
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final void h(f fVar) {
        fVar.getClass();
        this.f30734g.remove(fVar);
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final int i(int i2) {
        View viewJ;
        int iQ;
        if (this.f30740m || (viewJ = j(i2)) == null || (iQ = q()) <= 0) {
            return 0;
        }
        if (d(i2)) {
            return -getScrollX();
        }
        int width = (viewJ.getWidth() / 2) + viewJ.getLeft();
        int iS = s();
        return kotlin.ranges.r.d(width - (((iQ - iS) / 2) + iS), 0, u()) - getScrollX();
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final View j(int i2) {
        Object next;
        Iterator it = this.f30732e.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((q) next).f30727a != i2);
        q qVar = (q) next;
        if (qVar != null) {
            return qVar.f30728c;
        }
        return null;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final boolean k(Function0 function0) {
        return post(new b(function0, 3));
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final View l(int i2) {
        return v(i2, 1);
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final int n(int i2) {
        Iterator it = this.f30732e.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (((q) it.next()).f30727a == i2) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    public final void o(int i2, final in.swiggy.android.blpathways.viewmodel.c cVar) {
        View view = new View(getContext());
        view.setLayoutParams(new LinearLayout.LayoutParams(i2, -1, 1.0f));
        if (cVar != null) {
            view.setHapticFeedbackEnabled(true);
            view.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.blpathways.view.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    view2.performHapticFeedback(3);
                    in.swiggy.android.blpathways.viewmodel.c cVar2 = cVar;
                    cVar2.f30748i.invoke(cVar2);
                }
            });
        }
        this.b.addView(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.f30735h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f30735h = null;
        removeCallbacks(this.n);
        this.f30731d = null;
        this.f30739l = null;
        this.f30734g.clear();
        p();
        this.f30732e.clear();
        this.f30733f.clear();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f30740m) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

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
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        n nVar;
        super.onLayout(z, i2, i3, i4, i5);
        p();
        if (this.f30729a) {
            ArrayList arrayList = this.f30732e;
            if (!arrayList.isEmpty() && u() > 0) {
                q qVar = (q) CollectionsKt.U(arrayList);
                View viewV = v(qVar.f30727a, 1);
                if (viewV == null) {
                    viewV = qVar.f30728c;
                }
                p pVar = this.b;
                int iIndexOfChild = pVar.indexOfChild(viewV);
                if (iIndexOfChild >= 0) {
                    this.f30737j = viewV;
                    this.f30738k = true;
                    ArrayList arrayList2 = this.f30736i;
                    if (iIndexOfChild >= 0) {
                        int i6 = 0;
                        while (true) {
                            arrayList2.add(pVar.getChildAt(i6));
                            if (i6 == iIndexOfChild) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                    }
                    pVar.b(arrayList2);
                    w();
                }
            }
        }
        if (!z || (nVar = this.f30739l) == null) {
            return;
        }
        nVar.c();
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        int i6 = i2 - i4;
        int i7 = i3 - i5;
        if (i6 == 0 && i7 == 0) {
            return;
        }
        w();
        n nVar = this.f30739l;
        if (nVar != null && (i6 != 0 || i7 != 0)) {
            nVar.e();
        }
        for (f fVar : CollectionsKt.E0(this.f30734g)) {
            int i8 = fVar.f30687a;
            ViewGroup viewGroup = fVar.b;
            switch (i8) {
                case 0:
                    i iVar = (i) viewGroup;
                    u1 u1Var = iVar.f30702i;
                    if (u1Var != null) {
                        u1Var.e(null);
                    }
                    androidx.concurrent.futures.q qVar = iVar.f30701h;
                    iVar.f30702i = qVar != null ? kotlinx.coroutines.n.w(qVar, null, null, new BaseBlPathwaysView$rowScrollListener$1$1(iVar, null), 3) : null;
                    break;
                default:
                    BlPathwaysFadeContainer blPathwaysFadeContainer = (BlPathwaysFadeContainer) viewGroup;
                    if (i6 != 0) {
                        blPathwaysFadeContainer.b();
                        blPathwaysFadeContainer.invalidate();
                    }
                    break;
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f30740m) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p() {
        ArrayList arrayList = this.f30736i;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        arrayList.clear();
        this.f30737j = null;
        this.f30738k = false;
        this.b.b(EmptyList.f87280a);
    }

    public final int q() {
        int width = (getWidth() - getPaddingStart()) - getPaddingEnd();
        if (width < 0) {
            return 0;
        }
        return width;
    }

    public final View r(in.swiggy.android.mvvm.aarch.a aVar) {
        Lazy lazy = in.swiggy.android.blpathways.f.f30611a;
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = ((aVar instanceof in.swiggy.android.blpathways.viewmodel.c) && Intrinsics.e(((in.swiggy.android.blpathways.viewmodel.c) aVar).o, BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE)) ? in.swiggy.android.blpathways.f.f30612c : (in.swiggy.android.mvvm.recyclerview.adapter.a) ((HashMap) in.swiggy.android.blpathways.f.f30611a.getF87262a()).get(aVar.getClass());
        if (aVar2 != null) {
            androidx.databinding.z zVarD = androidx.databinding.h.d(this.f30730c, aVar2.b, this.b, false, null);
            if (zVarD != null) {
                zVarD.N(aVar2.f57892a, aVar);
                zVarD.j();
                return zVarD.f10142e;
            }
        }
        return null;
    }

    public final int s() {
        View view = this.f30737j;
        if (view == null) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(view.getRight());
        if (!this.f30738k) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public void setIndicatorController(n nVar) {
        this.f30739l = nVar;
    }

    public void setItems(androidx.databinding.q qVar) {
        this.f30731d = qVar;
        b bVar = this.n;
        removeCallbacks(bVar);
        post(bVar);
    }

    public final void t() {
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        BlPathwaysIndicatorView blPathwaysIndicatorView = (BlPathwaysIndicatorView) viewGroup.findViewById(in.swiggy.android.blpathways.j.indicator_view);
        if (blPathwaysIndicatorView != null) {
            post(new b(blPathwaysIndicatorView, 4));
        }
        BlPathwaysFadeContainer blPathwaysFadeContainer = viewGroup instanceof BlPathwaysFadeContainer ? (BlPathwaysFadeContainer) viewGroup : null;
        if (blPathwaysFadeContainer != null) {
            post(new b(blPathwaysFadeContainer, 5));
        }
    }

    public final int u() {
        int width;
        View childAt = getChildAt(0);
        if (childAt != null && (width = childAt.getWidth() - q()) >= 0) {
            return width;
        }
        return 0;
    }

    public final View v(int i2, int i3) {
        Object next;
        in.swiggy.android.mvvm.aarch.a aVar;
        Iterator it = this.f30732e.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((q) next).f30727a != i2);
        q qVar = (q) next;
        if (qVar != null) {
            int i4 = qVar.b + i3;
            androidx.databinding.q qVar2 = this.f30731d;
            if (qVar2 != null && (aVar = (in.swiggy.android.mvvm.aarch.a) CollectionsKt.W(i4, qVar2)) != null && (aVar instanceof in.swiggy.android.blpathways.viewmodel.d)) {
                return (View) CollectionsKt.W(i4, this.f30733f);
            }
        }
        return null;
    }

    public final void w() {
        if (this.f30738k) {
            float scrollX = getScrollX();
            Iterator it = this.f30736i.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setTranslationX(scrollX);
            }
            View view = this.f30737j;
            float right = (view != null ? view.getRight() : 0) + scrollX;
            p pVar = this.b;
            if (pVar.b == right) {
                return;
            }
            pVar.b = right;
            pVar.invalidate();
        }
    }
}
