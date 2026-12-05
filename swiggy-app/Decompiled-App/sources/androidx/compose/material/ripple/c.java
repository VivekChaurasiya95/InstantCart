package androidx.compose.material.ripple;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.ui.s;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5947a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f5948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f5949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5950e;

    public c(Context context) {
        super(context);
        this.f5947a = 5;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f5948c = arrayList2;
        this.f5949d = new d();
        setClipChildren(false);
        e eVar = new e(context);
        addView(eVar);
        arrayList.add(eVar);
        arrayList2.add(eVar);
        this.f5950e = 1;
        setTag(s.hide_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
