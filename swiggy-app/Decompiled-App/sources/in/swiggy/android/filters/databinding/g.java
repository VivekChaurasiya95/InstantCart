package in.swiggy.android.filters.databinding;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.z;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.n;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final SparseIntArray B;
    public long A;
    public final LinearLayoutCompat w;
    public final LinearLayoutCompat x;
    public final DlsTextView y;
    public in.swiggy.android.view.filtergroup.f z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.filters.f.child_container, 3);
        sparseIntArray.put(in.swiggy.android.filters.f.lottieViewFilter, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, B);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[1];
        LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = linearLayoutCompat;
        this.x = linearLayoutCompat2;
        this.y = dlsTextView;
        this.A = -1L;
        linearLayoutCompat.setTag(null);
        linearLayoutCompat2.setTag(null);
        dlsTextView.setTag(null);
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
        this.z = (in.swiggy.android.view.filtergroup.f) obj;
        synchronized (this) {
            this.A |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.view.filtergroup.a aVar;
        boolean z;
        boolean z2;
        Function0 function0;
        String str;
        String str2;
        String str3;
        String str4;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.view.filtergroup.f fVar = this.z;
        long j3 = j2 & 3;
        final boolean z3 = false;
        if (j3 == 0 || fVar == null) {
            aVar = null;
            z = false;
            z2 = false;
            function0 = null;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        } else {
            aVar = fVar.f68228i;
            z = fVar.f68222c;
            str = fVar.f68224e;
            str2 = fVar.b;
            String str5 = fVar.f68225f;
            String str6 = fVar.f68226g;
            z2 = fVar.f68223d;
            function0 = fVar.f68227h;
            str3 = str5;
            str4 = str6;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.w, function0);
            boolean z4 = z2;
            LinearLayoutCompat linearLayoutCompat = this.x;
            WeakHashMap weakHashMap = in.swiggy.android.g.f51602a;
            linearLayoutCompat.getClass();
            str3.getClass();
            str4.getClass();
            str.getClass();
            aVar.getClass();
            try {
                LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) linearLayoutCompat.findViewById(in.swiggy.android.filters.f.container);
                Drawable background = linearLayoutCompat.getBackground();
                Drawable background2 = linearLayoutCompat2.getBackground();
                final LottieAnimationView lottieAnimationView = (LottieAnimationView) linearLayoutCompat.findViewById(in.swiggy.android.filters.f.lottieViewFilter);
                final boolean z5 = true;
                final float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (z && aVar.E3()) {
                    if ((background instanceof LayerDrawable) && (background2 instanceof LayerDrawable)) {
                        ((LayerDrawable) background2).findDrawableByLayerId(in.swiggy.android.filters.f.highlight_overlay).setAlpha(0);
                        ((LayerDrawable) background).findDrawableByLayerId(in.swiggy.android.filters.f.highlight_shadow).setAlpha(0);
                    }
                    LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) linearLayoutCompat.findViewById(in.swiggy.android.filters.f.child_container);
                    linearLayoutCompat3.setVisibility(4);
                    lottieAnimationView.getClass();
                    n.k(lottieAnimationView.getContext(), str).b(new com.airbnb.lottie.z() { // from class: in.swiggy.android.b
                        @Override // com.airbnb.lottie.z
                        public final void onResult(Object obj) {
                            com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                            LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                            d0 d0VarE = in.swiggy.android.widget.griddishfirst.view.di.a.E(lottieAnimationView2);
                            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                            kotlinx.coroutines.n.w(d0VarE, kotlinx.coroutines.internal.m.f88127a, null, new BindingAdapters$loadLottieAnimation$1$1(lottieAnimationView2, jVar, f2, z5, null), 2);
                        }
                    });
                    linearLayoutCompat3.postOnAnimationDelayed(new androidx.camera.core.processing.concurrent.f(linearLayoutCompat3, linearLayoutCompat, background2, str3, background, str4, 5), 0L);
                    aVar.L();
                } else if (z4 && aVar.E3()) {
                    lottieAnimationView.getClass();
                    n.k(lottieAnimationView.getContext(), str).b(new com.airbnb.lottie.z() { // from class: in.swiggy.android.b
                        @Override // com.airbnb.lottie.z
                        public final void onResult(Object obj) {
                            com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                            LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                            d0 d0VarE = in.swiggy.android.widget.griddishfirst.view.di.a.E(lottieAnimationView2);
                            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                            kotlinx.coroutines.n.w(d0VarE, kotlinx.coroutines.internal.m.f88127a, null, new BindingAdapters$loadLottieAnimation$1$1(lottieAnimationView2, jVar, f2, z5, null), 2);
                        }
                    });
                    if ((background instanceof LayerDrawable) && (background2 instanceof LayerDrawable)) {
                        ((LayerDrawable) background2).findDrawableByLayerId(in.swiggy.android.filters.f.highlight_overlay).setAlpha(0);
                        ((LayerDrawable) background).findDrawableByLayerId(in.swiggy.android.filters.f.highlight_shadow).setAlpha(0);
                    }
                    aVar.L();
                } else {
                    lottieAnimationView.getClass();
                    final float f3 = 1.0f;
                    n.k(lottieAnimationView.getContext(), str).b(new com.airbnb.lottie.z() { // from class: in.swiggy.android.b
                        @Override // com.airbnb.lottie.z
                        public final void onResult(Object obj) {
                            com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                            LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                            d0 d0VarE = in.swiggy.android.widget.griddishfirst.view.di.a.E(lottieAnimationView2);
                            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                            kotlinx.coroutines.n.w(d0VarE, kotlinx.coroutines.internal.m.f88127a, null, new BindingAdapters$loadLottieAnimation$1$1(lottieAnimationView2, jVar, f3, z3, null), 2);
                        }
                    });
                    if ((background instanceof LayerDrawable) && (background2 instanceof LayerDrawable)) {
                        ((LayerDrawable) background2).findDrawableByLayerId(in.swiggy.android.filters.f.highlight_overlay).setAlpha(0);
                        ((LayerDrawable) background).findDrawableByLayerId(in.swiggy.android.filters.f.highlight_shadow).setAlpha(0);
                    }
                }
            } catch (Throwable th) {
                w.l("BindingAdaptersKt", th);
            }
            com.bumptech.glide.d.y0(this.y, str2);
            if (z.p >= 4) {
                this.x.setContentDescription(str2);
            }
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 2L;
        }
        C();
    }
}
