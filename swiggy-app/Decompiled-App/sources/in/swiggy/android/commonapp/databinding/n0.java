package in.swiggy.android.commonapp.databinding;

import android.text.InputFilter;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyEditText;
import in.swiggy.android.view.SwiggyImageView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class n0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z H;
    public static final SparseIntArray I;
    public final g5 A;
    public final NormalButton B;
    public final DlsTextView C;
    public in.swiggy.android.mvvm.viewmodels.address.g D;
    public d E;
    public final com.google.android.exoplayer2.text.pgs.c F;
    public long G;
    public final View w;
    public final DlsTextView x;
    public final SwiggyEditText y;
    public final SwiggyImageView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        H = zVar;
        zVar.Q(0, new String[]{"layout_voice_directions_to_reach"}, new int[]{7}, new int[]{in.swiggy.android.commonapp.i.layout_voice_directions_to_reach});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.header_text_view, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(androidx.databinding.g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, H, I);
        View view2 = (View) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        SwiggyEditText swiggyEditText = (SwiggyEditText) objArrX[4];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[2];
        g5 g5Var = (g5) objArrX[7];
        NormalButton normalButton = (NormalButton) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = view2;
        this.x = dlsTextView;
        this.y = swiggyEditText;
        this.z = swiggyImageView;
        this.A = g5Var;
        this.B = normalButton;
        this.C = dlsTextView2;
        this.F = new com.google.android.exoplayer2.text.pgs.c(this, 20);
        this.G = -1L;
        view2.setTag(null);
        dlsTextView.setTag(null);
        swiggyEditText.setTag(null);
        swiggyImageView.setTag(null);
        if (g5Var != null) {
            g5Var.f10148k = this;
        }
        normalButton.setTag(null);
        constraintLayout.setTag(null);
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
                    this.G |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 256;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.D = (in.swiggy.android.mvvm.viewmodels.address.g) obj;
        synchronized (this) {
            this.G |= 512;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0161  */
    /* JADX WARN: Code duplicated, block: B:105:0x016a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0171  */
    /* JADX WARN: Code duplicated, block: B:108:0x0179  */
    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0126  */
    /* JADX WARN: Code duplicated, block: B:81:0x0129  */
    /* JADX WARN: Code duplicated, block: B:84:0x0130  */
    /* JADX WARN: Code duplicated, block: B:85:0x0133  */
    /* JADX WARN: Code duplicated, block: B:87:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0139  */
    /* JADX WARN: Code duplicated, block: B:90:0x013e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0143  */
    /* JADX WARN: Code duplicated, block: B:94:0x0149  */
    /* JADX WARN: Code duplicated, block: B:96:0x0152  */
    /* JADX WARN: Code duplicated, block: B:99:0x015a A[DONT_INVERT] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r45v0, types: [androidx.databinding.z, in.swiggy.android.commonapp.databinding.n0] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        int iF;
        boolean z;
        ?? r15;
        String str;
        d dVar;
        String str2;
        in.swiggy.android.dls.button.a aVar;
        String str3;
        in.swiggy.android.mvvm.viewmodels.address.d dVar2;
        in.swiggy.android.mvvm.viewmodels.address.d dVar3;
        in.swiggy.android.mvvm.viewmodels.address.k kVarW3;
        in.swiggy.android.mvvm.viewmodels.address.d dVar4;
        long j8;
        long j9;
        ?? r16;
        MutableLiveData mutableLiveData;
        Integer num;
        ObservableBoolean observableBoolean;
        boolean z2;
        float f3;
        long j10;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.address.g gVar = this.D;
        long j11 = 2045 & j2;
        int iF2 = 0;
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j11 != 0) {
            if ((j2 & 1537) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean2 = gVar != null ? gVar.q : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                } else {
                    z = false;
                }
            }
            j4 = 1792;
            if ((j2 & 1540) == 0) {
                str2 = null;
            } else {
                MutableLiveData mutableLiveData2 = gVar != null ? gVar.f58048l : null;
                O(2, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    str2 = (String) mutableLiveData2.getValue();
                } else {
                    str2 = null;
                }
            }
            j5 = 1664;
            if ((j2 & 1536) == 0 || gVar == null) {
                j6 = 1600;
                j7 = 1568;
                dVar = null;
                dVar2 = null;
                dVar3 = null;
                kVarW3 = null;
                dVar4 = null;
            } else {
                dVar2 = new in.swiggy.android.mvvm.viewmodels.address.d(gVar, 2);
                dVar = this.E;
                if (dVar == null) {
                    dVar = new d(1);
                    this.E = dVar;
                }
                dVar.b = gVar;
                j6 = 1600;
                dVar3 = new in.swiggy.android.mvvm.viewmodels.address.d(gVar, 3);
                kVarW3 = gVar.W3();
                j7 = 1568;
                dVar4 = new in.swiggy.android.mvvm.viewmodels.address.d(gVar, 0);
            }
            if ((j2 & 1544) != 0) {
                MutableLiveData mutableLiveData3 = gVar != null ? gVar.f58046j : null;
                O(3, mutableLiveData3);
                str3 = (mutableLiveData3 != null ? (Integer) mutableLiveData3.getValue() : null) + "/200";
            } else {
                str3 = null;
            }
            if ((j2 & 1552) == 0) {
                str = null;
            } else {
                ObservableField observableField = gVar != null ? gVar.f58045i : null;
                R(4, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & j7) != 0) {
                ObservableField observableField2 = gVar != null ? gVar.r : null;
                R(5, observableField2);
                iF2 = androidx.databinding.z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            }
            if ((j2 & j6) != 0) {
                ObservableField observableField3 = gVar != null ? (ObservableField) gVar.I.getF87262a() : null;
                i2 = 1;
                R(6, observableField3);
                aVar = observableField3 != null ? (in.swiggy.android.dls.button.a) observableField3.e() : null;
                j8 = j2 & 1664;
                j9 = j2;
                if (j8 != 0) {
                    if (gVar != null) {
                        observableBoolean = gVar.y;
                    } else {
                        observableBoolean = null;
                    }
                    R(7, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                    if (j8 != 0) {
                        if (z2) {
                            j10 = 4096;
                        } else {
                            j10 = 2048;
                        }
                        j9 |= j10;
                    }
                    if (z2) {
                        f3 = 0.3f;
                    } else {
                        f3 = 1.0f;
                    }
                    f4 = f3;
                    r16 = !z2;
                    j2 = j9;
                } else {
                    r16 = iF2;
                }
                if ((j2 & 1792) != 0) {
                    if (gVar != null) {
                        mutableLiveData = gVar.f58047k;
                    } else {
                        mutableLiveData = null;
                    }
                    j3 = j2;
                    O(8, mutableLiveData);
                    if (mutableLiveData != null) {
                        num = (Integer) mutableLiveData.getValue();
                    } else {
                        num = null;
                    }
                    iF = androidx.databinding.z.F(num);
                    f2 = f4;
                    r15 = r16;
                } else {
                    j3 = j2;
                    f2 = f4;
                    iF = iF2;
                    r15 = r16;
                }
            } else {
                i2 = 1;
            }
            j8 = j2 & 1664;
            j9 = j2;
            if (j8 != 0) {
                if (gVar != null) {
                    observableBoolean = gVar.y;
                } else {
                    observableBoolean = null;
                }
                R(7, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
                if (j8 != 0) {
                    if (z2) {
                        j10 = 4096;
                    } else {
                        j10 = 2048;
                    }
                    j9 |= j10;
                }
                if (z2) {
                    f3 = 0.3f;
                } else {
                    f3 = 1.0f;
                }
                f4 = f3;
                r16 = !z2;
                j2 = j9;
            } else {
                r16 = iF2;
            }
            if ((j2 & 1792) != 0) {
                if (gVar != null) {
                    mutableLiveData = gVar.f58047k;
                } else {
                    mutableLiveData = null;
                }
                j3 = j2;
                O(8, mutableLiveData);
                if (mutableLiveData != null) {
                    num = (Integer) mutableLiveData.getValue();
                } else {
                    num = null;
                }
                iF = androidx.databinding.z.F(num);
                f2 = f4;
                r15 = r16;
            } else {
                j3 = j2;
                f2 = f4;
                iF = iF2;
                r15 = r16;
            }
        } else {
            j3 = j2;
            iF2 = 0;
            i2 = 1;
            j4 = 1792;
            j5 = 1664;
            j6 = 1600;
            j7 = 1568;
            f2 = 0.0f;
            iF = 0;
            iF2 = 0;
            z = false;
            r15 = 0;
            str = null;
            dVar = null;
            str2 = null;
            aVar = null;
            str3 = null;
            dVar2 = null;
            dVar3 = null;
            kVarW3 = null;
            dVar4 = null;
        }
        long j12 = j3 & FileUtils.ONE_KB;
        int i3 = j12 != 0 ? in.swiggy.android.dls.f.textAppearanceBody1Regular : iF2;
        if ((j3 & 1537) != 0) {
            in.swiggy.android.discovery.services.b0.X(this.w, z, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        }
        if ((j3 & 1544) != 0) {
            com.bumptech.glide.d.y0(this.x, str3);
        }
        if (j12 != 0) {
            SwiggyEditText swiggyEditText = this.y;
            InputFilter[] filters = swiggyEditText.getFilters();
            if (filters != null) {
                int i4 = iF2;
                while (true) {
                    if (i4 >= filters.length) {
                        int length = filters.length;
                        InputFilter[] inputFilterArr = new InputFilter[length + 1];
                        int i5 = iF2;
                        System.arraycopy(filters, i5, inputFilterArr, i5, filters.length);
                        inputFilterArr[length] = new InputFilter.LengthFilter(200);
                        filters = inputFilterArr;
                        break;
                    }
                    InputFilter inputFilter = filters[i4];
                    if (inputFilter instanceof InputFilter.LengthFilter) {
                        if (((InputFilter.LengthFilter) inputFilter).getMax() == 200) {
                            break;
                        }
                        filters[i4] = new InputFilter.LengthFilter(200);
                        break;
                    }
                    i4++;
                }
            } else {
                filters = new InputFilter[i2];
                filters[iF2] = new InputFilter.LengthFilter(200);
            }
            swiggyEditText.setFilters(filters);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.y, i3);
            this.B.setButtonType(ButtonType.Primary);
        }
        if ((j3 & 1552) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j3 & 1536) != 0) {
            com.bumptech.glide.d.z0(this.y, dVar, this.F);
            com.facebook.appevents.c.o0(this.z, dVar4);
            this.A.Z(kVarW3);
            com.facebook.appevents.c.o0(this.B, dVar2);
            com.facebook.appevents.c.o0(this.C, dVar3);
        }
        if ((j3 & j7) != 0) {
            kotlin.jvm.internal.m.d(this.z, iF2);
        }
        if ((j3 & j5) != 0) {
            this.B.setAlpha(f2);
            com.facebook.appevents.c.W(this.B, null, null, null, Boolean.valueOf((boolean) r15), null);
        }
        if ((j3 & j6) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.R(this.B, aVar, null);
        }
        if ((j3 & j4) != 0) {
            this.C.setMaxLines(iF);
        }
        if ((j3 & 1540) != 0) {
            com.bumptech.glide.d.y0(this.C, str2);
        }
        this.A.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.A.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = FileUtils.ONE_KB;
        }
        this.A.t();
        C();
    }
}
