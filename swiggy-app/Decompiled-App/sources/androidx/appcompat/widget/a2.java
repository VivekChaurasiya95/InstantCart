package androidx.appcompat.widget;

import android.database.DataSetObserver;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import in.swiggy.android.commonsui.viewpager.indicatordots.WormDotsIndicator;

/* JADX INFO: loaded from: classes3.dex */
public final class a2 extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f636a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a2(Object obj, int i2) {
        this.f636a = i2;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        int i2 = this.f636a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                d2 d2Var = (d2) obj;
                if (d2Var.y.isShowing()) {
                    d2Var.m();
                }
                break;
            case 1:
                ((ViewPager) obj).f();
                break;
            case 2:
                ((TabLayout) obj).i();
                break;
            default:
                super.onChanged();
                int i3 = WormDotsIndicator.q;
                ((WormDotsIndicator) obj).d();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        int i2 = this.f636a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((d2) obj).dismiss();
                break;
            case 1:
                ((ViewPager) obj).f();
                break;
            case 2:
                ((TabLayout) obj).i();
                break;
            default:
                super.onInvalidated();
                break;
        }
    }
}
