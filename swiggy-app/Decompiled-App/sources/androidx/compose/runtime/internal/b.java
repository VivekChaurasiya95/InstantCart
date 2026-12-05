package androidx.compose.runtime.internal;

import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import androidx.collection.l0;
import androidx.compose.runtime.i1;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.b0;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.c0;
import androidx.compose.ui.text.j0;
import androidx.databinding.z;
import in.swiggy.android.dish.dishviewmodels.s;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes.dex */
public final class b implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f6552a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f6555e;

    public b(androidx.compose.ui.text.h hVar, b1 b1Var, List list, androidx.compose.ui.unit.d dVar, androidx.compose.ui.text.font.h hVar2) {
        int i2;
        androidx.compose.ui.text.h hVar3 = hVar;
        b1 b1Var2 = b1Var;
        this.f6552a = hVar3;
        this.b = list;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i3 = 0;
        this.f6553c = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.compose.ui.text.y
            public final /* synthetic */ androidx.compose.runtime.internal.b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                float fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                Object obj = null;
                int i5 = 1;
                androidx.compose.runtime.internal.b bVar = this.b;
                switch (i4) {
                    case 0:
                        ArrayList arrayList = (ArrayList) bVar.f6555e;
                        if (!arrayList.isEmpty()) {
                            Object obj2 = arrayList.get(0);
                            float fC2 = ((a0) obj2).f8306a.c();
                            int size = arrayList.size() - 1;
                            if (1 <= size) {
                                while (true) {
                                    Object obj3 = arrayList.get(i5);
                                    float fC3 = ((a0) obj3).f8306a.c();
                                    if (Float.compare(fC2, fC3) < 0) {
                                        obj2 = obj3;
                                        fC2 = fC3;
                                    }
                                    if (i5 != size) {
                                        i5++;
                                    }
                                }
                            }
                            obj = obj2;
                        }
                        a0 a0Var = (a0) obj;
                        if (a0Var != null) {
                            fC = a0Var.f8306a.c();
                        }
                        return Float.valueOf(fC);
                    default:
                        ArrayList arrayList2 = (ArrayList) bVar.f6555e;
                        if (!arrayList2.isEmpty()) {
                            Object obj4 = arrayList2.get(0);
                            float fC4 = ((a0) obj4).f8306a.f8576i.c();
                            int size2 = arrayList2.size() - 1;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj5 = arrayList2.get(i5);
                                    float fC5 = ((a0) obj5).f8306a.f8576i.c();
                                    if (Float.compare(fC4, fC5) < 0) {
                                        obj4 = obj5;
                                        fC4 = fC5;
                                    }
                                    if (i5 != size2) {
                                        i5++;
                                    }
                                }
                            }
                            obj = obj4;
                        }
                        a0 a0Var2 = (a0) obj;
                        if (a0Var2 != null) {
                            fC = a0Var2.f8306a.f8576i.c();
                        }
                        return Float.valueOf(fC);
                }
            }
        });
        final int i4 = 1;
        this.f6554d = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.compose.ui.text.y
            public final /* synthetic */ androidx.compose.runtime.internal.b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                float fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                Object obj = null;
                int i6 = 1;
                androidx.compose.runtime.internal.b bVar = this.b;
                switch (i5) {
                    case 0:
                        ArrayList arrayList = (ArrayList) bVar.f6555e;
                        if (!arrayList.isEmpty()) {
                            Object obj2 = arrayList.get(0);
                            float fC2 = ((a0) obj2).f8306a.c();
                            int size = arrayList.size() - 1;
                            if (1 <= size) {
                                while (true) {
                                    Object obj3 = arrayList.get(i6);
                                    float fC3 = ((a0) obj3).f8306a.c();
                                    if (Float.compare(fC2, fC3) < 0) {
                                        obj2 = obj3;
                                        fC2 = fC3;
                                    }
                                    if (i6 != size) {
                                        i6++;
                                    }
                                }
                            }
                            obj = obj2;
                        }
                        a0 a0Var = (a0) obj;
                        if (a0Var != null) {
                            fC = a0Var.f8306a.c();
                        }
                        return Float.valueOf(fC);
                    default:
                        ArrayList arrayList2 = (ArrayList) bVar.f6555e;
                        if (!arrayList2.isEmpty()) {
                            Object obj4 = arrayList2.get(0);
                            float fC4 = ((a0) obj4).f8306a.f8576i.c();
                            int size2 = arrayList2.size() - 1;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj5 = arrayList2.get(i6);
                                    float fC5 = ((a0) obj5).f8306a.f8576i.c();
                                    if (Float.compare(fC4, fC5) < 0) {
                                        obj4 = obj5;
                                        fC4 = fC5;
                                    }
                                    if (i6 != size2) {
                                        i6++;
                                    }
                                }
                            }
                            obj = obj4;
                        }
                        a0 a0Var2 = (a0) obj;
                        if (a0Var2 != null) {
                            fC = a0Var2.f8306a.f8576i.c();
                        }
                        return Float.valueOf(fC);
                }
            }
        });
        c0 c0Var = b1Var2.b;
        androidx.compose.ui.text.h hVar4 = androidx.compose.ui.text.i.f8473a;
        ArrayList arrayList = hVar3.f8471d;
        String str = hVar3.b;
        List listS0 = (arrayList == null || (listS0 = CollectionsKt.s0(new androidx.compose.ui.text.g(1), arrayList)) == null) ? EmptyList.f87280a : listS0;
        ArrayList arrayList2 = new ArrayList();
        r rVar = new r();
        int size = listS0.size();
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) listS0.get(i5);
            androidx.compose.ui.text.f fVarA = androidx.compose.ui.text.f.a(fVar, c0Var.a((c0) fVar.f8400a), i3, 14);
            Object obj = fVarA.f8400a;
            int i7 = fVarA.f8401c;
            int i8 = fVarA.b;
            while (i6 < i8 && !rVar.isEmpty()) {
                androidx.compose.ui.text.f fVar2 = (androidx.compose.ui.text.f) rVar.last();
                int i9 = fVar2.f8401c;
                listS0 = listS0;
                Object obj2 = fVar2.f8400a;
                if (i8 < i9) {
                    arrayList2.add(new androidx.compose.ui.text.f(obj2, i6, i8));
                    i6 = i8;
                } else {
                    int i10 = size;
                    arrayList2.add(new androidx.compose.ui.text.f(obj2, i6, i9));
                    i6 = fVar2.f8401c;
                    while (!rVar.isEmpty() && i6 == ((androidx.compose.ui.text.f) rVar.last()).f8401c) {
                        rVar.removeLast();
                    }
                    size = i10;
                }
            }
            List list2 = listS0;
            int i11 = size;
            if (i6 < i8) {
                arrayList2.add(new androidx.compose.ui.text.f(c0Var, i6, i8));
                i6 = i8;
            }
            androidx.compose.ui.text.f fVar3 = (androidx.compose.ui.text.f) rVar.f();
            if (fVar3 != null) {
                int i12 = fVar3.f8401c;
                Object obj3 = fVar3.f8400a;
                int i13 = fVar3.b;
                if (i13 == i8 && i12 == i7) {
                    rVar.removeLast();
                    rVar.addLast(new androidx.compose.ui.text.f(((c0) obj3).a((c0) obj), i8, i7));
                } else if (i13 == i12) {
                    arrayList2.add(new androidx.compose.ui.text.f(obj3, i13, i12));
                    rVar.removeLast();
                    rVar.addLast(new androidx.compose.ui.text.f(obj, i8, i7));
                } else {
                    if (i12 < i7) {
                        kotlinx.io.a.w();
                        throw null;
                    }
                    rVar.addLast(new androidx.compose.ui.text.f(((c0) obj3).a((c0) obj), i8, i7));
                }
            } else {
                rVar.addLast(new androidx.compose.ui.text.f(obj, i8, i7));
            }
            i5++;
            listS0 = list2;
            size = i11;
            i3 = 0;
        }
        while (i6 <= str.length() && !rVar.isEmpty()) {
            androidx.compose.ui.text.f fVar4 = (androidx.compose.ui.text.f) rVar.last();
            Object obj4 = fVar4.f8400a;
            int i14 = fVar4.f8401c;
            arrayList2.add(new androidx.compose.ui.text.f(obj4, i6, i14));
            while (!rVar.isEmpty() && i14 == ((androidx.compose.ui.text.f) rVar.last()).f8401c) {
                rVar.removeLast();
            }
            i6 = i14;
        }
        if (i6 < str.length()) {
            arrayList2.add(new androidx.compose.ui.text.f(c0Var, i6, str.length()));
        }
        if (arrayList2.isEmpty()) {
            i2 = 0;
            arrayList2.add(new androidx.compose.ui.text.f(c0Var, 0, 0));
        } else {
            i2 = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int i15 = i2;
        for (int size2 = arrayList2.size(); i15 < size2; size2 = size2) {
            androidx.compose.ui.text.f fVar5 = (androidx.compose.ui.text.f) arrayList2.get(i15);
            int i16 = fVar5.b;
            int i17 = fVar5.f8401c;
            String strSubstring = i16 != i17 ? str.substring(i16, i17) : "";
            List listB = androidx.compose.ui.text.i.b(hVar3, i16, i17, new j0(1));
            androidx.compose.ui.text.h hVar5 = new androidx.compose.ui.text.h(strSubstring, listB == null ? EmptyList.f87280a : listB);
            c0 c0Var2 = (c0) fVar5.f8400a;
            if (c0Var2.b == 0) {
                c0Var2 = new c0(c0Var2.f8384a, c0Var.b, c0Var2.f8385c, c0Var2.f8386d, c0Var2.f8387e, c0Var2.f8388f, c0Var2.f8389g, c0Var2.f8390h, c0Var2.f8391i);
            }
            b1 b1Var3 = new b1(b1Var2.f8379a, c0Var.a(c0Var2));
            List list3 = hVar5.f8469a;
            List list4 = list3 == null ? EmptyList.f87280a : list3;
            List list5 = (List) this.b;
            ArrayList arrayList4 = new ArrayList(list5.size());
            int size3 = list5.size();
            int i18 = 0;
            while (i18 < size3) {
                androidx.compose.ui.text.f fVar6 = (androidx.compose.ui.text.f) list5.get(i18);
                c0 c0Var3 = c0Var;
                int i19 = fVar6.b;
                b1 b1Var4 = b1Var3;
                int i20 = fVar6.f8401c;
                if (androidx.compose.ui.text.i.c(i16, i17, i19, i20)) {
                    if (i16 > i19 || i20 > i17) {
                        androidx.compose.ui.text.internal.a.a("placeholder can not overlap with paragraph.");
                    }
                    arrayList4.add(new androidx.compose.ui.text.f(fVar6.f8400a, i19 - i16, i20 - i16));
                }
                i18++;
                list5 = list5;
                b1Var3 = b1Var4;
                c0Var = c0Var3;
            }
            arrayList3.add(new a0(new androidx.compose.ui.text.platform.d(strSubstring, b1Var3, list4, arrayList4, hVar2, dVar), i16, i17));
            i15++;
            hVar3 = hVar;
            b1Var2 = b1Var;
        }
        this.f6555e = arrayList3;
    }

    @Override // androidx.compose.ui.text.b0
    public boolean a() {
        ArrayList arrayList = (ArrayList) this.f6555e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((a0) arrayList.get(i2)).f8306a.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.text.b0
    public float b() {
        return ((Number) ((Lazy) this.f6554d).getF87262a()).floatValue();
    }

    @Override // androidx.compose.ui.text.b0
    public float c() {
        return ((Number) ((Lazy) this.f6553c).getF87262a()).floatValue();
    }

    public androidx.compose.runtime.h d(a aVar, Function0 function0) {
        int i2;
        int i3;
        int i4;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.f87427a = -1;
        synchronized (this.f6552a) {
            Throwable th = (Throwable) this.b;
            if (th != null) {
                aVar.b(th);
                return androidx.compose.runtime.g.f6525a;
            }
            AtomicInt atomicInt = (AtomicInt) this.f6553c;
            do {
                i2 = atomicInt.get();
                i3 = i2 + 1;
            } while (!atomicInt.compareAndSet(i2, i3));
            int i5 = 1;
            boolean z = (134217727 & i3) == 1;
            ref$IntRef.f87427a = (i3 >>> 27) & 15;
            ((l0) this.f6554d).a(aVar);
            if (z && function0 != null) {
                try {
                    function0.invoke();
                } catch (Throwable th2) {
                    synchronized (this.f6552a) {
                        try {
                            if (((Throwable) this.b) == null) {
                                this.b = th2;
                                l0 l0Var = (l0) this.f6554d;
                                Object[] objArr = l0Var.f2162a;
                                int i6 = l0Var.b;
                                for (int i7 = 0; i7 < i6; i7++) {
                                    ((a) objArr[i7]).b(th2);
                                }
                                ((l0) this.f6554d).d();
                                AtomicInt atomicInt2 = (AtomicInt) this.f6553c;
                                do {
                                    i4 = atomicInt2.get();
                                } while (!atomicInt2.compareAndSet(i4, ((((i4 >>> 27) & 15) + 1) & 15) << 27));
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            return new i1(new androidx.compose.foundation.relocation.f(i5, aVar, this, ref$IntRef));
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    public Bidi e(int i2) {
        Bidi bidi;
        Layout layout = (Layout) this.f6552a;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.f6553c;
        boolean[] zArr = (boolean[]) this.f6554d;
        if (zArr[i2]) {
            return (Bidi) arrayList2.get(i2);
        }
        int iIntValue = i2 == 0 ? 0 : ((Number) arrayList.get(i2 - 1)).intValue();
        int iIntValue2 = ((Number) arrayList.get(i2)).intValue();
        int i3 = iIntValue2 - iIntValue;
        char[] cArr = (char[]) this.f6555e;
        if (cArr == null || cArr.length < i3) {
            cArr = new char[i3];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i3)) {
            bidi = new Bidi(cArr2, 0, null, 0, i3, layout.getParagraphDirection(layout.getLineForOffset(k(i2))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        arrayList2.set(i2, bidi);
        zArr[i2] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.f6555e;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f6555e = cArr2;
        return bidi;
    }

    public void f(Function1 function1) {
        int i2;
        synchronized (this.f6552a) {
            try {
                l0 l0Var = (l0) this.f6554d;
                this.f6554d = (l0) this.f6555e;
                this.f6555e = l0Var;
                AtomicInt atomicInt = (AtomicInt) this.f6553c;
                do {
                    i2 = atomicInt.get();
                } while (!atomicInt.compareAndSet(i2, ((((i2 >>> 27) & 15) + 1) & 15) << 27));
                int i3 = l0Var.b;
                for (int i4 = 0; i4 < i3; i4++) {
                    function1.invoke(l0Var.f(i4));
                }
                l0Var.d();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public z g() {
        return (z) this.b;
    }

    public float h(int i2, boolean z) {
        Layout layout = (Layout) this.f6552a;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i2));
        if (i2 > lineEnd) {
            i2 = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i2) : layout.getSecondaryHorizontal(i2);
    }

    public float i(int i2, boolean z, boolean z2) {
        int i3;
        int i4;
        Layout layout = (Layout) this.f6552a;
        if (!z2) {
            return h(i2, z);
        }
        int iV = s.v(layout, i2, z2);
        int lineStart = layout.getLineStart(iV);
        int lineEnd = layout.getLineEnd(iV);
        if (i2 != lineStart && i2 != lineEnd) {
            return h(i2, z);
        }
        if (i2 == 0 || i2 == layout.getText().length()) {
            return h(i2, z);
        }
        int iJ = j(i2, z2);
        boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(k(iJ))) == -1;
        int iN = n(lineEnd, lineStart);
        int iK = k(iJ);
        int i5 = lineStart - iK;
        int i6 = iN - iK;
        Bidi bidiE = e(iJ);
        Bidi bidiCreateLineBidi = bidiE != null ? bidiE.createLineBidi(i5, i6) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z || z3 == zIsRtlCharAt) {
                z3 = !z3;
            }
            return i2 == lineStart ? z3 : !z3 ? layout.getLineLeft(iV) : layout.getLineRight(iV);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        androidx.compose.ui.text.android.f[] fVarArr = new androidx.compose.ui.text.android.f[runCount];
        for (int i7 = 0; i7 < runCount; i7++) {
            fVarArr[i7] = new androidx.compose.ui.text.android.f(bidiCreateLineBidi.getRunStart(i7) + lineStart, bidiCreateLineBidi.getRunLimit(i7) + lineStart, bidiCreateLineBidi.getRunLevel(i7) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i8 = 0; i8 < runCount2; i8++) {
            bArr[i8] = (byte) bidiCreateLineBidi.getRunLevel(i8);
        }
        Bidi.reorderVisually(bArr, 0, fVarArr, 0, runCount);
        if (i2 == lineStart) {
            int i9 = 0;
            while (true) {
                if (i9 >= runCount) {
                    i4 = -1;
                    break;
                }
                if (fVarArr[i9].b() == i2) {
                    i4 = i9;
                    break;
                }
                i9++;
            }
            boolean z4 = (z || z3 == fVarArr[i4].c()) ? !z3 : z3;
            if (i4 == 0 && z4) {
                return layout.getLineLeft(iV);
            }
            if (i4 != runCount - 1 || z4) {
                return z4 ? layout.getPrimaryHorizontal(fVarArr[i4 - 1].b()) : layout.getPrimaryHorizontal(fVarArr[i4 + 1].b());
            }
            return layout.getLineRight(iV);
        }
        int iN2 = i2 > iN ? n(i2, lineStart) : i2;
        int i10 = 0;
        while (true) {
            if (i10 >= runCount) {
                i3 = -1;
                break;
            }
            if (fVarArr[i10].a() == iN2) {
                i3 = i10;
                break;
            }
            i10++;
        }
        boolean z5 = (z || z3 == fVarArr[i3].c()) ? z3 : !z3;
        if (i3 == 0 && z5) {
            return layout.getLineLeft(iV);
        }
        if (i3 != runCount - 1 || z5) {
            return z5 ? layout.getPrimaryHorizontal(fVarArr[i3 - 1].a()) : layout.getPrimaryHorizontal(fVarArr[i3 + 1].a());
        }
        return layout.getLineRight(iV);
    }

    public int j(int i2, boolean z) {
        ArrayList arrayList = (ArrayList) this.b;
        int iF = kotlin.collections.a0.f(arrayList, Integer.valueOf(i2));
        int i3 = iF < 0 ? -(iF + 1) : iF + 1;
        if (z && i3 > 0) {
            int i4 = i3 - 1;
            if (i2 == ((Number) arrayList.get(i4)).intValue()) {
                return i4;
            }
        }
        return i3;
    }

    public int k(int i2) {
        if (i2 == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.b).get(i2 - 1)).intValue();
    }

    public ViewStub l() {
        return (ViewStub) this.f6552a;
    }

    public boolean m() {
        return ((View) this.f6553c) != null;
    }

    public int n(int i2, int i3) {
        while (i2 > i3) {
            char cCharAt = ((Layout) this.f6552a).getText().charAt(i2 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((Intrinsics.f(cCharAt, 8192) < 0 || Intrinsics.f(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i2;
            }
            i2--;
        }
        return i2;
    }

    public void o(ViewStub.OnInflateListener onInflateListener) {
        if (((ViewStub) this.f6552a) != null) {
            this.f6554d = onInflateListener;
        }
    }

    public b() {
        this.f6552a = new Object();
        this.f6553c = new AtomicInt(0);
        this.f6554d = new l0();
        this.f6555e = new l0();
    }

    public b(ViewStub viewStub) {
        androidx.databinding.c0 c0Var = new androidx.databinding.c0(this);
        this.f6552a = viewStub;
        viewStub.setOnInflateListener(c0Var);
    }
}
