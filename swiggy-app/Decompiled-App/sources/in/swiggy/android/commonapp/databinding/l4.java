package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class l4 extends androidx.databinding.z {
    public final ConstraintLayout A;
    public long B;
    public final DlsIcon w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public in.swiggy.android.discovery.viewmodels.o z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
        DlsIcon dlsIcon = (DlsIcon) objArrX[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = dlsIcon;
        this.x = appCompatImageView;
        this.y = dlsTextView;
        this.B = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.A = constraintLayout;
        constraintLayout.setTag(null);
        dlsIcon.setTag(null);
        appCompatImageView.setTag(null);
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
                this.B |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 16;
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
            this.B |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.discovery.viewmodels.o) obj);
        return true;
    }

    public final void Z(in.swiggy.android.discovery.viewmodels.o oVar) {
        this.z = oVar;
        synchronized (this) {
            this.B |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0138  */
    /* JADX WARN: Code duplicated, block: B:101:0x013d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0140  */
    /* JADX WARN: Code duplicated, block: B:105:0x0144 A[PHI: r27
  0x0144: PHI (r27v3 java.lang.String) = (r27v2 java.lang.String), (r27v5 java.lang.String) binds: [B:92:0x0120, B:102:0x013e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:108:0x014c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x014f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0156  */
    /* JADX WARN: Code duplicated, block: B:116:0x0161  */
    /* JADX WARN: Code duplicated, block: B:119:0x016d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0178  */
    /* JADX WARN: Code duplicated, block: B:125:0x0183  */
    /* JADX WARN: Code duplicated, block: B:128:0x018e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0199  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0098  */
    /* JADX WARN: Code duplicated, block: B:48:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:78:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0124  */
    /* JADX WARN: Code duplicated, block: B:95:0x0127  */
    /* JADX WARN: Code duplicated, block: B:98:0x012e  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        IconColor iconColor;
        in.swiggy.android.dataencryption.c cVar;
        String str;
        String str2;
        boolean z;
        boolean z2;
        int iN;
        boolean z3;
        String str3;
        long j6;
        ObservableField observableField;
        int length;
        ObservableField observableField2;
        long j7;
        long j8;
        ObservableBoolean observableBoolean;
        boolean z4;
        int i2;
        long j9;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.discovery.viewmodels.o oVar = this.z;
        long j10 = 202;
        ObservableField observableField3 = null;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                iconColor = null;
            } else {
                ObservableField observableField4 = oVar != null ? oVar.f43288m : null;
                R(0, observableField4);
                if (observableField4 != null) {
                    iconColor = (IconColor) observableField4.e();
                } else {
                    iconColor = null;
                }
            }
            if ((j2 & 194) != 0) {
                observableField2 = oVar != null ? oVar.f43284i : null;
                R(1, observableField2);
                str2 = observableField2 != null ? (String) observableField2.e() : null;
            } else {
                observableField2 = null;
                str2 = null;
            }
            if ((j2 & 192) == 0 || oVar == null) {
                j3 = 224;
                cVar = null;
            } else {
                j3 = 224;
                cVar = oVar.t;
            }
            if ((j2 & 196) != 0) {
                ObservableField observableField5 = oVar != null ? oVar.f43286k : null;
                j4 = 208;
                R(2, observableField5);
                if (observableField5 != null) {
                    str = (String) observableField5.e();
                }
                j7 = j2 & 202;
                if (j7 != 0) {
                    if (oVar != null) {
                        observableBoolean3 = oVar.n;
                    } else {
                        observableBoolean3 = null;
                    }
                    j5 = 2048;
                    R(3, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z2 = observableBoolean3.b;
                    } else {
                        z2 = false;
                    }
                    if (j7 != 0) {
                        if (z2) {
                            j2 |= 2048;
                        } else {
                            j2 |= FileUtils.ONE_KB;
                        }
                    }
                } else {
                    j5 = 2048;
                    z2 = false;
                }
                if ((j2 & j4) == 0) {
                    z = false;
                } else {
                    if (oVar != null) {
                        observableBoolean2 = oVar.f43285j;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(4, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z = observableBoolean2.b;
                    } else {
                        z = false;
                    }
                }
                j8 = j2 & j3;
                if (j8 != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.f43287l;
                    } else {
                        observableBoolean = null;
                    }
                    j10 = 202;
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    if (j8 != 0) {
                        if (z4) {
                            j9 = 512;
                        } else {
                            j9 = 256;
                        }
                        j2 |= j9;
                    }
                    ConstraintLayout constraintLayout = this.A;
                    if (z4) {
                        i2 = in.swiggy.android.orderdetails.c.transparent;
                    } else {
                        i2 = in.swiggy.android.grouporder.b.white;
                    }
                    iN = androidx.databinding.z.n(constraintLayout, i2);
                    observableField3 = observableField2;
                } else {
                    observableField3 = observableField2;
                }
                if ((j2 & j5) == 0) {
                    z3 = false;
                } else {
                    if (oVar != null) {
                        observableField = oVar.f43284i;
                    } else {
                        observableField = observableField3;
                    }
                    R(1, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                    }
                    if (str2 != null) {
                        length = str2.length();
                    } else {
                        length = 0;
                    }
                    if (length > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                str3 = str2;
                j6 = j2 & j10;
                if (j6 != 0 || !z2) {
                    z3 = false;
                }
                if ((j2 & j3) != 0) {
                    kotlin.jvm.internal.m.X(this.A, iN);
                }
                if ((j2 & 193) != 0) {
                    com.facebook.appevents.c.d0(this.w, iconColor);
                }
                if ((128 & j2) != 0) {
                    com.facebook.appevents.c.z0(this.w, true);
                }
                if ((j2 & 192) != 0) {
                    com.facebook.appevents.c.o0(this.w, cVar);
                }
                if ((j2 & j4) != 0) {
                    com.facebook.appevents.c.z0(this.x, z);
                }
                if ((j2 & 196) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.D(this.x, str);
                }
                if ((j2 & 194) != 0) {
                    com.bumptech.glide.d.y0(this.y, str3);
                }
                if (j6 != 0) {
                    com.facebook.appevents.c.z0(this.y, z3);
                }
            }
            j4 = 208;
            str = null;
            j7 = j2 & 202;
            if (j7 != 0) {
                if (oVar != null) {
                    observableBoolean3 = oVar.n;
                } else {
                    observableBoolean3 = null;
                }
                j5 = 2048;
                R(3, observableBoolean3);
                if (observableBoolean3 != null) {
                    z2 = observableBoolean3.b;
                } else {
                    z2 = false;
                }
                if (j7 != 0) {
                    if (z2) {
                        j2 |= 2048;
                    } else {
                        j2 |= FileUtils.ONE_KB;
                    }
                }
            } else {
                j5 = 2048;
                z2 = false;
            }
            if ((j2 & j4) == 0) {
                z = false;
            } else {
                if (oVar != null) {
                    observableBoolean2 = oVar.f43285j;
                } else {
                    observableBoolean2 = null;
                }
                R(4, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                } else {
                    z = false;
                }
            }
            j8 = j2 & j3;
            if (j8 != 0) {
                if (oVar != null) {
                    observableBoolean = oVar.f43287l;
                } else {
                    observableBoolean = null;
                }
                j10 = 202;
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
                if (j8 != 0) {
                    if (z4) {
                        j9 = 512;
                    } else {
                        j9 = 256;
                    }
                    j2 |= j9;
                }
                ConstraintLayout constraintLayout2 = this.A;
                if (z4) {
                    i2 = in.swiggy.android.orderdetails.c.transparent;
                } else {
                    i2 = in.swiggy.android.grouporder.b.white;
                }
                iN = androidx.databinding.z.n(constraintLayout2, i2);
                observableField3 = observableField2;
            } else {
                observableField3 = observableField2;
            }
            if ((j2 & j5) == 0) {
                z3 = false;
            } else {
                if (oVar != null) {
                    observableField = oVar.f43284i;
                } else {
                    observableField = observableField3;
                }
                R(1, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                }
                if (str2 != null) {
                    length = str2.length();
                } else {
                    length = 0;
                }
                if (length > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            str3 = str2;
            j6 = j2 & j10;
            if (j6 != 0) {
                z3 = false;
            } else {
                z3 = false;
            }
            if ((j2 & j3) != 0) {
                kotlin.jvm.internal.m.X(this.A, iN);
            }
            if ((j2 & 193) != 0) {
                com.facebook.appevents.c.d0(this.w, iconColor);
            }
            if ((128 & j2) != 0) {
                com.facebook.appevents.c.z0(this.w, true);
            }
            if ((j2 & 192) != 0) {
                com.facebook.appevents.c.o0(this.w, cVar);
            }
            if ((j2 & j4) != 0) {
                com.facebook.appevents.c.z0(this.x, z);
            }
            if ((j2 & 196) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.D(this.x, str);
            }
            if ((j2 & 194) != 0) {
                com.bumptech.glide.d.y0(this.y, str3);
            }
            if (j6 != 0) {
                com.facebook.appevents.c.z0(this.y, z3);
            }
        }
        j3 = 224;
        j4 = 208;
        j5 = 2048;
        iconColor = null;
        cVar = null;
        str = null;
        str2 = null;
        z = false;
        z2 = false;
        iN = 0;
        if ((j2 & j5) == 0) {
            z3 = false;
        } else {
            if (oVar != null) {
                observableField = oVar.f43284i;
            } else {
                observableField = observableField3;
            }
            R(1, observableField);
            if (observableField != null) {
                str2 = (String) observableField.e();
            }
            if (str2 != null) {
                length = str2.length();
            } else {
                length = 0;
            }
            if (length > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        str3 = str2;
        j6 = j2 & j10;
        if (j6 != 0) {
            z3 = false;
        } else {
            z3 = false;
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.X(this.A, iN);
        }
        if ((j2 & 193) != 0) {
            com.facebook.appevents.c.d0(this.w, iconColor);
        }
        if ((128 & j2) != 0) {
            com.facebook.appevents.c.z0(this.w, true);
        }
        if ((j2 & 192) != 0) {
            com.facebook.appevents.c.o0(this.w, cVar);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.x, z);
        }
        if ((j2 & 196) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.x, str);
        }
        if ((j2 & 194) != 0) {
            com.bumptech.glide.d.y0(this.y, str3);
        }
        if (j6 != 0) {
            com.facebook.appevents.c.z0(this.y, z3);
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
            this.B = 128L;
        }
        C();
    }
}
