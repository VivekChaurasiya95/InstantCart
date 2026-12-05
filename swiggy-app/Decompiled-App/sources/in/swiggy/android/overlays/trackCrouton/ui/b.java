package in.swiggy.android.overlays.trackCrouton.ui;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import defpackage.w;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61569a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Pair f61571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f61572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.croutonFramework.a f61573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f61574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f61575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f61576i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f61577j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f61578k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f61579l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f61580m;
    public final ObservableField n;
    public final ObservableField o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableBoolean r;
    public final ObservableField s;
    public final ObservableField t;
    public final ObservableField u;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public b(java.lang.String r17, boolean r18, in.swiggy.android.croutonFramework.a r19, boolean r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            r2 = r19
            r3 = r20
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r5 = ""
            r7.<init>(r5, r5)
            r17.getClass()
            r0.<init>()
            r4 = r17
            r0.f61569a = r4
            r0.b = r5
            r0.f61570c = r5
            r0.f61571d = r7
            r0.f61572e = r1
            r0.f61573f = r2
            r0.f61574g = r3
            androidx.databinding.ObservableField r4 = new androidx.databinding.ObservableField
            r14 = 0
            r8 = 0
            r10 = 0
            r9 = 0
            if (r2 == 0) goto L49
            r6 = r4
            in.swiggy.dls.componentkit.basecrouton.models.s r4 = new in.swiggy.dls.componentkit.basecrouton.models.s
            in.swiggy.android.overlays.trackCrouton.dataSource.CroutonOrderStatus r11 = in.swiggy.android.overlays.trackCrouton.dataSource.CroutonOrderStatus.ACTIVE
            android.graphics.drawable.GradientDrawable$Orientation r13 = android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM
            if (r1 == 0) goto L3a
            in.swiggy.dls.componentkit.basecrouton.models.CroutonTypeConfig r1 = in.swiggy.dls.componentkit.basecrouton.models.CroutonTypeConfig.TRACK_TOING
        L38:
            r15 = r1
            goto L3d
        L3a:
            in.swiggy.dls.componentkit.basecrouton.models.CroutonTypeConfig r1 = in.swiggy.dls.componentkit.basecrouton.models.CroutonTypeConfig.TRACK_NORMAL
            goto L38
        L3d:
            r11 = 0
            r1 = r6
            r6 = r5
            r12 = r9
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            in.swiggy.dls.componentkit.basecrouton.models.i r9 = r2.a(r4)
            goto L4a
        L49:
            r1 = r4
        L4a:
            r1.<init>(r9)
            r0.f61575h = r1
            androidx.databinding.ObservableField r1 = new androidx.databinding.ObservableField
            r1.<init>(r5)
            r0.f61576i = r1
            androidx.databinding.ObservableField r1 = new androidx.databinding.ObservableField
            r1.<init>(r5)
            r0.f61577j = r1
            androidx.databinding.ObservableField r1 = new androidx.databinding.ObservableField
            r1.<init>(r7)
            r0.f61578k = r1
            androidx.databinding.ObservableField r1 = new androidx.databinding.ObservableField
            r1.<init>(r8)
            r0.f61579l = r1
            androidx.databinding.ObservableField r1 = new androidx.databinding.ObservableField
            r2 = 0
            r1.<init>(r2)
            r0.f61580m = r1
            androidx.databinding.ObservableField r1 = new androidx.databinding.ObservableField
            r1.<init>(r2)
            r0.n = r1
            androidx.databinding.ObservableField r1 = new androidx.databinding.ObservableField
            r1.<init>(r10)
            r0.o = r1
            androidx.databinding.ObservableField r1 = new androidx.databinding.ObservableField
            in.swiggy.android.overlays.trackCrouton.dataSource.CroutonOrderStatus r4 = in.swiggy.android.overlays.trackCrouton.dataSource.CroutonOrderStatus.INACTIVE
            r5 = 0
            if (r4 != 0) goto L8a
            r4 = 1
            goto L8b
        L8a:
            r4 = r5
        L8b:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r1.<init>(r4)
            r0.p = r1
            androidx.databinding.ObservableField r1 = new androidx.databinding.ObservableField
            r1.<init>(r2)
            r0.q = r1
            androidx.databinding.ObservableBoolean r1 = new androidx.databinding.ObservableBoolean
            r1.<init>(r3)
            r0.r = r1
            androidx.databinding.ObservableField r1 = new androidx.databinding.ObservableField
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r5)
            r1.<init>(r3)
            r0.s = r1
            androidx.databinding.ObservableField r1 = new androidx.databinding.ObservableField
            r1.<init>(r2)
            r0.t = r1
            androidx.databinding.ObservableField r1 = new androidx.databinding.ObservableField
            r1.<init>(r14)
            r0.u = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.overlays.trackCrouton.ui.b.<init>(java.lang.String, boolean, in.swiggy.android.croutonFramework.a, boolean):void");
    }

    public final String a() {
        return this.f61569a;
    }

    public final ObservableField b() {
        return this.p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f61569a.equals(bVar.f61569a) && this.b.equals(bVar.b) && this.f61570c.equals(bVar.f61570c) && this.f61571d.equals(bVar.f61571d) && this.f61572e == bVar.f61572e && Intrinsics.e(this.f61573f, bVar.f61573f) && this.f61574g == bVar.f61574g;
    }

    public final int hashCode() {
        int iC = w.c((this.f61571d.hashCode() + w.b(w.b(this.f61569a.hashCode() * 29791, 31, this.b), 31, this.f61570c)) * 29791, 31, this.f61572e);
        in.swiggy.android.croutonFramework.a aVar = this.f61573f;
        return Boolean.hashCode(false) + w.c((iC + (aVar == null ? 0 : aVar.hashCode())) * 923521, 31, this.f61574g);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    public final String toString() {
        StringBuilder sbW = w.w("HomeTrackCroutonItem(id=", this.f61569a, ", onDismissCroutonListenerField=null, clickListenerField=null, titleField=", this.b, ", subTitleField=");
        sbW.append(this.f61570c);
        sbW.append(", trackTimeField=");
        sbW.append(this.f61571d);
        sbW.append(", trackImgField=null, statusField=null, isToing=");
        sbW.append(this.f61572e);
        sbW.append(", croutonProvider=");
        sbW.append(this.f61573f);
        sbW.append(", isOrderCancelledField=null, etaPillBgColor=null, titleTrailingIconField=null, isDarkThemeEnabledField=");
        return w.q(sbW, this.f61574g, ", isReturnOrReplacementField=false)");
    }
}
