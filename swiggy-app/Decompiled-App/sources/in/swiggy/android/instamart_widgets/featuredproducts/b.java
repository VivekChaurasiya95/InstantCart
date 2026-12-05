package in.swiggy.android.instamart_widgets.featuredproducts;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f54534a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View.OnLayoutChangeListener f54535c;

    public b(l lVar, boolean z) {
        lVar.getClass();
        this.f54534a = lVar;
        this.b = z;
    }

    public final void a(View view) {
        if (view.getTag(in.swiggy.android.instamart_widgets.e.instaup_dw_attach_listener) == this && view.isAttachedToWindow()) {
            Rect rect = new Rect();
            boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
            int height = view.getHeight();
            int iD = 0;
            if (globalVisibleRect && height > 0) {
                iD = r.d((rect.height() * 100) / height, 0, 100);
            }
            this.f54534a.v(iD);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(final View view) {
        view.getClass();
        boolean z = this.b;
        l lVar = this.f54534a;
        if (z) {
            lVar.p();
            this.b = false;
        }
        lVar.w(true);
        View.OnLayoutChangeListener onLayoutChangeListener = this.f54535c;
        if (onLayoutChangeListener != null) {
            view.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        this.f54535c = null;
        if (view.isLaidOut() && !view.isLayoutRequested()) {
            a(view);
            return;
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        View.OnLayoutChangeListener onLayoutChangeListener2 = new View.OnLayoutChangeListener() { // from class: in.swiggy.android.instamart_widgets.featuredproducts.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                Object obj = ref$ObjectRef2.f87429a;
                if (obj == null) {
                    Intrinsics.l("listener");
                    throw null;
                }
                View view3 = view;
                view3.removeOnLayoutChangeListener((View.OnLayoutChangeListener) obj);
                b bVar = this;
                View.OnLayoutChangeListener onLayoutChangeListener3 = bVar.f54535c;
                Object obj2 = ref$ObjectRef2.f87429a;
                if (obj2 == null) {
                    Intrinsics.l("listener");
                    throw null;
                }
                if (onLayoutChangeListener3 == ((View.OnLayoutChangeListener) obj2)) {
                    bVar.f54535c = null;
                }
                bVar.a(view3);
            }
        };
        ref$ObjectRef.f87429a = onLayoutChangeListener2;
        this.f54535c = onLayoutChangeListener2;
        view.addOnLayoutChangeListener(onLayoutChangeListener2);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getClass();
        View.OnLayoutChangeListener onLayoutChangeListener = this.f54535c;
        if (onLayoutChangeListener != null) {
            view.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        this.f54535c = null;
        l lVar = this.f54534a;
        lVar.v(0);
        lVar.w(false);
        this.b = true;
    }
}
