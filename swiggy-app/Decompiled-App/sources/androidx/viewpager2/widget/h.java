package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.f1;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f1 {
    @Override // androidx.recyclerview.widget.f1
    public final void a(View view) {
    }

    @Override // androidx.recyclerview.widget.f1
    public final void b(View view) {
        e1 e1Var = (e1) view.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) e1Var).width == -1 && ((ViewGroup.MarginLayoutParams) e1Var).height == -1) {
            return;
        }
        defpackage.e.f("Pages must fill the whole ViewPager2 (use match_parent)");
    }
}
