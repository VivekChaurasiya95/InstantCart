package in.swiggy.android.widget.commons.databinding;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.z;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.fonts.Font;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends z {
    public final AppCompatTextView w;
    public in.swiggy.android.widget.commons.offers.d x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        AppCompatTextView appCompatTextView = (AppCompatTextView) z.x(gVar, view, 1, null, null)[0];
        this.w = appCompatTextView;
        this.y = -1L;
        appCompatTextView.setTag(null);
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
        Z((in.swiggy.android.widget.commons.offers.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.commons.offers.d dVar) {
        this.x = dVar;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Font font;
        int i2;
        boolean z;
        int iN;
        String str;
        String str2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.widget.commons.offers.d dVar = this.x;
        long j3 = j2 & 3;
        if (j3 == 0 || dVar == null) {
            font = null;
            i2 = 0;
            z = false;
            iN = 0;
            str = null;
            str2 = null;
        } else {
            i2 = dVar.f69619c;
            z = dVar.f69621e;
            font = Font.CondensedBlack;
            iN = dVar.f69618a.n(in.swiggy.android.commonsui.ui.g.dimen_10dp);
            str2 = dVar.f69620d;
            str = dVar.b;
        }
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.w, font);
            com.bumptech.glide.d.y0(this.w, str);
            this.w.setTextColor(i2);
            this.w.setTextSize(0, iN);
            com.facebook.appevents.c.z0(this.w, z);
            AppCompatTextView appCompatTextView = this.w;
            appCompatTextView.getClass();
            if (str2 != null) {
                try {
                    appCompatTextView.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(str2)));
                } catch (Exception e2) {
                    w.l("BindingAdapters", e2);
                }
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
            this.y = 2L;
        }
        C();
    }
}
