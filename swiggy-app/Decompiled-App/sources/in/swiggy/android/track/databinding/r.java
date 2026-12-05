package in.swiggy.android.track.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.ui.view.ZoomableShapeableImageView;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends androidx.databinding.z {
    public static final SparseIntArray M;
    public final ImageView A;
    public final ImageView B;
    public final ImageView C;
    public final androidx.compose.runtime.internal.b D;
    public final androidx.compose.runtime.internal.b E;
    public in.swiggy.android.track.v4.viewmodels.immersiveads.m F;
    public final ImageView G;
    public final ImageView H;
    public q I;
    public q J;
    public q K;
    public long L;
    public final DlsTextView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final ZoomableShapeableImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.video_direct_layout_stub, 3);
        sparseIntArray.put(in.swiggy.android.track.j.video_clipped_layout_stub, 4);
    }

    public r(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, null, M);
        DlsTextView dlsTextView = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[10];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[11];
        ZoomableShapeableImageView zoomableShapeableImageView = (ZoomableShapeableImageView) objArrX[8];
        ImageView imageView = (ImageView) objArrX[6];
        ImageView imageView2 = (ImageView) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageView imageView3 = (ImageView) objArrX[1];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        super(11, view, gVar);
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = dlsTextView3;
        this.z = zoomableShapeableImageView;
        this.A = imageView;
        this.B = imageView2;
        this.C = imageView3;
        this.D = bVar;
        this.E = bVar2;
        this.L = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        zoomableShapeableImageView.setTag(null);
        imageView.setTag(null);
        imageView2.setTag(null);
        constraintLayout.setTag(null);
        ImageView imageView4 = (ImageView) objArrX[2];
        this.G = imageView4;
        imageView4.setTag(null);
        ImageView imageView5 = (ImageView) objArrX[5];
        this.H = imageView5;
        imageView5.setTag(null);
        imageView3.setTag(null);
        bVar.f6555e = this;
        bVar2.f6555e = this;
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
                    this.L |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= FileUtils.ONE_KB;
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
        this.F = (in.swiggy.android.track.v4.viewmodels.immersiveads.m) obj;
        synchronized (this) {
            this.L |= 2048;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x018e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0193  */
    /* JADX WARN: Code duplicated, block: B:121:0x019b  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:132:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:142:0x01da  */
    /* JADX WARN: Code duplicated, block: B:143:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:154:0x0202  */
    /* JADX WARN: Code duplicated, block: B:155:0x0209  */
    /* JADX WARN: Code duplicated, block: B:157:0x020f  */
    /* JADX WARN: Code duplicated, block: B:160:0x021a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x021c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0221  */
    /* JADX WARN: Code duplicated, block: B:166:0x022a  */
    /* JADX WARN: Code duplicated, block: B:167:0x022d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0230 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0232  */
    /* JADX WARN: Code duplicated, block: B:172:0x0238  */
    /* JADX WARN: Code duplicated, block: B:174:0x023e  */
    /* JADX WARN: Code duplicated, block: B:175:0x0240  */
    /* JADX WARN: Code duplicated, block: B:177:0x0244  */
    /* JADX WARN: Code duplicated, block: B:178:0x0247  */
    /* JADX WARN: Code duplicated, block: B:180:0x026b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0121  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        int i2;
        int i3;
        int i4;
        String str;
        String str2;
        Drawable drawable;
        q qVar;
        int i5;
        String str3;
        int i6;
        q qVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        String str4;
        long j8;
        Drawable drawable2;
        q qVar3;
        String str5;
        int iF;
        int i12;
        Drawable drawableQ;
        Drawable drawableQ2;
        q qVar4;
        q qVar5;
        q qVar6;
        String str6;
        int iF2;
        int iF3;
        int i13;
        String str7;
        String str8;
        int iF4;
        int iF5;
        long j9;
        int i14;
        ObservableBoolean observableBoolean;
        boolean z;
        int i15;
        int i16;
        long j10;
        ObservableField observableField;
        Integer num;
        ObservableField observableField2;
        Integer num2;
        ObservableField observableField3;
        ObservableField observableField4;
        Float f3;
        boolean z2;
        boolean zD;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.immersiveads.m mVar = this.F;
        long j11 = 8191 & j2;
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j11 != 0) {
            if ((j2 & 6145) == 0) {
                str5 = null;
            } else {
                ObservableField observableField5 = mVar != null ? mVar.z : null;
                R(0, observableField5);
                if (observableField5 != null) {
                    str5 = (String) observableField5.e();
                } else {
                    str5 = null;
                }
            }
            j3 = 7168;
            if ((j2 & 6146) != 0) {
                ObservableField observableField6 = mVar != null ? mVar.n : null;
                R(1, observableField6);
                iF = androidx.databinding.z.F(observableField6 != null ? (Integer) observableField6.e() : null);
            } else {
                iF = 0;
            }
            long j12 = j2 & 6144;
            j4 = 6656;
            j5 = 6400;
            if (j12 != 0) {
                if (mVar != null) {
                    qVar4 = this.I;
                    if (qVar4 == null) {
                        qVar4 = new q(2);
                        this.I = qVar4;
                    }
                    qVar4.b = mVar;
                    i5 = mVar.f67543j;
                    j6 = 6272;
                    qVar5 = this.J;
                    if (qVar5 == null) {
                        qVar5 = new q(0);
                        this.J = qVar5;
                    }
                    qVar5.b = mVar;
                    zD = mVar.d();
                    z2 = mVar.w;
                    j7 = 6208;
                    qVar6 = this.K;
                    if (qVar6 == null) {
                        qVar6 = new q(1);
                        this.K = qVar6;
                    }
                    qVar6.b = mVar;
                } else {
                    j6 = 6272;
                    j7 = 6208;
                    z2 = false;
                    qVar4 = null;
                    i5 = 0;
                    qVar5 = null;
                    zD = false;
                    qVar6 = null;
                }
                if (j12 != 0) {
                    j2 |= zD ? 327680L : 163840L;
                }
                if ((j2 & 6144) != 0) {
                    j2 |= z2 ? 1064960L : 532480L;
                }
                drawableQ = com.bumptech.glide.e.q(this.C.getContext(), zD ? in.swiggy.android.track.i.immersive_top_gradient : in.swiggy.android.track.i.immersive_top_gradient_light);
                drawableQ2 = com.bumptech.glide.e.q(this.y.getContext(), zD ? in.swiggy.android.track.i.rounded_background_cta_light : in.swiggy.android.track.i.rounded_background_cta_dark);
                i6 = z2 ? 8 : 0;
                i12 = z2 ? 0 : 8;
            } else {
                j6 = 6272;
                j7 = 6208;
                i12 = 0;
                drawableQ = null;
                drawableQ2 = null;
                qVar4 = null;
                i5 = 0;
                qVar5 = null;
                i6 = 0;
                qVar6 = null;
            }
            if ((j2 & 6148) == 0) {
                str6 = null;
            } else {
                ObservableField observableField7 = mVar != null ? mVar.y : null;
                R(2, observableField7);
                if (observableField7 != null) {
                    str6 = (String) observableField7.e();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & 6152) != 0) {
                ObservableField observableField8 = mVar != null ? mVar.F : null;
                R(3, observableField8);
                iF2 = androidx.databinding.z.F(observableField8 != null ? (Integer) observableField8.e() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & 6160) != 0) {
                ObservableField observableField9 = mVar != null ? mVar.f67546m : null;
                R(4, observableField9);
                iF3 = androidx.databinding.z.F(observableField9 != null ? (Integer) observableField9.e() : null);
            } else {
                iF3 = 0;
            }
            if ((j2 & 6176) != 0) {
                ObservableField observableField10 = mVar != null ? mVar.A : null;
                i13 = iF2;
                R(5, observableField10);
                str7 = observableField10 != null ? (String) observableField10.e() : null;
                if ((j2 & j7) == 0) {
                    if (mVar != null) {
                        observableField4 = mVar.f67545l;
                    } else {
                        observableField4 = null;
                    }
                    R(6, observableField4);
                    if (observableField4 != null) {
                        f3 = (Float) observableField4.e();
                    } else {
                        f3 = null;
                    }
                    fD = androidx.databinding.z.D(f3);
                }
                if ((j2 & j6) == 0) {
                    str8 = null;
                } else {
                    if (mVar != null) {
                        observableField3 = mVar.B;
                    } else {
                        observableField3 = null;
                    }
                    R(7, observableField3);
                    if (observableField3 != null) {
                        str8 = (String) observableField3.e();
                    } else {
                        str8 = null;
                    }
                }
                if ((j2 & 6400) != 0) {
                    if (mVar != null) {
                        observableField2 = mVar.C;
                    } else {
                        observableField2 = null;
                    }
                    R(8, observableField2);
                    if (observableField2 != null) {
                        num2 = (Integer) observableField2.e();
                    } else {
                        num2 = null;
                    }
                    iF4 = androidx.databinding.z.F(num2);
                } else {
                    iF4 = 0;
                }
                if ((j2 & 6656) != 0) {
                    if (mVar != null) {
                        observableField = mVar.H;
                    } else {
                        observableField = null;
                    }
                    R(9, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF5 = androidx.databinding.z.F(num);
                } else {
                    iF5 = 0;
                }
                j9 = j2 & 7168;
                i14 = iF5;
                if (j9 != 0) {
                    if (mVar != null) {
                        observableBoolean = mVar.f67544k;
                    } else {
                        observableBoolean = null;
                    }
                    R(10, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j9 != 0) {
                        if (z) {
                            j10 = 20971520;
                        } else {
                            j10 = 10485760;
                        }
                        j2 |= j10;
                    }
                    if (z) {
                        i15 = 0;
                    } else {
                        i15 = 8;
                    }
                    if (z) {
                        i16 = 8;
                    } else {
                        i16 = 0;
                    }
                    Drawable drawable3 = drawableQ;
                    i3 = i15;
                    qVar3 = qVar6;
                    qVar2 = qVar4;
                    qVar = qVar5;
                    str3 = str6;
                    drawable = drawable3;
                    i7 = iF;
                    str = str8;
                    int i17 = i13;
                    i11 = iF4;
                    f2 = fD;
                    j8 = j2;
                    i10 = i17;
                    drawable2 = drawableQ2;
                    str4 = str7;
                    i8 = iF3;
                    i9 = i14;
                    str2 = str5;
                    i4 = i12;
                    i2 = i16;
                } else {
                    i7 = iF;
                    str = str8;
                    int i18 = i13;
                    i11 = iF4;
                    f2 = fD;
                    j8 = j2;
                    i10 = i18;
                    drawable2 = drawableQ2;
                    qVar3 = qVar6;
                    str4 = str7;
                    i8 = iF3;
                    i9 = i14;
                    str2 = str5;
                    qVar2 = qVar4;
                    qVar = qVar5;
                    i4 = i12;
                    str3 = str6;
                    i2 = 0;
                    drawable = drawableQ;
                    i3 = 0;
                }
            } else {
                i13 = iF2;
            }
            if ((j2 & j7) == 0) {
                if (mVar != null) {
                    observableField4 = mVar.f67545l;
                } else {
                    observableField4 = null;
                }
                R(6, observableField4);
                if (observableField4 != null) {
                    f3 = (Float) observableField4.e();
                } else {
                    f3 = null;
                }
                fD = androidx.databinding.z.D(f3);
            }
            if ((j2 & j6) == 0) {
                str8 = null;
            } else {
                if (mVar != null) {
                    observableField3 = mVar.B;
                } else {
                    observableField3 = null;
                }
                R(7, observableField3);
                if (observableField3 != null) {
                    str8 = (String) observableField3.e();
                } else {
                    str8 = null;
                }
            }
            if ((j2 & 6400) != 0) {
                if (mVar != null) {
                    observableField2 = mVar.C;
                } else {
                    observableField2 = null;
                }
                R(8, observableField2);
                if (observableField2 != null) {
                    num2 = (Integer) observableField2.e();
                } else {
                    num2 = null;
                }
                iF4 = androidx.databinding.z.F(num2);
            } else {
                iF4 = 0;
            }
            if ((j2 & 6656) != 0) {
                if (mVar != null) {
                    observableField = mVar.H;
                } else {
                    observableField = null;
                }
                R(9, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                iF5 = androidx.databinding.z.F(num);
            } else {
                iF5 = 0;
            }
            j9 = j2 & 7168;
            i14 = iF5;
            if (j9 != 0) {
                if (mVar != null) {
                    observableBoolean = mVar.f67544k;
                } else {
                    observableBoolean = null;
                }
                R(10, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
                if (j9 != 0) {
                    if (z) {
                        j10 = 20971520;
                    } else {
                        j10 = 10485760;
                    }
                    j2 |= j10;
                }
                if (z) {
                    i15 = 0;
                } else {
                    i15 = 8;
                }
                if (z) {
                    i16 = 8;
                } else {
                    i16 = 0;
                }
                Drawable drawable4 = drawableQ;
                i3 = i15;
                qVar3 = qVar6;
                qVar2 = qVar4;
                qVar = qVar5;
                str3 = str6;
                drawable = drawable4;
                i7 = iF;
                str = str8;
                int i19 = i13;
                i11 = iF4;
                f2 = fD;
                j8 = j2;
                i10 = i19;
                drawable2 = drawableQ2;
                str4 = str7;
                i8 = iF3;
                i9 = i14;
                str2 = str5;
                i4 = i12;
                i2 = i16;
            } else {
                i7 = iF;
                str = str8;
                int i110 = i13;
                i11 = iF4;
                f2 = fD;
                j8 = j2;
                i10 = i110;
                drawable2 = drawableQ2;
                qVar3 = qVar6;
                str4 = str7;
                i8 = iF3;
                i9 = i14;
                str2 = str5;
                qVar2 = qVar4;
                qVar = qVar5;
                i4 = i12;
                str3 = str6;
                i2 = 0;
                drawable = drawableQ;
                i3 = 0;
            }
        } else {
            j3 = 7168;
            j4 = 6656;
            j5 = 6400;
            j6 = 6272;
            j7 = 6208;
            f2 = 0.0f;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            str = null;
            str2 = null;
            drawable = null;
            qVar = null;
            i5 = 0;
            str3 = null;
            i6 = 0;
            qVar2 = null;
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            i11 = 0;
            str4 = null;
            j8 = j2;
            drawable2 = null;
            qVar3 = null;
        }
        if ((j8 & 6148) != 0) {
            com.bumptech.glide.d.y0(this.w, str3);
        }
        if ((j8 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
            kotlin.jvm.internal.m.d(this.x, i2);
            kotlin.jvm.internal.m.d(this.y, i3);
            kotlin.jvm.internal.m.d(this.z, i2);
        }
        if ((j8 & j7) != 0) {
            kotlin.jvm.internal.m.e0(this.x, f2);
            kotlin.jvm.internal.m.e0(this.y, f2);
        }
        if ((j8 & 6144) != 0) {
            com.facebook.appevents.c.o0(this.x, qVar2);
            this.y.setBackground(drawable2);
            com.facebook.appevents.c.o0(this.y, qVar2);
            in.swiggy.android.widgetlist.menufooter.di.a.N(this.y, i5);
            com.facebook.appevents.c.o0(this.A, qVar3);
            com.facebook.appevents.c.o0(this.B, qVar);
            this.C.setImageDrawable(drawable);
            if (!this.D.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.D.f6552a, i6);
            }
            if (this.D.m()) {
                ((androidx.databinding.z) this.D.b).N(225, mVar);
            }
            if (!this.E.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.E.f6552a, i4);
            }
            if (this.E.m()) {
                ((androidx.databinding.z) this.E.b).N(225, mVar);
            }
        }
        if ((j8 & j6) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j8 & 6145) != 0) {
            ZoomableShapeableImageView zoomableShapeableImageView = this.z;
            com.google.android.play.core.splitinstall.l.J(zoomableShapeableImageView, str2, com.bumptech.glide.e.q(zoomableShapeableImageView.getContext(), in.swiggy.android.track.i.bg_circle_gray), BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j8 & j5) != 0) {
            kotlin.jvm.internal.m.j0(this.A, i11);
        }
        if ((j8 & 6152) != 0) {
            this.A.setImageResource(i10);
        }
        if ((j8 & j4) != 0) {
            this.B.setImageResource(i9);
        }
        if ((j8 & 6160) != 0) {
            com.facebook.appevents.c.k0(this.G, i8);
        }
        if ((j8 & 6176) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.H, str4);
        }
        if ((j8 & 6146) != 0) {
            com.facebook.appevents.c.k0(this.C, i7);
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.D.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.E.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 4096L;
        }
        C();
    }
}
