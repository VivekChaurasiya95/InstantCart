package in.swiggy.android.reels.databinding;

import android.view.View;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.dls.componentkit.reels.v2.FoodReelView;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public static final /* synthetic */ int y = 0;
    public final FoodReelView w;
    public long x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(0, view, gVar);
        FoodReelView foodReelView = (FoodReelView) z.x(gVar, view, 1, null, null)[0];
        this.w = foodReelView;
        this.x = -1L;
        this.w.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.x = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.x = 1L;
        }
        C();
    }
}
