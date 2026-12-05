package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.p0;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f12315f;

    public l(ViewPager2 viewPager2) {
        this.f12315f = viewPager2;
    }

    @Override // androidx.recyclerview.widget.p0, androidx.recyclerview.widget.b2
    public final View g(d1 d1Var) {
        if (this.f12315f.e()) {
            return null;
        }
        return super.g(d1Var);
    }
}
