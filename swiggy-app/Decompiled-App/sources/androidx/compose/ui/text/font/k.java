package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import androidx.collection.p0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes.dex */
public final class k implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f8436a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.foundation.text.input.internal.n f8437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f8438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.appcompat.app.w f8439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.foundation.w f8440f;

    public k(a aVar, b bVar) {
        androidx.compose.foundation.text.input.internal.n nVar = l.f8441a;
        o oVar = new o(l.b);
        androidx.appcompat.app.w wVar = new androidx.appcompat.app.w(6);
        this.f8436a = aVar;
        this.b = bVar;
        this.f8437c = nVar;
        this.f8438d = oVar;
        this.f8439e = wVar;
        this.f8440f = new androidx.compose.foundation.w(this, 10);
    }

    public final h0 a(final e0 e0Var) {
        final androidx.compose.foundation.text.input.internal.n nVar = this.f8437c;
        final int i2 = 0;
        Function1 function1 = new Function1() { // from class: androidx.compose.ui.text.font.j
            /* JADX WARN: Code duplicated, block: B:150:0x0264  */
            /* JADX WARN: Code duplicated, block: B:153:0x0275  */
            /* JADX WARN: Code duplicated, block: B:155:0x0284  */
            /* JADX WARN: Code duplicated, block: B:203:0x0373  */
            /* JADX WARN: Code duplicated, block: B:215:0x03a2  */
            /* JADX WARN: Code duplicated, block: B:218:0x03ae  */
            /* JADX WARN: Code duplicated, block: B:219:0x03b0  */
            /* JADX WARN: Code duplicated, block: B:220:0x03b7  */
            /* JADX WARN: Code duplicated, block: B:244:0x0126 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:253:0x0195 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:273:0x0287 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:62:0x0103  */
            /* JADX WARN: Code duplicated, block: B:65:0x0114  */
            /* JADX WARN: Code duplicated, block: B:67:0x0123  */
            /* JADX WARN: Code duplicated, block: B:89:0x0172  */
            /* JADX WARN: Code duplicated, block: B:92:0x0183  */
            /* JADX WARN: Code duplicated, block: B:94:0x0192  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Pair pair;
                g0 g0Var;
                Object f0Var;
                Object objInvoke;
                Object objInvoke2;
                List list;
                int size;
                int i3;
                Object obj2;
                int size2;
                int i4;
                Object obj3;
                int size3;
                int i5;
                Object obj4;
                z zVar;
                i iVar;
                int i6;
                t tVar;
                Typeface typefaceQ;
                g0 g0Var2;
                switch (i2) {
                    case 0:
                        k kVar = (k) this;
                        e0 e0Var2 = e0Var;
                        Function1 function2 = (Function1) obj;
                        o oVar = kVar.f8438d;
                        a aVar = kVar.f8436a;
                        androidx.compose.foundation.w wVar = kVar.f8440f;
                        oVar.getClass();
                        i iVar2 = e0Var2.f8424a;
                        if (iVar2 instanceof m) {
                            List list2 = ((m) iVar2).f8442f;
                            t tVar2 = e0Var2.b;
                            int i7 = e0Var2.f8425c;
                            ArrayList arrayList = new ArrayList(list2.size());
                            List list3 = list2;
                            int size4 = list3.size();
                            for (int i8 = 0; i8 < size4; i8++) {
                                Object obj5 = list2.get(i8);
                                b0 b0Var = (b0) obj5;
                                if (Intrinsics.e(b0Var.b, tVar2) && b0Var.f8415c == i7) {
                                    arrayList.add(obj5);
                                }
                            }
                            if (arrayList.isEmpty()) {
                                ArrayList arrayList2 = new ArrayList(list2.size());
                                int size5 = list3.size();
                                for (int i9 = 0; i9 < size5; i9++) {
                                    Object obj6 = list2.get(i9);
                                    if (((b0) obj6).f8415c == i7) {
                                        arrayList2.add(obj6);
                                    }
                                }
                                if (!arrayList2.isEmpty()) {
                                    list2 = arrayList2;
                                }
                                List list4 = list2;
                                int iCompareTo = tVar2.compareTo(t.b);
                                int i10 = tVar2.f8460a;
                                if (iCompareTo < 0) {
                                    List list5 = list4;
                                    int size6 = list5.size();
                                    t tVar3 = null;
                                    t tVar4 = null;
                                    for (int i11 = 0; i11 < size6; i11++) {
                                        t tVar5 = ((b0) list4.get(i11)).b;
                                        int i12 = tVar5.f8460a;
                                        if (Intrinsics.f(i12, i10) < 0) {
                                            if (tVar3 == null || Intrinsics.f(i12, tVar3.f8460a) > 0) {
                                                tVar3 = tVar5;
                                            }
                                        } else if (Intrinsics.f(i12, i10) <= 0) {
                                            tVar3 = tVar5;
                                            tVar4 = tVar3;
                                            if (tVar3 == null) {
                                                tVar3 = tVar4;
                                            }
                                            arrayList = new ArrayList(list4.size());
                                            size3 = list5.size();
                                            for (i5 = 0; i5 < size3; i5++) {
                                                obj4 = list4.get(i5);
                                                if (Intrinsics.e(((b0) obj4).b, tVar3)) {
                                                    arrayList.add(obj4);
                                                }
                                            }
                                        } else if (tVar4 == null || Intrinsics.f(i12, tVar4.f8460a) < 0) {
                                            tVar4 = tVar5;
                                        }
                                    }
                                    if (tVar3 == null) {
                                        tVar3 = tVar4;
                                    }
                                    arrayList = new ArrayList(list4.size());
                                    size3 = list5.size();
                                    while (i5 < size3) {
                                        obj4 = list4.get(i5);
                                        if (Intrinsics.e(((b0) obj4).b, tVar3)) {
                                            arrayList.add(obj4);
                                        }
                                    }
                                } else {
                                    t tVar6 = t.f8449c;
                                    if (tVar2.compareTo(tVar6) > 0) {
                                        List list6 = list4;
                                        int size7 = list6.size();
                                        t tVar7 = null;
                                        t tVar8 = null;
                                        for (int i13 = 0; i13 < size7; i13++) {
                                            t tVar9 = ((b0) list4.get(i13)).b;
                                            int i14 = tVar9.f8460a;
                                            if (Intrinsics.f(i14, i10) < 0) {
                                                if (tVar7 == null || Intrinsics.f(i14, tVar7.f8460a) > 0) {
                                                    tVar7 = tVar9;
                                                }
                                            } else if (Intrinsics.f(i14, i10) <= 0) {
                                                tVar7 = tVar9;
                                                tVar8 = tVar7;
                                                if (tVar8 != null) {
                                                    tVar7 = tVar8;
                                                }
                                                arrayList = new ArrayList(list4.size());
                                                size2 = list6.size();
                                                for (i4 = 0; i4 < size2; i4++) {
                                                    obj3 = list4.get(i4);
                                                    if (Intrinsics.e(((b0) obj3).b, tVar7)) {
                                                        arrayList.add(obj3);
                                                    }
                                                }
                                            } else if (tVar8 == null || Intrinsics.f(i14, tVar8.f8460a) < 0) {
                                                tVar8 = tVar9;
                                            }
                                        }
                                        if (tVar8 != null) {
                                            tVar7 = tVar8;
                                        }
                                        arrayList = new ArrayList(list4.size());
                                        size2 = list6.size();
                                        while (i4 < size2) {
                                            obj3 = list4.get(i4);
                                            if (Intrinsics.e(((b0) obj3).b, tVar7)) {
                                                arrayList.add(obj3);
                                            }
                                        }
                                    } else {
                                        List list7 = list4;
                                        int size8 = list7.size();
                                        t tVar10 = null;
                                        t tVar11 = null;
                                        int i15 = 0;
                                        while (true) {
                                            if (i15 < size8) {
                                                t tVar12 = ((b0) list4.get(i15)).b;
                                                list = list7;
                                                if (Intrinsics.f(tVar12.f8460a, tVar6.f8460a) <= 0) {
                                                    int i16 = tVar12.f8460a;
                                                    if (Intrinsics.f(i16, i10) < 0) {
                                                        if (tVar10 == null || Intrinsics.f(i16, tVar10.f8460a) > 0) {
                                                            tVar10 = tVar12;
                                                        }
                                                    } else if (Intrinsics.f(i16, i10) <= 0) {
                                                        tVar10 = tVar12;
                                                        tVar11 = tVar10;
                                                    } else if (tVar11 == null || Intrinsics.f(i16, tVar11.f8460a) < 0) {
                                                        tVar11 = tVar12;
                                                    }
                                                }
                                                i15++;
                                                list7 = list;
                                            } else {
                                                list = list7;
                                            }
                                        }
                                        if (tVar11 != null) {
                                            tVar10 = tVar11;
                                        }
                                        ArrayList arrayList3 = new ArrayList(list4.size());
                                        int size9 = list.size();
                                        for (int i17 = 0; i17 < size9; i17++) {
                                            Object obj7 = list4.get(i17);
                                            if (Intrinsics.e(((b0) obj7).b, tVar10)) {
                                                arrayList3.add(obj7);
                                            }
                                        }
                                        if (arrayList3.isEmpty()) {
                                            t tVar13 = t.f8449c;
                                            int size10 = list.size();
                                            t tVar14 = null;
                                            t tVar15 = null;
                                            for (int i18 = 0; i18 < size10; i18++) {
                                                t tVar16 = ((b0) list4.get(i18)).b;
                                                if (tVar13 == null || Intrinsics.f(tVar16.f8460a, tVar13.f8460a) >= 0) {
                                                    int i19 = tVar16.f8460a;
                                                    if (Intrinsics.f(i19, i10) < 0) {
                                                        if (tVar14 == null || Intrinsics.f(i19, tVar14.f8460a) > 0) {
                                                            tVar14 = tVar16;
                                                        }
                                                    } else if (Intrinsics.f(i19, i10) <= 0) {
                                                        tVar14 = tVar16;
                                                        tVar15 = tVar14;
                                                        if (tVar15 != null) {
                                                            tVar14 = tVar15;
                                                        }
                                                        arrayList = new ArrayList(list4.size());
                                                        size = list.size();
                                                        for (i3 = 0; i3 < size; i3++) {
                                                            obj2 = list4.get(i3);
                                                            if (Intrinsics.e(((b0) obj2).b, tVar14)) {
                                                                arrayList.add(obj2);
                                                            }
                                                        }
                                                    } else if (tVar15 == null || Intrinsics.f(i19, tVar15.f8460a) < 0) {
                                                        tVar15 = tVar16;
                                                    }
                                                }
                                            }
                                            if (tVar15 != null) {
                                                tVar14 = tVar15;
                                            }
                                            arrayList = new ArrayList(list4.size());
                                            size = list.size();
                                            while (i3 < size) {
                                                obj2 = list4.get(i3);
                                                if (Intrinsics.e(((b0) obj2).b, tVar14)) {
                                                    arrayList.add(obj2);
                                                }
                                            }
                                        } else {
                                            arrayList = arrayList3;
                                        }
                                    }
                                }
                            }
                            com.facebook.applinks.c cVar = oVar.f8445a;
                            if (arrayList.size() > 0) {
                                b0 b0Var2 = (b0) arrayList.get(0);
                                b0Var2.getClass();
                                synchronized (((com.moengage.firebase.a) cVar.f16242d)) {
                                    try {
                                        aVar.getClass();
                                        e eVar = new e(b0Var2);
                                        d dVar = (d) ((androidx.collection.w) cVar.b).get(eVar);
                                        if (dVar == null) {
                                            dVar = (d) ((p0) cVar.f16241c).g(eVar);
                                        }
                                        if (dVar != null) {
                                            objInvoke2 = dVar.f8421a;
                                        } else {
                                            try {
                                                Context context = aVar.f8412a;
                                                if (b0Var2 instanceof b0) {
                                                    Typeface typefaceA = androidx.core.content.res.m.a(context, b0Var2.f8414a);
                                                    typefaceA.getClass();
                                                    objInvoke = Build.VERSION.SDK_INT >= 26 ? d0.a(typefaceA, b0Var2.f8416d, context) : typefaceA;
                                                } else {
                                                    objInvoke = null;
                                                }
                                            } catch (Exception unused) {
                                                objInvoke = wVar.invoke(e0Var2);
                                            }
                                            cVar.getClass();
                                            aVar.getClass();
                                            e eVar2 = new e(b0Var2);
                                            synchronized (((com.moengage.firebase.a) cVar.f16242d)) {
                                                try {
                                                    if (objInvoke == null) {
                                                        ((p0) cVar.f16241c).m(eVar2, new d(null));
                                                    } else {
                                                        ((androidx.collection.w) cVar.b).put(eVar2, new d(objInvoke));
                                                    }
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                                break;
                                            }
                                            objInvoke2 = objInvoke;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                    break;
                                }
                                if (objInvoke2 == null) {
                                    objInvoke2 = wVar.invoke(e0Var2);
                                }
                                pair = new Pair(null, kotlin.jvm.internal.m.r0(e0Var2.f8426d, objInvoke2, b0Var2, e0Var2.b, e0Var2.f8425c));
                            } else {
                                pair = new Pair(null, wVar.invoke(e0Var2));
                            }
                            List list8 = (List) pair.f87263a;
                            Object obj8 = pair.b;
                            if (list8 == null) {
                                f0Var = new g0(obj8, true);
                            } else {
                                c cVar2 = new c(list8, obj8, e0Var2, oVar.f8445a, function2, aVar);
                                g0Var = null;
                                kotlinx.coroutines.n.w(oVar.b, null, CoroutineStart.UNDISPATCHED, new FontListFontFamilyTypefaceAdapter$resolve$1(cVar2, null), 1);
                                f0Var = new f0(cVar2);
                            }
                            if (f0Var == null) {
                                return f0Var;
                            }
                            zVar = (z) kVar.f8439e.f330a;
                            iVar = e0Var2.f8424a;
                            i6 = e0Var2.f8425c;
                            tVar = e0Var2.b;
                            if (iVar != null || (iVar instanceof f)) {
                                typefaceQ = zVar.q(tVar, i6);
                            } else {
                                if (!(iVar instanceof v)) {
                                    if (iVar instanceof w) {
                                        typefaceQ = ((w) iVar).a().D();
                                    } else {
                                        g0Var2 = g0Var;
                                    }
                                    if (g0Var2 != null) {
                                        return g0Var2;
                                    }
                                    defpackage.e.f("Could not load font");
                                    return g0Var;
                                }
                                typefaceQ = zVar.i((v) iVar, tVar, i6);
                            }
                            g0Var2 = new g0(typefaceQ, true);
                            if (g0Var2 != null) {
                                return g0Var2;
                            }
                            defpackage.e.f("Could not load font");
                            return g0Var;
                        }
                        f0Var = null;
                        g0Var = null;
                        if (f0Var == null) {
                            return f0Var;
                        }
                        zVar = (z) kVar.f8439e.f330a;
                        iVar = e0Var2.f8424a;
                        i6 = e0Var2.f8425c;
                        tVar = e0Var2.b;
                        if (iVar != null) {
                            typefaceQ = zVar.q(tVar, i6);
                            g0Var2 = new g0(typefaceQ, true);
                        } else {
                            typefaceQ = zVar.q(tVar, i6);
                            g0Var2 = new g0(typefaceQ, true);
                        }
                        if (g0Var2 != null) {
                            return g0Var2;
                        }
                        defpackage.e.f("Could not load font");
                        return g0Var;
                    default:
                        androidx.compose.foundation.text.input.internal.n nVar2 = (androidx.compose.foundation.text.input.internal.n) this;
                        e0 e0Var3 = e0Var;
                        h0 h0Var = (h0) obj;
                        synchronized (((com.moengage.firebase.a) nVar2.b)) {
                            try {
                                boolean zA = h0Var.a();
                                androidx.collection.w wVar2 = (androidx.collection.w) nVar2.f4810c;
                                if (zA) {
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        return Unit.f87273a;
                }
            }
        };
        synchronized (((com.moengage.firebase.a) nVar.b)) {
            h0 h0Var = (h0) ((androidx.collection.w) nVar.f4810c).get(e0Var);
            if (h0Var != null) {
                if (h0Var.a()) {
                    return h0Var;
                }
            }
            try {
                final int i3 = 1;
                h0 h0Var2 = (h0) function1.invoke(new Function1() { // from class: androidx.compose.ui.text.font.j
                    /* JADX WARN: Code duplicated, block: B:150:0x0264  */
                    /* JADX WARN: Code duplicated, block: B:153:0x0275  */
                    /* JADX WARN: Code duplicated, block: B:155:0x0284  */
                    /* JADX WARN: Code duplicated, block: B:203:0x0373  */
                    /* JADX WARN: Code duplicated, block: B:215:0x03a2  */
                    /* JADX WARN: Code duplicated, block: B:218:0x03ae  */
                    /* JADX WARN: Code duplicated, block: B:219:0x03b0  */
                    /* JADX WARN: Code duplicated, block: B:220:0x03b7  */
                    /* JADX WARN: Code duplicated, block: B:244:0x0126 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:253:0x0195 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:273:0x0287 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:62:0x0103  */
                    /* JADX WARN: Code duplicated, block: B:65:0x0114  */
                    /* JADX WARN: Code duplicated, block: B:67:0x0123  */
                    /* JADX WARN: Code duplicated, block: B:89:0x0172  */
                    /* JADX WARN: Code duplicated, block: B:92:0x0183  */
                    /* JADX WARN: Code duplicated, block: B:94:0x0192  */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Pair pair;
                        g0 g0Var;
                        Object f0Var;
                        Object objInvoke;
                        Object objInvoke2;
                        List list;
                        int size;
                        int i4;
                        Object obj2;
                        int size2;
                        int i5;
                        Object obj3;
                        int size3;
                        int i6;
                        Object obj4;
                        z zVar;
                        i iVar;
                        int i7;
                        t tVar;
                        Typeface typefaceQ;
                        g0 g0Var2;
                        switch (i3) {
                            case 0:
                                k kVar = (k) nVar;
                                e0 e0Var2 = e0Var;
                                Function1 function2 = (Function1) obj;
                                o oVar = kVar.f8438d;
                                a aVar = kVar.f8436a;
                                androidx.compose.foundation.w wVar = kVar.f8440f;
                                oVar.getClass();
                                i iVar2 = e0Var2.f8424a;
                                if (iVar2 instanceof m) {
                                    List list2 = ((m) iVar2).f8442f;
                                    t tVar2 = e0Var2.b;
                                    int i8 = e0Var2.f8425c;
                                    ArrayList arrayList = new ArrayList(list2.size());
                                    List list3 = list2;
                                    int size4 = list3.size();
                                    for (int i9 = 0; i9 < size4; i9++) {
                                        Object obj5 = list2.get(i9);
                                        b0 b0Var = (b0) obj5;
                                        if (Intrinsics.e(b0Var.b, tVar2) && b0Var.f8415c == i8) {
                                            arrayList.add(obj5);
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        ArrayList arrayList2 = new ArrayList(list2.size());
                                        int size5 = list3.size();
                                        for (int i10 = 0; i10 < size5; i10++) {
                                            Object obj6 = list2.get(i10);
                                            if (((b0) obj6).f8415c == i8) {
                                                arrayList2.add(obj6);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            list2 = arrayList2;
                                        }
                                        List list4 = list2;
                                        int iCompareTo = tVar2.compareTo(t.b);
                                        int i11 = tVar2.f8460a;
                                        if (iCompareTo < 0) {
                                            List list5 = list4;
                                            int size6 = list5.size();
                                            t tVar3 = null;
                                            t tVar4 = null;
                                            for (int i12 = 0; i12 < size6; i12++) {
                                                t tVar5 = ((b0) list4.get(i12)).b;
                                                int i13 = tVar5.f8460a;
                                                if (Intrinsics.f(i13, i11) < 0) {
                                                    if (tVar3 == null || Intrinsics.f(i13, tVar3.f8460a) > 0) {
                                                        tVar3 = tVar5;
                                                    }
                                                } else if (Intrinsics.f(i13, i11) <= 0) {
                                                    tVar3 = tVar5;
                                                    tVar4 = tVar3;
                                                    if (tVar3 == null) {
                                                        tVar3 = tVar4;
                                                    }
                                                    arrayList = new ArrayList(list4.size());
                                                    size3 = list5.size();
                                                    for (i6 = 0; i6 < size3; i6++) {
                                                        obj4 = list4.get(i6);
                                                        if (Intrinsics.e(((b0) obj4).b, tVar3)) {
                                                            arrayList.add(obj4);
                                                        }
                                                    }
                                                } else if (tVar4 == null || Intrinsics.f(i13, tVar4.f8460a) < 0) {
                                                    tVar4 = tVar5;
                                                }
                                            }
                                            if (tVar3 == null) {
                                                tVar3 = tVar4;
                                            }
                                            arrayList = new ArrayList(list4.size());
                                            size3 = list5.size();
                                            while (i6 < size3) {
                                                obj4 = list4.get(i6);
                                                if (Intrinsics.e(((b0) obj4).b, tVar3)) {
                                                    arrayList.add(obj4);
                                                }
                                            }
                                        } else {
                                            t tVar6 = t.f8449c;
                                            if (tVar2.compareTo(tVar6) > 0) {
                                                List list6 = list4;
                                                int size7 = list6.size();
                                                t tVar7 = null;
                                                t tVar8 = null;
                                                for (int i14 = 0; i14 < size7; i14++) {
                                                    t tVar9 = ((b0) list4.get(i14)).b;
                                                    int i15 = tVar9.f8460a;
                                                    if (Intrinsics.f(i15, i11) < 0) {
                                                        if (tVar7 == null || Intrinsics.f(i15, tVar7.f8460a) > 0) {
                                                            tVar7 = tVar9;
                                                        }
                                                    } else if (Intrinsics.f(i15, i11) <= 0) {
                                                        tVar7 = tVar9;
                                                        tVar8 = tVar7;
                                                        if (tVar8 != null) {
                                                            tVar7 = tVar8;
                                                        }
                                                        arrayList = new ArrayList(list4.size());
                                                        size2 = list6.size();
                                                        for (i5 = 0; i5 < size2; i5++) {
                                                            obj3 = list4.get(i5);
                                                            if (Intrinsics.e(((b0) obj3).b, tVar7)) {
                                                                arrayList.add(obj3);
                                                            }
                                                        }
                                                    } else if (tVar8 == null || Intrinsics.f(i15, tVar8.f8460a) < 0) {
                                                        tVar8 = tVar9;
                                                    }
                                                }
                                                if (tVar8 != null) {
                                                    tVar7 = tVar8;
                                                }
                                                arrayList = new ArrayList(list4.size());
                                                size2 = list6.size();
                                                while (i5 < size2) {
                                                    obj3 = list4.get(i5);
                                                    if (Intrinsics.e(((b0) obj3).b, tVar7)) {
                                                        arrayList.add(obj3);
                                                    }
                                                }
                                            } else {
                                                List list7 = list4;
                                                int size8 = list7.size();
                                                t tVar10 = null;
                                                t tVar11 = null;
                                                int i16 = 0;
                                                while (true) {
                                                    if (i16 < size8) {
                                                        t tVar12 = ((b0) list4.get(i16)).b;
                                                        list = list7;
                                                        if (Intrinsics.f(tVar12.f8460a, tVar6.f8460a) <= 0) {
                                                            int i17 = tVar12.f8460a;
                                                            if (Intrinsics.f(i17, i11) < 0) {
                                                                if (tVar10 == null || Intrinsics.f(i17, tVar10.f8460a) > 0) {
                                                                    tVar10 = tVar12;
                                                                }
                                                            } else if (Intrinsics.f(i17, i11) <= 0) {
                                                                tVar10 = tVar12;
                                                                tVar11 = tVar10;
                                                            } else if (tVar11 == null || Intrinsics.f(i17, tVar11.f8460a) < 0) {
                                                                tVar11 = tVar12;
                                                            }
                                                        }
                                                        i16++;
                                                        list7 = list;
                                                    } else {
                                                        list = list7;
                                                    }
                                                }
                                                if (tVar11 != null) {
                                                    tVar10 = tVar11;
                                                }
                                                ArrayList arrayList3 = new ArrayList(list4.size());
                                                int size9 = list.size();
                                                for (int i18 = 0; i18 < size9; i18++) {
                                                    Object obj7 = list4.get(i18);
                                                    if (Intrinsics.e(((b0) obj7).b, tVar10)) {
                                                        arrayList3.add(obj7);
                                                    }
                                                }
                                                if (arrayList3.isEmpty()) {
                                                    t tVar13 = t.f8449c;
                                                    int size10 = list.size();
                                                    t tVar14 = null;
                                                    t tVar15 = null;
                                                    for (int i19 = 0; i19 < size10; i19++) {
                                                        t tVar16 = ((b0) list4.get(i19)).b;
                                                        if (tVar13 == null || Intrinsics.f(tVar16.f8460a, tVar13.f8460a) >= 0) {
                                                            int i110 = tVar16.f8460a;
                                                            if (Intrinsics.f(i110, i11) < 0) {
                                                                if (tVar14 == null || Intrinsics.f(i110, tVar14.f8460a) > 0) {
                                                                    tVar14 = tVar16;
                                                                }
                                                            } else if (Intrinsics.f(i110, i11) <= 0) {
                                                                tVar14 = tVar16;
                                                                tVar15 = tVar14;
                                                                if (tVar15 != null) {
                                                                    tVar14 = tVar15;
                                                                }
                                                                arrayList = new ArrayList(list4.size());
                                                                size = list.size();
                                                                for (i4 = 0; i4 < size; i4++) {
                                                                    obj2 = list4.get(i4);
                                                                    if (Intrinsics.e(((b0) obj2).b, tVar14)) {
                                                                        arrayList.add(obj2);
                                                                    }
                                                                }
                                                            } else if (tVar15 == null || Intrinsics.f(i110, tVar15.f8460a) < 0) {
                                                                tVar15 = tVar16;
                                                            }
                                                        }
                                                    }
                                                    if (tVar15 != null) {
                                                        tVar14 = tVar15;
                                                    }
                                                    arrayList = new ArrayList(list4.size());
                                                    size = list.size();
                                                    while (i4 < size) {
                                                        obj2 = list4.get(i4);
                                                        if (Intrinsics.e(((b0) obj2).b, tVar14)) {
                                                            arrayList.add(obj2);
                                                        }
                                                    }
                                                } else {
                                                    arrayList = arrayList3;
                                                }
                                            }
                                        }
                                    }
                                    com.facebook.applinks.c cVar = oVar.f8445a;
                                    if (arrayList.size() > 0) {
                                        b0 b0Var2 = (b0) arrayList.get(0);
                                        b0Var2.getClass();
                                        synchronized (((com.moengage.firebase.a) cVar.f16242d)) {
                                            try {
                                                aVar.getClass();
                                                e eVar = new e(b0Var2);
                                                d dVar = (d) ((androidx.collection.w) cVar.b).get(eVar);
                                                if (dVar == null) {
                                                    dVar = (d) ((p0) cVar.f16241c).g(eVar);
                                                }
                                                if (dVar != null) {
                                                    objInvoke2 = dVar.f8421a;
                                                } else {
                                                    try {
                                                        Context context = aVar.f8412a;
                                                        if (b0Var2 instanceof b0) {
                                                            Typeface typefaceA = androidx.core.content.res.m.a(context, b0Var2.f8414a);
                                                            typefaceA.getClass();
                                                            objInvoke = Build.VERSION.SDK_INT >= 26 ? d0.a(typefaceA, b0Var2.f8416d, context) : typefaceA;
                                                        } else {
                                                            objInvoke = null;
                                                        }
                                                    } catch (Exception unused) {
                                                        objInvoke = wVar.invoke(e0Var2);
                                                    }
                                                    cVar.getClass();
                                                    aVar.getClass();
                                                    e eVar2 = new e(b0Var2);
                                                    synchronized (((com.moengage.firebase.a) cVar.f16242d)) {
                                                        try {
                                                            if (objInvoke == null) {
                                                                ((p0) cVar.f16241c).m(eVar2, new d(null));
                                                            } else {
                                                                ((androidx.collection.w) cVar.b).put(eVar2, new d(objInvoke));
                                                            }
                                                        } catch (Throwable th) {
                                                            throw th;
                                                        }
                                                        break;
                                                    }
                                                    objInvoke2 = objInvoke;
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                            break;
                                        }
                                        if (objInvoke2 == null) {
                                            objInvoke2 = wVar.invoke(e0Var2);
                                        }
                                        pair = new Pair(null, kotlin.jvm.internal.m.r0(e0Var2.f8426d, objInvoke2, b0Var2, e0Var2.b, e0Var2.f8425c));
                                    } else {
                                        pair = new Pair(null, wVar.invoke(e0Var2));
                                    }
                                    List list8 = (List) pair.f87263a;
                                    Object obj8 = pair.b;
                                    if (list8 == null) {
                                        f0Var = new g0(obj8, true);
                                    } else {
                                        c cVar2 = new c(list8, obj8, e0Var2, oVar.f8445a, function2, aVar);
                                        g0Var = null;
                                        kotlinx.coroutines.n.w(oVar.b, null, CoroutineStart.UNDISPATCHED, new FontListFontFamilyTypefaceAdapter$resolve$1(cVar2, null), 1);
                                        f0Var = new f0(cVar2);
                                    }
                                    if (f0Var == null) {
                                        return f0Var;
                                    }
                                    zVar = (z) kVar.f8439e.f330a;
                                    iVar = e0Var2.f8424a;
                                    i7 = e0Var2.f8425c;
                                    tVar = e0Var2.b;
                                    if (iVar != null || (iVar instanceof f)) {
                                        typefaceQ = zVar.q(tVar, i7);
                                    } else {
                                        if (!(iVar instanceof v)) {
                                            if (iVar instanceof w) {
                                                typefaceQ = ((w) iVar).a().D();
                                            } else {
                                                g0Var2 = g0Var;
                                            }
                                            if (g0Var2 != null) {
                                                return g0Var2;
                                            }
                                            defpackage.e.f("Could not load font");
                                            return g0Var;
                                        }
                                        typefaceQ = zVar.i((v) iVar, tVar, i7);
                                    }
                                    g0Var2 = new g0(typefaceQ, true);
                                    if (g0Var2 != null) {
                                        return g0Var2;
                                    }
                                    defpackage.e.f("Could not load font");
                                    return g0Var;
                                }
                                f0Var = null;
                                g0Var = null;
                                if (f0Var == null) {
                                    return f0Var;
                                }
                                zVar = (z) kVar.f8439e.f330a;
                                iVar = e0Var2.f8424a;
                                i7 = e0Var2.f8425c;
                                tVar = e0Var2.b;
                                if (iVar != null) {
                                    typefaceQ = zVar.q(tVar, i7);
                                    g0Var2 = new g0(typefaceQ, true);
                                } else {
                                    typefaceQ = zVar.q(tVar, i7);
                                    g0Var2 = new g0(typefaceQ, true);
                                }
                                if (g0Var2 != null) {
                                    return g0Var2;
                                }
                                defpackage.e.f("Could not load font");
                                return g0Var;
                            default:
                                androidx.compose.foundation.text.input.internal.n nVar2 = (androidx.compose.foundation.text.input.internal.n) nVar;
                                e0 e0Var3 = e0Var;
                                h0 h0Var3 = (h0) obj;
                                synchronized (((com.moengage.firebase.a) nVar2.b)) {
                                    try {
                                        boolean zA = h0Var3.a();
                                        androidx.collection.w wVar2 = (androidx.collection.w) nVar2.f4810c;
                                        if (zA) {
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                                return Unit.f87273a;
                        }
                    }
                });
                synchronized (((com.moengage.firebase.a) nVar.b)) {
                    if (((androidx.collection.w) nVar.f4810c).get(e0Var) == null && h0Var2.a()) {
                        ((androidx.collection.w) nVar.f4810c).put(e0Var, h0Var2);
                    }
                }
                return h0Var2;
            } catch (Exception e2) {
                kotlinx.io.a.l("Could not load font", e2);
                return null;
            }
        }
    }

    public final h0 b(i iVar, t tVar, int i2, int i3) {
        b bVar = this.b;
        bVar.getClass();
        int i4 = bVar.f8413a;
        t tVar2 = (i4 == 0 || i4 == Integer.MAX_VALUE) ? tVar : new t(kotlin.ranges.r.d(tVar.f8460a + i4, 1, 1000));
        this.f8436a.getClass();
        return a(new e0(iVar, tVar2, i2, i3, null));
    }
}
