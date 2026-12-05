package androidx.databinding;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public abstract class z extends a implements androidx.viewbinding.a {
    public static final boolean q = true;
    public static final com.google.android.material.shape.e r;
    public static final com.moengage.firebase.a s;
    public static final com.moengage.pushbase.a t;
    public final androidx.appcompat.app.u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0[] f10141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f10142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Choreographer f10144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f10145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f10146i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f10147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public z f10148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LifecycleOwner f10149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x f10150m;
    public boolean n;
    public boolean o;
    public static final int p = Build.VERSION.SDK_INT;
    public static final ReferenceQueue u = new ReferenceQueue();
    public static final u v = new u(0);

    static {
        int i2 = 4;
        r = new com.google.android.material.shape.e(i2);
        s = new com.moengage.firebase.a(i2);
        t = new com.moengage.pushbase.a(i2);
    }

    public z(int i2, View view, Object obj) {
        g gVarF = f(obj);
        this.b = new androidx.appcompat.app.u(this, 1);
        this.f10140c = false;
        this.f10147j = gVarF;
        this.f10141d = new d0[i2];
        this.f10142e = view;
        if (Looper.myLooper() == null) {
            defpackage.e.f("DataBinding must be created in view's UI Thread");
            throw null;
        }
        this.f10144g = Choreographer.getInstance();
        this.f10145h = new v(this);
    }

    public static float D(Float f2) {
        return f2 == null ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2.floatValue();
    }

    public static int F(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static boolean G(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static z e(int i2, View view, Object obj) {
        return h.f10124a.b(f(obj), view, i2);
    }

    public static g f(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof g) {
            return (g) obj;
        }
        com.google.gson.internal.c.t("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        return null;
    }

    public static void i(z zVar) {
        zVar.h();
    }

    public static z l(View view) {
        if (view != null) {
            return (z) view.getTag(androidx.databinding.library.a.dataBinding);
        }
        return null;
    }

    public static int m() {
        return p;
    }

    public static int n(View view, int i2) {
        return view.getContext().getColor(i2);
    }

    public static z s(LayoutInflater layoutInflater, int i2, ViewGroup viewGroup, boolean z, Object obj) {
        return h.d(layoutInflater, i2, viewGroup, z, f(obj));
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    public static void w(g gVar, View view, Object[] objArr, androidx.work.impl.model.z zVar, SparseIntArray sparseIntArray, boolean z) {
        int iCharAt;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int id;
        int i7;
        int i8;
        int length;
        androidx.work.impl.model.z zVar2 = zVar;
        if (l(view) != null) {
            return;
        }
        Object tag = view.getTag();
        String str = tag instanceof String ? (String) tag : null;
        int i9 = 1;
        if (z && str != null && str.startsWith("layout")) {
            int iLastIndexOf = str.lastIndexOf(95);
            if (iLastIndexOf > 0 && (length = str.length()) != (i8 = iLastIndexOf + 1)) {
                int i10 = i8;
                while (true) {
                    if (i10 >= length) {
                        int length2 = str.length();
                        iCharAt = 0;
                        while (i8 < length2) {
                            iCharAt = (iCharAt * 10) + (str.charAt(i8) - '0');
                            i8++;
                        }
                        if (objArr[iCharAt] == null) {
                            objArr[iCharAt] = view;
                        }
                        if (zVar2 == null) {
                            iCharAt = -1;
                        }
                        z2 = true;
                    } else if (Character.isDigit(str.charAt(i10))) {
                        i10++;
                    }
                }
            }
            iCharAt = -1;
            z2 = false;
        } else if (str == null || !str.startsWith("binding_")) {
            iCharAt = -1;
            z2 = false;
        } else {
            int length3 = str.length();
            iCharAt = 0;
            for (int i11 = 8; i11 < length3; i11++) {
                iCharAt = (iCharAt * 10) + (str.charAt(i11) - '0');
            }
            if (objArr[iCharAt] == null) {
                objArr[iCharAt] = view;
            }
            if (zVar2 == null) {
                iCharAt = -1;
            }
            z2 = true;
        }
        if (!z2 && (id = view.getId()) > 0 && sparseIntArray != null && (i7 = sparseIntArray.get(id, -1)) >= 0 && objArr[i7] == null) {
            objArr[i7] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i12 = 0;
            int i13 = 0;
            while (i12 < childCount) {
                View childAt = viewGroup.getChildAt(i12);
                if (iCharAt < 0 || !(childAt.getTag() instanceof String)) {
                    i2 = i9;
                    i3 = i12;
                    i4 = i13;
                    i5 = 0;
                } else {
                    String str2 = (String) childAt.getTag();
                    if (str2.endsWith("_0") && str2.startsWith("layout") && str2.indexOf(47) > 0) {
                        CharSequence charSequenceSubSequence = str2.subSequence(str2.indexOf(47) + i9, str2.length() - 2);
                        String[] strArr = ((String[][]) zVar2.b)[iCharAt];
                        int length4 = strArr.length;
                        int i14 = i13;
                        while (true) {
                            if (i14 >= length4) {
                                i14 = -1;
                                break;
                            } else if (TextUtils.equals(charSequenceSubSequence, strArr[i14])) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        if (i14 >= 0) {
                            int i15 = i14 + 1;
                            int i16 = ((int[][]) zVar2.f12685c)[iCharAt][i14];
                            int i17 = ((int[][]) zVar2.f12686d)[iCharAt][i14];
                            String str3 = (String) viewGroup.getChildAt(i12).getTag();
                            String strF = defpackage.w.f(i9, 0, str3);
                            int length5 = strF.length();
                            i2 = i9;
                            int childCount2 = viewGroup.getChildCount();
                            int i18 = i12;
                            int i19 = i12 + 1;
                            while (true) {
                                if (i19 >= childCount2) {
                                    i6 = i16;
                                    break;
                                }
                                View childAt2 = viewGroup.getChildAt(i19);
                                int i20 = i19;
                                String str4 = childAt2.getTag() instanceof String ? (String) childAt2.getTag() : null;
                                if (str4 != null && str4.startsWith(strF)) {
                                    i6 = i16;
                                    if (str4.length() == str3.length() && str4.charAt(str4.length() - 1) == '0') {
                                        break;
                                    }
                                    int length6 = str4.length();
                                    if (length6 != length5) {
                                        int i21 = length5;
                                        while (true) {
                                            if (i21 >= length6) {
                                                i18 = i20;
                                                break;
                                            } else if (!Character.isDigit(str4.charAt(i21))) {
                                                break;
                                            } else {
                                                i21++;
                                            }
                                        }
                                    }
                                } else {
                                    i6 = i16;
                                }
                                i19 = i20 + 1;
                                i16 = i6;
                            }
                            if (i18 == i12) {
                                objArr[i6] = h.f10124a.b(gVar, childAt, i17);
                            } else {
                                int i22 = i18 - i12;
                                int i23 = i22 + 1;
                                View[] viewArr = new View[i23];
                                for (int i24 = 0; i24 < i23; i24++) {
                                    viewArr[i24] = viewGroup.getChildAt(i12 + i24);
                                }
                                objArr[i6] = h.f10124a.c(gVar, viewArr, i17);
                                i12 += i22;
                            }
                            i4 = i15;
                            i3 = i12;
                            i5 = i2;
                        } else {
                            i2 = i9;
                            i3 = i12;
                            i4 = i13;
                            i5 = 0;
                        }
                    } else {
                        i2 = i9;
                        i3 = i12;
                        i4 = i13;
                        i5 = 0;
                    }
                }
                if (i5 == 0) {
                    w(gVar, childAt, objArr, zVar, sparseIntArray, false);
                }
                i12 = i3 + 1;
                zVar2 = zVar;
                i13 = i4;
                i9 = i2;
            }
        }
    }

    public static Object[] x(g gVar, View view, int i2, androidx.work.impl.model.z zVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i2];
        w(gVar, view, objArr, zVar, sparseIntArray, true);
        return objArr;
    }

    public static Object[] y(g gVar, View[] viewArr, int i2, androidx.work.impl.model.z zVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i2];
        for (View view : viewArr) {
            w(gVar, view, objArr, zVar, sparseIntArray, true);
        }
        return objArr;
    }

    public abstract boolean A(int i2, int i3, Object obj);

    public final void B(int i2, Object obj, e eVar) {
        if (obj == null) {
            return;
        }
        d0[] d0VarArr = this.f10141d;
        d0 d0VarM = d0VarArr[i2];
        if (d0VarM == null) {
            d0VarM = eVar.m(this, i2, u);
            d0VarArr[i2] = d0VarM;
            LifecycleOwner lifecycleOwner = this.f10149l;
            if (lifecycleOwner != null) {
                d0VarM.f10122a.a(lifecycleOwner);
            }
        }
        d0VarM.a();
        d0VarM.f10123c = obj;
        d0VarM.f10122a.c(obj);
    }

    public final void C() {
        z zVar = this.f10148k;
        if (zVar != null) {
            zVar.C();
            return;
        }
        LifecycleOwner lifecycleOwner = this.f10149l;
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
            synchronized (this) {
                try {
                    if (this.f10140c) {
                        return;
                    }
                    this.f10140c = true;
                    if (q) {
                        this.f10144g.postFrameCallback(this.f10145h);
                    } else {
                        this.f10146i.post(this.b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void J(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        LifecycleOwner lifecycleOwner2 = this.f10149l;
        if (lifecycleOwner2 == lifecycleOwner) {
            return;
        }
        if (lifecycleOwner2 != null) {
            lifecycleOwner2.getLifecycle().removeObserver(this.f10150m);
        }
        this.f10149l = lifecycleOwner;
        if (lifecycleOwner != null) {
            if (this.f10150m == null) {
                this.f10150m = new x(this);
            }
            lifecycleOwner.getLifecycle().addObserver(this.f10150m);
        }
        for (d0 d0Var : this.f10141d) {
            if (d0Var != null) {
                d0Var.f10122a.a(lifecycleOwner);
            }
        }
    }

    public final void K(View view) {
        view.setTag(androidx.databinding.library.a.dataBinding, this);
    }

    public final void L(View[] viewArr) {
        for (View view : viewArr) {
            view.setTag(androidx.databinding.library.a.dataBinding, this);
        }
    }

    public abstract boolean N(int i2, Object obj);

    public final void O(int i2, MutableLiveData mutableLiveData) {
        this.n = true;
        try {
            Y(i2, mutableLiveData, t);
        } finally {
            this.n = false;
        }
    }

    public final void R(int i2, n nVar) {
        Y(i2, nVar, r);
    }

    public final void T(int i2, q qVar) {
        Y(i2, qVar, s);
    }

    public final boolean Y(int i2, Object obj, e eVar) {
        d0[] d0VarArr = this.f10141d;
        if (obj == null) {
            d0 d0Var = d0VarArr[i2];
            if (d0Var != null) {
                return d0Var.a();
            }
            return false;
        }
        d0 d0Var2 = d0VarArr[i2];
        if (d0Var2 == null) {
            B(i2, obj, eVar);
            return true;
        }
        if (d0Var2.f10123c == obj) {
            return false;
        }
        if (d0Var2 != null) {
            d0Var2.a();
        }
        B(i2, obj, eVar);
        return true;
    }

    public abstract void g();

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f10142e;
    }

    public final void h() {
        if (this.f10143f) {
            C();
        } else if (p()) {
            this.f10143f = true;
            g();
            this.f10143f = false;
        }
    }

    public final void j() {
        z zVar = this.f10148k;
        if (zVar == null) {
            h();
        } else {
            zVar.j();
        }
    }

    public final void o(int i2, int i3, Object obj) {
        if (this.n || this.o || !A(i2, i3, obj)) {
            return;
        }
        C();
    }

    public abstract boolean p();

    public abstract void t();
}
