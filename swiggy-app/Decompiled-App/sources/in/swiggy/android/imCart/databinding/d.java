package in.swiggy.android.imCart.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.transition.o;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imCart.crouton.l;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends z {
    public final DlsTextView A;
    public l B;
    public Boolean C;
    public final MaterialCardView D;
    public w0 E;
    public long F;
    public final MaterialCardView w;
    public final DlsTextView x;
    public final AppCompatImageView y;
    public final DLSLottieAnimationView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, null);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = materialCardView;
        this.x = dlsTextView;
        this.y = appCompatImageView;
        this.z = dLSLottieAnimationView;
        this.A = dlsTextView2;
        this.F = -1L;
        materialCardView.setTag(null);
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        dLSLottieAnimationView.setTag(null);
        MaterialCardView materialCardView2 = (MaterialCardView) objArrX[0];
        this.D = materialCardView2;
        materialCardView2.setTag(null);
        dlsTextView2.setTag(null);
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
                    this.F |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (50 == i2) {
            Z((Boolean) obj);
            return true;
        }
        if (225 != i2) {
            return false;
        }
        a0((l) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.C = bool;
        synchronized (this) {
            this.F |= 128;
        }
        c(50);
        C();
    }

    public final void a0(l lVar) {
        this.B = lVar;
        synchronized (this) {
            this.F |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0133  */
    /* JADX WARN: Code duplicated, block: B:107:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0155  */
    /* JADX WARN: Code duplicated, block: B:110:0x0159  */
    /* JADX WARN: Code duplicated, block: B:113:0x0160  */
    /* JADX WARN: Code duplicated, block: B:114:0x0163  */
    /* JADX WARN: Code duplicated, block: B:118:0x016b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0170  */
    /* JADX WARN: Code duplicated, block: B:122:0x0177 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x017a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0181 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x0185  */
    /* JADX WARN: Code duplicated, block: B:131:0x0188  */
    /* JADX WARN: Code duplicated, block: B:134:0x0193  */
    /* JADX WARN: Code duplicated, block: B:137:0x019e  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:145:0x01db  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0102  */
    /* JADX WARN: Code duplicated, block: B:85:0x0107  */
    /* JADX WARN: Code duplicated, block: B:88:0x010f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0116  */
    /* JADX WARN: Code duplicated, block: B:91:0x0119  */
    /* JADX WARN: Code duplicated, block: B:92:0x011c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0122  */
    /* JADX WARN: Code duplicated, block: B:97:0x0127  */
    /* JADX WARN: Code duplicated, block: B:99:0x012c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        boolean z;
        String str;
        in.swiggy.android.commonsui.utils.dls.g gVar;
        in.swiggy.android.commonsui.utils.dls.a aVar;
        String str2;
        boolean z2;
        w0 w0Var;
        String str3;
        boolean z3;
        int i2;
        String str4;
        boolean z4;
        boolean z5;
        boolean zG;
        long j7;
        long j8;
        boolean z6;
        ObservableBoolean observableBoolean;
        long j9;
        long j10;
        ObservableField observableField;
        String str5;
        boolean z7;
        long j11;
        ObservableBoolean observableBoolean2;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        Boolean bool = this.C;
        l lVar = this.B;
        if ((1023 & j2) != 0) {
            if ((j2 & 832) != 0) {
                if (lVar != null) {
                    gVar = lVar.f52145a;
                    j4 = 800;
                    aVar = lVar.b;
                    observableField2 = lVar.f52153j;
                } else {
                    j4 = 800;
                    gVar = null;
                    aVar = null;
                    observableField2 = null;
                }
                j5 = 8192;
                R(6, observableField2);
                str2 = observableField2 != null ? (String) observableField2.e() : null;
                z2 = !(str2 != null ? str2.isEmpty() : false);
            } else {
                j4 = 800;
                j5 = 8192;
                gVar = null;
                aVar = null;
                str2 = null;
                z2 = false;
            }
            if ((j2 & 768) == 0 || lVar == null) {
                j6 = 785;
                w0Var = null;
            } else {
                w0Var = this.E;
                if (w0Var == null) {
                    j6 = 785;
                    w0Var = new w0(18);
                    this.E = w0Var;
                } else {
                    j6 = 785;
                }
                w0Var.b = lVar;
            }
            long j12 = j2 & 898;
            if (j12 != 0) {
                ObservableBoolean observableBoolean3 = lVar != null ? lVar.f52155l : null;
                R(1, observableBoolean3);
                z3 = observableBoolean3 != null ? observableBoolean3.b : false;
                if (j12 != 0) {
                    j2 = z3 ? j2 | 2048 : j2 | FileUtils.ONE_KB;
                }
            } else {
                z3 = false;
            }
            if ((j2 & 772) == 0) {
                str = null;
            } else {
                ObservableField observableField3 = lVar != null ? lVar.f52156m : null;
                R(2, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 776) != 0) {
                ObservableField observableField4 = lVar != null ? lVar.f52154k : null;
                j3 = 776;
                R(3, observableField4);
                str3 = observableField4 != null ? (String) observableField4.e() : null;
                j9 = j2 & j6;
                if (j9 != 0) {
                    if (lVar != null) {
                        observableBoolean2 = lVar.f52152i;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(4, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z = observableBoolean2.b;
                    } else {
                        z = false;
                    }
                    if (j9 != 0) {
                        if (z) {
                            j2 |= j5;
                        } else {
                            j2 |= 4096;
                        }
                    }
                } else {
                    z = false;
                }
                j10 = j2 & j4;
                if (j10 != 0) {
                    if (lVar != null) {
                        observableField = lVar.n;
                    } else {
                        observableField = null;
                    }
                    bool = bool;
                    R(5, observableField);
                    if (observableField != null) {
                        str5 = (String) observableField.e();
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (j10 != 0) {
                        if (z7) {
                            j11 = 32768;
                        } else {
                            j11 = 16384;
                        }
                        j2 |= j11;
                    }
                    if (z7) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    str4 = str5;
                }
                if ((j2 & j5) != 0) {
                    if (lVar != null) {
                        observableBoolean = lVar.f52151h;
                    } else {
                        observableBoolean = null;
                    }
                    z4 = false;
                    R(0, observableBoolean);
                    if (observableBoolean != null) {
                        z5 = observableBoolean.b;
                    }
                    if ((j2 & 2048) != 0) {
                        zG = z.G(bool);
                    } else {
                        zG = z4;
                    }
                    j7 = j2 & 898;
                    if (j7 != 0 || !z3) {
                        zG = z4;
                    }
                    j8 = j2 & j6;
                    if (j8 == 0 && z) {
                        z6 = z5;
                    } else {
                        z6 = z4;
                    }
                    if (j7 != 0) {
                        com.facebook.appevents.c.z0(this.w, zG);
                    }
                    if ((j2 & 768) != 0) {
                        com.facebook.appevents.c.o0(this.w, w0Var);
                    }
                    if ((j2 & 772) != 0) {
                        com.bumptech.glide.d.y0(this.x, str);
                    }
                    if ((j2 & 832) != 0) {
                        com.facebook.appevents.c.z0(this.y, z2);
                        o.B(this.y, str2, aVar, gVar);
                    }
                    if ((j2 & j4) != 0) {
                        m.d(this.z, i2);
                        u.v(this.z, str4, 0, 0, null, null, null, null, null, null, null, null);
                    }
                    if (j8 != 0) {
                        com.facebook.appevents.c.z0(this.D, z6);
                    }
                    if ((j2 & j3) != 0) {
                        com.bumptech.glide.d.y0(this.A, str3);
                    }
                }
                z4 = false;
                z5 = z4;
                if ((j2 & 2048) != 0) {
                    zG = z.G(bool);
                } else {
                    zG = z4;
                }
                j7 = j2 & 898;
                if (j7 != 0) {
                    zG = z4;
                } else {
                    zG = z4;
                }
                j8 = j2 & j6;
                if (j8 == 0) {
                    z6 = z4;
                } else {
                    z6 = z4;
                }
                if (j7 != 0) {
                    com.facebook.appevents.c.z0(this.w, zG);
                }
                if ((j2 & 768) != 0) {
                    com.facebook.appevents.c.o0(this.w, w0Var);
                }
                if ((j2 & 772) != 0) {
                    com.bumptech.glide.d.y0(this.x, str);
                }
                if ((j2 & 832) != 0) {
                    com.facebook.appevents.c.z0(this.y, z2);
                    o.B(this.y, str2, aVar, gVar);
                }
                if ((j2 & j4) != 0) {
                    m.d(this.z, i2);
                    u.v(this.z, str4, 0, 0, null, null, null, null, null, null, null, null);
                }
                if (j8 != 0) {
                    com.facebook.appevents.c.z0(this.D, z6);
                }
                if ((j2 & j3) != 0) {
                    com.bumptech.glide.d.y0(this.A, str3);
                }
            }
            j3 = 776;
            j9 = j2 & j6;
            if (j9 != 0) {
                if (lVar != null) {
                    observableBoolean2 = lVar.f52152i;
                } else {
                    observableBoolean2 = null;
                }
                R(4, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                } else {
                    z = false;
                }
                if (j9 != 0) {
                    if (z) {
                        j2 |= j5;
                    } else {
                        j2 |= 4096;
                    }
                }
            } else {
                z = false;
            }
            j10 = j2 & j4;
            if (j10 != 0) {
                if (lVar != null) {
                    observableField = lVar.n;
                } else {
                    observableField = null;
                }
                bool = bool;
                R(5, observableField);
                if (observableField != null) {
                    str5 = (String) observableField.e();
                } else {
                    str5 = null;
                }
                if (str5 != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (j10 != 0) {
                    if (z7) {
                        j11 = 32768;
                    } else {
                        j11 = 16384;
                    }
                    j2 |= j11;
                }
                if (z7) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                str4 = str5;
            }
            if ((j2 & j5) != 0) {
                if (lVar != null) {
                    observableBoolean = lVar.f52151h;
                } else {
                    observableBoolean = null;
                }
                z4 = false;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z5 = observableBoolean.b;
                }
                if ((j2 & 2048) != 0) {
                    zG = z.G(bool);
                } else {
                    zG = z4;
                }
                j7 = j2 & 898;
                if (j7 != 0) {
                    zG = z4;
                } else {
                    zG = z4;
                }
                j8 = j2 & j6;
                if (j8 == 0) {
                    z6 = z4;
                } else {
                    z6 = z4;
                }
                if (j7 != 0) {
                    com.facebook.appevents.c.z0(this.w, zG);
                }
                if ((j2 & 768) != 0) {
                    com.facebook.appevents.c.o0(this.w, w0Var);
                }
                if ((j2 & 772) != 0) {
                    com.bumptech.glide.d.y0(this.x, str);
                }
                if ((j2 & 832) != 0) {
                    com.facebook.appevents.c.z0(this.y, z2);
                    o.B(this.y, str2, aVar, gVar);
                }
                if ((j2 & j4) != 0) {
                    m.d(this.z, i2);
                    u.v(this.z, str4, 0, 0, null, null, null, null, null, null, null, null);
                }
                if (j8 != 0) {
                    com.facebook.appevents.c.z0(this.D, z6);
                }
                if ((j2 & j3) != 0) {
                    com.bumptech.glide.d.y0(this.A, str3);
                }
            }
            z4 = false;
            z5 = z4;
            if ((j2 & 2048) != 0) {
                zG = z.G(bool);
            } else {
                zG = z4;
            }
            j7 = j2 & 898;
            if (j7 != 0) {
                zG = z4;
            } else {
                zG = z4;
            }
            j8 = j2 & j6;
            if (j8 == 0) {
                z6 = z4;
            } else {
                z6 = z4;
            }
            if (j7 != 0) {
                com.facebook.appevents.c.z0(this.w, zG);
            }
            if ((j2 & 768) != 0) {
                com.facebook.appevents.c.o0(this.w, w0Var);
            }
            if ((j2 & 772) != 0) {
                com.bumptech.glide.d.y0(this.x, str);
            }
            if ((j2 & 832) != 0) {
                com.facebook.appevents.c.z0(this.y, z2);
                o.B(this.y, str2, aVar, gVar);
            }
            if ((j2 & j4) != 0) {
                m.d(this.z, i2);
                u.v(this.z, str4, 0, 0, null, null, null, null, null, null, null, null);
            }
            if (j8 != 0) {
                com.facebook.appevents.c.z0(this.D, z6);
            }
            if ((j2 & j3) != 0) {
                com.bumptech.glide.d.y0(this.A, str3);
            }
        }
        j3 = 776;
        j4 = 800;
        j5 = 8192;
        j6 = 785;
        z = false;
        str = null;
        gVar = null;
        aVar = null;
        str2 = null;
        z2 = false;
        w0Var = null;
        str3 = null;
        z3 = false;
        i2 = 0;
        str4 = null;
        if ((j2 & j5) != 0) {
            if (lVar != null) {
                observableBoolean = lVar.f52151h;
            } else {
                observableBoolean = null;
            }
            z4 = false;
            R(0, observableBoolean);
            if (observableBoolean != null) {
                z5 = observableBoolean.b;
            }
            if ((j2 & 2048) != 0) {
                zG = z.G(bool);
            } else {
                zG = z4;
            }
            j7 = j2 & 898;
            if (j7 != 0) {
                zG = z4;
            } else {
                zG = z4;
            }
            j8 = j2 & j6;
            if (j8 == 0) {
                z6 = z4;
            } else {
                z6 = z4;
            }
            if (j7 != 0) {
                com.facebook.appevents.c.z0(this.w, zG);
            }
            if ((j2 & 768) != 0) {
                com.facebook.appevents.c.o0(this.w, w0Var);
            }
            if ((j2 & 772) != 0) {
                com.bumptech.glide.d.y0(this.x, str);
            }
            if ((j2 & 832) != 0) {
                com.facebook.appevents.c.z0(this.y, z2);
                o.B(this.y, str2, aVar, gVar);
            }
            if ((j2 & j4) != 0) {
                m.d(this.z, i2);
                u.v(this.z, str4, 0, 0, null, null, null, null, null, null, null, null);
            }
            if (j8 != 0) {
                com.facebook.appevents.c.z0(this.D, z6);
            }
            if ((j2 & j3) != 0) {
                com.bumptech.glide.d.y0(this.A, str3);
            }
        }
        z4 = false;
        z5 = z4;
        if ((j2 & 2048) != 0) {
            zG = z.G(bool);
        } else {
            zG = z4;
        }
        j7 = j2 & 898;
        if (j7 != 0) {
            zG = z4;
        } else {
            zG = z4;
        }
        j8 = j2 & j6;
        if (j8 == 0) {
            z6 = z4;
        } else {
            z6 = z4;
        }
        if (j7 != 0) {
            com.facebook.appevents.c.z0(this.w, zG);
        }
        if ((j2 & 768) != 0) {
            com.facebook.appevents.c.o0(this.w, w0Var);
        }
        if ((j2 & 772) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 832) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
            o.B(this.y, str2, aVar, gVar);
        }
        if ((j2 & j4) != 0) {
            m.d(this.z, i2);
            u.v(this.z, str4, 0, 0, null, null, null, null, null, null, null, null);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.D, z6);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.A, str3);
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
            this.F = 512L;
        }
        C();
    }
}
