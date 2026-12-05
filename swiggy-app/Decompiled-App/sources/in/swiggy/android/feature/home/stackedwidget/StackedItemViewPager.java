package in.swiggy.android.feature.home.stackedwidget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import in.swiggy.android.mxn.databinding.n2;
import in.swiggy.android.mxn.feature.stackedwidget.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class StackedItemViewPager extends FrameLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f49067j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DecelerateInterpolator f49068a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f49069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f49070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f49071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f49072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f49073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f49074h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.asynclayoutinflater.view.f f49075i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedItemViewPager(Context context) {
        super(context);
        context.getClass();
        this.f49068a = new DecelerateInterpolator();
        this.b = 500L;
        this.f49069c = 300L;
        this.f49071e = -1;
        this.f49073g = new ArrayList();
        this.f49074h = new HashMap();
        this.f49075i = new androidx.asynclayoutinflater.view.f(getContext());
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setBinding$lambda$0$0$0$0(in.swiggy.android.mvvm.base.a aVar) {
        g gVar = aVar instanceof g ? (g) aVar : null;
        if (gVar != null) {
            gVar.o.W3(true);
        }
    }

    public final FrameLayout b(String str) {
        FrameLayout frameLayout = (FrameLayout) findViewWithTag(str);
        if (frameLayout != null) {
            return frameLayout;
        }
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        frameLayout2.setBackgroundColor(0);
        frameLayout2.setTag(str);
        addView(frameLayout2);
        return frameLayout2;
    }

    public final void c() {
        LayoutInflater.from(getContext()).getClass();
        removeAllViews();
        b("0");
    }

    public final void d(in.swiggy.android.mvvm.base.a aVar, n2 n2Var) {
        aVar.getClass();
        in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = getViewMapper().get(aVar.getClass());
        if ((aVar2 != null ? Integer.valueOf(aVar2.f57892a) : null) == null || n2Var == null) {
            return;
        }
        n2Var.Z(aVar instanceof g ? (g) aVar : null);
        aVar.init();
        n2Var.j();
        n2Var.f10142e.post(new in.swiggy.android.commonsui.bindingadapters.b(20, n2Var, aVar));
    }

    @NotNull
    public final List<in.swiggy.android.mvvm.base.a> getItems() {
        return this.f49073g;
    }

    @NotNull
    public final HashMap<Class<?>, in.swiggy.android.mvvm.recyclerview.adapter.a> getViewMapper() {
        HashMap<Class<?>, in.swiggy.android.mvvm.recyclerview.adapter.a> map = this.f49072f;
        if (map != null) {
            return map;
        }
        Intrinsics.l("viewMapper");
        throw null;
    }

    public final void setAnimationDelay(long j2) {
    }

    public final void setAnimationDuration(long j2) {
        this.b = j2;
    }

    public final void setCurrentPosition(int i2) {
        int size;
        if (this.f49073g.isEmpty() || i2 < 0) {
            return;
        }
        int i3 = this.f49071e;
        this.f49071e = i2;
        FrameLayout frameLayoutB = b(String.valueOf(i2));
        int width = getWidth();
        boolean z = true;
        boolean z2 = i3 >= 0 && i3 != i2;
        FrameLayout frameLayout = z2 ? (FrameLayout) findViewWithTag(String.valueOf(i3)) : null;
        boolean z3 = this.f49070d && width > 0;
        if (i3 >= 0 && ((i3 != (size = this.f49073g.size() - 1) || i2 != 0) && ((i3 == 0 && i2 == size) || i2 <= i3))) {
            z = false;
        }
        float f2 = width;
        if (!z) {
            f2 = -f2;
        }
        float f3 = f2;
        float f4 = width;
        if (z) {
            f4 = -f4;
        }
        e eVar = new e(z2, this, frameLayoutB, frameLayout, z3, f3, f4);
        frameLayoutB.animate().cancel();
        frameLayoutB.setVisibility(0);
        int childCount = frameLayoutB.getChildCount();
        List list = this.f49073g;
        if (childCount == 0) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) list.get(i2);
            androidx.compose.material.g gVar = new androidx.compose.material.g(frameLayoutB, this, i2, eVar);
            in.swiggy.android.mvvm.recyclerview.adapter.a aVar2 = getViewMapper().get(aVar.getClass());
            this.f49075i.a(aVar2 != null ? aVar2.b : 0, this, new in.swiggy.android.feature.collection.compose.d(gVar, 11));
            return;
        }
        in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) list.get(i2);
        Object obj = this.f49074h.get(String.valueOf(frameLayoutB.hashCode()));
        d(aVar3, obj instanceof n2 ? (n2) obj : null);
        eVar.invoke();
    }

    public final void setItems(@NotNull List<? extends in.swiggy.android.mvvm.base.a> list) {
        list.getClass();
        this.f49073g = list;
    }

    public final void setSlideAnimationDuration(long j2) {
        if (j2 > 0) {
            this.f49069c = j2;
        }
    }

    public final void setSlideTransitionEnabled(boolean z) {
        this.f49070d = z;
    }

    public final void setViewMapper(@NotNull HashMap<Class<?>, in.swiggy.android.mvvm.recyclerview.adapter.a> map) {
        map.getClass();
        this.f49072f = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedItemViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f49068a = new DecelerateInterpolator();
        this.b = 500L;
        this.f49069c = 300L;
        this.f49071e = -1;
        this.f49073g = new ArrayList();
        this.f49074h = new HashMap();
        this.f49075i = new androidx.asynclayoutinflater.view.f(getContext());
        c();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedItemViewPager(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f49068a = new DecelerateInterpolator();
        this.b = 500L;
        this.f49069c = 300L;
        this.f49071e = -1;
        this.f49073g = new ArrayList();
        this.f49074h = new HashMap();
        this.f49075i = new androidx.asynclayoutinflater.view.f(getContext());
        c();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedItemViewPager(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        this.f49068a = new DecelerateInterpolator();
        this.b = 500L;
        this.f49069c = 300L;
        this.f49071e = -1;
        this.f49073g = new ArrayList();
        this.f49074h = new HashMap();
        this.f49075i = new androidx.asynclayoutinflater.view.f(getContext());
        c();
    }
}
