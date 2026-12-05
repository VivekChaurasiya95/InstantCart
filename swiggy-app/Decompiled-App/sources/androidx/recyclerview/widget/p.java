package androidx.recyclerview.widget;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.oplus.flashbacksdk.FlashViews;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11524a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f11526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f11527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Serializable f11528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f11529g;

    /* JADX WARN: Multi-variable type inference failed */
    public p(t tVar, ArrayList arrayList, int[] iArr, int[] iArr2) {
        int i2;
        int i3;
        this.f11526d = arrayList;
        this.f11527e = iArr;
        this.f11528f = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.f11529g = tVar;
        int i4 = tVar.i();
        this.f11524a = i4;
        int iH = tVar.h();
        this.f11525c = iH;
        this.b = true;
        o oVar = arrayList.isEmpty() ? null : (o) arrayList.get(0);
        if (oVar == null || oVar.f11522a != 0 || oVar.b != 0) {
            arrayList.add(0, new o(0, 0, 0));
        }
        arrayList.add(new o(i4, iH, 0));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o oVar2 = (o) it.next();
            for (int i5 = 0; i5 < oVar2.f11523c; i5++) {
                int i6 = oVar2.f11522a + i5;
                int i7 = oVar2.b + i5;
                int i8 = tVar.a(i6, i7) ? 1 : 2;
                iArr[i6] = (i7 << 4) | i8;
                iArr2[i7] = (i6 << 4) | i8;
            }
        }
        if (this.b) {
            Iterator it2 = arrayList.iterator();
            int i9 = 0;
            while (it2.hasNext()) {
                o oVar3 = (o) it2.next();
                while (true) {
                    i2 = oVar3.f11522a;
                    if (i9 < i2) {
                        if (iArr[i9] == 0) {
                            int size = arrayList.size();
                            int i10 = 0;
                            for (int i11 = 0; i11 < size; i11++) {
                                o oVar4 = (o) arrayList.get(i11);
                                while (true) {
                                    i3 = oVar4.b;
                                    if (i10 < i3) {
                                        if (iArr2[i10] == 0 && tVar.b(i9, i10)) {
                                            int i12 = tVar.a(i9, i10) ? 8 : 4;
                                            iArr[i9] = (i10 << 4) | i12;
                                            iArr2[i10] = i12 | (i9 << 4);
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                                i10 = oVar4.f11523c + i3;
                            }
                        }
                        i9++;
                    }
                }
                i9 = oVar3.f11523c + i2;
            }
        }
    }

    public static q c(ArrayDeque arrayDeque, int i2, boolean z) {
        q qVar;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                qVar = null;
                break;
            }
            qVar = (q) it.next();
            if (qVar.f11532a == i2 && qVar.f11533c == z) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            q qVar2 = (q) it.next();
            if (z) {
                qVar2.b--;
            } else {
                qVar2.b++;
            }
        }
        return qVar;
    }

    public com.oplus.flashbacksdk.m a() {
        ApplicationInfo applicationInfo = (ApplicationInfo) this.f11526d;
        int i2 = this.f11524a;
        int i3 = this.f11525c;
        String str = (String) this.f11528f;
        applicationInfo.getClass();
        str.getClass();
        FlashViews flashViews = new FlashViews();
        flashViews.f25073a = applicationInfo;
        flashViews.b = i2;
        flashViews.f25074c = i3;
        flashViews.f25075d = str;
        this.f11527e = flashViews;
        Context context = (Context) this.f11529g;
        FlashViews flashViews2 = (FlashViews) this.f11527e;
        flashViews2.getClass();
        return new com.oplus.flashbacksdk.m(context, flashViews2, this.b, new com.google.android.gms.measurement.internal.v(25));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(in.swiggy.android.mvvm.home.e1 e1Var) {
        int i2;
        int i3;
        int[] iArr;
        int[] iArr2 = (int[]) this.f11527e;
        ArrayList arrayList = (ArrayList) this.f11526d;
        int i4 = this.f11524a;
        t tVar = (t) this.f11529g;
        e eVar = new e(e1Var);
        ArrayDeque arrayDeque = new ArrayDeque();
        int i5 = this.f11525c;
        int i6 = 1;
        int size = arrayList.size() - 1;
        int i7 = i5;
        int i8 = i4;
        while (size >= 0) {
            o oVar = (o) arrayList.get(size);
            int i9 = oVar.f11522a;
            int i10 = oVar.f11523c;
            int i11 = i9 + i10;
            int i12 = oVar.b;
            int i13 = i12 + i10;
            int i14 = i6;
            while (true) {
                i2 = 0;
                if (i8 <= i11) {
                    break;
                }
                i8--;
                int i15 = iArr2[i8];
                if ((i15 & 12) != 0) {
                    iArr = iArr2;
                    int i16 = i15 >> 4;
                    q qVarC = c(arrayDeque, i16, false);
                    if (qVarC != null) {
                        int i17 = (i4 - qVarC.b) - 1;
                        eVar.i(i8, i17);
                        if ((i15 & 4) != 0) {
                            tVar.g(i8, i16);
                            eVar.f(i17, i14, null);
                        }
                    } else {
                        boolean z = i14;
                        arrayDeque.add(new q(i8, (i4 - i8) - (z ? 1 : 0), z));
                    }
                } else {
                    iArr = iArr2;
                    eVar.e(i8, i14);
                    i4--;
                }
                arrayList = arrayList;
                iArr2 = iArr;
                i14 = 1;
            }
            int[] iArr3 = iArr2;
            ArrayList arrayList2 = arrayList;
            while (i7 > i13) {
                i7--;
                int i18 = ((int[]) this.f11528f)[i7];
                if ((i18 & 12) != 0) {
                    int i19 = i18 >> 4;
                    q qVarC2 = c(arrayDeque, i19, true);
                    if (qVarC2 == null) {
                        arrayDeque.add(new q(i7, i4 - i8, false));
                        i3 = 0;
                    } else {
                        i3 = 0;
                        eVar.i((i4 - qVarC2.b) - 1, i8);
                        if ((i18 & 4) != 0) {
                            tVar.g(i19, i7);
                            eVar.f(i8, 1, null);
                        }
                    }
                } else {
                    i3 = i2;
                    eVar.d(i8, 1);
                    i4++;
                }
                i2 = i3;
            }
            int i20 = i12;
            int i21 = i9;
            while (i2 < i10) {
                if ((iArr3[i21] & 15) == 2) {
                    tVar.g(i21, i20);
                    eVar.f(i21, 1, null);
                }
                i21++;
                i20++;
                i2++;
            }
            size--;
            i7 = i12;
            i8 = i9;
            i6 = 1;
            arrayList = arrayList2;
            iArr2 = iArr3;
        }
        eVar.a();
    }

    public void d() {
        this.f11524a = 1;
    }

    public void e() {
        this.f11528f = "takeout";
    }

    public void f() {
        this.f11525c = 2;
    }

    public p(Context context) {
        context.getClass();
        this.f11529g = context;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        applicationInfo.getClass();
        this.f11526d = applicationInfo;
        this.b = true;
        this.f11528f = "common";
        this.f11525c = 1;
    }
}
