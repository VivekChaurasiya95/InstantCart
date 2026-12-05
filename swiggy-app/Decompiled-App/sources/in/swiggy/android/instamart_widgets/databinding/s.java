package in.swiggy.android.instamart_widgets.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.z;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends z {
    public final LinearLayout w;
    public in.swiggy.android.instamart_widgets.multivariant.viewmodel.f x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        LinearLayout linearLayout = (LinearLayout) z.x(gVar, view, 1, null, null)[0];
        this.w = linearLayout;
        this.y = -1L;
        linearLayout.setTag(null);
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
        Z((in.swiggy.android.instamart_widgets.multivariant.viewmodel.f) obj);
        return true;
    }

    public final void Z(in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVar) {
        this.x = fVar;
        synchronized (this) {
            this.y |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        HashMap map;
        in.swiggy.android.commonsui.view.decorations.d dVar;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVar = this.x;
        long j3 = j2 & 7;
        ObservableArrayList observableArrayList = null;
        if (j3 != 0) {
            if (fVar != null) {
                observableArrayList = fVar.y;
                map = (HashMap) fVar.x.getF87262a();
                dVar = fVar.f54709m;
            } else {
                map = null;
                dVar = null;
            }
            T(0, observableArrayList);
        } else {
            map = null;
            dVar = null;
        }
        if (j3 != 0) {
            in.swiggy.android.listingkit.e.o(this.w, observableArrayList, map, dVar);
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
