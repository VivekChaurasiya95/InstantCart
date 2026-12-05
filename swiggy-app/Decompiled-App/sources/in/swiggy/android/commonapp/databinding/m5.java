package in.swiggy.android.commonapp.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class m5 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.mvvm.viewmodels.w A;
    public long B;
    public final FullWidthButton w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final FullWidthButton z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.header_text_view, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.info_text_view_2, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.item_image, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, C);
        FullWidthButton fullWidthButton = (FullWidthButton) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        FullWidthButton fullWidthButton2 = (FullWidthButton) objArrX[3];
        this.w = fullWidthButton;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = fullWidthButton2;
        this.B = -1L;
        fullWidthButton.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
        fullWidthButton2.setTag(null);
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
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.mvvm.viewmodels.w) obj;
        synchronized (this) {
            this.B |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x008f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:47:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        String str;
        int i2;
        in.swiggy.android.mvvm.viewmodels.v vVar;
        in.swiggy.android.dls.button.c cVar;
        in.swiggy.android.mvvm.viewmodels.v vVar2;
        in.swiggy.android.dls.button.c cVar2;
        in.swiggy.android.mvvm.viewmodels.v vVar3;
        long j6;
        in.swiggy.android.dls.button.c cVar3;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        ObservableBoolean observableBoolean;
        boolean z;
        int i3;
        long j7;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.w wVar = this.A;
        long j8 = 63 & j2;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            j4 = 56;
            if ((j2 & 48) == 0 || wVar == null) {
                vVar3 = null;
                vVar2 = null;
            } else {
                vVar3 = new in.swiggy.android.mvvm.viewmodels.v(wVar, 3);
                vVar2 = new in.swiggy.android.mvvm.viewmodels.v(wVar, 2);
            }
            if ((j2 & 49) != 0) {
                j5 = 52;
                MutableLiveData mutableLiveData3 = wVar != null ? (MutableLiveData) wVar.f58235i.getF87262a() : null;
                O(0, mutableLiveData3);
                cVar2 = mutableLiveData3 != null ? (in.swiggy.android.dls.button.c) mutableLiveData3.getValue() : null;
                j6 = j2 & 50;
                if (j6 != 0) {
                    if (wVar != null) {
                        observableBoolean = wVar.f58236j;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = 50;
                    R(1, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                    if (j6 != 0) {
                        if (z) {
                            j7 = 640;
                        } else {
                            j7 = 320;
                        }
                        j2 |= j7;
                    }
                    Resources resources = this.z.getResources();
                    if (z) {
                        i3 = in.swiggy.android.commonsui.ui.g.dimen_14dp;
                    } else {
                        i3 = in.swiggy.android.commonsui.ui.g.dimen_36dp;
                    }
                    dimension = resources.getDimension(i3);
                    if (z) {
                        i2 = 8;
                    }
                    if ((j2 & j5) == 0) {
                        cVar3 = null;
                    } else {
                        if (wVar != null) {
                            mutableLiveData2 = (MutableLiveData) wVar.f58234h.getF87262a();
                        } else {
                            mutableLiveData2 = null;
                        }
                        O(2, mutableLiveData2);
                        if (mutableLiveData2 != null) {
                            cVar3 = (in.swiggy.android.dls.button.c) mutableLiveData2.getValue();
                        } else {
                            cVar3 = null;
                        }
                    }
                    if ((j2 & 56) == 0) {
                        in.swiggy.android.mvvm.viewmodels.v vVar4 = vVar3;
                        cVar = cVar3;
                        vVar = vVar4;
                        f2 = dimension;
                        str = null;
                    } else {
                        if (wVar != null) {
                            mutableLiveData = wVar.f58233g;
                        } else {
                            mutableLiveData = null;
                        }
                        O(3, mutableLiveData);
                        if (mutableLiveData != null) {
                            str = (String) mutableLiveData.getValue();
                            in.swiggy.android.mvvm.viewmodels.v vVar5 = vVar3;
                            cVar = cVar3;
                            vVar = vVar5;
                            f2 = dimension;
                        } else {
                            in.swiggy.android.mvvm.viewmodels.v vVar6 = vVar3;
                            cVar = cVar3;
                            vVar = vVar6;
                            f2 = dimension;
                            str = null;
                        }
                    }
                } else {
                    j3 = 50;
                }
                i2 = 0;
                if ((j2 & j5) == 0) {
                    cVar3 = null;
                } else {
                    if (wVar != null) {
                        mutableLiveData2 = (MutableLiveData) wVar.f58234h.getF87262a();
                    } else {
                        mutableLiveData2 = null;
                    }
                    O(2, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        cVar3 = (in.swiggy.android.dls.button.c) mutableLiveData2.getValue();
                    } else {
                        cVar3 = null;
                    }
                }
                if ((j2 & 56) == 0) {
                    in.swiggy.android.mvvm.viewmodels.v vVar7 = vVar3;
                    cVar = cVar3;
                    vVar = vVar7;
                    f2 = dimension;
                    str = null;
                } else {
                    if (wVar != null) {
                        mutableLiveData = wVar.f58233g;
                    } else {
                        mutableLiveData = null;
                    }
                    O(3, mutableLiveData);
                    if (mutableLiveData != null) {
                        str = (String) mutableLiveData.getValue();
                        in.swiggy.android.mvvm.viewmodels.v vVar8 = vVar3;
                        cVar = cVar3;
                        vVar = vVar8;
                        f2 = dimension;
                    } else {
                        in.swiggy.android.mvvm.viewmodels.v vVar9 = vVar3;
                        cVar = cVar3;
                        vVar = vVar9;
                        f2 = dimension;
                        str = null;
                    }
                }
            } else {
                j5 = 52;
            }
            j6 = j2 & 50;
            if (j6 != 0) {
                if (wVar != null) {
                    observableBoolean = wVar.f58236j;
                } else {
                    observableBoolean = null;
                }
                j3 = 50;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
                if (j6 != 0) {
                    if (z) {
                        j7 = 640;
                    } else {
                        j7 = 320;
                    }
                    j2 |= j7;
                }
                Resources resources2 = this.z.getResources();
                if (z) {
                    i3 = in.swiggy.android.commonsui.ui.g.dimen_14dp;
                } else {
                    i3 = in.swiggy.android.commonsui.ui.g.dimen_36dp;
                }
                dimension = resources2.getDimension(i3);
                if (z) {
                    i2 = 8;
                }
                if ((j2 & j5) == 0) {
                    cVar3 = null;
                } else {
                    if (wVar != null) {
                        mutableLiveData2 = (MutableLiveData) wVar.f58234h.getF87262a();
                    } else {
                        mutableLiveData2 = null;
                    }
                    O(2, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        cVar3 = (in.swiggy.android.dls.button.c) mutableLiveData2.getValue();
                    } else {
                        cVar3 = null;
                    }
                }
                if ((j2 & 56) == 0) {
                    in.swiggy.android.mvvm.viewmodels.v vVar10 = vVar3;
                    cVar = cVar3;
                    vVar = vVar10;
                    f2 = dimension;
                    str = null;
                } else {
                    if (wVar != null) {
                        mutableLiveData = wVar.f58233g;
                    } else {
                        mutableLiveData = null;
                    }
                    O(3, mutableLiveData);
                    if (mutableLiveData != null) {
                        str = (String) mutableLiveData.getValue();
                        in.swiggy.android.mvvm.viewmodels.v vVar11 = vVar3;
                        cVar = cVar3;
                        vVar = vVar11;
                        f2 = dimension;
                    } else {
                        in.swiggy.android.mvvm.viewmodels.v vVar12 = vVar3;
                        cVar = cVar3;
                        vVar = vVar12;
                        f2 = dimension;
                        str = null;
                    }
                }
            } else {
                j3 = 50;
            }
            i2 = 0;
            if ((j2 & j5) == 0) {
                cVar3 = null;
            } else {
                if (wVar != null) {
                    mutableLiveData2 = (MutableLiveData) wVar.f58234h.getF87262a();
                } else {
                    mutableLiveData2 = null;
                }
                O(2, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    cVar3 = (in.swiggy.android.dls.button.c) mutableLiveData2.getValue();
                } else {
                    cVar3 = null;
                }
            }
            if ((j2 & 56) == 0) {
                in.swiggy.android.mvvm.viewmodels.v vVar13 = vVar3;
                cVar = cVar3;
                vVar = vVar13;
                f2 = dimension;
                str = null;
            } else {
                if (wVar != null) {
                    mutableLiveData = wVar.f58233g;
                } else {
                    mutableLiveData = null;
                }
                O(3, mutableLiveData);
                if (mutableLiveData != null) {
                    str = (String) mutableLiveData.getValue();
                    in.swiggy.android.mvvm.viewmodels.v vVar14 = vVar3;
                    cVar = cVar3;
                    vVar = vVar14;
                    f2 = dimension;
                } else {
                    in.swiggy.android.mvvm.viewmodels.v vVar15 = vVar3;
                    cVar = cVar3;
                    vVar = vVar15;
                    f2 = dimension;
                    str = null;
                }
            }
        } else {
            j3 = 50;
            j4 = 56;
            j5 = 52;
            f2 = 0.0f;
            str = null;
            i2 = 0;
            vVar = null;
            cVar = null;
            vVar2 = null;
            cVar2 = null;
        }
        if ((j2 & 48) != 0) {
            com.facebook.appevents.c.o0(this.w, vVar);
            com.facebook.appevents.c.o0(this.z, vVar2);
        }
        if ((j2 & 49) != 0) {
            this.w.setDataModel(cVar2);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d(this.y, i2);
            kotlin.jvm.internal.m.j0(this.z, f2);
        }
        if ((j2 & j5) != 0) {
            this.z.setDataModel(cVar);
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
            this.B = 32L;
        }
        C();
    }
}
