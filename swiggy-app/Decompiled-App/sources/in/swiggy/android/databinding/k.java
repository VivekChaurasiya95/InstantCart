package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends androidx.databinding.z implements in.swiggy.android.generated.callback.a {
    public static final SparseIntArray D;
    public final ConstraintLayout A;
    public final in.swiggy.android.dish.databinding.w0 B;
    public long C;
    public final DlsTextView w;
    public final AppCompatImageView x;
    public final RecyclerView y;
    public in.swiggy.android.feature.search.aisuggestions.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.trailing_arrow, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, D);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        RecyclerView recyclerView = (RecyclerView) objArrX[4];
        this.w = dlsTextView;
        this.x = appCompatImageView;
        this.y = recyclerView;
        this.C = -1L;
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        this.A = constraintLayout;
        constraintLayout.setTag(null);
        recyclerView.setTag(null);
        K(view);
        this.B = new in.swiggy.android.dish.databinding.w0(this, 17);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.feature.search.aisuggestions.b) obj;
        synchronized (this) {
            this.C |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // in.swiggy.android.generated.callback.a, in.swiggy.android.instamart_widgets.generated.callback.a
    public final Unit a() {
        in.swiggy.android.feature.search.aisuggestions.a aVar;
        in.swiggy.android.feature.search.aisuggestions.b bVar = this.z;
        if (bVar == null || (aVar = (in.swiggy.android.feature.search.aisuggestions.a) CollectionsKt.firstOrNull(bVar.f50171e)) == null) {
            return null;
        }
        aVar.onClick();
        return null;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        ArrayList arrayList;
        TextColor textColor;
        int i2;
        in.swiggy.android.widget.item.label.d dVar;
        SearchLabel searchLabel;
        int i3;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        in.swiggy.android.feature.search.aisuggestions.b bVar = this.z;
        String text = null;
        HashMap map = (j2 & 2) != 0 ? (HashMap) in.swiggy.android.feature.search.aisuggestions.d.f50179a.getF87262a() : null;
        long j4 = j2 & 3;
        int i4 = 0;
        if (j4 != 0) {
            if (bVar != null) {
                arrayList = bVar.f50171e;
                dVar = bVar.f50170d;
            } else {
                dVar = null;
                arrayList = null;
            }
            if (dVar != null) {
                textColor = dVar.u;
                i3 = dVar.H;
                searchLabel = dVar.f74488h;
            } else {
                searchLabel = null;
                textColor = null;
                i3 = 0;
            }
            boolean z = dVar != null;
            if (j4 != 0) {
                j2 |= z ? 8L : 4L;
            }
            text = searchLabel != null ? searchLabel.getText() : null;
            i2 = z ? 0 : 8;
            i4 = i3;
        } else {
            j3 = 0;
            arrayList = null;
            textColor = null;
            i2 = 0;
        }
        if ((j2 & 3) != j3) {
            if (androidx.databinding.z.p >= 4) {
                this.w.setContentDescription(text);
            }
            this.w.setMaxLines(i4);
            com.bumptech.glide.d.y0(this.w, text);
            kotlin.jvm.internal.m.d(this.w, i2);
            this.w.setTextColor(textColor);
            kotlin.jvm.internal.m.d(this.x, i2);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, arrayList);
        }
        if ((j2 & 2) != j3) {
            com.facebook.appevents.c.o0(this.A, this.B);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, false, null, null, 0, 0, null, false, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 2L;
        }
        C();
    }
}
