package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class g2 extends androidx.databinding.z {
    public static final SparseIntArray G;
    public final FullWidthButton A;
    public final DlsTextView B;
    public final SwiggyImageView C;
    public final View D;
    public in.swiggy.android.feature.address.smartNudges.c E;
    public long F;
    public final DlsTextView w;
    public final DlsIcon x;
    public final DlsTextView y;
    public final SwiggyImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.separator, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, G);
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsIcon dlsIcon = (DlsIcon) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[2];
        FullWidthButton fullWidthButton = (FullWidthButton) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        SwiggyImageView swiggyImageView2 = (SwiggyImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[8];
        this.w = dlsTextView;
        this.x = dlsIcon;
        this.y = dlsTextView2;
        this.z = swiggyImageView;
        this.A = fullWidthButton;
        this.B = dlsTextView3;
        this.C = swiggyImageView2;
        this.D = view2;
        this.F = -1L;
        dlsTextView.setTag(null);
        dlsIcon.setTag(null);
        dlsTextView2.setTag(null);
        swiggyImageView.setTag(null);
        fullWidthButton.setTag(null);
        dlsTextView3.setTag(null);
        swiggyImageView2.setTag(null);
        constraintLayout.setTag(null);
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
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 16;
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
            this.F |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.E = (in.swiggy.android.feature.address.smartNudges.c) obj;
        synchronized (this) {
            this.F |= 64;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    /* JADX WARN: Code duplicated, block: B:38:0x007d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0086  */
    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        String str2;
        String str3;
        in.swiggy.android.feature.address.smartNudges.b bVar;
        in.swiggy.android.feature.address.smartNudges.b bVar2;
        in.swiggy.android.dls.button.c cVar;
        Icon icon;
        String str4;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.feature.address.smartNudges.c cVar2 = this.E;
        String str5 = null;
        if ((255 & j2) != 0) {
            if ((j2 & 193) != 0) {
                MutableLiveData mutableLiveData6 = cVar2 != null ? cVar2.o : null;
                j3 = 0;
                O(0, mutableLiveData6);
                if (mutableLiveData6 != null) {
                    str2 = (String) mutableLiveData6.getValue();
                }
                if ((j2 & 194) == j3) {
                    str3 = null;
                } else {
                    if (cVar2 != null) {
                        mutableLiveData5 = cVar2.z;
                    } else {
                        mutableLiveData5 = null;
                    }
                    O(1, mutableLiveData5);
                    if (mutableLiveData5 != null) {
                        str3 = (String) mutableLiveData5.getValue();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & 192) != j3 || cVar2 == null) {
                    j5 = 224;
                    bVar = null;
                    bVar2 = null;
                } else {
                    bVar = cVar2.A;
                    j5 = 224;
                    bVar2 = cVar2.B;
                }
                if ((j2 & 196) != j3) {
                    if (cVar2 != null) {
                        mutableLiveData4 = cVar2.s;
                    } else {
                        mutableLiveData4 = null;
                    }
                    j6 = 208;
                    O(2, mutableLiveData4);
                    if (mutableLiveData4 != null) {
                        cVar = (in.swiggy.android.dls.button.c) mutableLiveData4.getValue();
                    }
                    if ((j2 & 200) == j3) {
                        icon = null;
                    } else {
                        if (cVar2 != null) {
                            mutableLiveData3 = cVar2.v;
                        } else {
                            mutableLiveData3 = null;
                        }
                        O(3, mutableLiveData3);
                        if (mutableLiveData3 != null) {
                            icon = (Icon) mutableLiveData3.getValue();
                        } else {
                            icon = null;
                        }
                    }
                    if ((j2 & j6) != j3) {
                        if (cVar2 != null) {
                            mutableLiveData2 = cVar2.x;
                        } else {
                            mutableLiveData2 = null;
                        }
                        j4 = 200;
                        O(4, mutableLiveData2);
                        if (mutableLiveData2 != null) {
                            str4 = (String) mutableLiveData2.getValue();
                        }
                        if ((j2 & j5) != j3) {
                            if (cVar2 != null) {
                                mutableLiveData = cVar2.q;
                            } else {
                                mutableLiveData = null;
                            }
                            O(5, mutableLiveData);
                            if (mutableLiveData != null) {
                                str5 = (String) mutableLiveData.getValue();
                            }
                        }
                        str = str5;
                    } else {
                        j4 = 200;
                    }
                    str4 = null;
                    if ((j2 & j5) != j3) {
                        if (cVar2 != null) {
                            mutableLiveData = cVar2.q;
                        } else {
                            mutableLiveData = null;
                        }
                        O(5, mutableLiveData);
                        if (mutableLiveData != null) {
                            str5 = (String) mutableLiveData.getValue();
                        }
                    }
                    str = str5;
                } else {
                    j6 = 208;
                }
                cVar = null;
                if ((j2 & 200) == j3) {
                    icon = null;
                } else {
                    if (cVar2 != null) {
                        mutableLiveData3 = cVar2.v;
                    } else {
                        mutableLiveData3 = null;
                    }
                    O(3, mutableLiveData3);
                    if (mutableLiveData3 != null) {
                        icon = (Icon) mutableLiveData3.getValue();
                    } else {
                        icon = null;
                    }
                }
                if ((j2 & j6) != j3) {
                    if (cVar2 != null) {
                        mutableLiveData2 = cVar2.x;
                    } else {
                        mutableLiveData2 = null;
                    }
                    j4 = 200;
                    O(4, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        str4 = (String) mutableLiveData2.getValue();
                    }
                    if ((j2 & j5) != j3) {
                        if (cVar2 != null) {
                            mutableLiveData = cVar2.q;
                        } else {
                            mutableLiveData = null;
                        }
                        O(5, mutableLiveData);
                        if (mutableLiveData != null) {
                            str5 = (String) mutableLiveData.getValue();
                        }
                    }
                    str = str5;
                } else {
                    j4 = 200;
                }
                str4 = null;
                if ((j2 & j5) != j3) {
                    if (cVar2 != null) {
                        mutableLiveData = cVar2.q;
                    } else {
                        mutableLiveData = null;
                    }
                    O(5, mutableLiveData);
                    if (mutableLiveData != null) {
                        str5 = (String) mutableLiveData.getValue();
                    }
                }
                str = str5;
            } else {
                j3 = 0;
            }
            str2 = null;
            if ((j2 & 194) == j3) {
                str3 = null;
            } else {
                if (cVar2 != null) {
                    mutableLiveData5 = cVar2.z;
                } else {
                    mutableLiveData5 = null;
                }
                O(1, mutableLiveData5);
                if (mutableLiveData5 != null) {
                    str3 = (String) mutableLiveData5.getValue();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 192) != j3) {
                j5 = 224;
                bVar = null;
                bVar2 = null;
            } else {
                j5 = 224;
                bVar = null;
                bVar2 = null;
            }
            if ((j2 & 196) != j3) {
                if (cVar2 != null) {
                    mutableLiveData4 = cVar2.s;
                } else {
                    mutableLiveData4 = null;
                }
                j6 = 208;
                O(2, mutableLiveData4);
                if (mutableLiveData4 != null) {
                    cVar = (in.swiggy.android.dls.button.c) mutableLiveData4.getValue();
                }
                if ((j2 & 200) == j3) {
                    icon = null;
                } else {
                    if (cVar2 != null) {
                        mutableLiveData3 = cVar2.v;
                    } else {
                        mutableLiveData3 = null;
                    }
                    O(3, mutableLiveData3);
                    if (mutableLiveData3 != null) {
                        icon = (Icon) mutableLiveData3.getValue();
                    } else {
                        icon = null;
                    }
                }
                if ((j2 & j6) != j3) {
                    if (cVar2 != null) {
                        mutableLiveData2 = cVar2.x;
                    } else {
                        mutableLiveData2 = null;
                    }
                    j4 = 200;
                    O(4, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        str4 = (String) mutableLiveData2.getValue();
                    }
                    if ((j2 & j5) != j3) {
                        if (cVar2 != null) {
                            mutableLiveData = cVar2.q;
                        } else {
                            mutableLiveData = null;
                        }
                        O(5, mutableLiveData);
                        if (mutableLiveData != null) {
                            str5 = (String) mutableLiveData.getValue();
                        }
                    }
                    str = str5;
                } else {
                    j4 = 200;
                }
                str4 = null;
                if ((j2 & j5) != j3) {
                    if (cVar2 != null) {
                        mutableLiveData = cVar2.q;
                    } else {
                        mutableLiveData = null;
                    }
                    O(5, mutableLiveData);
                    if (mutableLiveData != null) {
                        str5 = (String) mutableLiveData.getValue();
                    }
                }
                str = str5;
            } else {
                j6 = 208;
            }
            cVar = null;
            if ((j2 & 200) == j3) {
                icon = null;
            } else {
                if (cVar2 != null) {
                    mutableLiveData3 = cVar2.v;
                } else {
                    mutableLiveData3 = null;
                }
                O(3, mutableLiveData3);
                if (mutableLiveData3 != null) {
                    icon = (Icon) mutableLiveData3.getValue();
                } else {
                    icon = null;
                }
            }
            if ((j2 & j6) != j3) {
                if (cVar2 != null) {
                    mutableLiveData2 = cVar2.x;
                } else {
                    mutableLiveData2 = null;
                }
                j4 = 200;
                O(4, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    str4 = (String) mutableLiveData2.getValue();
                }
                if ((j2 & j5) != j3) {
                    if (cVar2 != null) {
                        mutableLiveData = cVar2.q;
                    } else {
                        mutableLiveData = null;
                    }
                    O(5, mutableLiveData);
                    if (mutableLiveData != null) {
                        str5 = (String) mutableLiveData.getValue();
                    }
                }
                str = str5;
            } else {
                j4 = 200;
            }
            str4 = null;
            if ((j2 & j5) != j3) {
                if (cVar2 != null) {
                    mutableLiveData = cVar2.q;
                } else {
                    mutableLiveData = null;
                }
                O(5, mutableLiveData);
                if (mutableLiveData != null) {
                    str5 = (String) mutableLiveData.getValue();
                }
            }
            str = str5;
        } else {
            j3 = 0;
            j4 = 200;
            j5 = 224;
            j6 = 208;
            str = null;
            str2 = null;
            str3 = null;
            bVar = null;
            bVar2 = null;
            cVar = null;
            icon = null;
            str4 = null;
        }
        if ((j2 & j6) != j3) {
            com.bumptech.glide.d.y0(this.w, str4);
        }
        if ((j2 & j4) != j3) {
            in.swiggy.android.mvvm.bindingadapters.d.d(this.x, icon);
        }
        if ((j2 & 194) != j3) {
            com.bumptech.glide.d.y0(this.y, str3);
        }
        if ((j2 & 192) != j3) {
            com.facebook.appevents.c.o0(this.z, bVar2);
            com.facebook.appevents.c.o0(this.A, bVar);
        }
        if ((j2 & 196) != j3) {
            this.A.setDataModel(cVar);
        }
        if ((128 & j2) != j3) {
            FullWidthButton fullWidthButton = this.A;
            com.facebook.appevents.c.W(fullWidthButton, fullWidthButton.getResources().getString(in.swiggy.android.nux_kit.c.action_verify_otp), null, null, null, null);
        }
        if ((j2 & j5) != j3) {
            com.bumptech.glide.d.y0(this.B, str);
        }
        if ((j2 & 193) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.C, str2);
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
            this.F = 128L;
        }
        C();
    }
}
