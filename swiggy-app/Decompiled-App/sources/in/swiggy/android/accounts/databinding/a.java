package in.swiggy.android.accounts.databinding;

import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.accounts.h;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.network.interceptors.v;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends z {
    public final DlsTextView A;
    public in.swiggy.android.accounts.help.b B;
    public com.example.widget_inline_filters.databinding.b C;
    public long D;
    public final DlsTextView w;
    public final DlsIcon x;
    public final LinearLayout y;
    public final LinearLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsIcon dlsIcon = (DlsIcon) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = dlsTextView;
        this.x = dlsIcon;
        this.y = linearLayout;
        this.z = linearLayout2;
        this.A = dlsTextView2;
        this.D = -1L;
        dlsTextView.setTag(null);
        dlsIcon.setTag(null);
        linearLayout.setTag(null);
        linearLayout2.setTag(null);
        dlsTextView2.setTag(null);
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
            this.D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.accounts.help.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.accounts.help.b bVar) {
        this.B = bVar;
        synchronized (this) {
            this.D |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        String str;
        Function0 function0;
        IconColor iconColor;
        float dimension;
        com.example.widget_inline_filters.databinding.b bVar;
        boolean z2;
        boolean z3;
        boolean z4;
        Resources resources;
        int i2;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        in.swiggy.android.accounts.help.b bVar2 = this.B;
        long j4 = 7;
        long j5 = 6;
        boolean z5 = false;
        ThemeType themeType = null;
        if ((j2 & 7) != 0) {
            long j6 = j2 & 6;
            if (j6 != 0) {
                if (bVar2 != null) {
                    bVar = this.C;
                    if (bVar == null) {
                        bVar = new com.example.widget_inline_filters.databinding.b(1);
                        this.C = bVar;
                    }
                    bVar.b = bVar2;
                    z = bVar2.f29623i;
                    z4 = bVar2.f29616a;
                    z3 = bVar2.f29617c;
                    str = bVar2.f29624j;
                    function0 = bVar2.f29621g;
                    iconColor = bVar2.f29620f;
                } else {
                    z3 = false;
                    z = false;
                    z4 = false;
                    str = null;
                    function0 = null;
                    iconColor = null;
                    bVar = null;
                }
                if (j6 != 0) {
                    j2 |= z ? 16L : 8L;
                }
                LinearLayout linearLayout = this.y;
                if (z) {
                    resources = linearLayout.getResources();
                    i2 = in.swiggy.android.commonsui.ui.g.dimen_9dp;
                } else {
                    resources = linearLayout.getResources();
                    i2 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                }
                dimension = resources.getDimension(i2);
                z2 = z3 & z4;
            } else {
                j3 = 0;
                j4 = 7;
                j5 = 6;
                z2 = false;
                z = false;
                str = null;
                function0 = null;
                iconColor = null;
                dimension = 0.0f;
                bVar = null;
            }
            ObservableField observableField = bVar2 != null ? bVar2.f29622h : null;
            R(0, observableField);
            themeType = observableField != null ? (ThemeType) observableField.e() : null;
            z5 = z2;
        } else {
            j3 = 0;
            j4 = 7;
            j5 = 6;
            z = false;
            str = null;
            function0 = null;
            iconColor = null;
            dimension = 0.0f;
            bVar = null;
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.cloudbridge.c.b0(this.w, themeType);
        }
        if ((4 & j2) != j3) {
            DlsTextView dlsTextView = this.w;
            com.facebook.appevents.c.W(dlsTextView, dlsTextView.getResources().getString(h.track_help), null, null, null, null);
            DlsTextView dlsTextView2 = this.A;
            com.facebook.appevents.c.W(dlsTextView2, dlsTextView2.getResources().getString(h.open_threads), null, null, null, null);
        }
        if ((j2 & j5) != j3) {
            com.facebook.appevents.c.o0(this.x, function0);
            com.facebook.appevents.c.d0(this.x, iconColor);
            v.B(this.y, dimension);
            com.facebook.appevents.c.o0(this.z, bVar);
            com.facebook.appevents.c.z0(this.z, z5);
            com.bumptech.glide.d.y0(this.A, str);
            com.facebook.appevents.c.z0(this.A, z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 4L;
        }
        C();
    }
}
