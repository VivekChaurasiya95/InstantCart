package androidx.compose.runtime.composer.gapbuffer.changelist;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f6371c = new u(1, 0, 2);

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.k0
    public final void a(m0 m0Var, androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var) {
        int[] iArr;
        androidx.compose.runtime.composer.gapbuffer.b bVar2;
        int iC;
        int iD = m0Var.d(0);
        if (kVar.n != 0) {
            androidx.compose.runtime.o.a("Cannot move a group while inserting");
        }
        if (iD < 0) {
            androidx.compose.runtime.o.a("Parameter offset is out of bounds");
        }
        if (iD == 0) {
            return;
        }
        int i2 = kVar.t;
        int i3 = kVar.v;
        int i4 = kVar.u;
        int i5 = i2;
        while (true) {
            iArr = kVar.b;
            if (iD <= 0) {
                break;
            }
            i5 += iArr[(kVar.r(i5) * 5) + 3];
            if (i5 > i4) {
                androidx.compose.runtime.o.a("Parameter offset is out of bounds");
            }
            iD--;
        }
        int i6 = iArr[(kVar.r(i5) * 5) + 3];
        int iG = kVar.g(kVar.r(kVar.t), kVar.b);
        int iG2 = kVar.g(kVar.r(i5), kVar.b);
        int i7 = i5 + i6;
        int iG3 = kVar.g(kVar.r(i7), kVar.b);
        int i8 = iG3 - iG2;
        kVar.x(i8, Math.max(kVar.t - 1, 0));
        kVar.w(i6);
        int[] iArr2 = kVar.b;
        int iR = kVar.r(i7) * 5;
        kotlin.collections.u.e(kVar.r(i2) * 5, iArr2, iR, iArr2, (i6 * 5) + iR);
        if (i8 > 0) {
            Object[] objArr = kVar.f6410c;
            int iH = kVar.h(iG2 + i8);
            System.arraycopy(objArr, iH, objArr, iG, kVar.h(iG3 + i8) - iH);
        }
        int i9 = iG2 + i8;
        int i10 = i9 - iG;
        int i11 = kVar.f6418k;
        int i12 = kVar.f6419l;
        int length = kVar.f6410c.length;
        int i13 = kVar.f6420m;
        int i14 = i2 + i6;
        int i15 = i2;
        while (i15 < i14) {
            int iR2 = kVar.r(i15);
            int i16 = i10;
            int[] iArr3 = iArr2;
            iArr3[(iR2 * 5) + 4] = androidx.compose.runtime.composer.gapbuffer.k.i(androidx.compose.runtime.composer.gapbuffer.k.i(kVar.g(iR2, iArr2) - i16, i13 < iR2 ? 0 : i11, i12, length), kVar.f6418k, kVar.f6419l, kVar.f6410c.length);
            i15++;
            i10 = i16;
            iArr2 = iArr3;
            i11 = i11;
        }
        int i17 = i7 + i6;
        int iP = kVar.p();
        int iA = androidx.compose.runtime.composer.gapbuffer.j.a(kVar.f6411d, i7, iP);
        ArrayList arrayList = new ArrayList();
        if (iA >= 0) {
            while (iA < kVar.f6411d.size() && (iC = kVar.c((bVar2 = (androidx.compose.runtime.composer.gapbuffer.b) kVar.f6411d.get(iA)))) >= i7 && iC < i17) {
                arrayList.add(bVar2);
            }
        }
        int i18 = i2 - i7;
        int size = arrayList.size();
        for (int i19 = 0; i19 < size; i19++) {
            androidx.compose.runtime.composer.gapbuffer.b bVar3 = (androidx.compose.runtime.composer.gapbuffer.b) arrayList.get(i19);
            int iC2 = kVar.c(bVar3) + i18;
            if (iC2 >= kVar.f6414g) {
                bVar3.f6316a = -(iP - iC2);
            } else {
                bVar3.f6316a = iC2;
            }
            kVar.f6411d.add(androidx.compose.runtime.composer.gapbuffer.j.a(kVar.f6411d, iC2, iP), bVar3);
        }
        if (kVar.K(i7, i6)) {
            androidx.compose.runtime.o.a("Unexpectedly removed anchors");
        }
        kVar.m(i3, kVar.u, i2);
        if (i8 > 0) {
            kVar.L(i9, i8, i7 - 1);
        }
    }
}
