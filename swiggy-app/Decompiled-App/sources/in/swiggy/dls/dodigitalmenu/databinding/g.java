package in.swiggy.dls.dodigitalmenu.databinding;

import android.text.Editable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyEditText;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends z {
    public static final SparseIntArray G;
    public final AppCompatImageView A;
    public final AppCompatImageView B;
    public final AppCompatImageView C;
    public in.swiggy.android.dodigitalmenu.viewmodel.r D;
    public final f E;
    public long F;
    public final MaterialCardView w;
    public final DlsTextView x;
    public final SwiggyEditText y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.layout_search_query, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, null, G);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        SwiggyEditText swiggyEditText = (SwiggyEditText) objArrX[3];
        RecyclerView recyclerView = (RecyclerView) objArrX[6];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[4];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[5];
        this.w = materialCardView;
        this.x = dlsTextView;
        this.y = swiggyEditText;
        this.z = recyclerView;
        this.A = appCompatImageView;
        this.B = appCompatImageView2;
        this.C = appCompatImageView3;
        this.E = new f(this);
        this.F = -1L;
        constraintLayout.setTag(null);
        materialCardView.setTag(null);
        dlsTextView.setTag(null);
        swiggyEditText.setTag(null);
        recyclerView.setTag(null);
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        appCompatImageView3.setTag(null);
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
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.F |= 128;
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
        Z((in.swiggy.android.dodigitalmenu.viewmodel.r) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dodigitalmenu.viewmodel.r rVar) {
        this.D = rVar;
        synchronized (this) {
            this.F |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0129  */
    /* JADX WARN: Code duplicated, block: B:102:0x0130  */
    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:87:0x0104  */
    /* JADX WARN: Code duplicated, block: B:90:0x010c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0113  */
    /* JADX WARN: Code duplicated, block: B:95:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x011e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0122  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        int i2;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        in.swiggy.android.dodigitalmenu.viewmodel.p pVar;
        in.swiggy.android.dodigitalmenu.viewmodel.p pVar2;
        in.swiggy.android.listingkit.c cVar;
        HashMap map;
        String str2;
        String str3;
        boolean z5;
        ObservableArrayList observableArrayList;
        int i4;
        boolean z6;
        boolean z7;
        ObservableInt observableInt;
        ObservableField observableField;
        boolean zIsEmpty;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.dodigitalmenu.viewmodel.r rVar = this.D;
        if ((1023 & j2) != 0) {
            if ((j2 & 769) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt2 = rVar != null ? rVar.t : null;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 768) == 0 || rVar == null) {
                j4 = 896;
                j5 = 832;
                pVar = null;
                pVar2 = null;
                cVar = null;
                map = null;
            } else {
                j4 = 896;
                pVar = rVar.y;
                pVar2 = rVar.x;
                j5 = 832;
                cVar = rVar.f46484j;
                map = rVar.f46485k;
            }
            j6 = 800;
            if ((j2 & 770) != 0) {
                ObservableField observableField2 = rVar != null ? rVar.f46486l : null;
                R(1, observableField2);
                str3 = observableField2 != null ? (String) observableField2.e() : null;
                int length = str3 != null ? str3.length() : 0;
                z7 = length == 0;
                z6 = length > 0;
            } else {
                z6 = false;
                z7 = false;
                str3 = null;
            }
            if ((j2 & 772) != 0) {
                ObservableField observableField3 = rVar != null ? rVar.o : null;
                j7 = 784;
                R(2, observableField3);
                str2 = observableField3 != null ? (String) observableField3.e() : null;
                if ((j2 & 776) == 0) {
                    z5 = false;
                } else {
                    if (rVar != null) {
                        observableBoolean2 = rVar.p;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z5 = observableBoolean2.b;
                    } else {
                        z5 = false;
                    }
                }
                if ((j2 & j7) == 0) {
                    z2 = false;
                } else {
                    if (rVar != null) {
                        observableBoolean = rVar.n;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                }
                if ((j2 & 800) != 0) {
                    if (rVar != null) {
                        observableArrayList = rVar.f46487m;
                    } else {
                        observableArrayList = null;
                    }
                    T(5, observableArrayList);
                    if (observableArrayList != null) {
                        zIsEmpty = observableArrayList.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z3 = !zIsEmpty;
                } else {
                    z3 = false;
                    observableArrayList = null;
                }
                if ((j2 & j5) != 0) {
                    if (rVar != null) {
                        observableField = rVar.r;
                    } else {
                        observableField = null;
                    }
                    j3 = j2;
                    R(6, observableField);
                    str = observableField != null ? (String) observableField.e() : null;
                    if ((j3 & j4) == 0) {
                        z = z6;
                        z4 = z7;
                        i2 = 0;
                    } else {
                        if (rVar != null) {
                            observableInt = rVar.q;
                        } else {
                            observableInt = null;
                        }
                        R(7, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            z = z6;
                            z4 = z7;
                        } else {
                            z = z6;
                            z4 = z7;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j4) == 0) {
                    z = z6;
                    z4 = z7;
                    i2 = 0;
                } else {
                    if (rVar != null) {
                        observableInt = rVar.q;
                    } else {
                        observableInt = null;
                    }
                    R(7, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        z = z6;
                        z4 = z7;
                    } else {
                        z = z6;
                        z4 = z7;
                        i2 = 0;
                    }
                }
            } else {
                j7 = 784;
            }
            if ((j2 & 776) == 0) {
                z5 = false;
            } else {
                if (rVar != null) {
                    observableBoolean2 = rVar.p;
                } else {
                    observableBoolean2 = null;
                }
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z5 = observableBoolean2.b;
                } else {
                    z5 = false;
                }
            }
            if ((j2 & j7) == 0) {
                z2 = false;
            } else {
                if (rVar != null) {
                    observableBoolean = rVar.n;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 800) != 0) {
                if (rVar != null) {
                    observableArrayList = rVar.f46487m;
                } else {
                    observableArrayList = null;
                }
                T(5, observableArrayList);
                if (observableArrayList != null) {
                    zIsEmpty = observableArrayList.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z3 = !zIsEmpty;
            } else {
                z3 = false;
                observableArrayList = null;
            }
            if ((j2 & j5) != 0) {
                if (rVar != null) {
                    observableField = rVar.r;
                } else {
                    observableField = null;
                }
                j3 = j2;
                R(6, observableField);
                if (observableField != null) {
                }
                if ((j3 & j4) == 0) {
                    z = z6;
                    z4 = z7;
                    i2 = 0;
                } else {
                    if (rVar != null) {
                        observableInt = rVar.q;
                    } else {
                        observableInt = null;
                    }
                    R(7, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        z = z6;
                        z4 = z7;
                    } else {
                        z = z6;
                        z4 = z7;
                        i2 = 0;
                    }
                }
            } else {
                j3 = j2;
            }
            if ((j3 & j4) == 0) {
                z = z6;
                z4 = z7;
                i2 = 0;
            } else {
                if (rVar != null) {
                    observableInt = rVar.q;
                } else {
                    observableInt = null;
                }
                R(7, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    z = z6;
                    z4 = z7;
                } else {
                    z = z6;
                    z4 = z7;
                    i2 = 0;
                }
            }
        } else {
            j3 = j2;
            j4 = 896;
            j5 = 832;
            j6 = 800;
            j7 = 784;
            i2 = 0;
            str = null;
            z = false;
            z2 = false;
            z3 = false;
            i3 = 0;
            z4 = false;
            pVar = null;
            pVar2 = null;
            cVar = null;
            map = null;
            str2 = null;
            str3 = null;
            z5 = false;
            observableArrayList = null;
        }
        long j8 = j3 & 512;
        int i5 = j8 != 0 ? in.swiggy.android.dls.f.textAppearanceBody2Regular : 0;
        if ((j3 & j4) != 0) {
            in.swiggy.android.swiggylynx.utils.f.M(this.w, i2);
        }
        if ((j3 & 772) != 0) {
            com.bumptech.glide.d.y0(this.x, str2);
        }
        if ((j3 & 776) != 0) {
            com.facebook.appevents.c.z0(this.x, z5);
        }
        if ((j3 & j5) != 0) {
            this.y.setHint(str);
        }
        if ((j3 & 770) != 0) {
            com.bumptech.glide.d.y0(this.y, str3);
            com.facebook.appevents.c.z0(this.B, z);
            com.facebook.appevents.c.z0(this.C, z4);
        }
        if (j8 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.y, i5);
            com.bumptech.glide.d.z0(this.y, null, this.E);
            RecyclerView recyclerView = this.z;
            WeakHashMap weakHashMap = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
            recyclerView.getClass();
            recyclerView.setOnTouchListener(new in.swiggy.android.a(7));
            i4 = 0;
            com.facebook.appevents.c.n0(this.z, false);
            AppCompatImageView appCompatImageView = this.A;
            com.facebook.appevents.c.W(appCompatImageView, appCompatImageView.getResources().getString(in.swiggy.dls.dodigitalmenu.f.action_go_to_search_content_description), this.A.getResources().getString(in.swiggy.android.dish.j.accessibility_role_button), null, null, null);
            AppCompatImageView appCompatImageView2 = this.B;
            com.facebook.appevents.c.W(appCompatImageView2, appCompatImageView2.getResources().getString(in.swiggy.dls.dodigitalmenu.f.action_clear_edit_box), this.B.getResources().getString(in.swiggy.android.dish.j.accessibility_role_button), null, null, null);
        } else {
            i4 = 0;
        }
        if ((j3 & j7) != 0) {
            SwiggyEditText swiggyEditText = this.y;
            WeakHashMap weakHashMap2 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
            swiggyEditText.getClass();
            if (z2) {
                Editable text = swiggyEditText.getText();
                swiggyEditText.setSelection(text != null ? text.length() : i4);
            }
        }
        if ((j3 & 768) != 0) {
            kotlin.jvm.internal.m.a0(this.z, cVar);
            in.swiggy.android.mvvm.bindingadapters.b.t0(this.z, map);
            AppCompatImageView appCompatImageView3 = this.A;
            Haptic haptic = Haptic.Weak;
            androidx.transition.h.S(appCompatImageView3, haptic, pVar);
            androidx.transition.h.S(this.B, haptic, pVar2);
        }
        if ((j3 & j6) != 0) {
            com.facebook.appevents.c.z0(this.z, z3);
            kotlin.jvm.internal.m.b0(this.z, observableArrayList);
        }
        if ((j3 & 769) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.G0(this.z, i3);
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
