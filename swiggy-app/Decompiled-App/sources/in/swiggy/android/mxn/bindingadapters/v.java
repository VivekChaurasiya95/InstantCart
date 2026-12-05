package in.swiggy.android.mxn.bindingadapters;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final class v implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58359a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.snackbar.helpers.e f58360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f58361d;

    public /* synthetic */ v(View view, in.swiggy.dls.componentkit.snackbar.helpers.e eVar, View view2, int i2) {
        this.f58359a = i2;
        this.b = view;
        this.f58360c = eVar;
        this.f58361d = view2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i2 = this.f58359a;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i2 = this.f58359a;
        View view2 = this.f58361d;
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.f58360c;
        View view3 = this.b;
        switch (i2) {
            case 0:
                view3.removeOnAttachStateChangeListener(this);
                eVar.b();
                view2.setTag(in.swiggy.android.mxn.k.snack_bar_component_tag_key, null);
                break;
            default:
                view3.removeOnAttachStateChangeListener(this);
                eVar.b();
                view2.setTag(in.swiggy.android.widget_instamart_item.e.snack_bar_component_tag_key, null);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
