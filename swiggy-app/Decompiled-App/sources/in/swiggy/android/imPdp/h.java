package in.swiggy.android.imPdp;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52763a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f52764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f52765d;

    public /* synthetic */ h(View view, View view2, Object obj, int i2) {
        this.f52763a = i2;
        this.b = view;
        this.f52764c = view2;
        this.f52765d = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i2 = this.f52763a;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i2 = this.f52763a;
        Object obj = this.f52765d;
        View view2 = this.f52764c;
        View view3 = this.b;
        switch (i2) {
            case 0:
                view3.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = i.f52766a;
                RecyclerView recyclerView = (RecyclerView) view2;
                com.github.rubensousa.gravitysnaphelper.a aVar = (com.github.rubensousa.gravitysnaphelper.a) obj;
                if (weakHashMap.get(recyclerView) == aVar) {
                    weakHashMap.remove(recyclerView);
                    recyclerView.p0(aVar);
                }
                break;
            default:
                view3.removeOnAttachStateChangeListener(this);
                ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
                if (viewGroup != null) {
                    viewGroup.setClipChildren(false);
                }
                view2.clearAnimation();
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    layoutParams.height = -2;
                    view2.setLayoutParams(layoutParams);
                    View view4 = (View) obj;
                    if (view4 != null) {
                        ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
                        if (layoutParams2 == null) {
                            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        } else {
                            layoutParams2.height = -2;
                            view4.setLayoutParams(layoutParams2);
                        }
                    }
                }
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
