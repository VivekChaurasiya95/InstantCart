package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f11562a = new n();

    public static p c(t tVar) {
        int i2;
        s sVar;
        int i3;
        r rVar;
        o oVar;
        int i4;
        int i5;
        s sVar2;
        s sVar3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13 = tVar.i();
        int iH = tVar.h();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        r rVar2 = new r();
        int i14 = 0;
        rVar2.f11535a = 0;
        rVar2.b = i13;
        rVar2.f11536c = 0;
        rVar2.f11537d = iH;
        arrayList2.add(rVar2);
        int i15 = i13 + iH;
        int i16 = 1;
        int i17 = (((i15 + 1) / 2) * 2) + 1;
        int[] iArr = new int[i17];
        int i18 = i17 / 2;
        int[] iArr2 = new int[i17];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            r rVar3 = (r) arrayList2.remove(arrayList2.size() - i16);
            if (rVar3.b() >= i16 && rVar3.a() >= i16) {
                int iA = ((rVar3.a() + rVar3.b()) + i16) / 2;
                int i19 = i16 + i18;
                iArr[i19] = rVar3.f11535a;
                iArr2[i19] = rVar3.b;
                int i20 = i14;
                while (true) {
                    if (i20 >= iA) {
                        i2 = i18;
                        sVar = null;
                        break;
                    }
                    int i21 = Math.abs(rVar3.b() - rVar3.a()) % 2 == i16 ? i16 : i14;
                    int iB = rVar3.b() - rVar3.a();
                    int i22 = -i20;
                    int i23 = i22;
                    while (true) {
                        if (i23 > i20) {
                            i4 = i14;
                            i2 = i18;
                            i5 = iA;
                            sVar2 = null;
                            break;
                        }
                        if (i23 == i22 || (i23 != i20 && iArr[i23 + 1 + i18] > iArr[(i23 - 1) + i18])) {
                            i10 = iArr[i23 + 1 + i18];
                            i11 = i10;
                        } else {
                            i10 = iArr[(i23 - 1) + i18];
                            i11 = i10 + 1;
                        }
                        i2 = i18;
                        int i24 = ((i11 - rVar3.f11535a) + rVar3.f11536c) - i23;
                        int i25 = (i20 == 0 || i11 != i10) ? i24 : i24 - 1;
                        int i26 = i23;
                        int i27 = i24;
                        int i28 = i11;
                        i5 = iA;
                        while (i28 < rVar3.b && i27 < rVar3.f11537d && tVar.b(i28, i27)) {
                            i28++;
                            i27++;
                        }
                        iArr[i26 + i2] = i28;
                        if (i21 != 0) {
                            int i29 = iB - i26;
                            i12 = i21;
                            if (i29 >= i22 + 1 && i29 <= i20 - 1 && iArr2[i29 + i2] <= i28) {
                                sVar2 = new s();
                                sVar2.f11545a = i10;
                                sVar2.b = i25;
                                sVar2.f11546c = i28;
                                sVar2.f11547d = i27;
                                i4 = 0;
                                sVar2.f11548e = false;
                                break;
                            }
                        } else {
                            i12 = i21;
                        }
                        i23 = i26 + 2;
                        i14 = 0;
                        i18 = i2;
                        iA = i5;
                        i21 = i12;
                    }
                    if (sVar2 != null) {
                        sVar = sVar2;
                        break;
                    }
                    int i30 = (rVar3.b() - rVar3.a()) % 2 == 0 ? 1 : i4;
                    int iB2 = rVar3.b() - rVar3.a();
                    int i31 = i22;
                    while (true) {
                        if (i31 > i20) {
                            sVar3 = null;
                            break;
                        }
                        if (i31 == i22 || (i31 != i20 && iArr2[i31 + 1 + i2] < iArr2[(i31 - 1) + i2])) {
                            i6 = iArr2[i31 + 1 + i2];
                            i7 = i6;
                        } else {
                            i6 = iArr2[(i31 - 1) + i2];
                            i7 = i6 - 1;
                        }
                        int i32 = rVar3.f11537d - ((rVar3.b - i7) - i31);
                        int i33 = (i20 == 0 || i7 != i6) ? i32 : i32 + 1;
                        int i34 = i30;
                        while (true) {
                            if (i7 > rVar3.f11535a && i32 > rVar3.f11536c) {
                                i8 = iB2;
                                if (!tVar.b(i7 - 1, i32 - 1)) {
                                    break;
                                }
                                i7--;
                                i32--;
                                iB2 = i8;
                            } else {
                                i8 = iB2;
                                break;
                            }
                        }
                        iArr2[i31 + i2] = i7;
                        if (i34 != 0 && (i9 = i8 - i31) >= i22 && i9 <= i20 && iArr[i9 + i2] >= i7) {
                            sVar3 = new s();
                            sVar3.f11545a = i7;
                            sVar3.b = i32;
                            sVar3.f11546c = i6;
                            sVar3.f11547d = i33;
                            sVar3.f11548e = true;
                            break;
                        }
                        i31 += 2;
                        i30 = i34;
                        iB2 = i8;
                    }
                    if (sVar3 != null) {
                        sVar = sVar3;
                        break;
                    }
                    i20++;
                    i18 = i2;
                    iA = i5;
                    i16 = 1;
                    i14 = 0;
                }
            } else {
                i2 = i18;
                sVar = null;
                break;
            }
            if (sVar != null) {
                if (sVar.a() > 0) {
                    int i35 = sVar.f11547d;
                    int i36 = sVar.b;
                    int i37 = i35 - i36;
                    int i38 = sVar.f11546c;
                    int i39 = sVar.f11545a;
                    int i40 = i38 - i39;
                    if (i37 == i40) {
                        oVar = new o(i39, i36, i40);
                    } else if (sVar.f11548e) {
                        oVar = new o(i39, i36, sVar.a());
                    } else {
                        oVar = i37 > i40 ? new o(i39, i36 + 1, sVar.a()) : new o(i39 + 1, i36, sVar.a());
                    }
                    arrayList.add(oVar);
                }
                if (arrayList3.isEmpty()) {
                    rVar = new r();
                    i3 = 1;
                } else {
                    i3 = 1;
                    rVar = (r) arrayList3.remove(arrayList3.size() - 1);
                }
                rVar.f11535a = rVar3.f11535a;
                rVar.f11536c = rVar3.f11536c;
                rVar.b = sVar.f11545a;
                rVar.f11537d = sVar.b;
                arrayList2.add(rVar);
                rVar3.b = rVar3.b;
                rVar3.f11537d = rVar3.f11537d;
                rVar3.f11535a = sVar.f11546c;
                rVar3.f11536c = sVar.f11547d;
                arrayList2.add(rVar3);
            } else {
                i3 = 1;
                arrayList3.add(rVar3);
            }
            i18 = i2;
            i16 = i3;
            i14 = 0;
        }
        Collections.sort(arrayList, f11562a);
        return new p(tVar, arrayList, iArr, iArr2);
    }

    public static int d(s1 s1Var, n0 n0Var, View view, View view2, d1 d1Var, boolean z) {
        if (d1Var.H() == 0 || s1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(((e1) view.getLayoutParams()).f11439a.s() - ((e1) view2.getLayoutParams()).f11439a.s()) + 1;
        }
        return Math.min(n0Var.n(), n0Var.d(view2) - n0Var.g(view));
    }

    public static int e(s1 s1Var, n0 n0Var, View view, View view2, d1 d1Var, boolean z, boolean z2) {
        if (d1Var.H() == 0 || s1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (s1Var.b() - Math.max(((e1) view.getLayoutParams()).f11439a.s(), ((e1) view2.getLayoutParams()).f11439a.s())) - 1) : Math.max(0, Math.min(((e1) view.getLayoutParams()).f11439a.s(), ((e1) view2.getLayoutParams()).f11439a.s()));
        if (z) {
            return Math.round((iMax * (Math.abs(n0Var.d(view2) - n0Var.g(view)) / (Math.abs(((e1) view.getLayoutParams()).f11439a.s() - ((e1) view2.getLayoutParams()).f11439a.s()) + 1))) + (n0Var.m() - n0Var.g(view)));
        }
        return iMax;
    }

    public static int f(s1 s1Var, n0 n0Var, View view, View view2, d1 d1Var, boolean z) {
        if (d1Var.H() == 0 || s1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return s1Var.b();
        }
        return (int) (((n0Var.d(view2) - n0Var.g(view)) / (Math.abs(((e1) view.getLayoutParams()).f11439a.s() - ((e1) view2.getLayoutParams()).f11439a.s()) + 1)) * s1Var.b());
    }

    public abstract boolean a(int i2, int i3);

    public abstract boolean b(int i2, int i3);

    public abstract int h();

    public abstract int i();

    public void g(int i2, int i3) {
    }
}
