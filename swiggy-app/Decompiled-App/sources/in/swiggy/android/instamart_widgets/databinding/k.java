package in.swiggy.android.instamart_widgets.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends z {
    public static final SparseIntArray E;
    public final DlsTextView A;
    public final MaterialTextView B;
    public in.swiggy.android.instamart_widgets.infowidget.a C;
    public long D;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public final View y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.info_ai_container, 7);
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.vertical_guideline, 8);
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.info_icon, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = z.x(gVar, view, 10, null, E);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        View view2 = (View) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        MaterialTextView materialTextView = (MaterialTextView) objArrX[2];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.y = view2;
        this.z = linearLayout;
        this.A = dlsTextView2;
        this.B = materialTextView;
        this.D = -1L;
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        view2.setTag(null);
        linearLayout.setTag(null);
        dlsTextView2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        materialTextView.setTag(null);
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
                    this.D |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 128;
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
        this.C = (in.swiggy.android.instamart_widgets.infowidget.a) obj;
        synchronized (this) {
            this.D |= 256;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d A[PHI: r2
  0x007d: PHI (r2v3 long) = (r2v0 long), (r2v5 long) binds: [B:27:0x0057, B:40:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:78:0x0101  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        int i2;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int i3;
        String str10;
        String str11;
        String str12;
        String str13;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableField observableField5;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.instamart_widgets.infowidget.a aVar = this.C;
        if ((1023 & j2) != 0) {
            if ((j2 & 769) == 0) {
                str8 = null;
            } else {
                ObservableField observableField6 = aVar != null ? aVar.o : null;
                R(0, observableField6);
                if (observableField6 != null) {
                    str8 = (String) observableField6.e();
                } else {
                    str8 = null;
                }
            }
            if ((j2 & 770) == 0) {
                str9 = null;
            } else {
                ObservableField observableField7 = aVar != null ? aVar.p : null;
                R(1, observableField7);
                if (observableField7 != null) {
                    str9 = (String) observableField7.e();
                } else {
                    str9 = null;
                }
            }
            long j5 = j2 & 772;
            j3 = 896;
            if (j5 == 0) {
                i3 = 0;
            } else {
                ObservableBoolean observableBoolean = aVar != null ? aVar.r : null;
                R(2, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.b : false;
                if (j5 != 0) {
                    j2 |= z ? 2048L : FileUtils.ONE_KB;
                }
                if (z) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
            }
            if ((j2 & 824) != 0) {
                if (aVar != null) {
                    observableField3 = aVar.s;
                    observableField4 = aVar.u;
                    observableField5 = aVar.t;
                } else {
                    observableField3 = null;
                    observableField4 = null;
                    observableField5 = null;
                }
                j4 = 832;
                R(3, observableField3);
                R(4, observableField4);
                R(5, observableField5);
                str10 = observableField3 != null ? (String) observableField3.e() : null;
                str11 = observableField4 != null ? (String) observableField4.e() : null;
                str12 = observableField5 != null ? (String) observableField5.e() : null;
                if ((j2 & j4) == 0) {
                    str13 = null;
                } else {
                    if (aVar != null) {
                        observableField2 = aVar.n;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str13 = (String) observableField2.e();
                    } else {
                        str13 = null;
                    }
                }
                if ((j2 & 896) == 0) {
                    String str14 = str12;
                    str5 = str10;
                    str2 = str13;
                    str6 = str14;
                    str = str9;
                    str7 = str11;
                    i2 = i3;
                    str4 = str8;
                    str3 = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.q;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        String str15 = str12;
                        str5 = str10;
                        str2 = str13;
                        str6 = str15;
                        str7 = str11;
                        str4 = str8;
                        str3 = (String) observableField.e();
                        str = str9;
                        i2 = i3;
                    } else {
                        String str16 = str12;
                        str5 = str10;
                        str2 = str13;
                        str6 = str16;
                        str = str9;
                        str7 = str11;
                        i2 = i3;
                        str4 = str8;
                        str3 = null;
                    }
                }
            } else {
                j4 = 832;
                str10 = null;
                str11 = null;
            }
            if ((j2 & j4) == 0) {
                str13 = null;
            } else {
                if (aVar != null) {
                    observableField2 = aVar.n;
                } else {
                    observableField2 = null;
                }
                R(6, observableField2);
                if (observableField2 != null) {
                    str13 = (String) observableField2.e();
                } else {
                    str13 = null;
                }
            }
            if ((j2 & 896) == 0) {
                String str17 = str12;
                str5 = str10;
                str2 = str13;
                str6 = str17;
                str = str9;
                str7 = str11;
                i2 = i3;
                str4 = str8;
                str3 = null;
            } else {
                if (aVar != null) {
                    observableField = aVar.q;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    String str18 = str12;
                    str5 = str10;
                    str2 = str13;
                    str6 = str18;
                    str7 = str11;
                    str4 = str8;
                    str3 = (String) observableField.e();
                    str = str9;
                    i2 = i3;
                } else {
                    String str19 = str12;
                    str5 = str10;
                    str2 = str13;
                    str6 = str19;
                    str = str9;
                    str7 = str11;
                    i2 = i3;
                    str4 = str8;
                    str3 = null;
                }
            }
        } else {
            j3 = 896;
            j4 = 832;
            str = null;
            i2 = 0;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
        }
        if ((j2 & j4) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.w, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & 770) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 772) != 0) {
            kotlin.jvm.internal.m.d(this.y, i2);
            kotlin.jvm.internal.m.d(this.z, i2);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.A, str3);
        }
        if ((j2 & 769) != 0) {
            com.bumptech.glide.d.y0(this.B, str4);
        }
        if ((j2 & 824) != 0) {
            in.swiggy.android.instamart_widgets_kit.bindingadapters.n.a(this.B, str5, str6, str7);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 512L;
        }
        C();
    }
}
