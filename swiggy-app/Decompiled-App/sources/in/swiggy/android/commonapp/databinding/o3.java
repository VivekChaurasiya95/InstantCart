package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.DLSLottieAnimationView;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: loaded from: classes4.dex */
public final class o3 extends androidx.databinding.z implements in.swiggy.android.commonapp.generated.callback.a {
    public static final /* synthetic */ int B = 0;
    public long A;
    public final DLSLottieAnimationView w;
    public final LinearLayoutCompat x;
    public in.swiggy.android.feature.dbbpopup.view.viewmodel.j y;
    public final com.example.widget_inline_filters.databinding.b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[1];
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[0];
        this.w = dLSLottieAnimationView;
        this.x = linearLayoutCompat;
        this.A = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        K(view);
        this.z = new com.example.widget_inline_filters.databinding.b(this, 21);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.dbbpopup.view.viewmodel.j) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.dbbpopup.view.viewmodel.j jVar) {
        this.y = jVar;
        synchronized (this) {
            this.A |= 32;
        }
        c(225);
        C();
    }

    @Override // in.swiggy.android.commonapp.generated.callback.a
    public final Unit a() {
        in.swiggy.android.feature.dbbpopup.view.viewmodel.j jVar = this.y;
        if (jVar == null) {
            return null;
        }
        jVar.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d8  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        androidx.camera.view.n nVar;
        Map map;
        Map map2;
        Map map3;
        String str;
        ColorDrawable colorDrawable;
        String str2;
        int i2;
        boolean z;
        ColorDrawable colorDrawable2;
        String str3;
        String str4;
        ObservableBoolean observableBoolean;
        boolean z2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.feature.dbbpopup.view.viewmodel.j jVar = this.y;
        if ((127 & j2) != 0) {
            if ((j2 & 97) == 0) {
                map = null;
            } else {
                ObservableField observableField2 = jVar != null ? jVar.w.f75925k : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    map = (Map) observableField2.e();
                } else {
                    map = null;
                }
            }
            if ((j2 & 112) != 0) {
                if (jVar != null) {
                    colorDrawable2 = jVar.A;
                    j4 = 96;
                    observableField = jVar.y;
                    str4 = jVar.x;
                } else {
                    j4 = 96;
                    colorDrawable2 = null;
                    observableField = null;
                    str4 = null;
                }
                j5 = 104;
                R(4, observableField);
                str3 = observableField != null ? (String) observableField.e() : null;
            } else {
                j4 = 96;
                j5 = 104;
                colorDrawable2 = null;
                str3 = null;
                str4 = null;
            }
            if ((j2 & 98) == 0) {
                map2 = null;
            } else {
                ObservableField observableField3 = jVar != null ? jVar.w.f75924j : null;
                R(1, observableField3);
                if (observableField3 != null) {
                    map2 = (Map) observableField3.e();
                } else {
                    map2 = null;
                }
            }
            if ((j2 & 100) != 0) {
                ObservableField observableField4 = jVar != null ? jVar.w.f75923i : null;
                j3 = 100;
                R(2, observableField4);
                if (observableField4 != null) {
                    map3 = (Map) observableField4.e();
                }
                if ((j2 & j5) != 0) {
                    if (jVar != null) {
                        observableBoolean = jVar.z;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                    z = !z2;
                } else {
                    z = false;
                }
                if ((j2 & j4) != 0 || jVar == null) {
                    colorDrawable = colorDrawable2;
                    nVar = null;
                    str = str3;
                    str2 = str4;
                    i2 = 0;
                } else {
                    int i3 = jVar.B;
                    nVar = jVar.C;
                    colorDrawable = colorDrawable2;
                    str = str3;
                    str2 = str4;
                    i2 = i3;
                }
            } else {
                j3 = 100;
            }
            map3 = null;
            if ((j2 & j5) != 0) {
                if (jVar != null) {
                    observableBoolean = jVar.z;
                } else {
                    observableBoolean = null;
                }
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
                z = !z2;
            } else {
                z = false;
            }
            if ((j2 & j4) != 0) {
                colorDrawable = colorDrawable2;
                nVar = null;
                str = str3;
                str2 = str4;
                i2 = 0;
            } else {
                colorDrawable = colorDrawable2;
                nVar = null;
                str = str3;
                str2 = str4;
                i2 = 0;
            }
        } else {
            j3 = 100;
            j4 = 96;
            j5 = 104;
            nVar = null;
            map = null;
            map2 = null;
            map3 = null;
            str = null;
            colorDrawable = null;
            str2 = null;
            i2 = 0;
            z = false;
        }
        if ((j2 & j4) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.w, i2);
            DLSLottieAnimationView dLSLottieAnimationView = this.w;
            dLSLottieAnimationView.getClass();
            nVar.getClass();
            dLSLottieAnimationView.k();
            dLSLottieAnimationView.c(nVar);
        }
        if ((j2 & j5) != 0) {
            this.w.setIsInForeground(z);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.x(this.w, map3);
        }
        if ((j2 & 97) != 0) {
            com.payu.otpparser.d.b0(this.w, map);
        }
        if ((j2 & 112) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.w, str, 0, 0, colorDrawable, str2, null, null, null, null, null, null);
        }
        if ((j2 & 98) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.s(this.w, map2, null, null);
        }
        if ((j2 & 64) != 0) {
            com.facebook.appevents.c.o0(this.x, this.z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 64L;
        }
        C();
    }
}
