package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EntityMastHeadWidgetItem;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AdditionalInfo;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.CtaBlock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends androidx.databinding.z {
    public static final SparseIntArray L;
    public final DlsTextView A;
    public final AppCompatImageView B;
    public final DlsTextView C;
    public final ImageView D;
    public final ConstraintLayout E;
    public final DlsTextView F;
    public final DlsTextView G;
    public final DlsTextView H;
    public in.swiggy.dls.componentkit.rdpmasthead.datamodels.b I;
    public EntityMastHeadWidgetItem J;
    public long K;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public final AppCompatImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.date_icon, 10);
        sparseIntArray.put(in.swiggy.android.mxn.k.location_icon, 11);
        sparseIntArray.put(in.swiggy.android.mxn.k.location_layout, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, null, L);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[9];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[10];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[8];
        CardContainer cardContainer = (CardContainer) objArrX[0];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[6];
        ImageView imageView = (ImageView) objArrX[11];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[12];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView7 = (DlsTextView) objArrX[1];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.y = appCompatImageView2;
        this.z = dlsTextView2;
        this.A = dlsTextView3;
        this.B = appCompatImageView3;
        this.C = dlsTextView4;
        this.D = imageView;
        this.E = constraintLayout;
        this.F = dlsTextView5;
        this.G = dlsTextView6;
        this.H = dlsTextView7;
        this.K = -1L;
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        appCompatImageView3.setTag(null);
        cardContainer.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        dlsTextView6.setTag(null);
        dlsTextView7.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.dls.componentkit.rdpmasthead.datamodels.b) obj);
            return true;
        }
        if (144 != i2) {
            return false;
        }
        Z((EntityMastHeadWidgetItem) obj);
        return true;
    }

    public final void Z(EntityMastHeadWidgetItem entityMastHeadWidgetItem) {
        this.J = entityMastHeadWidgetItem;
        synchronized (this) {
            this.K |= 2;
        }
        c(144);
        C();
    }

    public final void a0(in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar) {
        this.I = bVar;
        synchronized (this) {
            this.K |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        String str2;
        String str3;
        String str4;
        Boolean bool;
        String str5;
        DoTextInfoV2 doTextInfoV2;
        DoTextInfoV2 doTextInfoV3;
        DoTextInfoV2 doTextInfoV4;
        boolean z;
        String str6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        DoTextInfoV2 doTextInfoV5;
        String str7;
        DoTextInfoV2 doTextInfoV6;
        boolean z6;
        Function0<Unit> dialerClickListener;
        Function0<Unit> directionClickListener;
        DoTextInfoV2 doTextInfoV7;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.d dVar;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.d dVar2;
        Boolean bool2;
        AdditionalInfo additionalInfo;
        DoTextInfoV2 doTextInfoV8;
        DoTextInfoV2 doTextInfoV9;
        DoTextInfoV2 doTextInfoV10;
        DoTextInfoV2 doTextInfoV11;
        AdditionalInfo additionalInfo2;
        synchronized (this) {
            j2 = this.K;
            j3 = 0;
            this.K = 0L;
        }
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar = this.I;
        EntityMastHeadWidgetItem entityMastHeadWidgetItem = this.J;
        long j4 = 5 & j2;
        if (j4 != 0) {
            if (bVar != null) {
                dVar = bVar.G;
                dVar2 = bVar.F;
                bool2 = bVar.f81620i;
                doTextInfoV7 = bVar.f81615d;
            } else {
                doTextInfoV7 = null;
                dVar = null;
                dVar2 = null;
                bool2 = null;
            }
            if (dVar != null) {
                doTextInfoV8 = dVar.b;
                doTextInfoV9 = dVar.f81630a;
                additionalInfo = dVar.f81632d;
            } else {
                additionalInfo = null;
                doTextInfoV8 = null;
                doTextInfoV9 = null;
            }
            if (dVar2 != null) {
                additionalInfo2 = dVar2.f81632d;
                doTextInfoV10 = dVar2.f81630a;
                doTextInfoV11 = dVar2.b;
            } else {
                doTextInfoV10 = null;
                doTextInfoV11 = null;
                additionalInfo2 = null;
            }
            String str8 = doTextInfoV7 != null ? doTextInfoV7.f79601a : null;
            String str9 = doTextInfoV8 != null ? doTextInfoV8.f79601a : null;
            String str10 = doTextInfoV9 != null ? doTextInfoV9.f79601a : null;
            CtaBlock ctaBlock = additionalInfo != null ? additionalInfo.f81588g : null;
            CtaBlock ctaBlock2 = additionalInfo2 != null ? additionalInfo2.f81588g : null;
            DoTextInfoV2 doTextInfoV12 = doTextInfoV7;
            String str11 = doTextInfoV10 != null ? doTextInfoV10.f79601a : null;
            str = doTextInfoV11 != null ? doTextInfoV11.f79601a : null;
            boolean zIsEmpty = str9 != null ? str9.isEmpty() : false;
            boolean zIsEmpty2 = str10 != null ? str10.isEmpty() : false;
            String str12 = ctaBlock != null ? ctaBlock.f81597a : null;
            String str13 = ctaBlock2 != null ? ctaBlock2.f81597a : null;
            boolean z7 = !zIsEmpty;
            boolean z8 = !zIsEmpty2;
            boolean z9 = !(str11 != null ? str11.isEmpty() : false);
            boolean z10 = !(str != null ? str.isEmpty() : false);
            str5 = str12;
            z = !(str12 != null ? str12.isEmpty() : false);
            z6 = z9;
            str7 = str8;
            str6 = str9;
            doTextInfoV3 = doTextInfoV9;
            z4 = !(str13 != null ? str13.isEmpty() : false);
            doTextInfoV6 = doTextInfoV10;
            str4 = str11;
            String str14 = str10;
            doTextInfoV4 = doTextInfoV11;
            bool = bool2;
            z2 = z7;
            doTextInfoV2 = doTextInfoV8;
            z3 = z8;
            doTextInfoV5 = doTextInfoV12;
            str3 = str14;
            str2 = str13;
            z5 = z10;
        } else {
            j3 = 0;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            bool = null;
            str5 = null;
            doTextInfoV2 = null;
            doTextInfoV3 = null;
            doTextInfoV4 = null;
            z = false;
            str6 = null;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            doTextInfoV5 = null;
            str7 = null;
            doTextInfoV6 = null;
            z6 = false;
        }
        long j5 = j2 & 6;
        if (j5 == j3 || entityMastHeadWidgetItem == 0) {
            dialerClickListener = null;
            directionClickListener = null;
        } else {
            dialerClickListener = entityMastHeadWidgetItem.getDialerClickListener();
            directionClickListener = entityMastHeadWidgetItem.getDirectionClickListener();
        }
        if (j5 != j3) {
            com.facebook.appevents.c.o0(this.w, dialerClickListener);
            com.facebook.appevents.c.o0(this.B, directionClickListener);
        }
        if (j4 != 0) {
            kotlin.jvm.internal.m.e(this.w, bool);
            com.bumptech.glide.d.y0(this.x, str5);
            com.facebook.appevents.c.z0(this.x, z);
            com.bumptech.glide.d.y0(this.z, str6);
            com.facebook.appevents.c.z0(this.z, z2);
            DoCkViewUtilsKt.setDoTextInfoV2(this.z, doTextInfoV2);
            com.bumptech.glide.d.y0(this.A, str3);
            com.facebook.appevents.c.z0(this.A, z3);
            DoCkViewUtilsKt.setDoTextInfoV2(this.A, doTextInfoV3);
            com.bumptech.glide.d.y0(this.C, str2);
            com.facebook.appevents.c.z0(this.C, z4);
            com.bumptech.glide.d.y0(this.F, str);
            com.facebook.appevents.c.z0(this.F, z5);
            DoCkViewUtilsKt.setDoTextInfoV2(this.F, doTextInfoV4);
            com.bumptech.glide.d.y0(this.G, str4);
            com.facebook.appevents.c.z0(this.G, z6);
            DoCkViewUtilsKt.setDoTextInfoV2(this.G, doTextInfoV6);
            com.bumptech.glide.d.y0(this.H, str7);
            DoCkViewUtilsKt.setDoTextInfoV2(this.H, doTextInfoV5);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 4L;
        }
        C();
    }
}
