package in.swiggy.android.menu.databinding;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.PopupWindow;
import android.widget.TextSwitcher;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.gms.measurement.internal.k1;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.List;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final MaterialCardView A;
    public in.swiggy.android.menu.header.j B;
    public final ConstraintLayout C;
    public long D;
    public final DlsTextView w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public final TextSwitcher z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.textArea, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, E);
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        TextSwitcher textSwitcher = (TextSwitcher) objArrX[3];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[4];
        this.w = dlsTextView;
        this.x = appCompatImageView;
        this.y = dlsTextView2;
        this.z = textSwitcher;
        this.A = materialCardView;
        this.D = -1L;
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView2.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        textSwitcher.setTag(null);
        materialCardView.setTag(null);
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
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 2048;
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
        Z((in.swiggy.android.menu.header.j) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.j jVar) {
        this.B = jVar;
        synchronized (this) {
            this.D |= 4096;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0155  */
    /* JADX WARN: Code duplicated, block: B:105:0x0159  */
    /* JADX WARN: Code duplicated, block: B:106:0x0166  */
    /* JADX WARN: Code duplicated, block: B:109:0x017a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0181  */
    /* JADX WARN: Code duplicated, block: B:114:0x018c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0199  */
    /* JADX WARN: Code duplicated, block: B:118:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:131:0x01dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x01de  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:139:0x0206  */
    /* JADX WARN: Code duplicated, block: B:155:0x0253 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x0255  */
    /* JADX WARN: Code duplicated, block: B:157:0x0258  */
    /* JADX WARN: Code duplicated, block: B:159:0x0261  */
    /* JADX WARN: Code duplicated, block: B:162:0x026a  */
    /* JADX WARN: Code duplicated, block: B:163:0x0272  */
    /* JADX WARN: Code duplicated, block: B:166:0x027a  */
    /* JADX WARN: Code duplicated, block: B:169:0x029e  */
    /* JADX WARN: Code duplicated, block: B:172:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:175:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:178:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:181:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:187:0x031a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0323  */
    /* JADX WARN: Code duplicated, block: B:192:0x032c  */
    /* JADX WARN: Code duplicated, block: B:195:0x0337  */
    /* JADX WARN: Code duplicated, block: B:205:0x0355  */
    /* JADX WARN: Code duplicated, block: B:209:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:216:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00de  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:71:0x0100  */
    /* JADX WARN: Code duplicated, block: B:74:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0109  */
    /* JADX WARN: Code duplicated, block: B:76:0x010c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0113  */
    /* JADX WARN: Code duplicated, block: B:80:0x0116  */
    /* JADX WARN: Code duplicated, block: B:83:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x011f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0122  */
    /* JADX WARN: Code duplicated, block: B:88:0x0129  */
    /* JADX WARN: Code duplicated, block: B:89:0x012c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0135  */
    /* JADX WARN: Code duplicated, block: B:95:0x013b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0147  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long jLongValue;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        float f2;
        float f3;
        GradientDrawable gradientDrawable;
        float dimension;
        String str;
        int i3;
        List list;
        boolean z4;
        String str2;
        String str3;
        boolean z5;
        ObservableBoolean observableBoolean;
        boolean z6;
        boolean z7;
        long j6;
        boolean z8;
        TextSwitcher textSwitcher;
        List list2;
        ConstraintLayout constraintLayout;
        ObjectAnimator objectAnimator;
        boolean z9;
        ObservableBoolean observableBoolean2;
        boolean z10;
        boolean z11;
        float f4;
        float dimension2;
        long j7;
        boolean z12;
        boolean z13;
        ObservableField observableField;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        boolean z14;
        AppCompatImageView appCompatImageView;
        float dimension3;
        int i4;
        ConstraintLayout constraintLayout2;
        Resources resources;
        int i5;
        long j8;
        ObservableBoolean observableBoolean5;
        ObservableBoolean observableBoolean6;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableInt observableInt;
        ObservableField observableField4;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.menu.header.j jVar = this.B;
        if ((16383 & j2) != 0) {
            if ((j2 & 14849) != 0) {
                if (jVar != null) {
                    observableBoolean2 = jVar.s;
                    mutableLiveData = jVar.w;
                    j3 = 131072;
                    mutableLiveData2 = jVar.v;
                } else {
                    j3 = 131072;
                    observableBoolean2 = null;
                    mutableLiveData = null;
                    mutableLiveData2 = null;
                }
                R(0, observableBoolean2);
                O(9, mutableLiveData);
                O(11, mutableLiveData2);
                z4 = observableBoolean2 != null ? observableBoolean2.b : false;
                Long l2 = mutableLiveData != null ? (Long) mutableLiveData.getValue() : null;
                list = mutableLiveData2 != null ? (List) mutableLiveData2.getValue() : null;
                jLongValue = l2 == null ? 0L : l2.longValue();
            } else {
                j3 = 131072;
                z4 = false;
                jLongValue = 0;
                observableBoolean2 = null;
                list = null;
            }
            if ((j2 & 12322) != 0) {
                if (jVar != null) {
                    observableInt = jVar.L;
                    j4 = 12352;
                    observableField4 = jVar.N;
                } else {
                    j4 = 12352;
                    observableInt = null;
                    observableField4 = null;
                }
                R(1, observableInt);
                R(5, observableField4);
                i3 = observableInt != null ? observableInt.b : 0;
                str2 = observableField4 != null ? (String) observableField4.e() : null;
                if ((j2 & 12292) == 0) {
                    str3 = null;
                } else {
                    if (jVar != null) {
                        observableField3 = jVar.D;
                    } else {
                        observableField3 = null;
                    }
                    R(2, observableField3);
                    if (observableField3 != null) {
                        str3 = (String) observableField3.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & 12296) == 0) {
                    gradientDrawable = null;
                } else {
                    if (jVar != null) {
                        observableField2 = jVar.J;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        gradientDrawable = (GradientDrawable) observableField2.e();
                    } else {
                        gradientDrawable = null;
                    }
                }
                if ((j2 & 12288) != 0 || jVar == null) {
                    i2 = 0;
                } else {
                    i2 = jVar.M;
                }
                if ((j2 & 12304) == 0) {
                    z3 = false;
                } else {
                    if (jVar != null) {
                        observableBoolean6 = jVar.K;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(4, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z3 = observableBoolean6.b;
                    } else {
                        z3 = false;
                    }
                }
                if ((j2 & j4) == 0) {
                    z10 = false;
                } else {
                    if (jVar != null) {
                        observableBoolean5 = jVar.O;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(6, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z10 = observableBoolean5.b;
                    } else {
                        z10 = false;
                    }
                }
                if ((j2 & 12417) != 0) {
                    if (jVar != null) {
                        observableBoolean4 = jVar.x;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(7, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z14 = observableBoolean4.b;
                    } else {
                        z14 = false;
                    }
                    if ((j2 & 12416) != 0) {
                        if (z14) {
                            j8 = 2654208;
                        } else {
                            j8 = 1327104;
                        }
                        j2 |= j8;
                    }
                    if ((j2 & 12417) != 0) {
                        if (z14) {
                            j2 |= j3;
                        } else {
                            j2 |= 65536;
                        }
                    }
                    if ((j2 & 12416) != 0) {
                        appCompatImageView = this.x;
                        if (z14) {
                            dimension3 = appCompatImageView.getResources().getDimension(in.swiggy.android.dls.h.spacing_0);
                        } else {
                            dimension3 = appCompatImageView.getResources().getDimension(in.swiggy.android.dls.h.spacing_3_dp);
                        }
                        Resources resources2 = this.A.getResources();
                        if (z14) {
                            i4 = in.swiggy.android.dls.h.spacing_6;
                        } else {
                            i4 = in.swiggy.android.dls.h.spacing_x_small;
                        }
                        dimension2 = resources2.getDimension(i4);
                        z11 = !z14;
                        f4 = dimension3;
                        constraintLayout2 = this.C;
                        if (z14) {
                            resources = constraintLayout2.getResources();
                            i5 = in.swiggy.android.dls.h.spacing_6;
                        } else {
                            resources = constraintLayout2.getResources();
                            i5 = in.swiggy.android.dls.h.spacing_small;
                        }
                        boolean z15 = z14;
                        dimension = resources.getDimension(i5);
                        j2 = j2;
                        z5 = z15;
                    } else {
                        z11 = false;
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z5 = z14;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                } else {
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z11 = false;
                    z5 = false;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                j7 = j2;
                if ((j2 & 12544) == 0) {
                    z12 = false;
                } else {
                    if (jVar != null) {
                        observableBoolean3 = jVar.G;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(8, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z12 = observableBoolean3.b;
                    } else {
                        z12 = false;
                    }
                }
                if ((j7 & 13312) != 0) {
                    if (jVar != null) {
                        observableField = jVar.F;
                    } else {
                        observableField = null;
                    }
                    z13 = z12;
                    R(10, observableField);
                    if (observableField != null) {
                        String str4 = (String) observableField.e();
                        boolean z16 = z11;
                        str = str4;
                        z = z16;
                        j5 = j7;
                        z2 = z13;
                    }
                    observableBoolean = observableBoolean2;
                    f2 = f4;
                    z6 = z10;
                    f3 = dimension2;
                } else {
                    z13 = z12;
                }
                j5 = j7;
                z = z11;
                z2 = z13;
                str = null;
                observableBoolean = observableBoolean2;
                f2 = f4;
                z6 = z10;
                f3 = dimension2;
            } else {
                j4 = 12352;
                i3 = 0;
            }
            if ((j2 & 12292) == 0) {
                str3 = null;
            } else {
                if (jVar != null) {
                    observableField3 = jVar.D;
                } else {
                    observableField3 = null;
                }
                R(2, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 12296) == 0) {
                gradientDrawable = null;
            } else {
                if (jVar != null) {
                    observableField2 = jVar.J;
                } else {
                    observableField2 = null;
                }
                R(3, observableField2);
                if (observableField2 != null) {
                    gradientDrawable = (GradientDrawable) observableField2.e();
                } else {
                    gradientDrawable = null;
                }
            }
            if ((j2 & 12288) != 0) {
                i2 = 0;
            } else {
                i2 = 0;
            }
            if ((j2 & 12304) == 0) {
                z3 = false;
            } else {
                if (jVar != null) {
                    observableBoolean6 = jVar.K;
                } else {
                    observableBoolean6 = null;
                }
                R(4, observableBoolean6);
                if (observableBoolean6 != null) {
                    z3 = observableBoolean6.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & j4) == 0) {
                z10 = false;
            } else {
                if (jVar != null) {
                    observableBoolean5 = jVar.O;
                } else {
                    observableBoolean5 = null;
                }
                R(6, observableBoolean5);
                if (observableBoolean5 != null) {
                    z10 = observableBoolean5.b;
                } else {
                    z10 = false;
                }
            }
            if ((j2 & 12417) != 0) {
                if (jVar != null) {
                    observableBoolean4 = jVar.x;
                } else {
                    observableBoolean4 = null;
                }
                R(7, observableBoolean4);
                if (observableBoolean4 != null) {
                    z14 = observableBoolean4.b;
                } else {
                    z14 = false;
                }
                if ((j2 & 12416) != 0) {
                    if (z14) {
                        j8 = 2654208;
                    } else {
                        j8 = 1327104;
                    }
                    j2 |= j8;
                }
                if ((j2 & 12417) != 0) {
                    if (z14) {
                        j2 |= j3;
                    } else {
                        j2 |= 65536;
                    }
                }
                if ((j2 & 12416) != 0) {
                    appCompatImageView = this.x;
                    if (z14) {
                        dimension3 = appCompatImageView.getResources().getDimension(in.swiggy.android.dls.h.spacing_0);
                    } else {
                        dimension3 = appCompatImageView.getResources().getDimension(in.swiggy.android.dls.h.spacing_3_dp);
                    }
                    Resources resources3 = this.A.getResources();
                    if (z14) {
                        i4 = in.swiggy.android.dls.h.spacing_6;
                    } else {
                        i4 = in.swiggy.android.dls.h.spacing_x_small;
                    }
                    dimension2 = resources3.getDimension(i4);
                    z11 = !z14;
                    f4 = dimension3;
                    constraintLayout2 = this.C;
                    if (z14) {
                        resources = constraintLayout2.getResources();
                        i5 = in.swiggy.android.dls.h.spacing_6;
                    } else {
                        resources = constraintLayout2.getResources();
                        i5 = in.swiggy.android.dls.h.spacing_small;
                    }
                    boolean z17 = z14;
                    dimension = resources.getDimension(i5);
                    j2 = j2;
                    z5 = z17;
                } else {
                    z11 = false;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z5 = z14;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            } else {
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z11 = false;
                z5 = false;
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            j7 = j2;
            if ((j2 & 12544) == 0) {
                z12 = false;
            } else {
                if (jVar != null) {
                    observableBoolean3 = jVar.G;
                } else {
                    observableBoolean3 = null;
                }
                R(8, observableBoolean3);
                if (observableBoolean3 != null) {
                    z12 = observableBoolean3.b;
                } else {
                    z12 = false;
                }
            }
            if ((j7 & 13312) != 0) {
                if (jVar != null) {
                    observableField = jVar.F;
                } else {
                    observableField = null;
                }
                z13 = z12;
                R(10, observableField);
                if (observableField != null) {
                    String str5 = (String) observableField.e();
                    boolean z18 = z11;
                    str = str5;
                    z = z18;
                    j5 = j7;
                    z2 = z13;
                }
                observableBoolean = observableBoolean2;
                f2 = f4;
                z6 = z10;
                f3 = dimension2;
            } else {
                z13 = z12;
            }
            j5 = j7;
            z = z11;
            z2 = z13;
            str = null;
            observableBoolean = observableBoolean2;
            f2 = f4;
            z6 = z10;
            f3 = dimension2;
        } else {
            j3 = 131072;
            j4 = 12352;
            j5 = j2;
            jLongValue = 0;
            z = false;
            z2 = false;
            z3 = false;
            i2 = 0;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            gradientDrawable = null;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            str = null;
            i3 = 0;
            list = null;
            z4 = false;
            str2 = null;
            str3 = null;
            z5 = false;
            observableBoolean = null;
            z6 = false;
        }
        if ((j5 & j3) != 0) {
            ObservableBoolean observableBoolean7 = jVar != null ? jVar.s : observableBoolean;
            R(0, observableBoolean7);
            if (observableBoolean7 != null) {
                z7 = observableBoolean7.b;
            }
            j6 = j5 & 12417;
            if (j6 != 0) {
                if (z5) {
                    z9 = z7;
                } else {
                    z9 = false;
                }
                z8 = z9;
            } else {
                z8 = false;
            }
            if ((j5 & 12292) != 0) {
                com.bumptech.glide.d.y0(this.w, str3);
            }
            if ((j5 & 12416) != 0) {
                kotlin.jvm.internal.m.j0(this.x, f2);
                com.facebook.appevents.c.z0(this.y, z);
                in.swiggy.android.network.interceptors.v.E(this.C, dimension);
                in.swiggy.android.network.interceptors.v.B(this.C, dimension);
                kotlin.jvm.internal.m.j0(this.A, f3);
                kotlin.jvm.internal.m.e0(this.A, f3);
            }
            if ((j5 & 12322) != 0) {
                com.google.android.play.core.splitinstall.l.H(this.x, str2, i3, BucketKey$BucketKeyValue.AGGRESSIVE);
            }
            if ((j5 & 13312) != 0) {
                com.bumptech.glide.d.y0(this.y, str);
            }
            if ((j5 & 12544) != 0) {
                com.facebook.appevents.c.z0(this.C, z2);
            }
            if ((j5 & 12296) != 0) {
                this.C.setBackground(gradientDrawable);
            }
            if ((j5 & j4) != 0) {
                constraintLayout = this.C;
                PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
                constraintLayout.getClass();
                constraintLayout.clearAnimation();
                if (z6 && constraintLayout.getVisibility() == 0) {
                    Property property = View.TRANSLATION_Y;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout, (Property<ConstraintLayout, Float>) property, -8.0f, 8.0f);
                    objectAnimatorOfFloat.setRepeatCount(3);
                    objectAnimatorOfFloat.setDuration(100L);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(constraintLayout, (Property<ConstraintLayout, Float>) property, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    objectAnimatorOfFloat2.setDuration(50L);
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    ref$ObjectRef.f87429a = objectAnimatorOfFloat;
                    in.swiggy.android.menu.adapter.c cVar = new in.swiggy.android.menu.adapter.c(0, ref$ObjectRef, objectAnimatorOfFloat, objectAnimatorOfFloat2);
                    objectAnimatorOfFloat.addListener(cVar);
                    objectAnimatorOfFloat2.addListener(cVar);
                    objectAnimator = (ObjectAnimator) ref$ObjectRef.f87429a;
                    if (objectAnimator != null) {
                        objectAnimator.start();
                    }
                }
            }
            if ((j5 & 12304) != 0) {
                in.swiggy.android.menu.adapter.h.d(this.C, z3, true, null);
            }
            if (j6 != 0) {
                com.facebook.appevents.c.z0(this.z, z8);
            }
            if ((j5 & 14849) != 0) {
                textSwitcher = this.z;
                PopupWindow popupWindow2 = in.swiggy.android.menu.adapter.h.f55660a;
                textSwitcher.getClass();
                if (z7 && (list2 = list) != null && !list2.isEmpty()) {
                    if (textSwitcher.getCurrentView() == null) {
                        textSwitcher.setFactory(new in.swiggy.android.menu.adapter.b(textSwitcher, 0));
                    }
                    AnimationSet animationSet = new AnimationSet(true);
                    TranslateAnimation translateAnimation = new TranslateAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 30.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    translateAnimation.setDuration(500L);
                    animationSet.addAnimation(translateAnimation);
                    AlphaAnimation alphaAnimation = new AlphaAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    alphaAnimation.setDuration(500L);
                    animationSet.addAnimation(alphaAnimation);
                    AnimationSet animationSet2 = new AnimationSet(true);
                    TranslateAnimation translateAnimation2 = new TranslateAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -30.0f);
                    translateAnimation2.setDuration(500L);
                    animationSet2.addAnimation(translateAnimation2);
                    AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    alphaAnimation2.setDuration(500L);
                    animationSet2.addAnimation(alphaAnimation2);
                    textSwitcher.setInAnimation(animationSet);
                    textSwitcher.setOutAnimation(animationSet2);
                    Handler handler = new Handler(Looper.getMainLooper());
                    Ref$IntRef ref$IntRef = new Ref$IntRef();
                    handler.removeCallbacksAndMessages(null);
                    textSwitcher.setText((CharSequence) list.get(ref$IntRef.f87427a));
                    handler.postDelayed(new k1(ref$IntRef, list, textSwitcher, handler, jLongValue, 3), jLongValue);
                }
            }
            if ((j5 & 12288) != 0) {
                this.A.setCardBackgroundColor(i2);
            }
        }
        z7 = z4;
        j6 = j5 & 12417;
        if (j6 != 0) {
            if (z5) {
                z9 = z7;
            } else {
                z9 = false;
            }
            z8 = z9;
        } else {
            z8 = false;
        }
        if ((j5 & 12292) != 0) {
            com.bumptech.glide.d.y0(this.w, str3);
        }
        if ((j5 & 12416) != 0) {
            kotlin.jvm.internal.m.j0(this.x, f2);
            com.facebook.appevents.c.z0(this.y, z);
            in.swiggy.android.network.interceptors.v.E(this.C, dimension);
            in.swiggy.android.network.interceptors.v.B(this.C, dimension);
            kotlin.jvm.internal.m.j0(this.A, f3);
            kotlin.jvm.internal.m.e0(this.A, f3);
        }
        if ((j5 & 12322) != 0) {
            com.google.android.play.core.splitinstall.l.H(this.x, str2, i3, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j5 & 13312) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j5 & 12544) != 0) {
            com.facebook.appevents.c.z0(this.C, z2);
        }
        if ((j5 & 12296) != 0) {
            this.C.setBackground(gradientDrawable);
        }
        if ((j5 & j4) != 0) {
            constraintLayout = this.C;
            PopupWindow popupWindow3 = in.swiggy.android.menu.adapter.h.f55660a;
            constraintLayout.getClass();
            constraintLayout.clearAnimation();
            if (z6) {
                Property property2 = View.TRANSLATION_Y;
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(constraintLayout, (Property<ConstraintLayout, Float>) property2, -8.0f, 8.0f);
                objectAnimatorOfFloat3.setRepeatCount(3);
                objectAnimatorOfFloat3.setDuration(100L);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(constraintLayout, (Property<ConstraintLayout, Float>) property2, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                objectAnimatorOfFloat4.setDuration(50L);
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                ref$ObjectRef2.f87429a = objectAnimatorOfFloat3;
                in.swiggy.android.menu.adapter.c cVar2 = new in.swiggy.android.menu.adapter.c(0, ref$ObjectRef2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                objectAnimatorOfFloat3.addListener(cVar2);
                objectAnimatorOfFloat4.addListener(cVar2);
                objectAnimator = (ObjectAnimator) ref$ObjectRef2.f87429a;
                if (objectAnimator != null) {
                    objectAnimator.start();
                }
            }
        }
        if ((j5 & 12304) != 0) {
            in.swiggy.android.menu.adapter.h.d(this.C, z3, true, null);
        }
        if (j6 != 0) {
            com.facebook.appevents.c.z0(this.z, z8);
        }
        if ((j5 & 14849) != 0) {
            textSwitcher = this.z;
            PopupWindow popupWindow4 = in.swiggy.android.menu.adapter.h.f55660a;
            textSwitcher.getClass();
            if (z7) {
                if (textSwitcher.getCurrentView() == null) {
                    textSwitcher.setFactory(new in.swiggy.android.menu.adapter.b(textSwitcher, 0));
                }
                AnimationSet animationSet3 = new AnimationSet(true);
                TranslateAnimation translateAnimation3 = new TranslateAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 30.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                translateAnimation3.setDuration(500L);
                animationSet3.addAnimation(translateAnimation3);
                AlphaAnimation alphaAnimation3 = new AlphaAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                alphaAnimation3.setDuration(500L);
                animationSet3.addAnimation(alphaAnimation3);
                AnimationSet animationSet4 = new AnimationSet(true);
                TranslateAnimation translateAnimation4 = new TranslateAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -30.0f);
                translateAnimation4.setDuration(500L);
                animationSet4.addAnimation(translateAnimation4);
                AlphaAnimation alphaAnimation4 = new AlphaAnimation(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                alphaAnimation4.setDuration(500L);
                animationSet4.addAnimation(alphaAnimation4);
                textSwitcher.setInAnimation(animationSet3);
                textSwitcher.setOutAnimation(animationSet4);
                Handler handler2 = new Handler(Looper.getMainLooper());
                Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                handler2.removeCallbacksAndMessages(null);
                textSwitcher.setText((CharSequence) list.get(ref$IntRef2.f87427a));
                handler2.postDelayed(new k1(ref$IntRef2, list, textSwitcher, handler2, jLongValue, 3), jLongValue);
            }
        }
        if ((j5 & 12288) != 0) {
            this.A.setCardBackgroundColor(i2);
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
            this.D = 8192L;
        }
        C();
    }
}
