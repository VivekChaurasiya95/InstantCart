package in.swiggy.android.foodcartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends z {
    public static final SparseIntArray z;
    public final FrameLayout w;
    public in.swiggy.android.menu.componentviewmodel.pop.b x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.foodcartcommons.c.nudge_confetti_view, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, z);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.w = frameLayout;
        this.y = -1L;
        frameLayout.setTag(null);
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
        Z((in.swiggy.android.menu.componentviewmodel.pop.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.componentviewmodel.pop.b bVar) {
        this.x = bVar;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Function0 function0O4;
        boolean z2;
        FrameLayout frameLayout;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.menu.componentviewmodel.pop.b bVar = this.x;
        long j3 = j2 & 7;
        ObservableBoolean observableBoolean = null;
        if (j3 != 0) {
            if (bVar != null) {
                function0O4 = bVar.o4();
                observableBoolean = bVar.C;
            } else {
                function0O4 = null;
            }
            R(0, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            }
            if (j3 != 0) {
                frameLayout = this.w;
                frameLayout.getClass();
                function0O4.getClass();
                if (z2) {
                    frameLayout.setVisibility(4);
                } else {
                    frameLayout.setVisibility(0);
                    frameLayout.post(new in.swiggy.android.commonsui.bindingadapters.b(1, frameLayout, function0O4));
                }
            }
        }
        function0O4 = null;
        z2 = false;
        if (j3 != 0) {
            frameLayout = this.w;
            frameLayout.getClass();
            function0O4.getClass();
            if (z2) {
                frameLayout.setVisibility(4);
            } else {
                frameLayout.setVisibility(0);
                frameLayout.post(new in.swiggy.android.commonsui.bindingadapters.b(1, frameLayout, function0O4));
            }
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
            this.y = 4L;
        }
        C();
    }
}
