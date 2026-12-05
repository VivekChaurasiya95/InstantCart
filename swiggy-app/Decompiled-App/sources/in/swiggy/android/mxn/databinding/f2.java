package in.swiggy.android.mxn.databinding;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EntityMastHeadWidgetItem;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponentV2;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTimingData;
import in.swiggy.dls.componentkit.view.dietindicator.VegClassifierImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f2 extends androidx.databinding.z {
    public static final SparseIntArray S;
    public final Guideline A;
    public final AppCompatImageView B;
    public final VegClassifierImageView C;
    public final AppCompatImageView D;
    public final DlsTextView E;
    public final ImageView F;
    public final DlsTextView G;
    public final RestaurantRatingComponent H;
    public final RestaurantRatingComponentV2 I;
    public final LinearLayoutCompat J;
    public final LinearLayoutCompat K;
    public final DlsTextView L;
    public final DlsTextView M;
    public final DlsTextView N;
    public final DlsTextView O;
    public in.swiggy.dls.componentkit.rdpmasthead.datamodels.b P;
    public EntityMastHeadWidgetItem Q;
    public long R;
    public final LinearLayoutCompat w;
    public final AppCompatImageView x;
    public final MaterialCardView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.content_top_guideline, 13);
        sparseIntArray.put(in.swiggy.android.mxn.k.callout_container, 14);
        sparseIntArray.put(in.swiggy.android.mxn.k.text_content_container, 15);
        sparseIntArray.put(in.swiggy.android.mxn.k.right_container, 16);
        sparseIntArray.put(in.swiggy.android.mxn.k.rating_icon_layout, 17);
        sparseIntArray.put(in.swiggy.android.mxn.k.google_logo_iv, 18);
        sparseIntArray.put(in.swiggy.android.mxn.k.rating_icon_layout_v2, 19);
        sparseIntArray.put(in.swiggy.android.mxn.k.menu_info_container, 20);
        sparseIntArray.put(in.swiggy.android.mxn.k.menuInfo, 21);
        sparseIntArray.put(in.swiggy.android.mxn.k.leftCtaLayout, 22);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 23, null, S);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[12];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[14];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        Guideline guideline = (Guideline) objArrX[13];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[10];
        VegClassifierImageView vegClassifierImageView = (VegClassifierImageView) objArrX[6];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[11];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        CardContainer cardContainer = (CardContainer) objArrX[0];
        ImageView imageView = (ImageView) objArrX[18];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[21];
        RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) objArrX[17];
        RestaurantRatingComponentV2 restaurantRatingComponentV2 = (RestaurantRatingComponentV2) objArrX[19];
        LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) objArrX[16];
        LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) objArrX[7];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView7 = (DlsTextView) objArrX[5];
        this.w = linearLayoutCompat;
        this.x = appCompatImageView;
        this.y = materialCardView;
        this.z = dlsTextView;
        this.A = guideline;
        this.B = appCompatImageView2;
        this.C = vegClassifierImageView;
        this.D = appCompatImageView3;
        this.E = dlsTextView2;
        this.F = imageView;
        this.G = dlsTextView3;
        this.H = restaurantRatingComponent;
        this.I = restaurantRatingComponentV2;
        this.J = linearLayoutCompat2;
        this.K = linearLayoutCompat3;
        this.L = dlsTextView4;
        this.M = dlsTextView5;
        this.N = dlsTextView6;
        this.O = dlsTextView7;
        this.R = -1L;
        linearLayoutCompat.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView2.setTag(null);
        vegClassifierImageView.setTag(null);
        appCompatImageView3.setTag(null);
        dlsTextView2.setTag(null);
        cardContainer.setTag(null);
        linearLayoutCompat3.setTag(null);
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
        this.Q = entityMastHeadWidgetItem;
        synchronized (this) {
            this.R |= 2;
        }
        c(144);
        C();
    }

    public final void a0(in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar) {
        this.P = bVar;
        synchronized (this) {
            this.R |= 1;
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
        DoTextInfoV2 doTextInfoV2;
        String str3;
        Boolean bool;
        String str4;
        boolean z;
        String str5;
        in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e eVar;
        boolean z2;
        DoTextInfoV2 doTextInfoV3;
        in.swiggy.android.feature.collection.compose.b bVar;
        DoTextInfoV2 doTextInfoV4;
        Function0<Unit> directionClickListener;
        Function0<Unit> function0;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.a aVar;
        String str6;
        String str7;
        synchronized (this) {
            j2 = this.R;
            j3 = 0;
            this.R = 0L;
        }
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar2 = this.P;
        EntityMastHeadWidgetItem entityMastHeadWidgetItem = this.Q;
        long j4 = 5 & j2;
        if (j4 != 0) {
            if (bVar2 != null) {
                eVar = bVar2.D;
                OutletTimingData outletTimingData = bVar2.u;
                z2 = outletTimingData != null && ((str7 = outletTimingData.f81603a) == null || str7.length() != 0);
                doTextInfoV3 = bVar2.f81624m;
                bVar = bVar2.z;
                doTextInfoV4 = bVar2.f81623l;
                str3 = bVar2.L;
                bool = bVar2.f81620i;
                str5 = bVar2.f81614c;
                str6 = bVar2.f81618g;
                str4 = bVar2.M;
                str2 = bVar2.o;
                aVar = bVar2.N;
                str = bVar2.f81619h;
            } else {
                str = null;
                str2 = null;
                aVar = null;
                str3 = null;
                bool = null;
                str4 = null;
                str6 = null;
                str5 = null;
                eVar = null;
                z2 = false;
                doTextInfoV3 = null;
                bVar = null;
                doTextInfoV4 = null;
            }
            boolean zIsEmpty = str6 != null ? str6.isEmpty() : false;
            doTextInfoV2 = aVar != null ? aVar.f81606a : null;
            z = !zIsEmpty;
        } else {
            j2 = j2;
            j3 = 0;
            str = null;
            str2 = null;
            doTextInfoV2 = null;
            str3 = null;
            bool = null;
            str4 = null;
            z = false;
            str5 = null;
            eVar = null;
            z2 = false;
            doTextInfoV3 = null;
            bVar = null;
            doTextInfoV4 = null;
        }
        long j5 = j2 & 6;
        if (j5 == j3 || entityMastHeadWidgetItem == null) {
            directionClickListener = null;
            function0 = null;
        } else {
            Function0<Unit> dialerClickListener = entityMastHeadWidgetItem.getDialerClickListener();
            directionClickListener = entityMastHeadWidgetItem.getDirectionClickListener();
            function0 = dialerClickListener;
        }
        if (j4 != 0) {
            String str8 = str4;
            com.facebook.appevents.c.o0(this.w, eVar);
            kotlin.jvm.internal.m.e(this.x, bool);
            DoCkViewUtilsKt.setDoTextInfoV2(this.z, doTextInfoV2);
            com.facebook.appevents.c.z0(this.B, z2);
            VegClassifierImageView vegClassifierImageView = this.C;
            vegClassifierImageView.getClass();
            if (str == null || str.length() == 0) {
                vegClassifierImageView.setVisibility(8);
            } else {
                vegClassifierImageView.setDietImage(str);
                vegClassifierImageView.setVisibility(0);
            }
            com.facebook.appevents.c.z0(this.D, z);
            DlsTextView dlsTextView = this.E;
            dlsTextView.getClass();
            String str9 = str8 == null ? "" : str8;
            in.swiggy.android.dls.span.e eVar2 = new in.swiggy.android.dls.span.e();
            eVar2.i(str9);
            Context context = dlsTextView.getContext();
            context.getClass();
            dlsTextView.setText(eVar2.a(context));
            if (str3 != null && !StringsKt.T(str3)) {
                Context context2 = dlsTextView.getContext();
                context2.getClass();
                int iK = (int) kotlin.jvm.internal.m.k(10.0f, context2);
                Context context3 = dlsTextView.getContext();
                context3.getClass();
                int iK2 = (int) kotlin.jvm.internal.m.k(5.0f, context3);
                com.bumptech.glide.l lVarT = com.bumptech.glide.c.d(dlsTextView.getContext()).t(str3);
                lVarT.Q(new in.swiggy.android.mxn.bindingadapters.b(iK, iK2, str9, dlsTextView, 0), null, lVarT, com.bumptech.glide.util.f.f15609a);
            }
            com.facebook.appevents.c.o0(this.K, bVar);
            in.swiggy.android.menupage.fragment.g.z(this.L, doTextInfoV3, false);
            in.swiggy.android.menupage.fragment.g.z(this.M, doTextInfoV4, false);
            com.bumptech.glide.d.y0(this.N, str5);
            com.bumptech.glide.d.y0(this.O, str2);
        }
        if (j5 != j3) {
            com.facebook.appevents.c.o0(this.x, function0);
            com.facebook.appevents.c.o0(this.D, directionClickListener);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.R != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.R = 4L;
        }
        C();
    }
}
