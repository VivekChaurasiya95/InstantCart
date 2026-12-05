package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new com.google.android.exoplayer2.scheduler.a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20185a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f20189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zzr[] f20190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f20191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f20192i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f20193j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f20194k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f20195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f20196m;
    public final boolean n;
    public final boolean o;

    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    public zzr(Context context, com.google.android.gms.ads.g[] gVarArr) {
        int i2;
        int i3;
        String str;
        int dimensionPixelSize;
        com.google.android.gms.ads.g gVar = gVarArr[0];
        this.f20187d = false;
        int i4 = gVar.f20036a;
        int i5 = gVar.b;
        boolean z = i4 == -3 && i5 == -4;
        this.f20192i = z;
        this.f20196m = false;
        boolean z2 = gVar.f20038d;
        this.n = z2;
        boolean z3 = gVar.f20040f;
        this.o = z3;
        if (z) {
            com.google.android.gms.ads.g gVar2 = com.google.android.gms.ads.g.f20034h;
            this.f20188e = gVar2.f20036a;
            i5 = gVar2.b;
            this.b = i5;
        } else if (z2) {
            this.f20188e = i4;
            i5 = gVar.f20039e;
            this.b = i5;
        } else if (z3) {
            this.f20188e = i4;
            i5 = gVar.f20041g;
            this.b = i5;
        } else {
            this.f20188e = i4;
            this.b = i5;
        }
        boolean z4 = this.f20188e == -1;
        boolean z5 = i5 == -2;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z4) {
            com.google.android.gms.ads.internal.util.client.c cVar = u.f20132e.f20133a;
            if (context.getResources().getConfiguration().orientation != 2) {
                dimensionPixelSize = displayMetrics.widthPixels;
                this.f20189f = dimensionPixelSize;
            } else {
                DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                if (((int) (displayMetrics2.heightPixels / displayMetrics2.density)) < 600) {
                    DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (windowManager != null) {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        defaultDisplay.getRealMetrics(displayMetrics3);
                        int i6 = displayMetrics3.heightPixels;
                        int i7 = displayMetrics3.widthPixels;
                        defaultDisplay.getMetrics(displayMetrics3);
                        int i8 = displayMetrics3.heightPixels;
                        int i9 = displayMetrics3.widthPixels;
                        if (i8 == i6 && i9 == i7) {
                            int i10 = displayMetrics.widthPixels;
                            int identifier = context.getResources().getIdentifier("navigation_bar_width", "dimen", "android");
                            dimensionPixelSize = i10 - (identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
                            this.f20189f = dimensionPixelSize;
                        } else {
                            dimensionPixelSize = displayMetrics.widthPixels;
                            this.f20189f = dimensionPixelSize;
                        }
                    } else {
                        dimensionPixelSize = displayMetrics.widthPixels;
                        this.f20189f = dimensionPixelSize;
                    }
                } else {
                    dimensionPixelSize = displayMetrics.widthPixels;
                    this.f20189f = dimensionPixelSize;
                }
            }
            double d2 = dimensionPixelSize / displayMetrics.density;
            i2 = (int) d2;
            if (d2 - ((double) i2) >= 0.01d) {
                i2++;
            }
        } else {
            i2 = this.f20188e;
            com.google.android.gms.ads.internal.util.client.c cVar2 = u.f20132e.f20133a;
            this.f20189f = (int) TypedValue.applyDimension(1, i2, displayMetrics);
        }
        if (z5) {
            int i11 = (int) (displayMetrics.heightPixels / displayMetrics.density);
            i3 = i11 <= 400 ? 32 : i11 <= 720 ? 50 : 90;
        } else {
            i3 = this.b;
        }
        com.google.android.gms.ads.internal.util.client.c cVar3 = u.f20132e.f20133a;
        this.f20186c = (int) TypedValue.applyDimension(1, i3, displayMetrics);
        if (z4 || z5) {
            this.f20185a = i2 + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + i3 + "_as";
        } else {
            if (z2 || z3) {
                str = this.f20188e + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + this.b + "_as";
            } else if (z) {
                str = "320x50_mb";
            } else {
                this.f20185a = gVar.f20037c;
            }
            this.f20185a = str;
        }
        int length = gVarArr.length;
        if (length > 1) {
            this.f20190g = new zzr[length];
            for (int i12 = 0; i12 < gVarArr.length; i12++) {
                this.f20190g[i12] = new zzr(context, new com.google.android.gms.ads.g[]{gVarArr[i12]});
            }
        } else {
            this.f20190g = null;
        }
        this.f20191h = false;
        this.f20193j = false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.Y0(parcel, 2, this.f20185a, false);
        com.facebook.internal.x.d1(parcel, 3, 4);
        parcel.writeInt(this.b);
        com.facebook.internal.x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20186c);
        com.facebook.internal.x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20187d ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 6, 4);
        parcel.writeInt(this.f20188e);
        com.facebook.internal.x.d1(parcel, 7, 4);
        parcel.writeInt(this.f20189f);
        com.facebook.internal.x.b1(parcel, 8, this.f20190g, i2);
        com.facebook.internal.x.d1(parcel, 9, 4);
        parcel.writeInt(this.f20191h ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 10, 4);
        parcel.writeInt(this.f20192i ? 1 : 0);
        boolean z = this.f20193j;
        com.facebook.internal.x.d1(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 12, 4);
        parcel.writeInt(this.f20194k ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 13, 4);
        parcel.writeInt(this.f20195l ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 14, 4);
        parcel.writeInt(this.f20196m ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 15, 4);
        parcel.writeInt(this.n ? 1 : 0);
        com.facebook.internal.x.d1(parcel, 16, 4);
        parcel.writeInt(this.o ? 1 : 0);
        com.facebook.internal.x.f1(iE1, parcel);
    }

    public zzr(String str, int i2, int i3, boolean z, int i4, int i5, zzr[] zzrVarArr, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.f20185a = str;
        this.b = i2;
        this.f20186c = i3;
        this.f20187d = z;
        this.f20188e = i4;
        this.f20189f = i5;
        this.f20190g = zzrVarArr;
        this.f20191h = z2;
        this.f20192i = z3;
        this.f20193j = z4;
        this.f20194k = z5;
        this.f20195l = z6;
        this.f20196m = z7;
        this.n = z8;
        this.o = z9;
    }
}
