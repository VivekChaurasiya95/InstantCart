package in.swiggy.android.filters.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends z {
    public static final SparseIntArray C;
    public in.swiggy.android.feature.offers.newsortfilter.viewmodel.d A;
    public long B;
    public final AppCompatCheckBox w;
    public final ConstraintLayout x;
    public final AppCompatRadioButton y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.filters.f.barrier, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, C);
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        this.w = appCompatCheckBox;
        this.x = constraintLayout;
        this.y = appCompatRadioButton;
        this.z = dlsTextView;
        this.B = -1L;
        appCompatCheckBox.setTag(null);
        constraintLayout.setTag(null);
        appCompatRadioButton.setTag(null);
        dlsTextView.setTag(null);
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
                    this.B |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 64;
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
        this.A = (in.swiggy.android.feature.offers.newsortfilter.viewmodel.d) obj;
        synchronized (this) {
            this.B |= 128;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        String str;
        TextStyle textStyle;
        in.swiggy.android.feature.landing.service.a aVar;
        String title;
        TextColor textColor;
        String str2;
        boolean z;
        int iF;
        int i2;
        int iF2;
        String str3;
        Facet facet;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.feature.offers.newsortfilter.viewmodel.d dVar = this.A;
        long j6 = 392;
        String str4 = null;
        if ((511 & j2) != 0) {
            if ((j2 & 385) == 0) {
                textStyle = null;
            } else {
                ObservableField observableField = dVar != null ? dVar.f49643g : null;
                R(0, observableField);
                if (observableField != null) {
                    textStyle = (TextStyle) observableField.e();
                } else {
                    textStyle = null;
                }
            }
            if ((j2 & 386) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = dVar != null ? dVar.f49640d : null;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            j3 = 448;
            if ((j2 & 384) != 0) {
                if (dVar != null) {
                    i2 = dVar.b;
                    j4 = 416;
                    aVar = new in.swiggy.android.feature.landing.service.a(dVar, 5);
                    facet = dVar.f49638a;
                } else {
                    j4 = 416;
                    aVar = null;
                    facet = null;
                    i2 = 0;
                }
                title = facet != null ? facet.getTitle() : null;
            } else {
                j4 = 416;
                aVar = null;
                title = null;
                i2 = 0;
            }
            j5 = 400;
            if ((j2 & 388) == 0) {
                textColor = null;
            } else {
                ObservableField observableField2 = dVar != null ? dVar.f49644h : null;
                R(2, observableField2);
                if (observableField2 != null) {
                    textColor = (TextColor) observableField2.e();
                } else {
                    textColor = null;
                }
            }
            if ((j2 & 392) != 0) {
                ObservableField observableField3 = dVar != null ? dVar.f49641e : null;
                R(3, observableField3);
                iF2 = z.F(observableField3 != null ? (Integer) observableField3.e() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & 400) == 0) {
                str3 = null;
            } else {
                ObservableField observableField4 = dVar != null ? dVar.f49646j : null;
                R(4, observableField4);
                if (observableField4 != null) {
                    str3 = (String) observableField4.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & j4) != 0) {
                ObservableField observableField5 = dVar != null ? dVar.f49642f : null;
                R(5, observableField5);
                iF = z.F(observableField5 != null ? (Integer) observableField5.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 448) != 0) {
                ObservableField observableField6 = dVar != null ? dVar.f49647k : null;
                R(6, observableField6);
                if (observableField6 != null) {
                    str4 = (String) observableField6.e();
                }
            }
            str2 = str3;
            str = str4;
        } else {
            j6 = 392;
            j3 = 448;
            j4 = 416;
            j5 = 400;
            str = null;
            textStyle = null;
            aVar = null;
            title = null;
            textColor = null;
            str2 = null;
            z = false;
            iF = 0;
            i2 = 0;
            iF2 = 0;
        }
        if ((j2 & 386) != 0) {
            in.swiggy.android.utils.toolargetool.d.F(this.w, z);
            in.swiggy.android.utils.toolargetool.d.F(this.y, z);
        }
        if ((j2 & j4) != 0) {
            m.d(this.w, iF);
        }
        if ((256 & j2) != 0) {
            com.facebook.appevents.c.Q(this.w, true);
            com.facebook.appevents.c.Q(this.y, true);
        }
        if ((j2 & 384) != 0) {
            u.k(this.x, i2);
            com.facebook.appevents.c.o0(this.x, aVar);
            com.bumptech.glide.d.y0(this.z, title);
        }
        if ((j2 & j3) != 0 && z.p >= 4) {
            this.x.setContentDescription(str);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.W(this.x, str2, null, null, null, null);
        }
        if ((j2 & j6) != 0) {
            m.d(this.y, iF2);
        }
        if ((j2 & 388) != 0) {
            u.n(this.z, textColor);
        }
        if ((j2 & 385) != 0) {
            u.o(this.z, textStyle);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 256L;
        }
        C();
    }
}
