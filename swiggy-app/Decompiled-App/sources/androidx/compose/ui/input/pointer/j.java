package androidx.compose.ui.input.pointer;

import android.os.Build;
import android.view.MotionEvent;
import androidx.camera.camera2.internal.u1;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f7545a;
    public final u1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7549f;

    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    public j(List list, u1 u1Var) {
        MotionEvent motionEventA;
        this.f7545a = list;
        this.b = u1Var;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 0;
        this.f7546c = (i2 < 29 || (motionEventA = a()) == null) ? 0 : motionEventA.getClassification();
        MotionEvent motionEventA2 = a();
        this.f7547d = motionEventA2 != null ? motionEventA2.getButtonState() : 0;
        MotionEvent motionEventA3 = a();
        this.f7548e = motionEventA3 != null ? motionEventA3.getMetaState() : 0;
        MotionEvent motionEventA4 = a();
        if (motionEventA4 != null) {
            boolean z = i2 >= 29 && motionEventA4.getClassification() == 3;
            boolean z2 = i2 >= 29 && motionEventA4.getClassification() == 5;
            int actionMasked = motionEventA4.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        switch (actionMasked) {
                            case 5:
                                if (z) {
                                    i3 = 10;
                                } else if (!z2) {
                                    i3 = 1;
                                } else {
                                    i3 = 8;
                                }
                                break;
                            case 6:
                                if (z) {
                                    i3 = 12;
                                } else if (!z2) {
                                    i3 = 2;
                                } else {
                                    i3 = 8;
                                }
                                break;
                            case 7:
                                if (z) {
                                    i3 = 11;
                                } else if (!z2) {
                                    i3 = 3;
                                } else {
                                    i3 = 8;
                                }
                                break;
                            case 8:
                                i3 = 6;
                                break;
                            case 9:
                                i3 = 4;
                                break;
                            case 10:
                                i3 = 5;
                                break;
                        }
                    } else if (z) {
                        i3 = 11;
                    } else if (!z2) {
                        i3 = 8;
                    } else {
                        i3 = 3;
                    }
                } else if (z) {
                    i3 = 12;
                } else if (z2) {
                    i3 = 9;
                } else {
                    i3 = 2;
                }
            } else if (z) {
                i3 = 10;
            } else if (z2) {
                i3 = 7;
            } else {
                i3 = 1;
            }
        } else {
            int size = list.size();
            while (true) {
                if (i3 < size) {
                    q qVar = (q) list.get(i3);
                    if (y.d(qVar)) {
                        i3 = 2;
                    } else if (y.b(qVar)) {
                        i3 = 1;
                    } else {
                        i3++;
                    }
                } else {
                    i3 = 3;
                }
            }
        }
        this.f7549f = i3;
    }

    public final MotionEvent a() {
        u1 u1Var = this.b;
        if (u1Var != null) {
            return u1Var.p();
        }
        return null;
    }
}
