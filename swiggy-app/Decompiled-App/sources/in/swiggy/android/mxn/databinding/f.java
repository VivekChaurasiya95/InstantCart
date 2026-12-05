package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EdpEntityMastHeadWidgetItem;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AdditionalInfo;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.CtaBlock;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends androidx.databinding.z {
    public static final SparseIntArray X;
    public final View A;
    public final AppCompatImageView B;
    public final DlsTextView C;
    public final AppCompatImageView D;
    public final DlsTextView E;
    public final DlsTextView F;
    public final AppCompatImageView G;
    public final DlsTextView H;
    public final AppCompatImageView I;
    public final ConstraintLayout J;
    public final DlsTextView K;
    public final DlsTextView L;
    public final ConstraintLayout M;
    public final DlsTextView N;
    public final View O;
    public final androidx.compose.runtime.internal.b P;
    public final AppCompatCheckBox Q;
    public final ConstraintLayout R;
    public in.swiggy.dls.componentkit.rdpmasthead.datamodels.b S;
    public in.swiggy.android.mxn.feature.home.video.f T;
    public EdpEntityMastHeadWidgetItem U;
    public final com.google.android.material.snackbar.e V;
    public long W;
    public final CardContainer w;
    public final AutoScrollRecyclerView x;
    public final View y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        X = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.video_card_view, 1);
        sparseIntArray.put(in.swiggy.android.mxn.k.bg_blur_image, 12);
        sparseIntArray.put(in.swiggy.android.mxn.k.bg_blur_gradiant, 13);
        sparseIntArray.put(in.swiggy.android.mxn.k.asset_container, 14);
        sparseIntArray.put(in.swiggy.android.mxn.k.auto_recyler_view, 15);
        sparseIntArray.put(in.swiggy.android.mxn.k.view_gallery_text, 16);
        sparseIntArray.put(in.swiggy.android.mxn.k.view_gallery_tv, 17);
        sparseIntArray.put(in.swiggy.android.mxn.k.rx_short_info_parent, 18);
        sparseIntArray.put(in.swiggy.android.mxn.k.top_divider, 19);
        sparseIntArray.put(in.swiggy.android.mxn.k.date_icon, 20);
        sparseIntArray.put(in.swiggy.android.mxn.k.date_barrier, 21);
        sparseIntArray.put(in.swiggy.android.mxn.k.location_icon, 22);
        sparseIntArray.put(in.swiggy.android.mxn.k.location_layout, 23);
        sparseIntArray.put(in.swiggy.android.mxn.k.bottom_divider, 24);
    }

    public f(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 25, null, X);
        CardContainer cardContainer = (CardContainer) objArrX[14];
        AutoScrollRecyclerView autoScrollRecyclerView = (AutoScrollRecyclerView) objArrX[15];
        View view2 = (View) objArrX[13];
        ImageView imageView = (ImageView) objArrX[12];
        View view3 = (View) objArrX[24];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[11];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[20];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[4];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[10];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[8];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX[22];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[23];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[7];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView7 = (DlsTextView) objArrX[3];
        View view4 = (View) objArrX[19];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) objArrX[2];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[16];
        super(1, view, gVar);
        this.w = cardContainer;
        this.x = autoScrollRecyclerView;
        this.y = view2;
        this.z = imageView;
        this.A = view3;
        this.B = appCompatImageView;
        this.C = dlsTextView;
        this.D = appCompatImageView2;
        this.E = dlsTextView2;
        this.F = dlsTextView3;
        this.G = appCompatImageView3;
        this.H = dlsTextView4;
        this.I = appCompatImageView4;
        this.J = constraintLayout;
        this.K = dlsTextView5;
        this.L = dlsTextView6;
        this.M = constraintLayout2;
        this.N = dlsTextView7;
        this.O = view4;
        this.P = bVar;
        this.Q = appCompatCheckBox;
        this.R = constraintLayout3;
        this.V = new com.google.android.material.snackbar.e(this, 27);
        this.W = -1L;
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        appCompatImageView3.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        dlsTextView6.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView7.setTag(null);
        bVar.f6555e = this;
        appCompatCheckBox.setTag(null);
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
            this.W |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            c0((in.swiggy.dls.componentkit.rdpmasthead.datamodels.b) obj);
            return true;
        }
        if (221 == i2) {
            a0((in.swiggy.android.mxn.feature.home.video.f) obj);
            return true;
        }
        if (144 != i2) {
            return false;
        }
        Z((EdpEntityMastHeadWidgetItem) obj);
        return true;
    }

    public final void Z(EdpEntityMastHeadWidgetItem edpEntityMastHeadWidgetItem) {
        this.U = edpEntityMastHeadWidgetItem;
        synchronized (this) {
            this.W |= 8;
        }
        c(144);
        C();
    }

    public final void a0(in.swiggy.android.mxn.feature.home.video.f fVar) {
        this.T = fVar;
        synchronized (this) {
            this.W |= 4;
        }
        c(221);
        C();
    }

    public final void c0(in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar) {
        this.S = bVar;
        synchronized (this) {
            this.W |= 2;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0177  */
    /* JADX WARN: Code duplicated, block: B:103:0x017f  */
    /* JADX WARN: Code duplicated, block: B:104:0x018c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0194  */
    /* JADX WARN: Code duplicated, block: B:110:0x0209  */
    /* JADX WARN: Code duplicated, block: B:112:0x0220  */
    /* JADX WARN: Code duplicated, block: B:113:0x0225  */
    /* JADX WARN: Code duplicated, block: B:116:0x0234  */
    /* JADX WARN: Code duplicated, block: B:118:0x023c  */
    /* JADX WARN: Code duplicated, block: B:121:0x024f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0262  */
    /* JADX WARN: Code duplicated, block: B:127:0x0271  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0136 A[PHI: r21
  0x0136: PHI (r21v4 long) = (r2v0 long), (r21v6 long) binds: [B:73:0x011d, B:82:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        boolean z2;
        DoTextInfoV2 doTextInfoV2;
        Boolean bool;
        String str;
        boolean z3;
        boolean z4;
        DoTextInfoV2 doTextInfoV3;
        DoTextInfoV2 doTextInfoV4;
        String str2;
        boolean z5;
        String str3;
        boolean z6;
        String str4;
        String str5;
        DoTextInfoV2 doTextInfoV5;
        String str6;
        DoTextInfoV2 doTextInfoV6;
        boolean z7;
        String str7;
        DoTextInfoV2 doTextInfoV7;
        in.swiggy.android.mxn.feature.home.video.f fVar;
        int i2;
        boolean z8;
        long j3;
        Function0<Unit> dialerClickListener;
        Function0<Unit> directionClickListener;
        androidx.databinding.z zVar;
        AppCompatCheckBox appCompatCheckBox;
        com.google.android.material.snackbar.e eVar;
        int i3;
        DoTextInfoV2 doTextInfoV8;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.d dVar;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.d dVar2;
        Boolean bool2;
        DoTextInfoV2 doTextInfoV9;
        DoTextInfoV2 doTextInfoV10;
        AdditionalInfo additionalInfo;
        AdditionalInfo additionalInfo2;
        DoTextInfoV2 doTextInfoV11;
        DoTextInfoV2 doTextInfoV12;
        synchronized (this) {
            j2 = this.W;
            this.W = 0L;
        }
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar = this.S;
        in.swiggy.android.mxn.feature.home.video.f fVar2 = this.T;
        EdpEntityMastHeadWidgetItem edpEntityMastHeadWidgetItem = this.U;
        if ((j2 & 18) != 0) {
            if (bVar != null) {
                dVar = bVar.G;
                dVar2 = bVar.F;
                bool2 = bVar.f81620i;
                doTextInfoV8 = bVar.f81615d;
            } else {
                doTextInfoV8 = null;
                dVar = null;
                dVar2 = null;
                bool2 = null;
            }
            if (dVar != null) {
                doTextInfoV9 = dVar.b;
                doTextInfoV10 = dVar.f81630a;
                additionalInfo = dVar.f81632d;
            } else {
                doTextInfoV9 = null;
                doTextInfoV10 = null;
                additionalInfo = null;
            }
            if (dVar2 != null) {
                additionalInfo2 = dVar2.f81632d;
                doTextInfoV11 = dVar2.f81630a;
                doTextInfoV12 = dVar2.b;
            } else {
                additionalInfo2 = null;
                doTextInfoV11 = null;
                doTextInfoV12 = null;
            }
            z = true;
            String str8 = doTextInfoV8 != null ? doTextInfoV8.f79601a : null;
            String str9 = doTextInfoV9 != null ? doTextInfoV9.f79601a : null;
            String str10 = doTextInfoV10 != null ? doTextInfoV10.f79601a : null;
            CtaBlock ctaBlock = additionalInfo != null ? additionalInfo.f81588g : null;
            CtaBlock ctaBlock2 = additionalInfo2 != null ? additionalInfo2.f81588g : null;
            DoTextInfoV2 doTextInfoV13 = doTextInfoV8;
            String str11 = doTextInfoV11 != null ? doTextInfoV11.f79601a : null;
            String str12 = doTextInfoV12 != null ? doTextInfoV12.f79601a : null;
            boolean zIsEmpty = str9 != null ? str9.isEmpty() : false;
            boolean zIsEmpty2 = str10 != null ? str10.isEmpty() : false;
            String str13 = ctaBlock != null ? ctaBlock.f81597a : null;
            String str14 = ctaBlock2 != null ? ctaBlock2.f81597a : null;
            boolean z9 = !zIsEmpty;
            boolean z10 = !zIsEmpty2;
            boolean z11 = !(str11 != null ? str11.isEmpty() : false);
            boolean z12 = !(str12 != null ? str12.isEmpty() : false);
            boolean zIsEmpty3 = str13 != null ? str13.isEmpty() : false;
            boolean zIsEmpty4 = str14 != null ? str14.isEmpty() : false;
            z4 = z9;
            DoTextInfoV2 doTextInfoV14 = doTextInfoV9;
            str = str12;
            z2 = z10;
            doTextInfoV5 = doTextInfoV13;
            String str15 = str14;
            doTextInfoV3 = doTextInfoV14;
            DoTextInfoV2 doTextInfoV15 = doTextInfoV11;
            doTextInfoV4 = doTextInfoV10;
            z3 = !zIsEmpty4;
            str7 = str11;
            doTextInfoV2 = doTextInfoV12;
            bool = bool2;
            str4 = str10;
            str5 = str9;
            z6 = !zIsEmpty3;
            str3 = str13;
            z7 = z11;
            str2 = str15;
            str6 = str8;
            z5 = z12;
            doTextInfoV6 = doTextInfoV15;
        } else {
            z = true;
            z2 = false;
            doTextInfoV2 = null;
            bool = null;
            str = null;
            z3 = false;
            z4 = false;
            doTextInfoV3 = null;
            doTextInfoV4 = null;
            str2 = null;
            z5 = false;
            str3 = null;
            z6 = false;
            str4 = null;
            str5 = null;
            doTextInfoV5 = null;
            str6 = null;
            doTextInfoV6 = null;
            z7 = false;
            str7 = null;
        }
        if ((j2 & 21) != r4) {
            long j4 = j2 & 20;
            if (j4 == 0) {
                i3 = 0;
            } else {
                if (fVar2 == null) {
                    z = false;
                }
                if (j4 != 0) {
                    j2 |= z ? 64L : 32L;
                }
                if (z) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
            }
            doTextInfoV7 = doTextInfoV2;
            ObservableBoolean observableBoolean = fVar2 != null ? fVar2.H : null;
            fVar = fVar2;
            R(0, observableBoolean);
            if (observableBoolean != null) {
                z8 = observableBoolean.b;
                i2 = i3;
            } else {
                i2 = i3;
            }
            j3 = j2 & 24;
            if (j3 != r4 || edpEntityMastHeadWidgetItem == 0) {
                dialerClickListener = null;
                directionClickListener = null;
            } else {
                dialerClickListener = edpEntityMastHeadWidgetItem.getDialerClickListener();
                directionClickListener = edpEntityMastHeadWidgetItem.getDirectionClickListener();
            }
            if (j3 != r4) {
                com.facebook.appevents.c.o0(this.B, dialerClickListener);
                com.facebook.appevents.c.o0(this.G, directionClickListener);
            }
            if ((j2 & 18) != r4) {
                kotlin.jvm.internal.m.e(this.B, bool);
                com.bumptech.glide.d.y0(this.C, str3);
                com.facebook.appevents.c.z0(this.C, z6);
                com.bumptech.glide.d.y0(this.E, str5);
                com.facebook.appevents.c.z0(this.E, z4);
                DoCkViewUtilsKt.setDoTextInfoV2(this.E, doTextInfoV3);
                com.bumptech.glide.d.y0(this.F, str4);
                com.facebook.appevents.c.z0(this.F, z2);
                DoCkViewUtilsKt.setDoTextInfoV2(this.F, doTextInfoV4);
                com.bumptech.glide.d.y0(this.H, str2);
                com.facebook.appevents.c.z0(this.H, z3);
                com.bumptech.glide.d.y0(this.K, str);
                com.facebook.appevents.c.z0(this.K, z5);
                DoCkViewUtilsKt.setDoTextInfoV2(this.K, doTextInfoV7);
                com.bumptech.glide.d.y0(this.L, str7);
                com.facebook.appevents.c.z0(this.L, z7);
                DoCkViewUtilsKt.setDoTextInfoV2(this.L, doTextInfoV6);
                com.bumptech.glide.d.y0(this.N, str6);
                DoCkViewUtilsKt.setDoTextInfoV2(this.N, doTextInfoV5);
            }
            if ((j2 & 16) != r4) {
                DlsTextView dlsTextView = this.L;
                int i4 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
                dlsTextView.getClass();
                dlsTextView.post(new in.swiggy.android.imOverlay.ui.b(dlsTextView, 9));
                appCompatCheckBox = this.Q;
                eVar = this.V;
                if (eVar == null) {
                    appCompatCheckBox.setOnCheckedChangeListener(null);
                } else {
                    appCompatCheckBox.setOnCheckedChangeListener(new androidx.databinding.adapters.a(eVar, 0));
                }
            }
            if ((j2 & 20) != r4) {
                if (!this.P.m()) {
                    kotlin.jvm.internal.m.d((ViewStub) this.P.f6552a, i2);
                }
                if (this.P.m()) {
                    ((androidx.databinding.z) this.P.b).N(225, fVar);
                }
            }
            if ((j2 & 21) != r4) {
                in.swiggy.android.discovery.b.P(this.Q, z8);
            }
            zVar = (androidx.databinding.z) this.P.b;
            if (zVar != null) {
                zVar.h();
            }
        }
        doTextInfoV7 = doTextInfoV2;
        fVar = fVar2;
        i2 = 0;
        z8 = false;
        j3 = j2 & 24;
        if (j3 != r4) {
            dialerClickListener = null;
            directionClickListener = null;
        } else {
            dialerClickListener = null;
            directionClickListener = null;
        }
        if (j3 != r4) {
            com.facebook.appevents.c.o0(this.B, dialerClickListener);
            com.facebook.appevents.c.o0(this.G, directionClickListener);
        }
        if ((j2 & 18) != r4) {
            kotlin.jvm.internal.m.e(this.B, bool);
            com.bumptech.glide.d.y0(this.C, str3);
            com.facebook.appevents.c.z0(this.C, z6);
            com.bumptech.glide.d.y0(this.E, str5);
            com.facebook.appevents.c.z0(this.E, z4);
            DoCkViewUtilsKt.setDoTextInfoV2(this.E, doTextInfoV3);
            com.bumptech.glide.d.y0(this.F, str4);
            com.facebook.appevents.c.z0(this.F, z2);
            DoCkViewUtilsKt.setDoTextInfoV2(this.F, doTextInfoV4);
            com.bumptech.glide.d.y0(this.H, str2);
            com.facebook.appevents.c.z0(this.H, z3);
            com.bumptech.glide.d.y0(this.K, str);
            com.facebook.appevents.c.z0(this.K, z5);
            DoCkViewUtilsKt.setDoTextInfoV2(this.K, doTextInfoV7);
            com.bumptech.glide.d.y0(this.L, str7);
            com.facebook.appevents.c.z0(this.L, z7);
            DoCkViewUtilsKt.setDoTextInfoV2(this.L, doTextInfoV6);
            com.bumptech.glide.d.y0(this.N, str6);
            DoCkViewUtilsKt.setDoTextInfoV2(this.N, doTextInfoV5);
        }
        if ((j2 & 16) != r4) {
            DlsTextView dlsTextView2 = this.L;
            int i5 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            dlsTextView2.getClass();
            dlsTextView2.post(new in.swiggy.android.imOverlay.ui.b(dlsTextView2, 9));
            appCompatCheckBox = this.Q;
            eVar = this.V;
            if (eVar == null) {
                appCompatCheckBox.setOnCheckedChangeListener(null);
            } else {
                appCompatCheckBox.setOnCheckedChangeListener(new androidx.databinding.adapters.a(eVar, 0));
            }
        }
        if ((j2 & 20) != r4) {
            if (!this.P.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.P.f6552a, i2);
            }
            if (this.P.m()) {
                ((androidx.databinding.z) this.P.b).N(225, fVar);
            }
        }
        if ((j2 & 21) != r4) {
            in.swiggy.android.discovery.b.P(this.Q, z8);
        }
        zVar = (androidx.databinding.z) this.P.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.W != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.W = 16L;
        }
        C();
    }
}
