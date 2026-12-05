package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.dls.componentkit.transitioningsearchbar.views.TransitioningSearchBar;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class p7 extends androidx.databinding.z {
    public d4 A;
    public d4 B;
    public final com.google.android.material.internal.l C;
    public long D;
    public final TransitioningSearchBar w;
    public in.swiggy.android.searchpagecommons.o x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        TransitioningSearchBar transitioningSearchBar = (TransitioningSearchBar) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = transitioningSearchBar;
        this.C = new com.google.android.material.internal.l(this, 17);
        this.D = -1L;
        transitioningSearchBar.setTag(null);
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 4;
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
            this.D |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (53 == i2) {
            this.y = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.D |= 16;
            }
            c(53);
            C();
            return true;
        }
        if (225 == i2) {
            this.x = (in.swiggy.android.searchpagecommons.o) obj;
            synchronized (this) {
                this.D |= 32;
            }
            c(225);
            C();
            return true;
        }
        if (139 != i2) {
            return false;
        }
        this.z = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.D |= 64;
        }
        c(139);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        String str;
        d4 d4Var;
        d4 d4Var2;
        in.swiggy.android.searchpagecommons.j jVar;
        in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c cVar;
        boolean z2;
        boolean z3;
        d4 d4Var3;
        String str2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        boolean z4 = this.y;
        in.swiggy.android.searchpagecommons.o oVar = this.x;
        boolean z5 = this.z;
        if ((191 & j2) != 0) {
            if ((j2 & 160) == 0 || oVar == null) {
                j4 = 168;
                d4Var3 = null;
                d4Var2 = null;
                jVar = null;
            } else {
                d4Var2 = this.A;
                if (d4Var2 == null) {
                    d4Var2 = new d4(10);
                    this.A = d4Var2;
                }
                d4Var2.b = oVar;
                d4Var3 = this.B;
                if (d4Var3 == null) {
                    j4 = 168;
                    d4Var3 = new d4(9);
                    this.B = d4Var3;
                } else {
                    j4 = 168;
                }
                d4Var3.b = oVar;
                jVar = oVar.G0;
            }
            if ((j2 & 161) == 0) {
                str2 = null;
            } else {
                ObservableField observableField = oVar != null ? oVar.V : null;
                R(0, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            long j5 = j2 & 178;
            if (j5 != 0) {
                ObservableBoolean observableBoolean = oVar != null ? oVar.T : null;
                R(1, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                if (j5 != 0) {
                    j2 |= z ? 512L : 256L;
                }
            } else {
                z = false;
            }
            j3 = 164;
            if ((j2 & 164) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean2 = oVar != null ? oVar.f63861g : null;
                R(2, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & j4) == 0) {
                d4Var = d4Var3;
                str = str2;
                cVar = null;
            } else {
                ObservableField observableField2 = oVar != null ? oVar.K : null;
                R(3, observableField2);
                if (observableField2 != null) {
                    in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c cVar2 = (in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c) observableField2.e();
                    d4Var = d4Var3;
                    str = str2;
                    cVar = cVar2;
                } else {
                    d4Var = d4Var3;
                    str = str2;
                    cVar = null;
                }
            }
        } else {
            j3 = 164;
            j4 = 168;
            z = false;
            str = null;
            d4Var = null;
            d4Var2 = null;
            jVar = null;
            cVar = null;
            z2 = false;
        }
        long j6 = j2 & 192;
        long j7 = j2 & 178;
        if (j7 != 0) {
            if (!z) {
                z4 = false;
            }
            z3 = z4;
        } else {
            z3 = false;
        }
        if ((j2 & 161) != 0) {
            TransitioningSearchBar transitioningSearchBar = this.w;
            transitioningSearchBar.getClass();
            if (!Intrinsics.e(transitioningSearchBar.getText(), str)) {
                if (str == null) {
                    str = "";
                }
                transitioningSearchBar.setText(str);
            }
        }
        if ((j2 & 128) != 0) {
            TransitioningSearchBar transitioningSearchBar2 = this.w;
            com.google.android.material.internal.l lVar = this.C;
            transitioningSearchBar2.getClass();
            transitioningSearchBar2.getEditText().addTextChangedListener(new com.wibmo.threeds2.sdk.ui.l(lVar, 3));
        }
        if (j6 != 0) {
            com.facebook.appevents.c.z0(this.w, z5);
        }
        if ((j2 & 160) != 0) {
            TransitioningSearchBar transitioningSearchBar3 = this.w;
            transitioningSearchBar3.getClass();
            transitioningSearchBar3.getViewBinding().f80702e.setOnTouchListener(new in.swiggy.android.commonsui.bindingadapters.i0(1, jVar));
            androidx.core.view.x0.o(transitioningSearchBar3.getViewBinding().f80702e, new in.swiggy.android.commonsui.bindingadapters.j0(1, jVar));
            TransitioningSearchBar transitioningSearchBar4 = this.w;
            transitioningSearchBar4.getClass();
            transitioningSearchBar4.getEditText().setOnEditorActionListener(new in.swiggy.android.dochatbot.viewmodels.o(d4Var, d4Var2, 1));
        }
        if ((j2 & j4) != 0) {
            this.w.setDataModel(cVar);
        }
        if (j7 != 0) {
            TransitioningSearchBar transitioningSearchBar5 = this.w;
            transitioningSearchBar5.getClass();
            if (z3 && transitioningSearchBar5.a()) {
                transitioningSearchBar5.getEditText().requestFocus();
                InputMethodManager inputMethodManager = (InputMethodManager) transitioningSearchBar5.getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(transitioningSearchBar5.getEditText(), 2);
                }
            } else {
                transitioningSearchBar5.getEditText().clearFocus();
            }
        }
        if ((j2 & j3) != 0) {
            TransitioningSearchBar transitioningSearchBar6 = this.w;
            transitioningSearchBar6.getClass();
            if (z2) {
                transitioningSearchBar6.getViewBinding().f80703f.F(in.swiggy.dls.componentkit.g.bl_visibles);
            }
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 128L;
        }
        C();
    }
}
