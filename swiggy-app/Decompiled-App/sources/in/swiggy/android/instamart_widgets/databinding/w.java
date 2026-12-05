package in.swiggy.android.instamart_widgets.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.instamart_widgets.headerwidget.HeaderWidgetSubtitleListView;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends z {
    public static final /* synthetic */ int A = 0;
    public final DlsTextView w;
    public final HeaderWidgetSubtitleListView x;
    public in.swiggy.android.instamart_widgets.headerwidget.d y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        HeaderWidgetSubtitleListView headerWidgetSubtitleListView = (HeaderWidgetSubtitleListView) objArrX[2];
        this.w = dlsTextView;
        this.x = headerWidgetSubtitleListView;
        this.z = -1L;
        this.w.setTag(null);
        ((LinearLayout) objArrX[0]).setTag(null);
        this.x.setTag(null);
        K(view);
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
        Z((in.swiggy.android.instamart_widgets.headerwidget.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.instamart_widgets.headerwidget.d dVar) {
        this.y = dVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.instamart_widgets.headerwidget.d dVar = this.y;
        long j3 = j2 & 3;
        int i3 = 0;
        String str = null;
        if (j3 != 0) {
            if (dVar != null) {
                str = dVar.f54589c;
                i2 = dVar.f54590d;
            } else {
                i2 = 0;
            }
            boolean zIsEmpty = str != null ? str.isEmpty() : false;
            if (j3 != 0) {
                j2 |= !zIsEmpty ? 8L : 4L;
            }
            if (zIsEmpty) {
                i3 = 8;
            }
        } else {
            i2 = 0;
        }
        if ((j2 & 3) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
            kotlin.jvm.internal.m.d(this.w, i3);
            this.w.setTextColor(i2);
            this.x.setVm(dVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 2L;
        }
        C();
    }
}
