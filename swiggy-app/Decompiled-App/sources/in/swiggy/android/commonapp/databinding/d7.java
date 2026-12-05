package in.swiggy.android.commonapp.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class d7 extends androidx.databinding.z {
    public static final SparseIntArray G;
    public in.swiggy.android.discovery.splitpage.j A;
    public final LinearLayout B;
    public final View C;
    public final ImageView D;
    public com.example.widget_inline_filters.databinding.b E;
    public long F;
    public final AppCompatImageView w;
    public final CardContainer x;
    public final AppCompatImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.side_bar_v2, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, G);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        CardContainer cardContainer = (CardContainer) objArrX[2];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        this.w = appCompatImageView;
        this.x = cardContainer;
        this.y = appCompatImageView2;
        this.z = dlsTextView;
        this.F = -1L;
        appCompatImageView.setTag(null);
        cardContainer.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.B = linearLayout;
        linearLayout.setTag(null);
        View view2 = (View) objArrX[5];
        this.C = view2;
        view2.setTag(null);
        ImageView imageView = (ImageView) objArrX[6];
        this.D = imageView;
        imageView.setTag(null);
        appCompatImageView2.setTag(null);
        dlsTextView.setTag(null);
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
                this.F |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.discovery.splitpage.j) obj;
        synchronized (this) {
            this.F |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0147  */
    /* JADX WARN: Code duplicated, block: B:103:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0154  */
    /* JADX WARN: Code duplicated, block: B:105:0x0157  */
    /* JADX WARN: Code duplicated, block: B:108:0x015f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0162  */
    /* JADX WARN: Code duplicated, block: B:111:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0167  */
    /* JADX WARN: Code duplicated, block: B:114:0x016c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0172  */
    /* JADX WARN: Code duplicated, block: B:117:0x0175  */
    /* JADX WARN: Code duplicated, block: B:119:0x0178  */
    /* JADX WARN: Code duplicated, block: B:120:0x017b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0186  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:128:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:134:0x01df  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:140:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0119  */
    /* JADX WARN: Code duplicated, block: B:84:0x011e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0127  */
    /* JADX WARN: Code duplicated, block: B:88:0x012a  */
    /* JADX WARN: Code duplicated, block: B:90:0x012d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x012f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0134  */
    /* JADX WARN: Code duplicated, block: B:95:0x013a  */
    /* JADX WARN: Code duplicated, block: B:96:0x013d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0141  */
    /* JADX WARN: Code duplicated, block: B:99:0x0144  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float dimension;
        String str;
        String str2;
        com.example.widget_inline_filters.databinding.b bVar;
        in.swiggy.android.dls.cardcontainer.a aVar;
        TextColor textColor;
        TextStyleV2 textStyleV2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float dimension2;
        String str3;
        int i7;
        long j7;
        long j8;
        ObservableBoolean observableBoolean;
        boolean z;
        int i8;
        long j9;
        ObservableBoolean observableBoolean2;
        boolean z2;
        long j10;
        boolean z3;
        boolean z4;
        Resources resources;
        int i9;
        Resources resources2;
        int i10;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.discovery.splitpage.j jVar = this.A;
        long j11 = 63 & j2;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j11 != 0) {
            long j12 = j2 & 48;
            if (j12 != 0) {
                if (jVar != null) {
                    str3 = jVar.f42550l;
                    str = (String) jVar.r.getF87262a();
                    j5 = 56;
                    z3 = jVar.n;
                    z4 = jVar.f42546h;
                    j6 = 52;
                    bVar = this.E;
                    if (bVar == null) {
                        bVar = new com.example.widget_inline_filters.databinding.b(15);
                        this.E = bVar;
                    }
                    bVar.b = jVar;
                } else {
                    j5 = 56;
                    j6 = 52;
                    z3 = false;
                    z4 = false;
                    str = null;
                    bVar = null;
                    str3 = null;
                }
                if (j12 != 0) {
                    j2 |= z3 ? 32768L : 16384L;
                }
                if ((j2 & 48) != 0) {
                    j2 |= z4 ? 2048L : FileUtils.ONE_KB;
                }
                boolean zIsEmpty = str3 != null ? str3.isEmpty() : false;
                if ((j2 & 48) != 0) {
                    j2 |= zIsEmpty ? 512L : 256L;
                }
                LinearLayout linearLayout = this.B;
                if (z3) {
                    resources = linearLayout.getResources();
                    i9 = in.swiggy.android.mxn.i.dimen_16dp;
                } else {
                    resources = linearLayout.getResources();
                    i9 = in.swiggy.android.searchresults.h.dimen_4dp;
                }
                dimension2 = resources.getDimension(i9);
                LinearLayout linearLayout2 = this.B;
                if (z4) {
                    resources2 = linearLayout2.getResources();
                    i10 = in.swiggy.android.commonapp.f.dimen_24dp;
                } else {
                    resources2 = linearLayout2.getResources();
                    i10 = in.swiggy.android.commonapp.f.dimen_0dp;
                }
                dimension = resources2.getDimension(i10);
                i6 = zIsEmpty ? 8 : 0;
            } else {
                j5 = 56;
                j6 = 52;
                i6 = 0;
                dimension2 = 0.0f;
                dimension = 0.0f;
                str = null;
                bVar = null;
                str3 = null;
            }
            if ((j2 & 49) == 0) {
                aVar = null;
            } else {
                ObservableField observableField = jVar != null ? jVar.p : null;
                R(0, observableField);
                if (observableField != null) {
                    aVar = (in.swiggy.android.dls.cardcontainer.a) observableField.e();
                } else {
                    aVar = null;
                }
            }
            long j13 = j2 & 50;
            if (j13 != 0) {
                ObservableBoolean observableBoolean3 = jVar != null ? jVar.f42551m : null;
                j3 = 50;
                R(1, observableBoolean3);
                boolean z5 = observableBoolean3 != null ? observableBoolean3.b : false;
                if (j13 != 0) {
                    j2 |= z5 ? 2097152L : FileUtils.ONE_MB;
                }
                if (!z5) {
                    i7 = 8;
                }
                j7 = j2 & j6;
                if (j7 != 0) {
                    if (jVar != null) {
                        observableBoolean2 = jVar.o;
                    } else {
                        observableBoolean2 = null;
                    }
                    j4 = 49;
                    R(2, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    } else {
                        z2 = false;
                    }
                    if (j7 != 0) {
                        if (z2) {
                            j10 = 524416;
                        } else {
                            j10 = 262208;
                        }
                        j2 |= j10;
                    }
                    if (z2) {
                        textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    } else {
                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                    }
                    if (z2) {
                        textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                    } else {
                        textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                    }
                } else {
                    j4 = 49;
                    textColor = null;
                    textStyleV2 = null;
                }
                j8 = j2 & j5;
                if (j8 != 0) {
                    if (jVar != null) {
                        observableBoolean = jVar.q;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j8 != 0) {
                        if (z) {
                            j9 = 139264;
                        } else {
                            j9 = 69632;
                        }
                        j2 |= j9;
                    }
                    if (z) {
                        i5 = 8;
                    } else {
                        i5 = 4;
                    }
                    if (z) {
                        i8 = 0;
                    } else {
                        i8 = 8;
                    }
                    int i11 = i6;
                    i4 = i7;
                    i3 = i11;
                    String str4 = str3;
                    f2 = dimension2;
                    str2 = str4;
                    i2 = i8;
                } else {
                    int i12 = i6;
                    i4 = i7;
                    i3 = i12;
                    String str5 = str3;
                    f2 = dimension2;
                    str2 = str5;
                    i2 = 0;
                }
                if ((j2 & 48) != 0) {
                    com.google.android.play.core.splitinstall.l.N(this.w, str, BucketKey$BucketKeyValue.AGGRESSIVE);
                    in.swiggy.android.network.interceptors.v.C(this.B, f2);
                    in.swiggy.android.network.interceptors.v.D(this.B, dimension);
                    com.facebook.appevents.c.o0(this.B, bVar);
                    kotlin.jvm.internal.m.d(this.z, i3);
                    com.bumptech.glide.d.y0(this.z, str2);
                }
                if ((j2 & j4) != 0) {
                    this.x.setDataModel(aVar);
                }
                if ((j2 & j5) != 0) {
                    kotlin.jvm.internal.m.d(this.C, i5);
                    kotlin.jvm.internal.m.d(this.D, i2);
                }
                if ((j2 & j3) != 0) {
                    kotlin.jvm.internal.m.d(this.y, i4);
                }
                if ((j2 & j6) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.p(this.z, textStyleV2);
                    in.swiggy.android.commonsui.bindingadapters.u.n(this.z, textColor);
                }
            }
            j3 = 50;
            i7 = 0;
            j7 = j2 & j6;
            if (j7 != 0) {
                if (jVar != null) {
                    observableBoolean2 = jVar.o;
                } else {
                    observableBoolean2 = null;
                }
                j4 = 49;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
                if (j7 != 0) {
                    if (z2) {
                        j10 = 524416;
                    } else {
                        j10 = 262208;
                    }
                    j2 |= j10;
                }
                if (z2) {
                    textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                } else {
                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                }
                if (z2) {
                    textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                } else {
                    textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                }
            } else {
                j4 = 49;
                textColor = null;
                textStyleV2 = null;
            }
            j8 = j2 & j5;
            if (j8 != 0) {
                if (jVar != null) {
                    observableBoolean = jVar.q;
                } else {
                    observableBoolean = null;
                }
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
                if (j8 != 0) {
                    if (z) {
                        j9 = 139264;
                    } else {
                        j9 = 69632;
                    }
                    j2 |= j9;
                }
                if (z) {
                    i5 = 8;
                } else {
                    i5 = 4;
                }
                if (z) {
                    i8 = 0;
                } else {
                    i8 = 8;
                }
                int i13 = i6;
                i4 = i7;
                i3 = i13;
                String str6 = str3;
                f2 = dimension2;
                str2 = str6;
                i2 = i8;
            } else {
                int i14 = i6;
                i4 = i7;
                i3 = i14;
                String str7 = str3;
                f2 = dimension2;
                str2 = str7;
                i2 = 0;
            }
            if ((j2 & 48) != 0) {
                com.google.android.play.core.splitinstall.l.N(this.w, str, BucketKey$BucketKeyValue.AGGRESSIVE);
                in.swiggy.android.network.interceptors.v.C(this.B, f2);
                in.swiggy.android.network.interceptors.v.D(this.B, dimension);
                com.facebook.appevents.c.o0(this.B, bVar);
                kotlin.jvm.internal.m.d(this.z, i3);
                com.bumptech.glide.d.y0(this.z, str2);
            }
            if ((j2 & j4) != 0) {
                this.x.setDataModel(aVar);
            }
            if ((j2 & j5) != 0) {
                kotlin.jvm.internal.m.d(this.C, i5);
                kotlin.jvm.internal.m.d(this.D, i2);
            }
            if ((j2 & j3) != 0) {
                kotlin.jvm.internal.m.d(this.y, i4);
            }
            if ((j2 & j6) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.p(this.z, textStyleV2);
                in.swiggy.android.commonsui.bindingadapters.u.n(this.z, textColor);
            }
        }
        j3 = 50;
        j4 = 49;
        j5 = 56;
        j6 = 52;
        dimension = 0.0f;
        str = null;
        str2 = null;
        bVar = null;
        aVar = null;
        textColor = null;
        textStyleV2 = null;
        i2 = 0;
        i3 = 0;
        i4 = 0;
        i5 = 0;
        if ((j2 & 48) != 0) {
            com.google.android.play.core.splitinstall.l.N(this.w, str, BucketKey$BucketKeyValue.AGGRESSIVE);
            in.swiggy.android.network.interceptors.v.C(this.B, f2);
            in.swiggy.android.network.interceptors.v.D(this.B, dimension);
            com.facebook.appevents.c.o0(this.B, bVar);
            kotlin.jvm.internal.m.d(this.z, i3);
            com.bumptech.glide.d.y0(this.z, str2);
        }
        if ((j2 & j4) != 0) {
            this.x.setDataModel(aVar);
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.d(this.C, i5);
            kotlin.jvm.internal.m.d(this.D, i2);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.y, i4);
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.p(this.z, textStyleV2);
            in.swiggy.android.commonsui.bindingadapters.u.n(this.z, textColor);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 32L;
        }
        C();
    }
}
