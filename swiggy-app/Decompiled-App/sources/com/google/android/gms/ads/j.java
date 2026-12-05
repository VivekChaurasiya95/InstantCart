package com.google.android.gms.ads;

import android.content.Context;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.client.a2;
import com.google.android.gms.ads.internal.client.b2;
import com.google.android.gms.ads.internal.client.j0;
import com.google.android.gms.ads.internal.client.n2;
import com.google.android.gms.ads.internal.client.r2;
import com.google.android.gms.ads.internal.client.s1;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzbph;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f20226a;

    public j(Context context) {
        super(context);
        b2 b2Var = new b2();
        b2Var.f20061c = new zzbph();
        b2Var.f20063e = new w();
        b2Var.f20064f = new a2(b2Var);
        b2Var.f20071m = this;
        b2Var.f20062d = r2.f20129a;
        b2Var.f20069k = null;
        new AtomicBoolean(false);
        this.f20226a = b2Var;
    }

    @NonNull
    public b getAdListener() {
        return (b) this.f20226a.f20066h;
    }

    public g getAdSize() {
        zzr zzrVarZzg;
        b2 b2Var = this.f20226a;
        b2Var.getClass();
        try {
            j0 j0Var = (j0) b2Var.f20069k;
            if (j0Var != null && (zzrVarZzg = j0Var.zzg()) != null) {
                return new g(zzrVarZzg.f20188e, zzrVarZzg.b, zzrVarZzg.f20185a);
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
        g[] gVarArr = (g[]) b2Var.f20067i;
        if (gVarArr != null) {
            return gVarArr[0];
        }
        return null;
    }

    @NonNull
    public String getAdUnitId() {
        j0 j0Var;
        b2 b2Var = this.f20226a;
        if (b2Var.f20060a == null && (j0Var = (j0) b2Var.f20069k) != null) {
            try {
                b2Var.f20060a = j0Var.zzr();
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            }
        }
        return b2Var.f20060a;
    }

    public p getOnPaidEventListener() {
        this.f20226a.getClass();
        return null;
    }

    public u getResponseInfo() {
        s1 s1VarZzk;
        b2 b2Var = this.f20226a;
        b2Var.getClass();
        try {
            j0 j0Var = (j0) b2Var.f20069k;
            s1VarZzk = j0Var != null ? j0Var.zzk() : null;
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
        if (s1VarZzk != null) {
            return new u(s1VarZzk);
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i6 = ((i4 - i2) - measuredWidth) / 2;
        int i7 = ((i5 - i3) - measuredHeight) / 2;
        childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        g adSize;
        int measuredHeight;
        int iApplyDimension;
        int iApplyDimension2;
        int i4;
        int measuredWidth = 0;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            try {
                adSize = getAdSize();
            } catch (NullPointerException e2) {
                com.google.android.gms.ads.internal.util.client.e.d("Unable to retrieve ad size.", e2);
                adSize = null;
            }
            if (adSize != null) {
                Context context = getContext();
                int i5 = adSize.f20036a;
                if (i5 == -3) {
                    iApplyDimension = -1;
                } else if (i5 != -1) {
                    com.google.android.gms.ads.internal.util.client.c cVar = com.google.android.gms.ads.internal.client.u.f20132e.f20133a;
                    iApplyDimension = (int) TypedValue.applyDimension(1, i5, context.getResources().getDisplayMetrics());
                } else {
                    iApplyDimension = context.getResources().getDisplayMetrics().widthPixels;
                }
                int i6 = adSize.b;
                if (i6 == -4 || i6 == -3) {
                    iApplyDimension2 = -1;
                } else if (i6 != -2) {
                    com.google.android.gms.ads.internal.util.client.c cVar2 = com.google.android.gms.ads.internal.client.u.f20132e.f20133a;
                    iApplyDimension2 = (int) TypedValue.applyDimension(1, i6, context.getResources().getDisplayMetrics());
                } else {
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    float f2 = displayMetrics.heightPixels;
                    float f3 = displayMetrics.density;
                    int i7 = (int) (f2 / f3);
                    if (i7 <= 400) {
                        i4 = 32;
                    } else {
                        i4 = i7 <= 720 ? 50 : 90;
                    }
                    iApplyDimension2 = (int) (i4 * f3);
                }
                measuredHeight = iApplyDimension2;
                measuredWidth = iApplyDimension;
            } else {
                measuredHeight = 0;
            }
        } else {
            measureChild(childAt, i2, i3);
            measuredWidth = childAt.getMeasuredWidth();
            measuredHeight = childAt.getMeasuredHeight();
        }
        setMeasuredDimension(View.resolveSize(Math.max(measuredWidth, getSuggestedMinimumWidth()), i2), View.resolveSize(Math.max(measuredHeight, getSuggestedMinimumHeight()), i3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdListener(@NonNull b bVar) {
        b2 b2Var = this.f20226a;
        b2Var.f20066h = bVar;
        a2 a2Var = (a2) b2Var.f20064f;
        synchronized (a2Var.f20057a) {
            a2Var.b = bVar;
        }
        if (bVar == 0) {
            b2Var.g(null);
            return;
        }
        if (bVar instanceof com.google.ads.mediation.b) {
            b2Var.g((com.google.ads.mediation.b) bVar);
        }
        if (bVar instanceof com.google.android.gms.ads.admanager.e) {
            b2Var.i((com.google.android.gms.ads.admanager.e) bVar);
        }
    }

    public void setAdSize(@NonNull g gVar) {
        g[] gVarArr = {gVar};
        b2 b2Var = this.f20226a;
        if (((g[]) b2Var.f20067i) == null) {
            b2Var.h(gVarArr);
        } else {
            defpackage.e.f("The ad size can only be set once on AdView.");
        }
    }

    public void setAdUnitId(@NonNull String str) {
        b2 b2Var = this.f20226a;
        if (b2Var.f20060a == null) {
            b2Var.f20060a = str;
        } else {
            defpackage.e.f("The ad unit ID can only be set once on AdView.");
        }
    }

    public void setOnPaidEventListener(p pVar) {
        b2 b2Var = this.f20226a;
        b2Var.getClass();
        try {
            j0 j0Var = (j0) b2Var.f20069k;
            if (j0Var != null) {
                j0Var.w(new n2());
            }
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
        }
    }
}
