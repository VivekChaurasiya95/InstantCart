package in.swiggy.android.instamart.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.span.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.instamart.imapplauncher.d;
import in.swiggy.dls.componentkit.util.SlideDirection;
import in.swiggy.dls.componentkit.util.SlideType;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final SparseIntArray K;
    public final TextButton A;
    public final FullWidthButton B;
    public final View C;
    public final DlsTextView D;
    public d E;
    public a F;
    public a G;
    public a H;
    public a I;
    public long J;
    public final DLSLottieAnimationView w;
    public final DlsTextView x;
    public final View y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamart.d.shadow_view, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, null, K);
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        View view2 = (View) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        TextButton textButton = (TextButton) objArrX[7];
        FullWidthButton fullWidthButton = (FullWidthButton) objArrX[6];
        View view3 = (View) objArrX[8];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        this.w = dLSLottieAnimationView;
        this.x = dlsTextView;
        this.y = view2;
        this.z = constraintLayout;
        this.A = textButton;
        this.B = fullWidthButton;
        this.C = view3;
        this.D = dlsTextView2;
        this.J = -1L;
        dLSLottieAnimationView.setTag(null);
        dlsTextView.setTag(null);
        view2.setTag(null);
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        textButton.setTag(null);
        fullWidthButton.setTag(null);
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
                    this.J |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (88 != i2) {
            return false;
        }
        Z((d) obj);
        return true;
    }

    public final void Z(d dVar) {
        this.E = dVar;
        synchronized (this) {
            this.J |= 128;
        }
        c(88);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0096  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00de  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:65:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0107  */
    /* JADX WARN: Code duplicated, block: B:68:0x010c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0114  */
    /* JADX WARN: Code duplicated, block: B:72:0x011b  */
    /* JADX WARN: Code duplicated, block: B:74:0x011e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0121  */
    /* JADX WARN: Code duplicated, block: B:79:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x012c  */
    /* JADX WARN: Code duplicated, block: B:81:0x012f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0136  */
    /* JADX WARN: Code duplicated, block: B:86:0x0147  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        String str;
        boolean z;
        e eVar;
        a aVar;
        in.swiggy.android.dls.button.c cVar;
        a aVar2;
        a aVar3;
        a aVar4;
        String str2;
        String str3;
        int iF;
        int iF2;
        Drawable drawable;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        in.swiggy.android.instamart.imapplauncher.a aVar5;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        MutableLiveData mutableLiveData6;
        Integer num;
        Integer num2;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        d dVar = this.E;
        long j8 = 385;
        if ((511 & j2) != 0) {
            j4 = 416;
            if ((j2 & 384) == 0 || dVar == null) {
                j5 = 400;
                j6 = 386;
                aVar = null;
                cVar = null;
                aVar2 = null;
                aVar3 = null;
                aVar4 = null;
            } else {
                aVar = this.F;
                if (aVar == null) {
                    aVar = new a(3);
                    this.F = aVar;
                }
                aVar.b = dVar;
                j5 = 400;
                cVar = (in.swiggy.android.dls.button.c) dVar.f53961e.getF87262a();
                aVar2 = this.G;
                if (aVar2 == null) {
                    aVar2 = new a(0);
                    this.G = aVar2;
                }
                aVar2.b = dVar;
                j6 = 386;
                aVar3 = this.H;
                if (aVar3 == null) {
                    aVar3 = new a(1);
                    this.H = aVar3;
                }
                aVar3.b = dVar;
                aVar4 = this.I;
                if (aVar4 == null) {
                    aVar4 = new a(2);
                    this.I = aVar4;
                }
                aVar4.b = dVar;
            }
            if ((j2 & 385) != 0) {
                j7 = 460;
                MutableLiveData mutableLiveData7 = dVar != null ? dVar.f53967k : null;
                O(0, mutableLiveData7);
                str2 = mutableLiveData7 != null ? (String) mutableLiveData7.getValue() : null;
                if ((j2 & j7) != 0) {
                    if (dVar != null) {
                        drawable = (Drawable) dVar.f53969m.getF87262a();
                        mutableLiveData4 = dVar.f53965i;
                        mutableLiveData6 = dVar.f53966j;
                        mutableLiveData5 = dVar.f53964h;
                    } else {
                        mutableLiveData4 = null;
                        mutableLiveData5 = null;
                        drawable = null;
                        mutableLiveData6 = null;
                    }
                    O(2, mutableLiveData4);
                    O(3, mutableLiveData6);
                    O(6, mutableLiveData5);
                    if (mutableLiveData4 != null) {
                        num = (Integer) mutableLiveData4.getValue();
                    } else {
                        num = null;
                    }
                    if (mutableLiveData6 != null) {
                        num2 = (Integer) mutableLiveData6.getValue();
                    } else {
                        num2 = null;
                    }
                    if (mutableLiveData5 != null) {
                        str3 = (String) mutableLiveData5.getValue();
                    } else {
                        str3 = null;
                    }
                    iF = z.F(num);
                    iF2 = z.F(num2);
                } else {
                    j8 = 385;
                    iF = 0;
                    iF2 = 0;
                    str3 = null;
                    drawable = null;
                }
                if ((j2 & j6) == 0) {
                    eVar = null;
                } else {
                    if (dVar != null) {
                        mutableLiveData3 = dVar.o;
                    } else {
                        mutableLiveData3 = null;
                    }
                    O(1, mutableLiveData3);
                    if (mutableLiveData3 != null) {
                        eVar = (e) mutableLiveData3.getValue();
                    } else {
                        eVar = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (dVar != null) {
                        mutableLiveData2 = dVar.f53962f;
                    } else {
                        mutableLiveData2 = null;
                    }
                    j3 = j2;
                    O(4, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        aVar5 = (in.swiggy.android.instamart.imapplauncher.a) mutableLiveData2.getValue();
                    } else {
                        aVar5 = null;
                    }
                    boolean z2 = aVar5 != null ? aVar5.f53949a : false;
                    if ((j3 & 416) == 0) {
                        str = null;
                    } else {
                        if (dVar != null) {
                            mutableLiveData = dVar.n;
                        } else {
                            mutableLiveData = null;
                        }
                        O(5, mutableLiveData);
                        if (mutableLiveData != null) {
                            str = (String) mutableLiveData.getValue();
                        } else {
                            str = null;
                        }
                    }
                    z = z2;
                } else {
                    j3 = j2;
                }
                if ((j3 & 416) == 0) {
                    str = null;
                } else {
                    if (dVar != null) {
                        mutableLiveData = dVar.n;
                    } else {
                        mutableLiveData = null;
                    }
                    O(5, mutableLiveData);
                    if (mutableLiveData != null) {
                        str = (String) mutableLiveData.getValue();
                    } else {
                        str = null;
                    }
                }
                z = z2;
            } else {
                j7 = 460;
            }
            if ((j2 & j7) != 0) {
                if (dVar != null) {
                    drawable = (Drawable) dVar.f53969m.getF87262a();
                    mutableLiveData4 = dVar.f53965i;
                    mutableLiveData6 = dVar.f53966j;
                    mutableLiveData5 = dVar.f53964h;
                } else {
                    mutableLiveData4 = null;
                    mutableLiveData5 = null;
                    drawable = null;
                    mutableLiveData6 = null;
                }
                O(2, mutableLiveData4);
                O(3, mutableLiveData6);
                O(6, mutableLiveData5);
                if (mutableLiveData4 != null) {
                    num = (Integer) mutableLiveData4.getValue();
                } else {
                    num = null;
                }
                if (mutableLiveData6 != null) {
                    num2 = (Integer) mutableLiveData6.getValue();
                } else {
                    num2 = null;
                }
                if (mutableLiveData5 != null) {
                    str3 = (String) mutableLiveData5.getValue();
                } else {
                    str3 = null;
                }
                iF = z.F(num);
                iF2 = z.F(num2);
            } else {
                j8 = 385;
                iF = 0;
                iF2 = 0;
                str3 = null;
                drawable = null;
            }
            if ((j2 & j6) == 0) {
                eVar = null;
            } else {
                if (dVar != null) {
                    mutableLiveData3 = dVar.o;
                } else {
                    mutableLiveData3 = null;
                }
                O(1, mutableLiveData3);
                if (mutableLiveData3 != null) {
                    eVar = (e) mutableLiveData3.getValue();
                } else {
                    eVar = null;
                }
            }
            if ((j2 & j5) != 0) {
                if (dVar != null) {
                    mutableLiveData2 = dVar.f53962f;
                } else {
                    mutableLiveData2 = null;
                }
                j3 = j2;
                O(4, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    aVar5 = (in.swiggy.android.instamart.imapplauncher.a) mutableLiveData2.getValue();
                } else {
                    aVar5 = null;
                }
                if (aVar5 != null) {
                }
                if ((j3 & 416) == 0) {
                    str = null;
                } else {
                    if (dVar != null) {
                        mutableLiveData = dVar.n;
                    } else {
                        mutableLiveData = null;
                    }
                    O(5, mutableLiveData);
                    if (mutableLiveData != null) {
                        str = (String) mutableLiveData.getValue();
                    } else {
                        str = null;
                    }
                }
                z = z2;
            } else {
                j3 = j2;
            }
            if ((j3 & 416) == 0) {
                str = null;
            } else {
                if (dVar != null) {
                    mutableLiveData = dVar.n;
                } else {
                    mutableLiveData = null;
                }
                O(5, mutableLiveData);
                if (mutableLiveData != null) {
                    str = (String) mutableLiveData.getValue();
                } else {
                    str = null;
                }
            }
            z = z2;
        } else {
            j3 = j2;
            j8 = 385;
            j4 = 416;
            j5 = 400;
            j6 = 386;
            j7 = 460;
            str = null;
            z = false;
            eVar = null;
            aVar = null;
            cVar = null;
            aVar2 = null;
            aVar3 = null;
            aVar4 = null;
            str2 = null;
            str3 = null;
            iF = 0;
            iF2 = 0;
            drawable = null;
        }
        if ((j3 & j7) != 0) {
            u.v(this.w, str3, iF, iF2, drawable, null, null, null, null, null, null, null);
        }
        if ((j3 & j6) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.x, eVar);
        }
        if ((j3 & j5) != 0) {
            View view = this.y;
            view.getClass();
            if (z) {
                h0.s(view);
            } else {
                h0.t(view);
            }
            ConstraintLayout constraintLayout = this.z;
            constraintLayout.getClass();
            constraintLayout.animate().cancel();
            if (z) {
                if (constraintLayout.getVisibility() != 0) {
                    in.swiggy.android.utils.toolargetool.d.H(constraintLayout, SlideDirection.UP, SlideType.SHOW, 500L);
                }
            } else if (constraintLayout.getVisibility() == 0) {
                in.swiggy.android.utils.toolargetool.d.H(constraintLayout, SlideDirection.DOWN, SlideType.HIDE, 300L);
            }
        }
        if ((j3 & 384) != 0) {
            com.facebook.appevents.c.o0(this.y, aVar);
            com.facebook.appevents.c.o0(this.z, aVar4);
            com.facebook.appevents.c.o0(this.A, aVar3);
            com.facebook.appevents.c.o0(this.B, aVar2);
            this.B.setDataModel(cVar);
        }
        if ((j3 & j8) != 0) {
            com.bumptech.glide.d.y0(this.A, str2);
        }
        if ((j3 & j4) != 0) {
            com.bumptech.glide.d.y0(this.D, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 256L;
        }
        C();
    }
}
