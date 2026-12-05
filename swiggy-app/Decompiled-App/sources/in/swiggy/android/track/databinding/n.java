package in.swiggy.android.track.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.ui.view.ZoomableShapeableImageView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.track.views.TopCropImageView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends androidx.databinding.z {
    public static final SparseIntArray I;
    public final ImageView A;
    public final ZoomableShapeableImageView B;
    public final TopCropImageView C;
    public final ImageView D;
    public in.swiggy.android.track.v4.viewmodels.immersiveads.d E;
    public final ImageView F;
    public in.swiggy.android.splash_revamped.databinding.c G;
    public long H;
    public final DlsTextView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.image_spacing, 9);
        sparseIntArray.put(in.swiggy.android.track.j.cta_top_barrier, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, I);
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        View view2 = (View) objArrX[9];
        ImageView imageView = (ImageView) objArrX[4];
        ZoomableShapeableImageView zoomableShapeableImageView = (ZoomableShapeableImageView) objArrX[5];
        TopCropImageView topCropImageView = (TopCropImageView) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ImageView imageView2 = (ImageView) objArrX[1];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = dlsTextView3;
        this.z = view2;
        this.A = imageView;
        this.B = zoomableShapeableImageView;
        this.C = topCropImageView;
        this.D = imageView2;
        this.H = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        imageView.setTag(null);
        zoomableShapeableImageView.setTag(null);
        topCropImageView.setTag(null);
        constraintLayout.setTag(null);
        ImageView imageView3 = (ImageView) objArrX[2];
        this.F = imageView3;
        imageView3.setTag(null);
        imageView2.setTag(null);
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
                    this.H |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 512;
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
        Z((in.swiggy.android.track.v4.viewmodels.immersiveads.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.track.v4.viewmodels.immersiveads.d dVar) {
        this.E = dVar;
        synchronized (this) {
            this.H |= FileUtils.ONE_KB;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014d  */
    /* JADX WARN: Code duplicated, block: B:101:0x0150  */
    /* JADX WARN: Code duplicated, block: B:104:0x0156  */
    /* JADX WARN: Code duplicated, block: B:105:0x015d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x016a  */
    /* JADX WARN: Code duplicated, block: B:111:0x016d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0174  */
    /* JADX WARN: Code duplicated, block: B:115:0x017b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0186 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0188  */
    /* JADX WARN: Code duplicated, block: B:120:0x018b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0191  */
    /* JADX WARN: Code duplicated, block: B:124:0x0198  */
    /* JADX WARN: Code duplicated, block: B:127:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:133:0x01af  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:146:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:77:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x010e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0111  */
    /* JADX WARN: Code duplicated, block: B:82:0x0118  */
    /* JADX WARN: Code duplicated, block: B:83:0x011f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0125  */
    /* JADX WARN: Code duplicated, block: B:88:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x012e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0133  */
    /* JADX WARN: Code duplicated, block: B:94:0x013b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0142  */
    /* JADX WARN: Code duplicated, block: B:99:0x014b A[DONT_INVERT] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        float f2;
        float f3;
        int i2;
        int i3;
        int i4;
        String str;
        Drawable drawableQ;
        String str2;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        int i5;
        Drawable drawableQ2;
        String str3;
        int iF;
        String str4;
        String str5;
        int iF2;
        float fD;
        long j9;
        String str6;
        long j10;
        ObservableBoolean observableBoolean;
        boolean z;
        int i6;
        int i7;
        long j11;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        Float f4;
        ObservableField observableField4;
        ObservableField observableField5;
        Integer num;
        boolean zD;
        Context context;
        int i8;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.immersiveads.d dVar = this.E;
        long j12 = 4095 & j2;
        float fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j12 != 0) {
            if ((j2 & 3073) == 0) {
                str = null;
            } else {
                ObservableField observableField6 = dVar != null ? dVar.u : null;
                R(0, observableField6);
                if (observableField6 != null) {
                    str = (String) observableField6.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 3074) != 0) {
                ObservableField observableField7 = dVar != null ? dVar.n : null;
                R(1, observableField7);
                iF2 = androidx.databinding.z.F(observableField7 != null ? (Integer) observableField7.e() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & 3076) != 0) {
                ObservableField observableField8 = dVar != null ? dVar.y : null;
                j4 = 3584;
                R(2, observableField8);
                fD = androidx.databinding.z.D(observableField8 != null ? (Float) observableField8.e() : null);
            } else {
                j4 = 3584;
                fD = 0.0f;
            }
            long j13 = j2 & 3072;
            int i9 = 6;
            j5 = 3328;
            if (j13 != 0) {
                if (dVar != null) {
                    cVar = this.G;
                    if (cVar == null) {
                        cVar = new in.swiggy.android.splash_revamped.databinding.c(i9);
                        this.G = cVar;
                    }
                    cVar.b = dVar;
                    i5 = dVar.f67543j;
                    zD = dVar.d();
                } else {
                    cVar = null;
                    i5 = 0;
                    zD = false;
                }
                if (j13 != 0) {
                    j2 |= zD ? 40960L : 20480L;
                }
                ImageView imageView = this.D;
                if (zD) {
                    context = imageView.getContext();
                    j6 = 3200;
                    i8 = in.swiggy.android.track.i.immersive_top_gradient;
                } else {
                    j6 = 3200;
                    context = imageView.getContext();
                    i8 = in.swiggy.android.track.i.immersive_top_gradient_light;
                }
                drawableQ = com.bumptech.glide.e.q(context, i8);
                drawableQ2 = com.bumptech.glide.e.q(this.y.getContext(), zD ? in.swiggy.android.track.i.rounded_background_cta_light : in.swiggy.android.track.i.rounded_background_cta_dark);
            } else {
                j6 = 3200;
                drawableQ = null;
                cVar = null;
                i5 = 0;
                drawableQ2 = null;
            }
            if ((j2 & 3080) != 0) {
                ObservableField observableField9 = dVar != null ? dVar.t : null;
                j7 = 3136;
                R(3, observableField9);
                str3 = observableField9 != null ? (String) observableField9.e() : null;
                if ((j2 & 3088) != 0) {
                    if (dVar != null) {
                        observableField5 = dVar.f67546m;
                    } else {
                        observableField5 = null;
                    }
                    R(4, observableField5);
                    if (observableField5 != null) {
                        num = (Integer) observableField5.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & 3104) != 0) {
                    if (dVar != null) {
                        observableField4 = dVar.x;
                    } else {
                        observableField4 = null;
                    }
                    j3 = 3104;
                    R(5, observableField4);
                    str4 = observableField4 != null ? (String) observableField4.e() : null;
                    if ((j2 & j7) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f67545l;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            f4 = (Float) observableField3.e();
                        } else {
                            f4 = null;
                        }
                        fD2 = androidx.databinding.z.D(f4);
                    }
                    if ((j2 & j6) == 0) {
                        str2 = null;
                    } else {
                        if (dVar != null) {
                            observableField2 = dVar.w;
                        } else {
                            observableField2 = null;
                        }
                        R(7, observableField2);
                        if (observableField2 != null) {
                            str2 = (String) observableField2.e();
                        } else {
                            str2 = null;
                        }
                    }
                    j9 = j2;
                    if ((j2 & 3328) == 0) {
                        str6 = null;
                    } else {
                        if (dVar != null) {
                            observableField = dVar.v;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            str6 = (String) observableField.e();
                        } else {
                            str6 = null;
                        }
                    }
                    j10 = j9 & j4;
                    if (j10 != 0) {
                        if (dVar != null) {
                            observableBoolean = dVar.f67544k;
                        } else {
                            observableBoolean = null;
                        }
                        R(9, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                        if (j10 != 0) {
                            if (z) {
                                j11 = 655360;
                            } else {
                                j11 = 327680;
                            }
                            j9 |= j11;
                        }
                        if (z) {
                            i6 = 0;
                        } else {
                            i6 = 8;
                        }
                        if (z) {
                            i7 = 8;
                        } else {
                            i7 = 0;
                        }
                        i2 = i6;
                        str5 = str6;
                        f3 = fD;
                        f2 = fD2;
                        j8 = j9;
                        i4 = iF2;
                        i3 = i7;
                    } else {
                        str5 = str6;
                        f3 = fD;
                        f2 = fD2;
                        j8 = j9;
                        i2 = 0;
                        i4 = iF2;
                        i3 = 0;
                    }
                } else {
                    j3 = 3104;
                }
                if ((j2 & j7) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.f67545l;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        f4 = (Float) observableField3.e();
                    } else {
                        f4 = null;
                    }
                    fD2 = androidx.databinding.z.D(f4);
                }
                if ((j2 & j6) == 0) {
                    str2 = null;
                } else {
                    if (dVar != null) {
                        observableField2 = dVar.w;
                    } else {
                        observableField2 = null;
                    }
                    R(7, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    } else {
                        str2 = null;
                    }
                }
                j9 = j2;
                if ((j2 & 3328) == 0) {
                    str6 = null;
                } else {
                    if (dVar != null) {
                        observableField = dVar.v;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str6 = (String) observableField.e();
                    } else {
                        str6 = null;
                    }
                }
                j10 = j9 & j4;
                if (j10 != 0) {
                    if (dVar != null) {
                        observableBoolean = dVar.f67544k;
                    } else {
                        observableBoolean = null;
                    }
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j10 != 0) {
                        if (z) {
                            j11 = 655360;
                        } else {
                            j11 = 327680;
                        }
                        j9 |= j11;
                    }
                    if (z) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    if (z) {
                        i7 = 8;
                    } else {
                        i7 = 0;
                    }
                    i2 = i6;
                    str5 = str6;
                    f3 = fD;
                    f2 = fD2;
                    j8 = j9;
                    i4 = iF2;
                    i3 = i7;
                } else {
                    str5 = str6;
                    f3 = fD;
                    f2 = fD2;
                    j8 = j9;
                    i2 = 0;
                    i4 = iF2;
                    i3 = 0;
                }
            } else {
                j7 = 3136;
            }
            if ((j2 & 3088) != 0) {
                if (dVar != null) {
                    observableField5 = dVar.f67546m;
                } else {
                    observableField5 = null;
                }
                R(4, observableField5);
                if (observableField5 != null) {
                    num = (Integer) observableField5.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
            } else {
                iF = 0;
            }
            if ((j2 & 3104) != 0) {
                if (dVar != null) {
                    observableField4 = dVar.x;
                } else {
                    observableField4 = null;
                }
                j3 = 3104;
                R(5, observableField4);
                if (observableField4 != null) {
                }
                if ((j2 & j7) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.f67545l;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        f4 = (Float) observableField3.e();
                    } else {
                        f4 = null;
                    }
                    fD2 = androidx.databinding.z.D(f4);
                }
                if ((j2 & j6) == 0) {
                    str2 = null;
                } else {
                    if (dVar != null) {
                        observableField2 = dVar.w;
                    } else {
                        observableField2 = null;
                    }
                    R(7, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    } else {
                        str2 = null;
                    }
                }
                j9 = j2;
                if ((j2 & 3328) == 0) {
                    str6 = null;
                } else {
                    if (dVar != null) {
                        observableField = dVar.v;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        str6 = (String) observableField.e();
                    } else {
                        str6 = null;
                    }
                }
                j10 = j9 & j4;
                if (j10 != 0) {
                    if (dVar != null) {
                        observableBoolean = dVar.f67544k;
                    } else {
                        observableBoolean = null;
                    }
                    R(9, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j10 != 0) {
                        if (z) {
                            j11 = 655360;
                        } else {
                            j11 = 327680;
                        }
                        j9 |= j11;
                    }
                    if (z) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    if (z) {
                        i7 = 8;
                    } else {
                        i7 = 0;
                    }
                    i2 = i6;
                    str5 = str6;
                    f3 = fD;
                    f2 = fD2;
                    j8 = j9;
                    i4 = iF2;
                    i3 = i7;
                } else {
                    str5 = str6;
                    f3 = fD;
                    f2 = fD2;
                    j8 = j9;
                    i2 = 0;
                    i4 = iF2;
                    i3 = 0;
                }
            } else {
                j3 = 3104;
            }
            if ((j2 & j7) != 0) {
                if (dVar != null) {
                    observableField3 = dVar.f67545l;
                } else {
                    observableField3 = null;
                }
                R(6, observableField3);
                if (observableField3 != null) {
                    f4 = (Float) observableField3.e();
                } else {
                    f4 = null;
                }
                fD2 = androidx.databinding.z.D(f4);
            }
            if ((j2 & j6) == 0) {
                str2 = null;
            } else {
                if (dVar != null) {
                    observableField2 = dVar.w;
                } else {
                    observableField2 = null;
                }
                R(7, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
            }
            j9 = j2;
            if ((j2 & 3328) == 0) {
                str6 = null;
            } else {
                if (dVar != null) {
                    observableField = dVar.v;
                } else {
                    observableField = null;
                }
                R(8, observableField);
                if (observableField != null) {
                    str6 = (String) observableField.e();
                } else {
                    str6 = null;
                }
            }
            j10 = j9 & j4;
            if (j10 != 0) {
                if (dVar != null) {
                    observableBoolean = dVar.f67544k;
                } else {
                    observableBoolean = null;
                }
                R(9, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
                if (j10 != 0) {
                    if (z) {
                        j11 = 655360;
                    } else {
                        j11 = 327680;
                    }
                    j9 |= j11;
                }
                if (z) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                if (z) {
                    i7 = 8;
                } else {
                    i7 = 0;
                }
                i2 = i6;
                str5 = str6;
                f3 = fD;
                f2 = fD2;
                j8 = j9;
                i4 = iF2;
                i3 = i7;
            } else {
                str5 = str6;
                f3 = fD;
                f2 = fD2;
                j8 = j9;
                i2 = 0;
                i4 = iF2;
                i3 = 0;
            }
        } else {
            j3 = 3104;
            j4 = 3584;
            j5 = 3328;
            j6 = 3200;
            j7 = 3136;
            j8 = j2;
            f2 = 0.0f;
            f3 = 0.0f;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            str = null;
            drawableQ = null;
            str2 = null;
            cVar = null;
            i5 = 0;
            drawableQ2 = null;
            str3 = null;
            iF = 0;
            str4 = null;
            str5 = null;
        }
        if ((j8 & 3080) != 0) {
            com.bumptech.glide.d.y0(this.w, str3);
        }
        if ((j8 & j4) != 0) {
            kotlin.jvm.internal.m.d(this.w, i3);
            kotlin.jvm.internal.m.d(this.x, i3);
            kotlin.jvm.internal.m.d(this.y, i2);
            kotlin.jvm.internal.m.d(this.B, i3);
        }
        if ((j8 & j7) != 0) {
            kotlin.jvm.internal.m.e0(this.x, f2);
            kotlin.jvm.internal.m.e0(this.y, f2);
        }
        if ((j8 & 3072) != 0) {
            com.facebook.appevents.c.o0(this.x, cVar);
            this.y.setBackground(drawableQ2);
            com.facebook.appevents.c.o0(this.y, cVar);
            in.swiggy.android.widgetlist.menufooter.di.a.N(this.y, i5);
            this.D.setImageDrawable(drawableQ);
        }
        if ((j8 & j6) != 0) {
            com.bumptech.glide.d.y0(this.x, str2);
            com.bumptech.glide.d.y0(this.y, str2);
        }
        if ((j8 & 3076) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.k(this.A, f3);
        }
        if ((j8 & j3) != 0) {
            in.swiggy.android.widgetlist.menufooter.di.a.C(this.A, str4, BucketKey$BucketKeyValue.MODERATE_HIGH);
        }
        if ((j8 & 3073) != 0) {
            ZoomableShapeableImageView zoomableShapeableImageView = this.B;
            com.google.android.play.core.splitinstall.l.J(zoomableShapeableImageView, str, com.bumptech.glide.e.q(zoomableShapeableImageView.getContext(), in.swiggy.android.track.i.bg_circle_gray), BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j8 & j5) != 0) {
            in.swiggy.android.widgetlist.menufooter.di.a.C(this.C, str5, BucketKey$BucketKeyValue.MODERATE_HIGH);
        }
        if ((j8 & 3088) != 0) {
            com.facebook.appevents.c.k0(this.F, iF);
        }
        if ((j8 & 3074) != 0) {
            com.facebook.appevents.c.k0(this.D, i4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 2048L;
        }
        C();
    }
}
