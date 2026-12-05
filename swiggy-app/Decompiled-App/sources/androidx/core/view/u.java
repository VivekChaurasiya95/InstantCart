package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f10000a;
    public ViewParent b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f10001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f10003e;

    public u(ViewGroup viewGroup) {
        this.f10001c = viewGroup;
    }

    public final boolean a(float f2, float f3, boolean z) {
        ViewParent viewParentE;
        if (!this.f10002d || (viewParentE = e(0)) == null) {
            return false;
        }
        return in.swiggy.android.feature.fingerprint.e.h0(viewParentE, this.f10001c, f2, f3, z);
    }

    public final boolean b(float f2, float f3) {
        ViewParent viewParentE;
        if (!this.f10002d || (viewParentE = e(0)) == null) {
            return false;
        }
        return in.swiggy.android.feature.fingerprint.e.i0(viewParentE, this.f10001c, f2, f3);
    }

    public final boolean c(int i2, int[] iArr, int i3, int[] iArr2, int i4) {
        ViewParent viewParentE;
        int i5;
        int i6;
        if (this.f10002d && (viewParentE = e(i4)) != null) {
            if (i2 != 0 || i3 != 0) {
                ViewGroup viewGroup = this.f10001c;
                if (iArr2 != null) {
                    viewGroup.getLocationInWindow(iArr2);
                    i5 = iArr2[0];
                    i6 = iArr2[1];
                } else {
                    i5 = 0;
                    i6 = 0;
                }
                if (iArr == null) {
                    if (this.f10003e == null) {
                        this.f10003e = new int[2];
                    }
                    iArr = this.f10003e;
                }
                int[] iArr3 = iArr;
                iArr3[0] = 0;
                iArr3[1] = 0;
                in.swiggy.android.feature.fingerprint.e.j0(viewParentE, viewGroup, i2, i3, iArr3, i4);
                if (iArr2 != null) {
                    viewGroup.getLocationInWindow(iArr2);
                    iArr2[0] = iArr2[0] - i5;
                    iArr2[1] = iArr2[1] - i6;
                }
                if (iArr3[0] != 0 || iArr3[1] != 0) {
                    return true;
                }
            } else if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                return false;
            }
        }
        return false;
    }

    public final boolean d(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        ViewParent viewParentE;
        int i7;
        int i8;
        int[] iArr3;
        if (this.f10002d && (viewParentE = e(i6)) != null) {
            if (i2 != 0 || i3 != 0 || i4 != 0 || i5 != 0) {
                ViewGroup viewGroup = this.f10001c;
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    i7 = iArr[0];
                    i8 = iArr[1];
                } else {
                    i7 = 0;
                    i8 = 0;
                }
                if (iArr2 == null) {
                    if (this.f10003e == null) {
                        this.f10003e = new int[2];
                    }
                    int[] iArr4 = this.f10003e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                in.swiggy.android.feature.fingerprint.e.k0(viewParentE, viewGroup, i2, i3, i4, i5, i6, iArr3);
                if (iArr != null) {
                    viewGroup.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i7;
                    iArr[1] = iArr[1] - i8;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public final ViewParent e(int i2) {
        if (i2 == 0) {
            return this.f10000a;
        }
        if (i2 != 1) {
            return null;
        }
        return this.b;
    }

    public final boolean f(int i2) {
        return e(i2) != null;
    }

    public final boolean g(int i2, int i3) {
        if (f(i3)) {
            return true;
        }
        if (!this.f10002d) {
            return false;
        }
        ViewGroup viewGroup = this.f10001c;
        View view = viewGroup;
        for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
            if (in.swiggy.android.feature.fingerprint.e.m0(parent, view, viewGroup, i2, i3)) {
                if (i3 == 0) {
                    this.f10000a = parent;
                } else if (i3 == 1) {
                    this.b = parent;
                }
                in.swiggy.android.feature.fingerprint.e.l0(parent, view, viewGroup, i2, i3);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public final void h(int i2) {
        ViewParent viewParentE = e(i2);
        if (viewParentE != null) {
            in.swiggy.android.feature.fingerprint.e.n0(viewParentE, this.f10001c, i2);
            if (i2 == 0) {
                this.f10000a = null;
            } else {
                if (i2 != 1) {
                    return;
                }
                this.b = null;
            }
        }
    }
}
