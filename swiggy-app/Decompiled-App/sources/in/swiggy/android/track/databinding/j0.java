package in.swiggy.android.track.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 extends androidx.databinding.z {
    public static final SparseIntArray M;
    public final DlsTextView A;
    public final androidx.compose.runtime.internal.b B;
    public final LinearLayout C;
    public final LinearLayout D;
    public final DlsTextView E;
    public final LinearLayout F;
    public final DlsIcon G;
    public final AppCompatImageView H;
    public in.swiggy.android.track.v4.viewmodels.p I;
    public g J;
    public g K;
    public long L;
    public final LinearLayout w;
    public final View x;
    public final ConstraintLayout y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.toolbar_container, 10);
        sparseIntArray.put(in.swiggy.android.track.j.toolbar_text_and_tab_container, 11);
        sparseIntArray.put(in.swiggy.android.track.j.toolbar_tab_container, 12);
    }

    public j0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, null, M);
        LinearLayout linearLayout = (LinearLayout) objArrX[8];
        View view2 = (View) objArrX[1];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[10];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[12]);
        LinearLayout linearLayout3 = (LinearLayout) objArrX[11];
        LinearLayout linearLayout4 = (LinearLayout) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        LinearLayout linearLayout5 = (LinearLayout) objArrX[2];
        DlsIcon dlsIcon = (DlsIcon) objArrX[3];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[9];
        super(6, view, gVar);
        this.w = linearLayout;
        this.x = view2;
        this.y = constraintLayout;
        this.z = appCompatImageView;
        this.A = dlsTextView;
        this.B = bVar;
        this.C = linearLayout3;
        this.D = linearLayout4;
        this.E = dlsTextView2;
        this.F = linearLayout5;
        this.G = dlsIcon;
        this.H = appCompatImageView2;
        this.L = -1L;
        linearLayout.setTag(null);
        view2.setTag(null);
        linearLayout2.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        bVar.f6555e = this;
        linearLayout4.setTag(null);
        dlsTextView2.setTag(null);
        linearLayout5.setTag(null);
        dlsIcon.setTag(null);
        appCompatImageView2.setTag(null);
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
                this.L |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 16;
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
            this.L |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.track.v4.viewmodels.p) obj);
        return true;
    }

    public final void Z(in.swiggy.android.track.v4.viewmodels.p pVar) {
        this.I = pVar;
        synchronized (this) {
            this.L |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0169  */
    /* JADX WARN: Code duplicated, block: B:105:0x016c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0173  */
    /* JADX WARN: Code duplicated, block: B:110:0x0182  */
    /* JADX WARN: Code duplicated, block: B:113:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x018c  */
    /* JADX WARN: Code duplicated, block: B:117:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0191  */
    /* JADX WARN: Code duplicated, block: B:120:0x0196  */
    /* JADX WARN: Code duplicated, block: B:122:0x019b  */
    /* JADX WARN: Code duplicated, block: B:123:0x019e  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:128:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:131:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:134:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:137:0x01da  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:143:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:146:0x0205  */
    /* JADX WARN: Code duplicated, block: B:149:0x0214  */
    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0098  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00df  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:76:0x0107  */
    /* JADX WARN: Code duplicated, block: B:77:0x010e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0112  */
    /* JADX WARN: Code duplicated, block: B:80:0x0115  */
    /* JADX WARN: Code duplicated, block: B:82:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x011a  */
    /* JADX WARN: Code duplicated, block: B:84:0x011d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0129  */
    /* JADX WARN: Code duplicated, block: B:90:0x012f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x013a  */
    /* JADX WARN: Code duplicated, block: B:95:0x013d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0141  */
    /* JADX WARN: Code duplicated, block: B:98:0x0145  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        g gVar;
        String str3;
        g gVar2;
        String str4;
        float f2;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        long j5;
        int i4;
        androidx.databinding.z zVar;
        int i5;
        long j6;
        MutableLiveData mutableLiveData;
        long j7;
        long j8;
        MutableLiveData mutableLiveData2;
        long j9;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        Boolean bool;
        boolean zG;
        AppCompatImageView appCompatImageView;
        Resources resources;
        int i6;
        long j10;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.p pVar = this.I;
        long j11 = 255 & j2;
        int i7 = 4;
        long j12 = 196;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j11 != 0) {
            int i8 = 3;
            if ((j2 & 192) == 0 || pVar == null) {
                j3 = 512;
                i2 = 0;
                gVar = null;
                gVar2 = null;
            } else {
                gVar = this.J;
                if (gVar == null) {
                    gVar = new g(i7);
                    this.J = gVar;
                }
                gVar.b = pVar;
                j3 = 512;
                i2 = pVar.c0;
                gVar2 = this.K;
                if (gVar2 == null) {
                    gVar2 = new g(i8);
                    this.K = gVar2;
                }
                gVar2.b = pVar;
            }
            if ((j2 & 193) != 0) {
                j4 = 200;
                MutableLiveData mutableLiveData6 = pVar != null ? pVar.V : null;
                O(0, mutableLiveData6);
                if (mutableLiveData6 != null) {
                    str4 = (String) mutableLiveData6.getValue();
                }
                j7 = j2 & 194;
                if (j7 != 0) {
                    if (pVar != null) {
                        mutableLiveData5 = pVar.Z;
                    } else {
                        mutableLiveData5 = null;
                    }
                    O(1, mutableLiveData5);
                    if (mutableLiveData5 != null) {
                        bool = (Boolean) mutableLiveData5.getValue();
                    } else {
                        bool = null;
                    }
                    zG = androidx.databinding.z.G(bool);
                    if (j7 != 0) {
                        if (zG) {
                            j10 = 8192;
                        } else {
                            j10 = 4096;
                        }
                        j2 |= j10;
                    }
                    appCompatImageView = this.z;
                    if (zG) {
                        resources = appCompatImageView.getResources();
                        i6 = in.swiggy.android.commonsui.ui.g.dimen_2dp;
                    } else {
                        resources = appCompatImageView.getResources();
                        i6 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                    }
                    dimension = resources.getDimension(i6);
                }
                if ((j2 & 196) == 0) {
                    str2 = null;
                } else {
                    if (pVar != null) {
                        mutableLiveData4 = pVar.m2;
                    } else {
                        mutableLiveData4 = null;
                    }
                    O(2, mutableLiveData4);
                    if (mutableLiveData4 != null) {
                        str2 = (String) mutableLiveData4.getValue();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & j4) == 0) {
                    str3 = null;
                } else {
                    if (pVar != null) {
                        mutableLiveData3 = pVar.U;
                    } else {
                        mutableLiveData3 = null;
                    }
                    O(3, mutableLiveData3);
                    if (mutableLiveData3 != null) {
                        str3 = (String) mutableLiveData3.getValue();
                    } else {
                        str3 = null;
                    }
                }
                j8 = j2 & 240;
                if (j8 != 0) {
                    if (pVar != null) {
                        mutableLiveData2 = pVar.Y;
                    } else {
                        mutableLiveData2 = null;
                    }
                    j12 = 196;
                    O(5, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        str = (String) mutableLiveData2.getValue();
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (j8 != 0) {
                        if (z) {
                            j2 |= j3;
                        } else {
                            j2 |= 256;
                        }
                    }
                    if ((j2 & 224) != 0) {
                        if (z) {
                            j9 = 32768;
                        } else {
                            j9 = 16384;
                        }
                        j2 |= j9;
                    }
                    if ((j2 & 224) != 0) {
                        if (z) {
                            i3 = 8;
                        } else {
                            i3 = 0;
                        }
                        f2 = dimension;
                    } else {
                        f2 = dimension;
                        i3 = 0;
                    }
                } else {
                    str = null;
                    f2 = dimension;
                }
                if ((j2 & j3) != 0) {
                    if (pVar != null) {
                        mutableLiveData = pVar.C0;
                    } else {
                        mutableLiveData = null;
                    }
                    O(4, mutableLiveData);
                    z2 = !androidx.databinding.z.G(mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null);
                } else {
                    z2 = false;
                }
                j5 = j2 & 240;
                if (j5 != 0) {
                    if (!z) {
                        z2 = false;
                    }
                    if (j5 != 0) {
                        if (z2) {
                            j6 = 2048;
                        } else {
                            j6 = FileUtils.ONE_KB;
                        }
                        j2 |= j6;
                    }
                    if (z2) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    i4 = i5;
                } else {
                    i4 = 0;
                }
                if ((j2 & 192) != 0) {
                    com.facebook.appevents.c.o0(this.w, gVar2);
                    com.facebook.appevents.c.k0(this.x, i2);
                    com.facebook.appevents.c.o0(this.F, gVar);
                    com.facebook.appevents.c.o0(this.G, gVar);
                }
                if ((j2 & 194) != 0) {
                    kotlin.jvm.internal.m.e0(this.z, f2);
                }
                if ((j2 & 240) != 0) {
                    kotlin.jvm.internal.m.d(this.z, i4);
                }
                if ((j2 & 224) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.D(this.z, str);
                    kotlin.jvm.internal.m.d(this.D, i3);
                    kotlin.jvm.internal.m.d(this.E, i3);
                }
                if ((j2 & 193) != 0) {
                    com.bumptech.glide.d.y0(this.A, str4);
                }
                if ((j2 & j4) != 0) {
                    com.bumptech.glide.d.y0(this.E, str3);
                }
                if ((j2 & j12) != 0) {
                    com.google.android.play.core.splitinstall.l.K(this.H, str2, BucketKey$BucketKeyValue.PASSIVE);
                }
                zVar = (androidx.databinding.z) this.B.b;
                if (zVar != null) {
                    zVar.h();
                }
            }
            j4 = 200;
            str4 = null;
            j7 = j2 & 194;
            if (j7 != 0) {
                if (pVar != null) {
                    mutableLiveData5 = pVar.Z;
                } else {
                    mutableLiveData5 = null;
                }
                O(1, mutableLiveData5);
                if (mutableLiveData5 != null) {
                    bool = (Boolean) mutableLiveData5.getValue();
                } else {
                    bool = null;
                }
                zG = androidx.databinding.z.G(bool);
                if (j7 != 0) {
                    if (zG) {
                        j10 = 8192;
                    } else {
                        j10 = 4096;
                    }
                    j2 |= j10;
                }
                appCompatImageView = this.z;
                if (zG) {
                    resources = appCompatImageView.getResources();
                    i6 = in.swiggy.android.commonsui.ui.g.dimen_2dp;
                } else {
                    resources = appCompatImageView.getResources();
                    i6 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                }
                dimension = resources.getDimension(i6);
            }
            if ((j2 & 196) == 0) {
                str2 = null;
            } else {
                if (pVar != null) {
                    mutableLiveData4 = pVar.m2;
                } else {
                    mutableLiveData4 = null;
                }
                O(2, mutableLiveData4);
                if (mutableLiveData4 != null) {
                    str2 = (String) mutableLiveData4.getValue();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & j4) == 0) {
                str3 = null;
            } else {
                if (pVar != null) {
                    mutableLiveData3 = pVar.U;
                } else {
                    mutableLiveData3 = null;
                }
                O(3, mutableLiveData3);
                if (mutableLiveData3 != null) {
                    str3 = (String) mutableLiveData3.getValue();
                } else {
                    str3 = null;
                }
            }
            j8 = j2 & 240;
            if (j8 != 0) {
                if (pVar != null) {
                    mutableLiveData2 = pVar.Y;
                } else {
                    mutableLiveData2 = null;
                }
                j12 = 196;
                O(5, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    str = (String) mutableLiveData2.getValue();
                } else {
                    str = null;
                }
                if (str != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (j8 != 0) {
                    if (z) {
                        j2 |= j3;
                    } else {
                        j2 |= 256;
                    }
                }
                if ((j2 & 224) != 0) {
                    if (z) {
                        j9 = 32768;
                    } else {
                        j9 = 16384;
                    }
                    j2 |= j9;
                }
                if ((j2 & 224) != 0) {
                    if (z) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    f2 = dimension;
                } else {
                    f2 = dimension;
                    i3 = 0;
                }
            } else {
                str = null;
                f2 = dimension;
            }
            if ((j2 & j3) != 0) {
                if (pVar != null) {
                    mutableLiveData = pVar.C0;
                } else {
                    mutableLiveData = null;
                }
                O(4, mutableLiveData);
                z2 = !androidx.databinding.z.G(mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null);
            } else {
                z2 = false;
            }
            j5 = j2 & 240;
            if (j5 != 0) {
                if (!z) {
                    z2 = false;
                }
                if (j5 != 0) {
                    if (z2) {
                        j6 = 2048;
                    } else {
                        j6 = FileUtils.ONE_KB;
                    }
                    j2 |= j6;
                }
                if (z2) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                i4 = i5;
            } else {
                i4 = 0;
            }
            if ((j2 & 192) != 0) {
                com.facebook.appevents.c.o0(this.w, gVar2);
                com.facebook.appevents.c.k0(this.x, i2);
                com.facebook.appevents.c.o0(this.F, gVar);
                com.facebook.appevents.c.o0(this.G, gVar);
            }
            if ((j2 & 194) != 0) {
                kotlin.jvm.internal.m.e0(this.z, f2);
            }
            if ((j2 & 240) != 0) {
                kotlin.jvm.internal.m.d(this.z, i4);
            }
            if ((j2 & 224) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.D(this.z, str);
                kotlin.jvm.internal.m.d(this.D, i3);
                kotlin.jvm.internal.m.d(this.E, i3);
            }
            if ((j2 & 193) != 0) {
                com.bumptech.glide.d.y0(this.A, str4);
            }
            if ((j2 & j4) != 0) {
                com.bumptech.glide.d.y0(this.E, str3);
            }
            if ((j2 & j12) != 0) {
                com.google.android.play.core.splitinstall.l.K(this.H, str2, BucketKey$BucketKeyValue.PASSIVE);
            }
            zVar = (androidx.databinding.z) this.B.b;
            if (zVar != null) {
                zVar.h();
            }
        }
        j3 = 512;
        j4 = 200;
        str = null;
        str2 = null;
        gVar = null;
        str3 = null;
        gVar2 = null;
        str4 = null;
        f2 = 0.0f;
        i2 = 0;
        i3 = 0;
        z = false;
        if ((j2 & j3) != 0) {
            if (pVar != null) {
                mutableLiveData = pVar.C0;
            } else {
                mutableLiveData = null;
            }
            O(4, mutableLiveData);
            z2 = !androidx.databinding.z.G(mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null);
        } else {
            z2 = false;
        }
        j5 = j2 & 240;
        if (j5 != 0) {
            if (!z) {
                z2 = false;
            }
            if (j5 != 0) {
                if (z2) {
                    j6 = 2048;
                } else {
                    j6 = FileUtils.ONE_KB;
                }
                j2 |= j6;
            }
            if (z2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            i4 = i5;
        } else {
            i4 = 0;
        }
        if ((j2 & 192) != 0) {
            com.facebook.appevents.c.o0(this.w, gVar2);
            com.facebook.appevents.c.k0(this.x, i2);
            com.facebook.appevents.c.o0(this.F, gVar);
            com.facebook.appevents.c.o0(this.G, gVar);
        }
        if ((j2 & 194) != 0) {
            kotlin.jvm.internal.m.e0(this.z, f2);
        }
        if ((j2 & 240) != 0) {
            kotlin.jvm.internal.m.d(this.z, i4);
        }
        if ((j2 & 224) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.z, str);
            kotlin.jvm.internal.m.d(this.D, i3);
            kotlin.jvm.internal.m.d(this.E, i3);
        }
        if ((j2 & 193) != 0) {
            com.bumptech.glide.d.y0(this.A, str4);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.E, str3);
        }
        if ((j2 & j12) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.H, str2, BucketKey$BucketKeyValue.PASSIVE);
        }
        zVar = (androidx.databinding.z) this.B.b;
        if (zVar != null) {
            zVar.h();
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
            this.L = 128L;
        }
        C();
    }
}
