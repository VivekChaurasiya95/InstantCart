package in.swiggy.android.mvvm.bindingadapters;

import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.s;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f57531a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f57532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f57533d;

    public f(int i2, View view, boolean z, boolean z2) {
        this.f57531a = z;
        this.b = z2;
        this.f57532c = i2;
        this.f57533d = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        float f2;
        view.removeOnLayoutChangeListener(this);
        if (this.f57531a) {
            return;
        }
        int i10 = this.f57532c;
        boolean z = this.b;
        View view2 = this.f57533d;
        if (z) {
            f2 = -i10;
        } else {
            int height = view2.getHeight();
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            f2 = (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0) + height;
        }
        Object tag = view2.getTag(s.fab_translation_initialized);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Object tag2 = view2.getTag(s.fab_last_visible);
        Boolean bool2 = tag2 instanceof Boolean ? (Boolean) tag2 : null;
        Object tag3 = view2.getTag(s.fab_last_offset);
        Integer num = tag3 instanceof Integer ? (Integer) tag3 : null;
        boolean z2 = Math.abs(view2.getTranslationY() - f2) >= 0.5f || !Intrinsics.e(bool2, Boolean.valueOf(z)) || num == null || num.intValue() != i10;
        if (!zBooleanValue) {
            view2.setTranslationY(f2);
            view2.setTag(s.fab_translation_initialized, Boolean.TRUE);
        } else if (z2) {
            view2.animate().translationY(f2).setDuration(200L).start();
        }
        view2.setTag(s.fab_last_visible, Boolean.valueOf(z));
        view2.setTag(s.fab_last_offset, Integer.valueOf(i10));
    }
}
