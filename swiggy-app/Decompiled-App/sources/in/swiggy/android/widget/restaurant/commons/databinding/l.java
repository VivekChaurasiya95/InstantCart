package in.swiggy.android.widget.restaurant.commons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.componentkit.menuitem.MenuHeaderRatingViewV2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends z {
    public static final androidx.work.impl.model.z M;
    public static final SparseIntArray N;
    public final ConstraintLayout A;
    public final AppCompatImageView B;
    public final DlsTextView C;
    public final e D;
    public final h E;
    public final MenuHeaderRatingViewV2 F;
    public final DlsTextView G;
    public final DlsTextView H;
    public in.swiggy.android.widget.restaurant.commons.k I;
    public final ConstraintLayout J;
    public final DlsTextView K;
    public long L;
    public final AppCompatImageView w;
    public final View x;
    public final AppCompatImageView y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(15);
        M = zVar;
        zVar.Q(10, new String[]{"layout_dish_search_v4_offers_optimised_v1", "layout_dish_search_v4_swiggy_one_optimised_v1"}, new int[]{11, 12}, new int[]{in.swiggy.android.widget.restaurant.commons.f.layout_dish_search_v4_offers_optimised_v1, in.swiggy.android.widget.restaurant.commons.f.layout_dish_search_v4_swiggy_one_optimised_v1});
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.restaurant.commons.e.rating_count, 13);
        sparseIntArray.put(in.swiggy.android.widget.restaurant.commons.e.backgroundView, 14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 15, M, N);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        View view2 = (View) objArrX[14];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[6];
        View view3 = (View) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[9];
        e eVar = (e) objArrX[11];
        h hVar = (h) objArrX[12];
        MenuHeaderRatingViewV2 menuHeaderRatingViewV2 = (MenuHeaderRatingViewV2) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        this.w = appCompatImageView;
        this.x = view2;
        this.y = appCompatImageView2;
        this.z = view3;
        this.A = constraintLayout;
        this.B = appCompatImageView3;
        this.C = dlsTextView;
        this.D = eVar;
        this.E = hVar;
        this.F = menuHeaderRatingViewV2;
        this.G = dlsTextView2;
        this.H = dlsTextView3;
        this.L = -1L;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        view3.setTag(null);
        constraintLayout.setTag(null);
        appCompatImageView3.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[10];
        this.J = constraintLayout2;
        constraintLayout2.setTag(null);
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[7];
        this.K = dlsTextView4;
        dlsTextView4.setTag(null);
        dlsTextView.setTag(null);
        if (eVar != null) {
            eVar.f10148k = this;
        }
        if (hVar != null) {
            hVar.f10148k = this;
        }
        menuHeaderRatingViewV2.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.restaurant.commons.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.restaurant.commons.k kVar) {
        this.I = kVar;
        synchronized (this) {
            this.L |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0104  */
    /* JADX WARN: Code duplicated, block: B:60:0x0109  */
    /* JADX WARN: Code duplicated, block: B:63:0x0111  */
    /* JADX WARN: Code duplicated, block: B:65:0x012a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        String str3;
        boolean z4;
        boolean z5;
        Function0 function0;
        TextColor textColor;
        in.swiggy.android.widget.restaurant.commons.m mVar;
        String strA;
        String str4;
        in.swiggy.dls.componentkit.menuitem.z zVar;
        String str5;
        boolean z6;
        boolean z7;
        String string;
        boolean z8;
        String str6;
        String str7;
        boolean z9;
        boolean z10;
        ObservableField observableField;
        String str8;
        String str9;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar;
        String str10;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.I;
        long j6 = 96;
        long j7 = 97;
        if ((103 & j2) != 0) {
            if ((j2 & 97) == 0) {
                z7 = false;
            } else {
                ObservableBoolean observableBoolean = kVar != null ? kVar.x : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z7 = observableBoolean.b;
                } else {
                    z7 = false;
                }
            }
            long j8 = j2 & 96;
            if (j8 != 0) {
                if (kVar != null) {
                    str8 = kVar.d0;
                    str6 = kVar.f77218m;
                    j4 = 100;
                    str3 = kVar.t;
                    z2 = kVar.U;
                    j5 = 98;
                    z5 = kVar.f0;
                    function0 = kVar.b;
                    textColor = kVar.e0;
                    mVar = kVar.u;
                    str9 = kVar.o;
                    str4 = kVar.A;
                    bVar = kVar.T;
                } else {
                    j4 = 100;
                    j5 = 98;
                    str8 = null;
                    str6 = null;
                    str3 = null;
                    z2 = false;
                    z5 = false;
                    function0 = null;
                    textColor = null;
                    mVar = null;
                    str9 = null;
                    str4 = null;
                    bVar = null;
                }
                long j9 = j2;
                z3 = mVar != null ? mVar.f77228j : false;
                if (j8 != 0) {
                    j9 |= z3 ? 256L : 128L;
                }
                int length = str9 != null ? str9.length() : 0;
                if (bVar != null) {
                    strA = bVar.a();
                    z = bVar.v;
                    str10 = bVar.A;
                    zVar = (in.swiggy.dls.componentkit.menuitem.z) bVar.f77201l.getF87262a();
                } else {
                    str10 = null;
                    strA = null;
                    zVar = null;
                    z = false;
                }
                String str11 = str10;
                z4 = length > 0;
                str7 = str8;
                string = this.G.getResources().getString(in.swiggy.android.widget.restaurant.commons.g.sla_content_description, str11);
                j2 = j9;
            } else {
                j6 = 96;
                j7 = 97;
                j4 = 100;
                j5 = 98;
                string = null;
                str6 = null;
                str3 = null;
                z2 = false;
                z5 = false;
                function0 = null;
                textColor = null;
                mVar = null;
                strA = null;
                str4 = null;
                zVar = null;
                z3 = false;
                z = false;
                z4 = false;
                str7 = null;
            }
            if ((j2 & j5) != 0) {
                j3 = j2;
                ObservableBoolean observableBoolean2 = kVar != null ? kVar.n0 : null;
                R(1, observableBoolean2);
                z9 = observableBoolean2 != null ? observableBoolean2.b : false;
                if ((j3 & j4) != 0) {
                    if (kVar != null) {
                        observableField = kVar.m0;
                    } else {
                        observableField = null;
                    }
                    z10 = z9;
                    R(2, observableField);
                    if (observableField != null) {
                        z6 = z10;
                        str5 = (String) observableField.e();
                    }
                    str2 = str6;
                    str = str7;
                } else {
                    z10 = z9;
                }
                z6 = z10;
                str5 = null;
                str2 = str6;
                str = str7;
            } else {
                j3 = j2;
            }
            if ((j3 & j4) != 0) {
                if (kVar != null) {
                    observableField = kVar.m0;
                } else {
                    observableField = null;
                }
                z10 = z9;
                R(2, observableField);
                if (observableField != null) {
                    z6 = z10;
                    str5 = (String) observableField.e();
                }
                str2 = str6;
                str = str7;
            } else {
                z10 = z9;
            }
            z6 = z10;
            str5 = null;
            str2 = str6;
            str = str7;
        } else {
            j3 = j2;
            j6 = 96;
            j7 = 97;
            j4 = 100;
            j5 = 98;
            z = false;
            z2 = false;
            z3 = false;
            str = null;
            str2 = null;
            str3 = null;
            z4 = false;
            z5 = false;
            function0 = null;
            textColor = null;
            mVar = null;
            strA = null;
            str4 = null;
            zVar = null;
            str5 = null;
            z6 = false;
            z7 = false;
            string = null;
        }
        long j10 = j3 & j6;
        if (j10 != 0) {
            z8 = z3 ? true : z4;
        } else {
            z8 = false;
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.w, z2);
            com.google.android.play.core.splitinstall.l.K(this.y, str3, BucketKey$BucketKeyValue.PASSIVE);
            androidx.transition.h.S(this.A, Haptic.Weak, function0);
            com.facebook.appevents.c.z0(this.J, z8);
            com.bumptech.glide.d.y0(this.K, str4);
            com.bumptech.glide.d.y0(this.C, str);
            com.facebook.appevents.c.z0(this.C, z5);
            this.C.setTextColor(textColor);
            com.facebook.appevents.c.z0(this.D.f10142e, z4);
            this.D.Z(kVar);
            com.facebook.appevents.c.z0(this.E.f10142e, z3);
            this.E.Z(mVar);
            this.F.setDataModel(zVar);
            com.bumptech.glide.d.y0(this.G, strA);
            com.facebook.appevents.c.z0(this.G, z);
            String str12 = str2;
            in.swiggy.android.notificationkit.processors.b.j(this.H, str12);
            if (z.p >= 4) {
                this.G.setContentDescription(string);
                this.H.setContentDescription(str12);
            }
        }
        if ((j3 & j7) != 0) {
            boolean z11 = z7;
            com.facebook.appevents.c.z0(this.y, z11);
            com.facebook.appevents.c.z0(this.z, z11);
        }
        if ((j3 & j5) != 0) {
            com.facebook.appevents.c.z0(this.B, z6);
        }
        if ((j3 & j4) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.B, str5, BucketKey$BucketKeyValue.PASSIVE);
        }
        this.D.h();
        this.E.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.L != 0) {
                    return true;
                }
                return this.D.p() || this.E.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 64L;
        }
        this.D.t();
        this.E.t();
        C();
    }
}
