package in.swiggy.android.imshoppinglist.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.facebook.appevents.iap.t;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.commonsui.view.SwiggyTextInputLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyEditText;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends e {
    public static final SparseIntArray F;
    public final f D;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.name_label, 6);
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.submit_button, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 8, null, F);
        SwiggyEditText swiggyEditText = (SwiggyEditText) objArrX[3];
        SwiggyTextInputLayout swiggyTextInputLayout = (SwiggyTextInputLayout) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[1];
        super(gVar, view, swiggyEditText, swiggyTextInputLayout, dlsTextView, swiggyCommonRecyclerView, (SwiggyCommonRecyclerView) objArrX[5], (ComposeView) objArrX[7]);
        this.D = new f(this, 0);
        this.E = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        ((LinearLayout) objArrX[0]).setTag(null);
        this.A.setTag(null);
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
                this.E |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 16;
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
            this.E |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.imshoppinglist.shoppingListV2.popup.j) obj;
        synchronized (this) {
            this.E |= 64;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00db  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:89:0x0107  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        long j3;
        long j4;
        String str;
        ObservableArrayList observableArrayList;
        String str2;
        ObservableArrayList observableArrayList2;
        Drawable drawableQ;
        HashMap map;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        long j5;
        ObservableBoolean observableBoolean;
        int i3;
        long j6;
        ObservableField observableField;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.j jVar = this.C;
        long j7 = 128;
        int i4 = (j2 & 128) != 0 ? in.swiggy.android.dls.f.textAppearanceBody1Regular : 0;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                str2 = null;
            } else {
                ObservableField observableField2 = jVar != null ? jVar.s : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 194) != 0) {
                observableArrayList = jVar != null ? jVar.t : null;
                T(1, observableArrayList);
                z = !(observableArrayList != null ? observableArrayList.isEmpty() : false);
            } else {
                observableArrayList = null;
                z = false;
            }
            i2 = 1;
            j3 = 192;
            if ((j2 & 196) != 0) {
                observableArrayList2 = jVar != null ? jVar.r : null;
                T(2, observableArrayList2);
                if ((observableArrayList2 != null ? observableArrayList2.size() : 0) > 4) {
                    z5 = true;
                }
                j4 = 224;
                if ((j2 & 200) == 0) {
                    z3 = false;
                } else {
                    if (jVar != null) {
                        observableBoolean2 = jVar.y;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z3 = observableBoolean2.b;
                    } else {
                        z3 = false;
                    }
                }
                if ((j2 & 208) == 0) {
                    str = null;
                } else {
                    if (jVar != null) {
                        observableField = jVar.x;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                    } else {
                        str = null;
                    }
                }
                j5 = j2 & 224;
                if (j5 != 0) {
                    if (jVar != null) {
                        observableBoolean = jVar.w;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                    if (j5 != 0) {
                        if (z2) {
                            j6 = 512;
                        } else {
                            j6 = 256;
                        }
                        j2 |= j6;
                    }
                    Context context = this.w.getContext();
                    if (z2) {
                        i3 = in.swiggy.android.imshoppinglist.c.cursor_color_error;
                    } else {
                        i3 = in.swiggy.android.imshoppinglist.c.cursor_color_primary;
                    }
                    drawableQ = com.bumptech.glide.e.q(context, i3);
                } else {
                    drawableQ = null;
                    z2 = false;
                }
                if ((j2 & 192) != 0 || jVar == null) {
                    map = null;
                } else {
                    map = (HashMap) jVar.f53176m.getF87262a();
                }
                z4 = z5;
            } else {
                observableArrayList2 = null;
            }
            z5 = false;
            j4 = 224;
            if ((j2 & 200) == 0) {
                z3 = false;
            } else {
                if (jVar != null) {
                    observableBoolean2 = jVar.y;
                } else {
                    observableBoolean2 = null;
                }
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & 208) == 0) {
                str = null;
            } else {
                if (jVar != null) {
                    observableField = jVar.x;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            j5 = j2 & 224;
            if (j5 != 0) {
                if (jVar != null) {
                    observableBoolean = jVar.w;
                } else {
                    observableBoolean = null;
                }
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
                if (j5 != 0) {
                    if (z2) {
                        j6 = 512;
                    } else {
                        j6 = 256;
                    }
                    j2 |= j6;
                }
                Context context2 = this.w.getContext();
                if (z2) {
                    i3 = in.swiggy.android.imshoppinglist.c.cursor_color_error;
                } else {
                    i3 = in.swiggy.android.imshoppinglist.c.cursor_color_primary;
                }
                drawableQ = com.bumptech.glide.e.q(context2, i3);
            } else {
                drawableQ = null;
                z2 = false;
            }
            if ((j2 & 192) != 0) {
                map = null;
            } else {
                map = null;
            }
            z4 = z5;
        } else {
            i2 = 1;
            j7 = 128;
            j3 = 192;
            j4 = 224;
            str = null;
            observableArrayList = null;
            str2 = null;
            observableArrayList2 = null;
            drawableQ = null;
            map = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if ((j2 & j4) != 0) {
            if (z.p >= 29) {
                this.w.setTextCursorDrawable(drawableQ);
            }
            in.swiggy.android.discovery.b.Q(this.x, z2, " ");
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if ((j2 & j7) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.w, i4);
            com.bumptech.glide.d.z0(this.w, null, this.D);
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.z, false);
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.A, false);
        }
        if ((j2 & 193) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if ((j2 & 200) != 0) {
            in.swiggy.android.discovery.b.I(this.w, z3);
        }
        if ((j2 & 208) != 0) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j2 & 196) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, observableArrayList2);
            in.swiggy.android.mvvm.bindingadapters.b.L0(this.z, t.E(), 1, false, z4, null, null, false, null, null);
            in.swiggy.android.widget.rxcards.viewmodels.rig.h.F(this.z, Boolean.valueOf(z4), Integer.valueOf(i2), null);
        }
        if ((j2 & 194) != 0) {
            com.facebook.appevents.c.z0(this.A, z);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.A, observableArrayList);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.A, map, false, false, null, null, 0, 0, null, false, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 128L;
        }
        C();
    }
}
