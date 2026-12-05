package in.swiggy.android.imPdp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButtonV2;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;
import in.swiggy.dls.im.componentkit.items.PassPrice;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends z {
    public static final SparseIntArray O;
    public final DlsStrikethroughTextView A;
    public final MaxSaverPriceV2 B;
    public final OfferFlippingView C;
    public final ConstraintLayout D;
    public final UnavailableItemButtonV2 E;
    public final PassPrice F;
    public final AppCompatImageView G;
    public final DlsTextView H;
    public final DlsTextView I;
    public final DlsTextView J;
    public final DlsTextView K;
    public final DlsStrikethroughTextView L;
    public in.swiggy.android.imPdp.viewmodels.u M;
    public long N;
    public final DlsStrikethroughTextView w;
    public final AddItemButtonV2 x;
    public final DlsTextView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imPdp.m.priceLeft, 17);
        sparseIntArray.put(in.swiggy.android.imPdp.m.addBtnLeft, 18);
        sparseIntArray.put(in.swiggy.android.imPdp.m.addBtnBottom, 19);
        sparseIntArray.put(in.swiggy.android.imPdp.m.addBtnTop, 20);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(23, view, gVar);
        Object[] objArrX = z.x(gVar, view, 21, null, O);
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[8];
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) objArrX[15];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        DlsStrikethroughTextView dlsStrikethroughTextView2 = (DlsStrikethroughTextView) objArrX[11];
        MaxSaverPriceV2 maxSaverPriceV2 = (MaxSaverPriceV2) objArrX[12];
        OfferFlippingView offerFlippingView = (OfferFlippingView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        UnavailableItemButtonV2 unavailableItemButtonV2 = (UnavailableItemButtonV2) objArrX[16];
        PassPrice passPrice = (PassPrice) objArrX[13];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[10];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[14];
        DlsStrikethroughTextView dlsStrikethroughTextView3 = (DlsStrikethroughTextView) objArrX[9];
        this.w = dlsStrikethroughTextView;
        this.x = addItemButtonV2;
        this.y = dlsTextView;
        this.z = appCompatImageView;
        this.A = dlsStrikethroughTextView2;
        this.B = maxSaverPriceV2;
        this.C = offerFlippingView;
        this.D = constraintLayout;
        this.E = unavailableItemButtonV2;
        this.F = passPrice;
        this.G = appCompatImageView2;
        this.H = dlsTextView2;
        this.I = dlsTextView3;
        this.J = dlsTextView4;
        this.K = dlsTextView5;
        this.L = dlsStrikethroughTextView3;
        this.N = -1L;
        dlsStrikethroughTextView.setTag(null);
        addItemButtonV2.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        dlsStrikethroughTextView2.setTag(null);
        maxSaverPriceV2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        offerFlippingView.setTag(null);
        constraintLayout.setTag(null);
        unavailableItemButtonV2.setTag(null);
        passPrice.setTag(null);
        appCompatImageView2.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        dlsStrikethroughTextView3.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4194304;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.imPdp.viewmodels.u) obj);
        return true;
    }

    public final void Z(in.swiggy.android.imPdp.viewmodels.u uVar) {
        this.M = uVar;
        synchronized (this) {
            this.N |= 8388608;
        }
        c(225);
        C();
    }

    /* JADX WARN: Failed to calculate best type for var: r2v34 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v34 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v34 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v34 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v34 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 2753
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.imPdp.databinding.i.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.N != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.N = 16777216L;
        }
        C();
    }
}
