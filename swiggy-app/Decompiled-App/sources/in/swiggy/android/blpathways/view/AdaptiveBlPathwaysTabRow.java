package in.swiggy.android.blpathways.view;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.foundation.gestures.k0;
import androidx.core.view.z;
import com.swiggy.gandalf.widgets.v2.BlPathwaysWidget;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AdaptiveBlPathwaysTabRow extends FrameLayout implements s, in.swiggy.android.blpathways.viewmodel.a {
    public static final /* synthetic */ int o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30650a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r f30653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r f30654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r f30655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f30656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k0 f30657i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f30658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashSet f30659k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f30660l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f30661m;
    public boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptiveBlPathwaysTabRow(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f30650a = getPaddingStart();
        this.b = getPaddingTop();
        this.f30651c = getPaddingEnd();
        this.f30652d = getPaddingBottom();
        this.f30658j = new LinkedHashSet();
        this.f30659k = new LinkedHashSet();
        setPaddingRelative(0, 0, 0, 0);
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final void a(f fVar) {
        r rVar;
        fVar.getClass();
        if (!this.f30658j.add(fVar) || (rVar = this.f30655g) == null) {
            return;
        }
        rVar.a(fVar);
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final void b(int i2) {
        r rVar = this.f30655g;
        if (rVar != null) {
            rVar.b(i2);
        }
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final void c(int i2, TimeInterpolator timeInterpolator, long j2) {
        timeInterpolator.getClass();
        r rVar = this.f30655g;
        if (rVar != null) {
            rVar.c(i2, timeInterpolator, j2);
        }
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final boolean d(int i2) {
        r rVar = this.f30655g;
        return rVar != null && rVar.d(i2);
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final void e(l lVar) {
        z.a(this, new c(this, lVar, 0));
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final View f(int i2) {
        r rVar = this.f30655g;
        if (rVar != null) {
            return rVar.v(i2, -1);
        }
        return null;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final boolean g(int i2) {
        r rVar = this.f30655g;
        return rVar != null && rVar.g(i2);
    }

    @Override // in.swiggy.android.blpathways.view.s
    public boolean getCenterIndicatorOnTab() {
        return this.f30655g == this.f30654f;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public int getContentPaddingEnd() {
        r rVar = this.f30655g;
        return rVar != null ? rVar.getContentPaddingEnd() : this.f30651c;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public int getContentPaddingStart() {
        r rVar = this.f30655g;
        return rVar != null ? rVar.getContentPaddingStart() : this.f30650a;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public float getFadeStartX() {
        r rVar = this.f30655g;
        return rVar != null ? rVar.getFadeStartX() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    @Override // in.swiggy.android.blpathways.view.s
    @NotNull
    public View getRowView() {
        return this;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public int getTabCount() {
        r rVar = this.f30655g;
        if (rVar != null) {
            return rVar.getTabCount();
        }
        return 0;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public int getViewportWidth() {
        return getWidth();
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final void h(f fVar) {
        fVar.getClass();
        this.f30658j.remove(fVar);
        r rVar = this.f30653e;
        if (rVar != null) {
            rVar.h(fVar);
        }
        r rVar2 = this.f30654f;
        if (rVar2 != null) {
            rVar2.h(fVar);
        }
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final int i(int i2) {
        r rVar = this.f30655g;
        if (rVar != null) {
            return rVar.i(i2);
        }
        return 0;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final View j(int i2) {
        r rVar = this.f30655g;
        if (rVar != null) {
            return rVar.j(i2);
        }
        return null;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final boolean k(Function0 function0) {
        return post(new b((l) function0, 0));
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final View l(int i2) {
        r rVar = this.f30655g;
        if (rVar != null) {
            return rVar.v(i2, 1);
        }
        return null;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final boolean m() {
        return this.f30655g == this.f30654f;
    }

    @Override // in.swiggy.android.blpathways.view.s
    public final int n(int i2) {
        r rVar = this.f30655g;
        if (rVar != null) {
            return rVar.n(i2);
        }
        return -1;
    }

    public final void o(boolean z) {
        boolean z2;
        Iterator it = this.f30659k.iterator();
        int i2 = 0;
        loop0: while (true) {
            z2 = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                } else if (((VerticalBlPathwaysView) it.next()).k(this.f30660l) || z2) {
                    z2 = true;
                }
            }
        }
        if (z2 || z) {
            q();
            n nVar = this.f30656h;
            if (nVar != null) {
                nVar.c();
            }
            if (z) {
                postOnAnimation(new a(this, i2));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        k0 k0Var = this.f30657i;
        if (k0Var != null) {
            k0Var.f3388c = new WeakReference(this);
            setVerticalIconScrollOffset(k0Var.b);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        k0 k0Var = this.f30657i;
        if (k0Var != null) {
            WeakReference weakReference = (WeakReference) k0Var.f3388c;
            if ((weakReference != null ? (in.swiggy.android.blpathways.viewmodel.a) weakReference.get() : null) == this) {
                k0Var.f3388c = null;
            }
        }
        super.onDetachedFromWindow();
    }

    public final void p(r rVar) {
        rVar.getRowView().setPaddingRelative(this.f30650a, this.b, this.f30651c, this.f30652d);
        rVar.getRowView().setVisibility(8);
        addView(rVar.getRowView(), new FrameLayout.LayoutParams(-1, -2));
        if (this.f30661m) {
            rVar.f30740m = true;
        }
    }

    public final void q() {
        View rowView;
        r rVar = this.f30655g;
        if (rVar != null && (rowView = rVar.getRowView()) != null) {
            rowView.forceLayout();
        }
        forceLayout();
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.forceLayout();
        }
        requestLayout();
    }

    public final void setIndicatorController$blpathways(n nVar) {
        this.f30656h = nVar;
        r rVar = this.f30655g;
        if (rVar != null) {
            rVar.setIndicatorController(nVar);
        }
    }

    public final void setItems(androidx.databinding.q qVar) {
        r rVar;
        if (qVar == null) {
            r rVar2 = this.f30655g;
            if (rVar2 != null) {
                rVar2.setItems(null);
            }
            n nVar = this.f30656h;
            if (nVar != null) {
                nVar.c();
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : qVar) {
            if (obj instanceof in.swiggy.android.blpathways.viewmodel.c) {
                arrayList.add(obj);
            }
        }
        in.swiggy.android.blpathways.viewmodel.c cVar = (in.swiggy.android.blpathways.viewmodel.c) CollectionsKt.firstOrNull(arrayList);
        boolean zE = Intrinsics.e(cVar != null ? cVar.o : null, BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE);
        if (zE) {
            rVar = this.f30654f;
            if (rVar == null) {
                Context context = getContext();
                context.getClass();
                rVar = new r(context, 6);
                this.f30654f = rVar;
                p(rVar);
            }
        } else {
            rVar = this.f30653e;
            if (rVar == null) {
                Context context2 = getContext();
                context2.getClass();
                rVar = new r(context2, 14);
                this.f30653e = rVar;
                p(rVar);
            }
        }
        r rVar3 = this.f30655g;
        if (rVar3 != rVar) {
            LinkedHashSet linkedHashSet = this.f30658j;
            if (rVar3 != null) {
                rVar3.setItems(null);
                rVar3.setIndicatorController(null);
                rVar3.getRowView().setVisibility(8);
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    rVar3.h((f) it.next());
                }
            }
            this.f30655g = rVar;
            rVar.getRowView().setVisibility(0);
            rVar.setIndicatorController(this.f30656h);
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                rVar.a((f) it2.next());
            }
        }
        rVar.setItems(qVar);
        if (zE) {
            rVar.post(new b(new t(2, this), 3));
        }
        n nVar2 = this.f30656h;
        if (nVar2 != null) {
            nVar2.c();
        }
        if (this.n) {
            return;
        }
        this.n = true;
        post(new a(this, 1));
    }

    @Override // in.swiggy.android.blpathways.viewmodel.a
    public void setVerticalIconScrollOffset(int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        boolean z = this.f30660l == i2;
        this.f30660l = i2;
        if (this.f30655g == this.f30654f) {
            o(z);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptiveBlPathwaysTabRow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptiveBlPathwaysTabRow(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ AdaptiveBlPathwaysTabRow(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
