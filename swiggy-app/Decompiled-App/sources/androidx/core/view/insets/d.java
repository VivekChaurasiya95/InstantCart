package androidx.core.view.insets;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.o;
import androidx.camera.camera2.internal.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d extends FrameLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f9945c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9946a;
    public c b;

    public d(Context context, List list) {
        super(context);
        this.f9946a = new ArrayList();
        setProtections(list);
    }

    private g getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(androidx.core.e.tag_system_bar_state_monitor);
        if (tag instanceof g) {
            return (g) tag;
        }
        g gVar = new g(viewGroup);
        viewGroup.setTag(androidx.core.e.tag_system_bar_state_monitor, gVar);
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x009a  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ac A[LOOP:0: B:6:0x0023->B:26:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b5 A[SYNTHETIC] */
    public final void a() {
        int i2;
        int i3;
        int i4;
        FrameLayout.LayoutParams layoutParams;
        View view;
        androidx.work.impl.model.c cVar;
        ArrayList arrayList = this.f9946a;
        if (arrayList.isEmpty()) {
            return;
        }
        this.b = new c(getOrInstallSystemBarStateMonitor(), arrayList);
        int childCount = getChildCount();
        int size = this.b.f9940a.size();
        for (int i5 = 0; i5 < size; i5++) {
            a aVar = (a) this.b.f9940a.get(i5);
            Context context = getContext();
            int i6 = i5 + childCount;
            b bVar = aVar.b;
            int i7 = aVar.f9925a;
            int i8 = -1;
            if (i7 != 1) {
                if (i7 == 2) {
                    i4 = bVar.b;
                    i3 = 48;
                } else if (i7 == 4) {
                    i2 = bVar.f9932a;
                    i3 = 5;
                } else if (i7 != 8) {
                    com.google.gson.internal.c.t(l.i(i7, "Unexpected side: "));
                    return;
                } else {
                    i4 = bVar.b;
                    i3 = 80;
                }
                layoutParams = new FrameLayout.LayoutParams(i8, i4, i3);
                androidx.core.graphics.c cVar2 = bVar.f9933c;
                layoutParams.leftMargin = cVar2.f9751a;
                layoutParams.topMargin = cVar2.b;
                layoutParams.rightMargin = cVar2.f9752c;
                layoutParams.bottomMargin = cVar2.f9753d;
                view = new View(context);
                view.setTag(f9945c);
                view.setTranslationX(bVar.f9936f);
                view.setTranslationY(bVar.f9937g);
                view.setAlpha(bVar.f9938h);
                view.setVisibility(bVar.f9934d ? 0 : 4);
                view.setBackground(bVar.f9935e);
                cVar = new androidx.work.impl.model.c(layoutParams, view);
                if (bVar.f9939i == null) {
                    defpackage.e.f("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
                    return;
                } else {
                    bVar.f9939i = cVar;
                    addView(view, i6, layoutParams);
                }
            } else {
                i2 = bVar.f9932a;
                i3 = 3;
            }
            i8 = i2;
            i4 = -1;
            layoutParams = new FrameLayout.LayoutParams(i8, i4, i3);
            androidx.core.graphics.c cVar3 = bVar.f9933c;
            layoutParams.leftMargin = cVar3.f9751a;
            layoutParams.topMargin = cVar3.b;
            layoutParams.rightMargin = cVar3.f9752c;
            layoutParams.bottomMargin = cVar3.f9753d;
            view = new View(context);
            view.setTag(f9945c);
            view.setTranslationX(bVar.f9936f);
            view.setTranslationY(bVar.f9937g);
            view.setAlpha(bVar.f9938h);
            view.setVisibility(bVar.f9934d ? 0 : 4);
            view.setBackground(bVar.f9935e);
            cVar = new androidx.work.impl.model.c(layoutParams, view);
            if (bVar.f9939i == null) {
                defpackage.e.f("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
                return;
            } else {
                bVar.f9939i = cVar;
                addView(view, i6, layoutParams);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != f9945c) {
            c cVar = this.b;
            int childCount = getChildCount() - (cVar != null ? cVar.f9940a.size() : 0);
            if (i2 > childCount || i2 < 0) {
                i2 = childCount;
            }
        }
        super.addView(view, i2, layoutParams);
    }

    public final void b() {
        c cVar;
        if (this.b != null) {
            removeViews(getChildCount() - this.b.f9940a.size(), this.b.f9940a.size());
            int size = this.b.f9940a.size();
            int i2 = 0;
            while (true) {
                cVar = this.b;
                if (i2 >= size) {
                    break;
                }
                ((a) cVar.f9940a.get(i2)).b.f9939i = null;
                i2++;
            }
            ArrayList arrayList = cVar.f9940a;
            if (!cVar.f9944f) {
                cVar.f9944f = true;
                cVar.b.b.remove(cVar);
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ((a) arrayList.get(size2)).f9928e = null;
                }
                arrayList.clear();
            }
            this.b = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b != null) {
            b();
        }
        a();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(androidx.core.e.tag_system_bar_state_monitor);
        if (tag instanceof g) {
            g gVar = (g) tag;
            if (gVar.b.isEmpty()) {
                gVar.f9950a.post(new o(gVar, 20));
                viewGroup.setTag(androidx.core.e.tag_system_bar_state_monitor, null);
            }
        }
    }

    public void setProtections(List<a> list) {
        ArrayList arrayList = this.f9946a;
        arrayList.clear();
        arrayList.addAll(list);
        if (isAttachedToWindow()) {
            b();
            a();
            requestApplyInsets();
        }
    }
}
