package androidx.compose.ui.text;

import com.google.mlkit.genai.common.GenAiException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {
    public static final androidx.work.impl.model.e A;
    public static final androidx.work.impl.model.e B;
    public static final androidx.work.impl.model.e C;
    public static final o0 D;
    public static final o0 E;
    public static final o0 F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8614a;
    public static final androidx.work.impl.model.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8623k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8624l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final androidx.work.impl.model.e f8625m;
    public static final androidx.work.impl.model.e n;
    public static final androidx.work.impl.model.e o;
    public static final androidx.work.impl.model.e p;
    public static final androidx.work.impl.model.e q;
    public static final o0 r;
    public static final o0 s;
    public static final o0 t;
    public static final o0 u;
    public static final androidx.work.impl.model.e v;
    public static final androidx.work.impl.model.e w;
    public static final o0 x;
    public static final o0 y;
    public static final o0 z;

    static {
        final int i2 = 1;
        final int i3 = 3;
        f8614a = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i2) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            arrayList.add(q0.a((f) list.get(i4), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i5 = 0; i5 < size2; i5++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i5), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i3));
        final int i4 = 8;
        final int i5 = 15;
        b = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i4) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            arrayList.add(q0.a((f) list.get(i6), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i7 = 0; i7 < size2; i7++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i7), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i5));
        final int i6 = 0;
        f8615c = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i6) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            arrayList.add(q0.a((f) list.get(i7), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i8 = 0; i8 < size2; i8++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i8), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i6));
        final int i7 = 26;
        final int i8 = 28;
        f8616d = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i7) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            arrayList.add(q0.a((f) list.get(i9), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i10), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i8));
        f8617e = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i8) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            arrayList.add(q0.a((f) list.get(i9), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i10), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(29));
        final int i9 = 6;
        final int i10 = 12;
        f8618f = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i9) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            arrayList.add(q0.a((f) list.get(i11), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i12 = 0; i12 < size2; i12++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i12), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i10));
        final int i11 = 17;
        final int i12 = 23;
        f8619g = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i11) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i13 = 0; i13 < size; i13++) {
                            arrayList.add(q0.a((f) list.get(i13), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i14), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i12));
        final int i13 = 27;
        f8620h = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i13) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i14 = 0; i14 < size; i14++) {
                            arrayList.add(q0.a((f) list.get(i14), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i15 = 0; i15 < size2; i15++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i15), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.k0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.graphics.a0 a0Var;
                androidx.compose.ui.graphics.a0 a0Var2;
                Object obj2 = null;
                switch (i6) {
                    case 0:
                        obj.getClass();
                        List list = (List) obj;
                        Object obj3 = list.get(0);
                        o0 o0Var = q0.s;
                        Boolean bool = Boolean.FALSE;
                        Intrinsics.e(obj3, bool);
                        androidx.compose.ui.text.style.j jVar = obj3 != null ? (androidx.compose.ui.text.style.j) o0Var.b.invoke(obj3) : null;
                        jVar.getClass();
                        int i14 = jVar.f8659a;
                        Object obj4 = list.get(1);
                        o0 o0Var2 = q0.t;
                        Intrinsics.e(obj4, bool);
                        androidx.compose.ui.text.style.l lVar = obj4 != null ? (androidx.compose.ui.text.style.l) o0Var2.b.invoke(obj4) : null;
                        lVar.getClass();
                        int i15 = lVar.f8663a;
                        Object obj5 = list.get(2);
                        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
                        o0 o0Var3 = q0.x;
                        Intrinsics.e(obj5, bool);
                        androidx.compose.ui.unit.o oVar = obj5 != null ? (androidx.compose.ui.unit.o) o0Var3.b.invoke(obj5) : null;
                        oVar.getClass();
                        long j2 = oVar.f8740a;
                        Object obj6 = list.get(3);
                        androidx.compose.ui.text.style.p pVar = androidx.compose.ui.text.style.p.f8667c;
                        androidx.compose.ui.text.style.p pVar2 = (Intrinsics.e(obj6, bool) || obj6 == null) ? null : (androidx.compose.ui.text.style.p) ((Function1) q0.f8625m.f12623c).invoke(obj6);
                        Object obj7 = list.get(4);
                        f0 f0Var = (Intrinsics.e(obj7, bool) || obj7 == null) ? null : (f0) ((Function1) s.b.f12623c).invoke(obj7);
                        Object obj8 = list.get(5);
                        androidx.compose.ui.text.style.i iVar = androidx.compose.ui.text.style.i.f8656d;
                        androidx.compose.ui.text.style.i iVar2 = (Intrinsics.e(obj8, bool) || obj8 == null) ? null : (androidx.compose.ui.text.style.i) ((Function1) q0.C.f12623c).invoke(obj8);
                        Object obj9 = list.get(6);
                        androidx.compose.ui.text.style.e eVar = (Intrinsics.e(obj9, bool) || obj9 == null) ? null : (androidx.compose.ui.text.style.e) ((Function1) s.f8630d.f12623c).invoke(obj9);
                        eVar.getClass();
                        int i16 = eVar.f8650a;
                        Object obj10 = list.get(7);
                        o0 o0Var4 = q0.u;
                        Intrinsics.e(obj10, bool);
                        androidx.compose.ui.text.style.d dVar = obj10 != null ? (androidx.compose.ui.text.style.d) o0Var4.b.invoke(obj10) : null;
                        dVar.getClass();
                        int i17 = dVar.f8648a;
                        Object obj11 = list.get(8);
                        androidx.work.impl.model.e eVar2 = s.f8631e;
                        if (!Intrinsics.e(obj11, bool) && obj11 != null) {
                            obj2 = (androidx.compose.ui.text.style.r) ((Function1) eVar2.f12623c).invoke(obj11);
                        }
                        return new c0(i14, i15, j2, pVar2, f0Var, iVar2, i16, i17, obj2);
                    default:
                        obj.getClass();
                        List list2 = (List) obj;
                        Object obj12 = list2.get(0);
                        int i18 = androidx.compose.ui.graphics.a0.f7016l;
                        Boolean bool2 = Boolean.FALSE;
                        Intrinsics.e(obj12, bool2);
                        if (obj12 != null) {
                            a0Var = obj12.equals(bool2) ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7015k) : new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(((Integer) obj12).intValue()));
                        } else {
                            a0Var = null;
                        }
                        a0Var.getClass();
                        long j3 = a0Var.f7017a;
                        Object obj13 = list2.get(1);
                        androidx.compose.ui.unit.p[] pVarArr2 = androidx.compose.ui.unit.o.b;
                        Function1 function1 = q0.x.b;
                        Intrinsics.e(obj13, bool2);
                        androidx.compose.ui.unit.o oVar2 = obj13 != null ? (androidx.compose.ui.unit.o) function1.invoke(obj13) : null;
                        oVar2.getClass();
                        long j4 = oVar2.f8740a;
                        Object obj14 = list2.get(2);
                        androidx.compose.ui.text.font.t tVar = androidx.compose.ui.text.font.t.b;
                        androidx.compose.ui.text.font.t tVar2 = (Intrinsics.e(obj14, bool2) || obj14 == null) ? null : (androidx.compose.ui.text.font.t) ((Function1) q0.n.f12623c).invoke(obj14);
                        Object obj15 = list2.get(3);
                        androidx.compose.ui.text.font.p pVar3 = (Intrinsics.e(obj15, bool2) || obj15 == null) ? null : (androidx.compose.ui.text.font.p) ((Function1) q0.v.f12623c).invoke(obj15);
                        Object obj16 = list2.get(4);
                        androidx.compose.ui.text.font.q qVar = (Intrinsics.e(obj16, bool2) || obj16 == null) ? null : (androidx.compose.ui.text.font.q) ((Function1) q0.w.f12623c).invoke(obj16);
                        Object obj17 = list2.get(6);
                        String str = obj17 != null ? (String) obj17 : null;
                        Object obj18 = list2.get(7);
                        Intrinsics.e(obj18, bool2);
                        androidx.compose.ui.unit.o oVar3 = obj18 != null ? (androidx.compose.ui.unit.o) function1.invoke(obj18) : null;
                        oVar3.getClass();
                        long j5 = oVar3.f8740a;
                        Object obj19 = list2.get(8);
                        androidx.compose.ui.text.style.a aVar = (Intrinsics.e(obj19, bool2) || obj19 == null) ? null : (androidx.compose.ui.text.style.a) ((Function1) q0.o.f12623c).invoke(obj19);
                        Object obj20 = list2.get(9);
                        androidx.compose.ui.text.style.o oVar4 = (Intrinsics.e(obj20, bool2) || obj20 == null) ? null : (androidx.compose.ui.text.style.o) ((Function1) q0.f8624l.f12623c).invoke(obj20);
                        Object obj21 = list2.get(10);
                        androidx.compose.ui.text.intl.b bVar = androidx.compose.ui.text.intl.b.f8544c;
                        androidx.compose.ui.text.intl.b bVar2 = (Intrinsics.e(obj21, bool2) || obj21 == null) ? null : (androidx.compose.ui.text.intl.b) ((Function1) q0.A.f12623c).invoke(obj21);
                        Object obj22 = list2.get(11);
                        Intrinsics.e(obj22, bool2);
                        if (obj22 != null) {
                            a0Var2 = obj22.equals(bool2) ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7015k) : new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(((Integer) obj22).intValue()));
                        } else {
                            a0Var2 = null;
                        }
                        a0Var2.getClass();
                        long j6 = a0Var2.f7017a;
                        Object obj23 = list2.get(12);
                        androidx.compose.ui.text.style.k kVar = (Intrinsics.e(obj23, bool2) || obj23 == null) ? null : (androidx.compose.ui.text.style.k) ((Function1) q0.f8623k.f12623c).invoke(obj23);
                        Object obj24 = list2.get(13);
                        androidx.compose.ui.graphics.y0 y0Var = androidx.compose.ui.graphics.y0.f7445d;
                        androidx.work.impl.model.e eVar3 = q0.q;
                        if (!Intrinsics.e(obj24, bool2) && obj24 != null) {
                            obj2 = (androidx.compose.ui.graphics.y0) ((Function1) eVar3.f12623c).invoke(obj24);
                        }
                        return new s0(j3, j4, tVar2, pVar3, qVar, null, str, j5, aVar, oVar4, bVar2, j6, kVar, obj2, 49184);
                }
            }
        });
        f8621i = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.l0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                        y0 y0Var = (y0) obj2;
                        s0 s0VarD = y0Var.d();
                        androidx.work.impl.model.e eVar = q0.f8621i;
                        return kotlin.collections.a0.e(q0.a(s0VarD, eVar, lVar), q0.a(y0Var.a(), eVar, lVar), q0.a(y0Var.b(), eVar, lVar), q0.a(y0Var.c(), eVar, lVar));
                    default:
                        androidx.compose.runtime.saveable.l lVar2 = (androidx.compose.runtime.saveable.l) obj;
                        s0 s0Var = (s0) obj2;
                        androidx.compose.ui.graphics.a0 a0Var = new androidx.compose.ui.graphics.a0(s0Var.f8633a.b());
                        o0 o0Var = q0.r;
                        Object objA = q0.a(a0Var, o0Var, lVar2);
                        androidx.compose.ui.unit.o oVar = new androidx.compose.ui.unit.o(s0Var.b);
                        o0 o0Var2 = q0.x;
                        Object objA2 = q0.a(oVar, o0Var2, lVar2);
                        androidx.compose.ui.text.font.t tVar = s0Var.f8634c;
                        androidx.compose.ui.text.font.t tVar2 = androidx.compose.ui.text.font.t.b;
                        Object objA3 = q0.a(tVar, q0.n, lVar2);
                        Object objA4 = q0.a(s0Var.f8635d, q0.v, lVar2);
                        Object objA5 = q0.a(s0Var.f8636e, q0.w, lVar2);
                        String str = s0Var.f8638g;
                        Object objA6 = q0.a(new androidx.compose.ui.unit.o(s0Var.f8639h), o0Var2, lVar2);
                        Object objA7 = q0.a(s0Var.f8640i, q0.o, lVar2);
                        Object objA8 = q0.a(s0Var.f8641j, q0.f8624l, lVar2);
                        androidx.compose.ui.text.intl.b bVar = s0Var.f8642k;
                        androidx.compose.ui.text.intl.b bVar2 = androidx.compose.ui.text.intl.b.f8544c;
                        Object objA9 = q0.a(bVar, q0.A, lVar2);
                        Object objA10 = q0.a(new androidx.compose.ui.graphics.a0(s0Var.f8643l), o0Var, lVar2);
                        Object objA11 = q0.a(s0Var.f8644m, q0.f8623k, lVar2);
                        androidx.compose.ui.graphics.y0 y0Var2 = s0Var.n;
                        androidx.compose.ui.graphics.y0 y0Var3 = androidx.compose.ui.graphics.y0.f7445d;
                        return kotlin.collections.a0.e(objA, objA2, objA3, objA4, objA5, -1, str, objA6, objA7, objA8, objA9, objA10, objA11, q0.a(y0Var2, q0.q, lVar2));
                }
            }
        }, new Function1() { // from class: androidx.compose.ui.text.k0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.graphics.a0 a0Var;
                androidx.compose.ui.graphics.a0 a0Var2;
                Object obj2 = null;
                switch (i2) {
                    case 0:
                        obj.getClass();
                        List list = (List) obj;
                        Object obj3 = list.get(0);
                        o0 o0Var = q0.s;
                        Boolean bool = Boolean.FALSE;
                        Intrinsics.e(obj3, bool);
                        androidx.compose.ui.text.style.j jVar = obj3 != null ? (androidx.compose.ui.text.style.j) o0Var.b.invoke(obj3) : null;
                        jVar.getClass();
                        int i14 = jVar.f8659a;
                        Object obj4 = list.get(1);
                        o0 o0Var2 = q0.t;
                        Intrinsics.e(obj4, bool);
                        androidx.compose.ui.text.style.l lVar = obj4 != null ? (androidx.compose.ui.text.style.l) o0Var2.b.invoke(obj4) : null;
                        lVar.getClass();
                        int i15 = lVar.f8663a;
                        Object obj5 = list.get(2);
                        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
                        o0 o0Var3 = q0.x;
                        Intrinsics.e(obj5, bool);
                        androidx.compose.ui.unit.o oVar = obj5 != null ? (androidx.compose.ui.unit.o) o0Var3.b.invoke(obj5) : null;
                        oVar.getClass();
                        long j2 = oVar.f8740a;
                        Object obj6 = list.get(3);
                        androidx.compose.ui.text.style.p pVar = androidx.compose.ui.text.style.p.f8667c;
                        androidx.compose.ui.text.style.p pVar2 = (Intrinsics.e(obj6, bool) || obj6 == null) ? null : (androidx.compose.ui.text.style.p) ((Function1) q0.f8625m.f12623c).invoke(obj6);
                        Object obj7 = list.get(4);
                        f0 f0Var = (Intrinsics.e(obj7, bool) || obj7 == null) ? null : (f0) ((Function1) s.b.f12623c).invoke(obj7);
                        Object obj8 = list.get(5);
                        androidx.compose.ui.text.style.i iVar = androidx.compose.ui.text.style.i.f8656d;
                        androidx.compose.ui.text.style.i iVar2 = (Intrinsics.e(obj8, bool) || obj8 == null) ? null : (androidx.compose.ui.text.style.i) ((Function1) q0.C.f12623c).invoke(obj8);
                        Object obj9 = list.get(6);
                        androidx.compose.ui.text.style.e eVar = (Intrinsics.e(obj9, bool) || obj9 == null) ? null : (androidx.compose.ui.text.style.e) ((Function1) s.f8630d.f12623c).invoke(obj9);
                        eVar.getClass();
                        int i16 = eVar.f8650a;
                        Object obj10 = list.get(7);
                        o0 o0Var4 = q0.u;
                        Intrinsics.e(obj10, bool);
                        androidx.compose.ui.text.style.d dVar = obj10 != null ? (androidx.compose.ui.text.style.d) o0Var4.b.invoke(obj10) : null;
                        dVar.getClass();
                        int i17 = dVar.f8648a;
                        Object obj11 = list.get(8);
                        androidx.work.impl.model.e eVar2 = s.f8631e;
                        if (!Intrinsics.e(obj11, bool) && obj11 != null) {
                            obj2 = (androidx.compose.ui.text.style.r) ((Function1) eVar2.f12623c).invoke(obj11);
                        }
                        return new c0(i14, i15, j2, pVar2, f0Var, iVar2, i16, i17, obj2);
                    default:
                        obj.getClass();
                        List list2 = (List) obj;
                        Object obj12 = list2.get(0);
                        int i18 = androidx.compose.ui.graphics.a0.f7016l;
                        Boolean bool2 = Boolean.FALSE;
                        Intrinsics.e(obj12, bool2);
                        if (obj12 != null) {
                            a0Var = obj12.equals(bool2) ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7015k) : new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(((Integer) obj12).intValue()));
                        } else {
                            a0Var = null;
                        }
                        a0Var.getClass();
                        long j3 = a0Var.f7017a;
                        Object obj13 = list2.get(1);
                        androidx.compose.ui.unit.p[] pVarArr2 = androidx.compose.ui.unit.o.b;
                        Function1 function1 = q0.x.b;
                        Intrinsics.e(obj13, bool2);
                        androidx.compose.ui.unit.o oVar2 = obj13 != null ? (androidx.compose.ui.unit.o) function1.invoke(obj13) : null;
                        oVar2.getClass();
                        long j4 = oVar2.f8740a;
                        Object obj14 = list2.get(2);
                        androidx.compose.ui.text.font.t tVar = androidx.compose.ui.text.font.t.b;
                        androidx.compose.ui.text.font.t tVar2 = (Intrinsics.e(obj14, bool2) || obj14 == null) ? null : (androidx.compose.ui.text.font.t) ((Function1) q0.n.f12623c).invoke(obj14);
                        Object obj15 = list2.get(3);
                        androidx.compose.ui.text.font.p pVar3 = (Intrinsics.e(obj15, bool2) || obj15 == null) ? null : (androidx.compose.ui.text.font.p) ((Function1) q0.v.f12623c).invoke(obj15);
                        Object obj16 = list2.get(4);
                        androidx.compose.ui.text.font.q qVar = (Intrinsics.e(obj16, bool2) || obj16 == null) ? null : (androidx.compose.ui.text.font.q) ((Function1) q0.w.f12623c).invoke(obj16);
                        Object obj17 = list2.get(6);
                        String str = obj17 != null ? (String) obj17 : null;
                        Object obj18 = list2.get(7);
                        Intrinsics.e(obj18, bool2);
                        androidx.compose.ui.unit.o oVar3 = obj18 != null ? (androidx.compose.ui.unit.o) function1.invoke(obj18) : null;
                        oVar3.getClass();
                        long j5 = oVar3.f8740a;
                        Object obj19 = list2.get(8);
                        androidx.compose.ui.text.style.a aVar = (Intrinsics.e(obj19, bool2) || obj19 == null) ? null : (androidx.compose.ui.text.style.a) ((Function1) q0.o.f12623c).invoke(obj19);
                        Object obj20 = list2.get(9);
                        androidx.compose.ui.text.style.o oVar4 = (Intrinsics.e(obj20, bool2) || obj20 == null) ? null : (androidx.compose.ui.text.style.o) ((Function1) q0.f8624l.f12623c).invoke(obj20);
                        Object obj21 = list2.get(10);
                        androidx.compose.ui.text.intl.b bVar = androidx.compose.ui.text.intl.b.f8544c;
                        androidx.compose.ui.text.intl.b bVar2 = (Intrinsics.e(obj21, bool2) || obj21 == null) ? null : (androidx.compose.ui.text.intl.b) ((Function1) q0.A.f12623c).invoke(obj21);
                        Object obj22 = list2.get(11);
                        Intrinsics.e(obj22, bool2);
                        if (obj22 != null) {
                            a0Var2 = obj22.equals(bool2) ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7015k) : new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(((Integer) obj22).intValue()));
                        } else {
                            a0Var2 = null;
                        }
                        a0Var2.getClass();
                        long j6 = a0Var2.f7017a;
                        Object obj23 = list2.get(12);
                        androidx.compose.ui.text.style.k kVar = (Intrinsics.e(obj23, bool2) || obj23 == null) ? null : (androidx.compose.ui.text.style.k) ((Function1) q0.f8623k.f12623c).invoke(obj23);
                        Object obj24 = list2.get(13);
                        androidx.compose.ui.graphics.y0 y0Var = androidx.compose.ui.graphics.y0.f7445d;
                        androidx.work.impl.model.e eVar3 = q0.q;
                        if (!Intrinsics.e(obj24, bool2) && obj24 != null) {
                            obj2 = (androidx.compose.ui.graphics.y0) ((Function1) eVar3.f12623c).invoke(obj24);
                        }
                        return new s0(j3, j4, tVar2, pVar3, qVar, null, str, j5, aVar, oVar4, bVar2, j6, kVar, obj2, 49184);
                }
            }
        });
        final int i14 = 2;
        f8622j = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.l0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i6) {
                    case 0:
                        androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                        y0 y0Var = (y0) obj2;
                        s0 s0VarD = y0Var.d();
                        androidx.work.impl.model.e eVar = q0.f8621i;
                        return kotlin.collections.a0.e(q0.a(s0VarD, eVar, lVar), q0.a(y0Var.a(), eVar, lVar), q0.a(y0Var.b(), eVar, lVar), q0.a(y0Var.c(), eVar, lVar));
                    default:
                        androidx.compose.runtime.saveable.l lVar2 = (androidx.compose.runtime.saveable.l) obj;
                        s0 s0Var = (s0) obj2;
                        androidx.compose.ui.graphics.a0 a0Var = new androidx.compose.ui.graphics.a0(s0Var.f8633a.b());
                        o0 o0Var = q0.r;
                        Object objA = q0.a(a0Var, o0Var, lVar2);
                        androidx.compose.ui.unit.o oVar = new androidx.compose.ui.unit.o(s0Var.b);
                        o0 o0Var2 = q0.x;
                        Object objA2 = q0.a(oVar, o0Var2, lVar2);
                        androidx.compose.ui.text.font.t tVar = s0Var.f8634c;
                        androidx.compose.ui.text.font.t tVar2 = androidx.compose.ui.text.font.t.b;
                        Object objA3 = q0.a(tVar, q0.n, lVar2);
                        Object objA4 = q0.a(s0Var.f8635d, q0.v, lVar2);
                        Object objA5 = q0.a(s0Var.f8636e, q0.w, lVar2);
                        String str = s0Var.f8638g;
                        Object objA6 = q0.a(new androidx.compose.ui.unit.o(s0Var.f8639h), o0Var2, lVar2);
                        Object objA7 = q0.a(s0Var.f8640i, q0.o, lVar2);
                        Object objA8 = q0.a(s0Var.f8641j, q0.f8624l, lVar2);
                        androidx.compose.ui.text.intl.b bVar = s0Var.f8642k;
                        androidx.compose.ui.text.intl.b bVar2 = androidx.compose.ui.text.intl.b.f8544c;
                        Object objA9 = q0.a(bVar, q0.A, lVar2);
                        Object objA10 = q0.a(new androidx.compose.ui.graphics.a0(s0Var.f8643l), o0Var, lVar2);
                        Object objA11 = q0.a(s0Var.f8644m, q0.f8623k, lVar2);
                        androidx.compose.ui.graphics.y0 y0Var2 = s0Var.n;
                        androidx.compose.ui.graphics.y0 y0Var3 = androidx.compose.ui.graphics.y0.f7445d;
                        return kotlin.collections.a0.e(objA, objA2, objA3, objA4, objA5, -1, str, objA6, objA7, objA8, objA9, objA10, objA11, q0.a(y0Var2, q0.q, lVar2));
                }
            }
        }, new j0(i14));
        Function2 function2 = new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i14) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i15 = 0; i15 < size; i15++) {
                            arrayList.add(q0.a((f) list.get(i15), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i16 = 0; i16 < size2; i16++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i16), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        };
        final int i15 = 4;
        f8623k = new androidx.work.impl.model.e(i2, function2, new j0(i15));
        final int i16 = 5;
        f8624l = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i3) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i17 = 0; i17 < size; i17++) {
                            arrayList.add(q0.a((f) list.get(i17), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i18), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i16));
        f8625m = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i15) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i17 = 0; i17 < size; i17++) {
                            arrayList.add(q0.a((f) list.get(i17), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i18), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i9));
        Function2 function3 = new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i16) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i17 = 0; i17 < size; i17++) {
                            arrayList.add(q0.a((f) list.get(i17), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i18 = 0; i18 < size2; i18++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i18), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        };
        final int i17 = 7;
        n = new androidx.work.impl.model.e(i2, function3, new j0(i17));
        o = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i17) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i18 = 0; i18 < size; i18++) {
                            arrayList.add(q0.a((f) list.get(i18), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i19 = 0; i19 < size2; i19++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i19), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i4));
        final int i18 = 9;
        p = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i18) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i19 = 0; i19 < size; i19++) {
                            arrayList.add(q0.a((f) list.get(i19), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i110 = 0; i110 < size2; i110++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i110), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i18));
        final int i19 = 10;
        q = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i19) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i19));
        r = new o0(m0.f8560a, n0.f8562a);
        final int i20 = 11;
        s = new o0(new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i20) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i20));
        final int i21 = 13;
        t = new o0(new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i10) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i21));
        Function2 function4 = new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i21) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        };
        final int i22 = 14;
        u = new o0(function4, new j0(i22));
        Function2 function5 = new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i22) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        };
        final int i23 = 16;
        v = new androidx.work.impl.model.e(i2, function5, new j0(i23));
        w = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i5) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i11));
        x = new o0(new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i23) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(18));
        final int i24 = 18;
        y = new o0(new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i24) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(19));
        final int i25 = 19;
        z = new o0(new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i25) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(20));
        final int i26 = 20;
        A = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i26) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(21));
        final int i27 = 21;
        B = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i27) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(22));
        final int i28 = 22;
        C = new androidx.work.impl.model.e(i2, new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i28) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(24));
        D = new o0(new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i12) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(25));
        final int i29 = 24;
        E = new o0(new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i29) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i7));
        final int i30 = 25;
        F = new o0(new Function2() { // from class: androidx.compose.ui.text.i0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnnotationType annotationType;
                Object objA;
                androidx.compose.runtime.saveable.l lVar = (androidx.compose.runtime.saveable.l) obj;
                switch (i30) {
                    case 0:
                        f fVar = (f) obj2;
                        Object obj3 = fVar.f8400a;
                        if (obj3 instanceof c0) {
                            annotationType = AnnotationType.Paragraph;
                        } else if (obj3 instanceof s0) {
                            annotationType = AnnotationType.Span;
                        } else if (obj3 instanceof e1) {
                            annotationType = AnnotationType.VerbatimTts;
                        } else if (obj3 instanceof d1) {
                            annotationType = AnnotationType.Url;
                        } else if (obj3 instanceof u) {
                            annotationType = AnnotationType.Link;
                        } else if (obj3 instanceof t) {
                            annotationType = AnnotationType.Clickable;
                        } else {
                            if (!(obj3 instanceof u0)) {
                                androidx.work.impl.model.p.k();
                                return null;
                            }
                            annotationType = AnnotationType.String;
                        }
                        switch (p0.f8566a[annotationType.ordinal()]) {
                            case 1:
                                obj3.getClass();
                                objA = q0.a((c0) obj3, q0.f8620h, lVar);
                                break;
                            case 2:
                                obj3.getClass();
                                objA = q0.a((s0) obj3, q0.f8621i, lVar);
                                break;
                            case 3:
                                obj3.getClass();
                                objA = q0.a((e1) obj3, q0.f8616d, lVar);
                                break;
                            case 4:
                                obj3.getClass();
                                objA = q0.a((d1) obj3, q0.f8617e, lVar);
                                break;
                            case 5:
                                obj3.getClass();
                                objA = q0.a((u) obj3, q0.f8618f, lVar);
                                break;
                            case 6:
                                obj3.getClass();
                                objA = q0.a((t) obj3, q0.f8619g, lVar);
                                break;
                            case 7:
                                obj3.getClass();
                                objA = ((u0) obj3).b();
                                break;
                            default:
                                androidx.work.impl.model.p.j();
                                return null;
                        }
                        return kotlin.collections.a0.e(annotationType, objA, Integer.valueOf(fVar.b), Integer.valueOf(fVar.f8401c), fVar.f8402d);
                    case 1:
                        h hVar = (h) obj2;
                        return kotlin.collections.a0.e(hVar.b, q0.a(hVar.f8469a, q0.b, lVar));
                    case 2:
                        return Integer.valueOf(((androidx.compose.ui.text.style.k) obj2).f8662a);
                    case 3:
                        androidx.compose.ui.text.style.o oVar = (androidx.compose.ui.text.style.o) obj2;
                        return kotlin.collections.a0.e(Float.valueOf(oVar.f8666a), Float.valueOf(oVar.b));
                    case 4:
                        androidx.compose.ui.text.style.p pVar = (androidx.compose.ui.text.style.p) obj2;
                        androidx.compose.ui.unit.o oVar2 = new androidx.compose.ui.unit.o(pVar.f8668a);
                        o0 o0Var = q0.x;
                        return kotlin.collections.a0.e(q0.a(oVar2, o0Var, lVar), q0.a(new androidx.compose.ui.unit.o(pVar.b), o0Var, lVar));
                    case 5:
                        return Integer.valueOf(((androidx.compose.ui.text.font.t) obj2).f8460a);
                    case 6:
                        u uVar = (u) obj2;
                        return kotlin.collections.a0.e(uVar.d(), q0.a(uVar.b(), q0.f8622j, lVar));
                    case 7:
                        return Float.valueOf(((androidx.compose.ui.text.style.a) obj2).f8645a);
                    case 8:
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i110 = 0; i110 < size; i110++) {
                            arrayList.add(q0.a((f) list.get(i110), q0.f8615c, lVar));
                        }
                        return arrayList;
                    case 9:
                        a1 a1Var = (a1) obj2;
                        return kotlin.collections.a0.e(Integer.valueOf((int) (a1Var.f8309a >> 32)), Integer.valueOf((int) (a1Var.f8309a & 4294967295L)));
                    case 10:
                        androidx.compose.ui.graphics.y0 y0Var = (androidx.compose.ui.graphics.y0) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.graphics.a0(y0Var.f7446a), q0.r, lVar), q0.a(new androidx.compose.ui.geometry.b(y0Var.b), q0.z, lVar), Float.valueOf(y0Var.f7447c));
                    case 11:
                        return Integer.valueOf(((androidx.compose.ui.text.style.j) obj2).f8659a);
                    case 12:
                        return Integer.valueOf(((androidx.compose.ui.text.style.l) obj2).f8663a);
                    case 13:
                        return Integer.valueOf(((androidx.compose.ui.text.style.d) obj2).f8648a);
                    case 14:
                        return Integer.valueOf(((androidx.compose.ui.text.font.p) obj2).f8446a);
                    case 15:
                        return Integer.valueOf(((androidx.compose.ui.text.font.q) obj2).f8447a);
                    case 16:
                        androidx.compose.ui.unit.o oVar3 = (androidx.compose.ui.unit.o) obj2;
                        return oVar3 != null ? androidx.compose.ui.unit.o.a(oVar3.f8740a, androidx.compose.ui.unit.o.f8739c) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(androidx.compose.ui.unit.o.c(oVar3.f8740a)), q0.a(new androidx.compose.ui.unit.p(androidx.compose.ui.unit.o.b(oVar3.f8740a)), q0.y, lVar));
                    case 17:
                        t tVar = (t) obj2;
                        return kotlin.collections.a0.e(tVar.d(), q0.a(tVar.b(), q0.f8622j, lVar));
                    case 18:
                        long j2 = ((androidx.compose.ui.unit.p) obj2).f8741a;
                        if (androidx.compose.ui.unit.p.a(j2, 8589934592L)) {
                            return 0;
                        }
                        if (androidx.compose.ui.unit.p.a(j2, 4294967296L)) {
                            return 1;
                        }
                        return Boolean.FALSE;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj2;
                        return bVar != null ? androidx.compose.ui.geometry.b.b(bVar.f6991a, 9205357640488583168L) : false ? Boolean.FALSE : kotlin.collections.a0.e(Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (bVar.f6991a & 4294967295L))));
                    case 20:
                        List list2 = ((androidx.compose.ui.text.intl.b) obj2).f8545a;
                        ArrayList arrayList2 = new ArrayList(list2.size());
                        int size2 = list2.size();
                        for (int i111 = 0; i111 < size2; i111++) {
                            arrayList2.add(q0.a((androidx.compose.ui.text.intl.a) list2.get(i111), q0.B, lVar));
                        }
                        return arrayList2;
                    case 21:
                        return ((androidx.compose.ui.text.intl.a) obj2).f8543a.toLanguageTag();
                    case 22:
                        androidx.compose.ui.text.style.i iVar = (androidx.compose.ui.text.style.i) obj2;
                        return kotlin.collections.a0.e(q0.a(new androidx.compose.ui.text.style.f(iVar.f8657a), q0.D, lVar), q0.a(new androidx.compose.ui.text.style.h(iVar.b), q0.E, lVar), q0.a(new androidx.compose.ui.text.style.g(iVar.f8658c), q0.F, lVar));
                    case 23:
                        return Float.valueOf(((androidx.compose.ui.text.style.f) obj2).f8653a);
                    case 24:
                        return Integer.valueOf(((androidx.compose.ui.text.style.h) obj2).f8655a);
                    case 25:
                        return Integer.valueOf(((androidx.compose.ui.text.style.g) obj2).f8654a);
                    case 26:
                        return ((e1) obj2).a();
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        c0 c0Var = (c0) obj2;
                        Object objA2 = q0.a(new androidx.compose.ui.text.style.j(c0Var.f8384a), q0.s, lVar);
                        Object objA3 = q0.a(new androidx.compose.ui.text.style.l(c0Var.b), q0.t, lVar);
                        Object objA4 = q0.a(new androidx.compose.ui.unit.o(c0Var.f8385c), q0.x, lVar);
                        androidx.compose.ui.text.style.p pVar2 = c0Var.f8386d;
                        androidx.compose.ui.text.style.p pVar3 = androidx.compose.ui.text.style.p.f8667c;
                        Object objA5 = q0.a(pVar2, q0.f8625m, lVar);
                        Object objA6 = q0.a(c0Var.f8387e, s.b, lVar);
                        androidx.compose.ui.text.style.i iVar2 = c0Var.f8388f;
                        androidx.compose.ui.text.style.i iVar3 = androidx.compose.ui.text.style.i.f8656d;
                        return kotlin.collections.a0.e(objA2, objA3, objA4, objA5, objA6, q0.a(iVar2, q0.C, lVar), q0.a(new androidx.compose.ui.text.style.e(c0Var.f8389g), s.f8630d, lVar), q0.a(new androidx.compose.ui.text.style.d(c0Var.f8390h), q0.u, lVar), q0.a(c0Var.f8391i, s.f8631e, lVar));
                    default:
                        return ((d1) obj2).a();
                }
            }
        }, new j0(i13));
    }

    public static final Object a(Object obj, androidx.compose.runtime.saveable.j jVar, androidx.compose.runtime.saveable.l lVar) {
        Object objA;
        return (obj == null || (objA = jVar.a(lVar, obj)) == null) ? Boolean.FALSE : objA;
    }
}
