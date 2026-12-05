package in.swiggy.android.dash.databinding;

import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final ConstraintLayout A;
    public final ImageView B;
    public final ImageView C;
    public in.swiggy.android.composer.feature.referral.ui.toing.q D;
    public long E;
    public final DlsTextView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public in.swiggy.android.dash.timeline.list.viewModel.component.f z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.image, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, F);
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = dlsTextView3;
        this.E = -1L;
        dlsTextView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.A = constraintLayout;
        constraintLayout.setTag(null);
        ImageView imageView = (ImageView) objArrX[1];
        this.B = imageView;
        imageView.setTag(null);
        ImageView imageView2 = (ImageView) objArrX[2];
        this.C = imageView2;
        imageView2.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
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
                    this.E |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 64;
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
        this.z = (in.swiggy.android.dash.timeline.list.viewModel.component.f) obj;
        synchronized (this) {
            this.E |= 128;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x015b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0166  */
    /* JADX WARN: Code duplicated, block: B:108:0x0171  */
    /* JADX WARN: Code duplicated, block: B:111:0x017c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0189  */
    /* JADX WARN: Code duplicated, block: B:117:0x0194  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00df  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x0100  */
    /* JADX WARN: Code duplicated, block: B:88:0x0109  */
    /* JADX WARN: Code duplicated, block: B:89:0x0112  */
    /* JADX WARN: Code duplicated, block: B:91:0x011f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0140  */
    /* JADX WARN: Code duplicated, block: B:99:0x0150  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        int i3;
        Function0 function0;
        String str;
        String str2;
        SpannableString spannableString;
        int i4;
        in.swiggy.android.composer.feature.referral.ui.toing.q qVar;
        String str3;
        int iF;
        int iF2;
        Function0 function1;
        SpannableString spannableString2;
        ObservableField observableField;
        Integer num;
        ObservableField observableField2;
        ObservableInt observableInt;
        ObservableField observableField3;
        Function0 function2;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.dash.timeline.list.viewModel.component.f fVar = this.z;
        long j6 = 392;
        if ((511 & j2) != 0) {
            if ((j2 & 385) == 0) {
                str = null;
            } else {
                ObservableField observableField4 = fVar != null ? fVar.o : null;
                R(0, observableField4);
                if (observableField4 != null) {
                    str = (String) observableField4.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 386) != 0) {
                ObservableField observableField5 = fVar != null ? fVar.n : null;
                R(1, observableField5);
                iF2 = androidx.databinding.z.F(observableField5 != null ? (Integer) observableField5.e() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & 388) != 0) {
                j4 = 448;
                ObservableField observableField6 = fVar != null ? fVar.f41029j : null;
                R(2, observableField6);
                str2 = observableField6 != null ? (String) observableField6.e() : null;
                if ((j2 & 384) != 0) {
                    if (fVar != null) {
                        function1 = fVar.q;
                        j5 = 416;
                        function2 = fVar.r;
                    } else {
                        j5 = 416;
                        function1 = null;
                        function2 = null;
                    }
                    if (function2 != null) {
                        qVar = this.D;
                        if (qVar == null) {
                            qVar = new in.swiggy.android.composer.feature.referral.ui.toing.q(1);
                            this.D = qVar;
                        }
                        qVar.b = function2;
                    }
                    if ((j2 & 392) == 0) {
                        spannableString2 = null;
                    } else {
                        if (fVar != null) {
                            observableField3 = fVar.f41030k;
                        } else {
                            observableField3 = null;
                        }
                        R(3, observableField3);
                        if (observableField3 != null) {
                            spannableString2 = (SpannableString) observableField3.e();
                        } else {
                            spannableString2 = null;
                        }
                    }
                    if ((j2 & 400) != 0) {
                        if (fVar != null) {
                            observableInt = fVar.p;
                        } else {
                            observableInt = null;
                        }
                        j3 = 400;
                        R(4, observableInt);
                        i4 = observableInt != null ? observableInt.b : 0;
                        if ((j2 & j5) == 0) {
                            str3 = null;
                        } else {
                            if (fVar != null) {
                                observableField2 = fVar.f41031l;
                            } else {
                                observableField2 = null;
                            }
                            R(5, observableField2);
                            if (observableField2 != null) {
                                str3 = (String) observableField2.e();
                            } else {
                                str3 = null;
                            }
                        }
                        if ((j2 & j4) != 0) {
                            if (fVar != null) {
                                observableField = fVar.f41032m;
                                i2 = fVar.f41028i;
                            } else {
                                i2 = 0;
                                observableField = null;
                            }
                            j6 = 392;
                            R(6, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF = androidx.databinding.z.F(num);
                            Function0 function3 = function1;
                            spannableString = spannableString2;
                            i3 = iF2;
                            function0 = function3;
                        } else {
                            Function0 function4 = function1;
                            spannableString = spannableString2;
                            i3 = iF2;
                            function0 = function4;
                            i2 = 0;
                        }
                        if ((j2 & 384) != 0) {
                            com.facebook.appevents.c.o0(this.w, function0);
                            com.facebook.appevents.c.o0(this.C, qVar);
                        }
                        if ((j2 & 386) != 0) {
                            kotlin.jvm.internal.m.d(this.w, i3);
                        }
                        if ((j2 & 385) != 0) {
                            com.bumptech.glide.d.y0(this.w, str);
                        }
                        if ((j2 & j4) != 0) {
                            androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                        }
                        if ((j2 & j3) != 0) {
                            com.facebook.appevents.c.k0(this.B, i4);
                        }
                        if ((j2 & 388) != 0) {
                            com.google.android.play.core.splitinstall.l.K(this.B, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
                        }
                        if ((j2 & j5) != 0) {
                            com.bumptech.glide.d.y0(this.x, str3);
                        }
                        if ((j2 & j6) != 0) {
                            com.bumptech.glide.d.y0(this.y, spannableString);
                        }
                    }
                    j3 = 400;
                    if ((j2 & j5) == 0) {
                        str3 = null;
                    } else {
                        if (fVar != null) {
                            observableField2 = fVar.f41031l;
                        } else {
                            observableField2 = null;
                        }
                        R(5, observableField2);
                        if (observableField2 != null) {
                            str3 = (String) observableField2.e();
                        } else {
                            str3 = null;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (fVar != null) {
                            observableField = fVar.f41032m;
                            i2 = fVar.f41028i;
                        } else {
                            i2 = 0;
                            observableField = null;
                        }
                        j6 = 392;
                        R(6, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                        Function0 function5 = function1;
                        spannableString = spannableString2;
                        i3 = iF2;
                        function0 = function5;
                    } else {
                        Function0 function6 = function1;
                        spannableString = spannableString2;
                        i3 = iF2;
                        function0 = function6;
                        i2 = 0;
                    }
                    if ((j2 & 384) != 0) {
                        com.facebook.appevents.c.o0(this.w, function0);
                        com.facebook.appevents.c.o0(this.C, qVar);
                    }
                    if ((j2 & 386) != 0) {
                        kotlin.jvm.internal.m.d(this.w, i3);
                    }
                    if ((j2 & 385) != 0) {
                        com.bumptech.glide.d.y0(this.w, str);
                    }
                    if ((j2 & j4) != 0) {
                        androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                    }
                    if ((j2 & j3) != 0) {
                        com.facebook.appevents.c.k0(this.B, i4);
                    }
                    if ((j2 & 388) != 0) {
                        com.google.android.play.core.splitinstall.l.K(this.B, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
                    }
                    if ((j2 & j5) != 0) {
                        com.bumptech.glide.d.y0(this.x, str3);
                    }
                    if ((j2 & j6) != 0) {
                        com.bumptech.glide.d.y0(this.y, spannableString);
                    }
                }
                j5 = 416;
                function1 = null;
                qVar = null;
                if ((j2 & 392) == 0) {
                    spannableString2 = null;
                } else {
                    if (fVar != null) {
                        observableField3 = fVar.f41030k;
                    } else {
                        observableField3 = null;
                    }
                    R(3, observableField3);
                    if (observableField3 != null) {
                        spannableString2 = (SpannableString) observableField3.e();
                    } else {
                        spannableString2 = null;
                    }
                }
                if ((j2 & 400) != 0) {
                    if (fVar != null) {
                        observableInt = fVar.p;
                    } else {
                        observableInt = null;
                    }
                    j3 = 400;
                    R(4, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j5) == 0) {
                        str3 = null;
                    } else {
                        if (fVar != null) {
                            observableField2 = fVar.f41031l;
                        } else {
                            observableField2 = null;
                        }
                        R(5, observableField2);
                        if (observableField2 != null) {
                            str3 = (String) observableField2.e();
                        } else {
                            str3 = null;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (fVar != null) {
                            observableField = fVar.f41032m;
                            i2 = fVar.f41028i;
                        } else {
                            i2 = 0;
                            observableField = null;
                        }
                        j6 = 392;
                        R(6, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                        Function0 function7 = function1;
                        spannableString = spannableString2;
                        i3 = iF2;
                        function0 = function7;
                    } else {
                        Function0 function8 = function1;
                        spannableString = spannableString2;
                        i3 = iF2;
                        function0 = function8;
                        i2 = 0;
                    }
                    if ((j2 & 384) != 0) {
                        com.facebook.appevents.c.o0(this.w, function0);
                        com.facebook.appevents.c.o0(this.C, qVar);
                    }
                    if ((j2 & 386) != 0) {
                        kotlin.jvm.internal.m.d(this.w, i3);
                    }
                    if ((j2 & 385) != 0) {
                        com.bumptech.glide.d.y0(this.w, str);
                    }
                    if ((j2 & j4) != 0) {
                        androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                    }
                    if ((j2 & j3) != 0) {
                        com.facebook.appevents.c.k0(this.B, i4);
                    }
                    if ((j2 & 388) != 0) {
                        com.google.android.play.core.splitinstall.l.K(this.B, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
                    }
                    if ((j2 & j5) != 0) {
                        com.bumptech.glide.d.y0(this.x, str3);
                    }
                    if ((j2 & j6) != 0) {
                        com.bumptech.glide.d.y0(this.y, spannableString);
                    }
                }
                j3 = 400;
                if ((j2 & j5) == 0) {
                    str3 = null;
                } else {
                    if (fVar != null) {
                        observableField2 = fVar.f41031l;
                    } else {
                        observableField2 = null;
                    }
                    R(5, observableField2);
                    if (observableField2 != null) {
                        str3 = (String) observableField2.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (fVar != null) {
                        observableField = fVar.f41032m;
                        i2 = fVar.f41028i;
                    } else {
                        i2 = 0;
                        observableField = null;
                    }
                    j6 = 392;
                    R(6, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                    Function0 function9 = function1;
                    spannableString = spannableString2;
                    i3 = iF2;
                    function0 = function9;
                } else {
                    Function0 function10 = function1;
                    spannableString = spannableString2;
                    i3 = iF2;
                    function0 = function10;
                    i2 = 0;
                }
                if ((j2 & 384) != 0) {
                    com.facebook.appevents.c.o0(this.w, function0);
                    com.facebook.appevents.c.o0(this.C, qVar);
                }
                if ((j2 & 386) != 0) {
                    kotlin.jvm.internal.m.d(this.w, i3);
                }
                if ((j2 & 385) != 0) {
                    com.bumptech.glide.d.y0(this.w, str);
                }
                if ((j2 & j4) != 0) {
                    androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                }
                if ((j2 & j3) != 0) {
                    com.facebook.appevents.c.k0(this.B, i4);
                }
                if ((j2 & 388) != 0) {
                    com.google.android.play.core.splitinstall.l.K(this.B, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
                }
                if ((j2 & j5) != 0) {
                    com.bumptech.glide.d.y0(this.x, str3);
                }
                if ((j2 & j6) != 0) {
                    com.bumptech.glide.d.y0(this.y, spannableString);
                }
            }
            j4 = 448;
            if ((j2 & 384) != 0) {
                if (fVar != null) {
                    function1 = fVar.q;
                    j5 = 416;
                    function2 = fVar.r;
                } else {
                    j5 = 416;
                    function1 = null;
                    function2 = null;
                }
                if (function2 != null) {
                    qVar = this.D;
                    if (qVar == null) {
                        qVar = new in.swiggy.android.composer.feature.referral.ui.toing.q(1);
                        this.D = qVar;
                    }
                    qVar.b = function2;
                }
                if ((j2 & 392) == 0) {
                    spannableString2 = null;
                } else {
                    if (fVar != null) {
                        observableField3 = fVar.f41030k;
                    } else {
                        observableField3 = null;
                    }
                    R(3, observableField3);
                    if (observableField3 != null) {
                        spannableString2 = (SpannableString) observableField3.e();
                    } else {
                        spannableString2 = null;
                    }
                }
                if ((j2 & 400) != 0) {
                    if (fVar != null) {
                        observableInt = fVar.p;
                    } else {
                        observableInt = null;
                    }
                    j3 = 400;
                    R(4, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & j5) == 0) {
                        str3 = null;
                    } else {
                        if (fVar != null) {
                            observableField2 = fVar.f41031l;
                        } else {
                            observableField2 = null;
                        }
                        R(5, observableField2);
                        if (observableField2 != null) {
                            str3 = (String) observableField2.e();
                        } else {
                            str3 = null;
                        }
                    }
                    if ((j2 & j4) != 0) {
                        if (fVar != null) {
                            observableField = fVar.f41032m;
                            i2 = fVar.f41028i;
                        } else {
                            i2 = 0;
                            observableField = null;
                        }
                        j6 = 392;
                        R(6, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                        Function0 function11 = function1;
                        spannableString = spannableString2;
                        i3 = iF2;
                        function0 = function11;
                    } else {
                        Function0 function12 = function1;
                        spannableString = spannableString2;
                        i3 = iF2;
                        function0 = function12;
                        i2 = 0;
                    }
                    if ((j2 & 384) != 0) {
                        com.facebook.appevents.c.o0(this.w, function0);
                        com.facebook.appevents.c.o0(this.C, qVar);
                    }
                    if ((j2 & 386) != 0) {
                        kotlin.jvm.internal.m.d(this.w, i3);
                    }
                    if ((j2 & 385) != 0) {
                        com.bumptech.glide.d.y0(this.w, str);
                    }
                    if ((j2 & j4) != 0) {
                        androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                    }
                    if ((j2 & j3) != 0) {
                        com.facebook.appevents.c.k0(this.B, i4);
                    }
                    if ((j2 & 388) != 0) {
                        com.google.android.play.core.splitinstall.l.K(this.B, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
                    }
                    if ((j2 & j5) != 0) {
                        com.bumptech.glide.d.y0(this.x, str3);
                    }
                    if ((j2 & j6) != 0) {
                        com.bumptech.glide.d.y0(this.y, spannableString);
                    }
                }
                j3 = 400;
                if ((j2 & j5) == 0) {
                    str3 = null;
                } else {
                    if (fVar != null) {
                        observableField2 = fVar.f41031l;
                    } else {
                        observableField2 = null;
                    }
                    R(5, observableField2);
                    if (observableField2 != null) {
                        str3 = (String) observableField2.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (fVar != null) {
                        observableField = fVar.f41032m;
                        i2 = fVar.f41028i;
                    } else {
                        i2 = 0;
                        observableField = null;
                    }
                    j6 = 392;
                    R(6, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                    Function0 function13 = function1;
                    spannableString = spannableString2;
                    i3 = iF2;
                    function0 = function13;
                } else {
                    Function0 function14 = function1;
                    spannableString = spannableString2;
                    i3 = iF2;
                    function0 = function14;
                    i2 = 0;
                }
                if ((j2 & 384) != 0) {
                    com.facebook.appevents.c.o0(this.w, function0);
                    com.facebook.appevents.c.o0(this.C, qVar);
                }
                if ((j2 & 386) != 0) {
                    kotlin.jvm.internal.m.d(this.w, i3);
                }
                if ((j2 & 385) != 0) {
                    com.bumptech.glide.d.y0(this.w, str);
                }
                if ((j2 & j4) != 0) {
                    androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                }
                if ((j2 & j3) != 0) {
                    com.facebook.appevents.c.k0(this.B, i4);
                }
                if ((j2 & 388) != 0) {
                    com.google.android.play.core.splitinstall.l.K(this.B, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
                }
                if ((j2 & j5) != 0) {
                    com.bumptech.glide.d.y0(this.x, str3);
                }
                if ((j2 & j6) != 0) {
                    com.bumptech.glide.d.y0(this.y, spannableString);
                }
            }
            j5 = 416;
            function1 = null;
            qVar = null;
            if ((j2 & 392) == 0) {
                spannableString2 = null;
            } else {
                if (fVar != null) {
                    observableField3 = fVar.f41030k;
                } else {
                    observableField3 = null;
                }
                R(3, observableField3);
                if (observableField3 != null) {
                    spannableString2 = (SpannableString) observableField3.e();
                } else {
                    spannableString2 = null;
                }
            }
            if ((j2 & 400) != 0) {
                if (fVar != null) {
                    observableInt = fVar.p;
                } else {
                    observableInt = null;
                }
                j3 = 400;
                R(4, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & j5) == 0) {
                    str3 = null;
                } else {
                    if (fVar != null) {
                        observableField2 = fVar.f41031l;
                    } else {
                        observableField2 = null;
                    }
                    R(5, observableField2);
                    if (observableField2 != null) {
                        str3 = (String) observableField2.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (fVar != null) {
                        observableField = fVar.f41032m;
                        i2 = fVar.f41028i;
                    } else {
                        i2 = 0;
                        observableField = null;
                    }
                    j6 = 392;
                    R(6, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                    Function0 function15 = function1;
                    spannableString = spannableString2;
                    i3 = iF2;
                    function0 = function15;
                } else {
                    Function0 function16 = function1;
                    spannableString = spannableString2;
                    i3 = iF2;
                    function0 = function16;
                    i2 = 0;
                }
                if ((j2 & 384) != 0) {
                    com.facebook.appevents.c.o0(this.w, function0);
                    com.facebook.appevents.c.o0(this.C, qVar);
                }
                if ((j2 & 386) != 0) {
                    kotlin.jvm.internal.m.d(this.w, i3);
                }
                if ((j2 & 385) != 0) {
                    com.bumptech.glide.d.y0(this.w, str);
                }
                if ((j2 & j4) != 0) {
                    androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
                }
                if ((j2 & j3) != 0) {
                    com.facebook.appevents.c.k0(this.B, i4);
                }
                if ((j2 & 388) != 0) {
                    com.google.android.play.core.splitinstall.l.K(this.B, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
                }
                if ((j2 & j5) != 0) {
                    com.bumptech.glide.d.y0(this.x, str3);
                }
                if ((j2 & j6) != 0) {
                    com.bumptech.glide.d.y0(this.y, spannableString);
                }
            }
            j3 = 400;
            if ((j2 & j5) == 0) {
                str3 = null;
            } else {
                if (fVar != null) {
                    observableField2 = fVar.f41031l;
                } else {
                    observableField2 = null;
                }
                R(5, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & j4) != 0) {
                if (fVar != null) {
                    observableField = fVar.f41032m;
                    i2 = fVar.f41028i;
                } else {
                    i2 = 0;
                    observableField = null;
                }
                j6 = 392;
                R(6, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
                Function0 function17 = function1;
                spannableString = spannableString2;
                i3 = iF2;
                function0 = function17;
            } else {
                Function0 function18 = function1;
                spannableString = spannableString2;
                i3 = iF2;
                function0 = function18;
                i2 = 0;
            }
            if ((j2 & 384) != 0) {
                com.facebook.appevents.c.o0(this.w, function0);
                com.facebook.appevents.c.o0(this.C, qVar);
            }
            if ((j2 & 386) != 0) {
                kotlin.jvm.internal.m.d(this.w, i3);
            }
            if ((j2 & 385) != 0) {
                com.bumptech.glide.d.y0(this.w, str);
            }
            if ((j2 & j4) != 0) {
                androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
            }
            if ((j2 & j3) != 0) {
                com.facebook.appevents.c.k0(this.B, i4);
            }
            if ((j2 & 388) != 0) {
                com.google.android.play.core.splitinstall.l.K(this.B, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
            }
            if ((j2 & j5) != 0) {
                com.bumptech.glide.d.y0(this.x, str3);
            }
            if ((j2 & j6) != 0) {
                com.bumptech.glide.d.y0(this.y, spannableString);
            }
        }
        j3 = 400;
        j4 = 448;
        j5 = 416;
        i2 = 0;
        i3 = 0;
        function0 = null;
        str = null;
        str2 = null;
        spannableString = null;
        i4 = 0;
        qVar = null;
        str3 = null;
        iF = 0;
        if ((j2 & 384) != 0) {
            com.facebook.appevents.c.o0(this.w, function0);
            com.facebook.appevents.c.o0(this.C, qVar);
        }
        if ((j2 & 386) != 0) {
            kotlin.jvm.internal.m.d(this.w, i3);
        }
        if ((j2 & 385) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & j4) != 0) {
            androidx.camera.core.impl.utils.executor.i.Y(this.A, i2, iF);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.k0(this.B, i4);
        }
        if ((j2 & 388) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.B, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
        }
        if ((j2 & j5) != 0) {
            com.bumptech.glide.d.y0(this.x, str3);
        }
        if ((j2 & j6) != 0) {
            com.bumptech.glide.d.y0(this.y, spannableString);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 256L;
        }
        C();
    }
}
