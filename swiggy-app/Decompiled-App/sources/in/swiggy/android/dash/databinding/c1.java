package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.dash.timeline.list.viewModel.component.g A;
    public final ConstraintLayout B;
    public long C;
    public final Button w;
    public final ImageView x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.bg_container_image, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, D);
        Button button = (Button) objArrX[4];
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = button;
        this.x = imageView;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.C = -1L;
        button.setTag(null);
        imageView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.B = constraintLayout;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
                this.C |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.dash.timeline.list.viewModel.component.g) obj;
        synchronized (this) {
            this.C |= 64;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int iF;
        int iF2;
        Function0 function0;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Function0 function1;
        ObservableField observableField;
        Integer num;
        ObservableField observableField2;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.dash.timeline.list.viewModel.component.g gVar = this.A;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                str = null;
            } else {
                ObservableField observableField4 = gVar != null ? gVar.f41043m : null;
                R(0, observableField4);
                if (observableField4 != null) {
                    str = (String) observableField4.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 194) != 0) {
                ObservableField observableField5 = gVar != null ? gVar.f41042l : null;
                R(1, observableField5);
                iF2 = androidx.databinding.z.F(observableField5 != null ? (Integer) observableField5.e() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & 196) != 0) {
                ObservableField observableField6 = gVar != null ? gVar.f41038h : null;
                j3 = 224;
                R(2, observableField6);
                str5 = observableField6 != null ? (String) observableField6.e() : null;
                if ((j2 & 192) != 0 || gVar == null) {
                    function1 = null;
                } else {
                    function1 = gVar.n;
                }
                if ((j2 & 200) != 0) {
                    if (gVar != null) {
                        observableField3 = gVar.f41039i;
                    } else {
                        observableField3 = null;
                    }
                    j4 = 208;
                    R(3, observableField3);
                    str3 = observableField3 != null ? (String) observableField3.e() : null;
                    if ((j2 & j4) == 0) {
                        str4 = null;
                    } else {
                        if (gVar != null) {
                            observableField2 = gVar.f41040j;
                        } else {
                            observableField2 = null;
                        }
                        R(4, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.e();
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j2 & j3) != 0) {
                        if (gVar != null) {
                            observableField = gVar.f41041k;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF = androidx.databinding.z.F(num);
                        Function0 function2 = function1;
                        str2 = str5;
                        function0 = function2;
                    } else {
                        Function0 function3 = function1;
                        str2 = str5;
                        function0 = function3;
                        iF = 0;
                    }
                } else {
                    j4 = 208;
                }
                if ((j2 & j4) == 0) {
                    str4 = null;
                } else {
                    if (gVar != null) {
                        observableField2 = gVar.f41040j;
                    } else {
                        observableField2 = null;
                    }
                    R(4, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    } else {
                        str4 = null;
                    }
                }
                if ((j2 & j3) != 0) {
                    if (gVar != null) {
                        observableField = gVar.f41041k;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                    Function0 function4 = function1;
                    str2 = str5;
                    function0 = function4;
                } else {
                    Function0 function5 = function1;
                    str2 = str5;
                    function0 = function5;
                    iF = 0;
                }
            } else {
                j3 = 224;
            }
            if ((j2 & 192) != 0) {
                function1 = null;
            } else {
                function1 = null;
            }
            if ((j2 & 200) != 0) {
                if (gVar != null) {
                    observableField3 = gVar.f41039i;
                } else {
                    observableField3 = null;
                }
                j4 = 208;
                R(3, observableField3);
                if (observableField3 != null) {
                }
                if ((j2 & j4) == 0) {
                    str4 = null;
                } else {
                    if (gVar != null) {
                        observableField2 = gVar.f41040j;
                    } else {
                        observableField2 = null;
                    }
                    R(4, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    } else {
                        str4 = null;
                    }
                }
                if ((j2 & j3) != 0) {
                    if (gVar != null) {
                        observableField = gVar.f41041k;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                    Function0 function6 = function1;
                    str2 = str5;
                    function0 = function6;
                } else {
                    Function0 function7 = function1;
                    str2 = str5;
                    function0 = function7;
                    iF = 0;
                }
            } else {
                j4 = 208;
            }
            if ((j2 & j4) == 0) {
                str4 = null;
            } else {
                if (gVar != null) {
                    observableField2 = gVar.f41040j;
                } else {
                    observableField2 = null;
                }
                R(4, observableField2);
                if (observableField2 != null) {
                    str4 = (String) observableField2.e();
                } else {
                    str4 = null;
                }
            }
            if ((j2 & j3) != 0) {
                if (gVar != null) {
                    observableField = gVar.f41041k;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
                Function0 function8 = function1;
                str2 = str5;
                function0 = function8;
            } else {
                Function0 function9 = function1;
                str2 = str5;
                function0 = function9;
                iF = 0;
            }
        } else {
            j3 = 224;
            j4 = 208;
            iF = 0;
            iF2 = 0;
            function0 = null;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        if ((192 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, function0);
        }
        if ((j2 & 194) != 0) {
            kotlin.jvm.internal.m.d(this.w, iF2);
        }
        if ((j2 & 193) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & 196) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.x, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.Y(this.B, iF);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.y, str4);
        }
        if ((j2 & 200) != 0) {
            com.bumptech.glide.d.y0(this.z, str3);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 128L;
        }
        C();
    }
}
