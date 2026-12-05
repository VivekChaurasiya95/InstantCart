package in.swiggy.android.accounts.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.accounts.e;
import in.swiggy.android.accounts.h;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends z {
    public static final SparseIntArray z;
    public final ImageView w;
    public in.swiggy.android.accounts.viewmodel.a x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(e.accounts_fragment_container, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[1];
        this.w = imageView;
        this.y = -1L;
        constraintLayout.setTag(null);
        imageView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.accounts.viewmodel.a aVar = (in.swiggy.android.accounts.viewmodel.a) obj;
        R(0, aVar);
        this.x = aVar;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.accounts.viewmodel.a aVar = this.x;
        long j3 = 3 & j2;
        in.swiggy.android.accounts.components.ui.header.c cVar = (j3 == 0 || aVar == null) ? null : aVar.E;
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.w, cVar);
        }
        if ((j2 & 2) != 0) {
            ImageView imageView = this.w;
            com.facebook.appevents.c.W(imageView, imageView.getResources().getString(h.action_go_to_search_content_description), this.w.getResources().getString(in.swiggy.android.viewutils.h.accessibility_role_button), null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 2L;
        }
        C();
    }
}
