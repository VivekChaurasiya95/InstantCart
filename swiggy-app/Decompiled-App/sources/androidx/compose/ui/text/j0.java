package androidx.compose.ui.text;

import com.google.mlkit.genai.common.GenAiException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8550a;

    public /* synthetic */ j0(int i2) {
        this.f8550a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        f fVar;
        androidx.compose.ui.graphics.a0 a0Var;
        int i2 = 0;
        c0 c0Var = null;
        y0Var = null;
        y0 y0Var = null;
        y0Var = null;
        y0 y0Var2 = null;
        s0Var = null;
        s0 s0Var = null;
        tVar = null;
        t tVar = null;
        uVar = null;
        u uVar = null;
        d1Var = null;
        d1 d1Var = null;
        e1Var = null;
        e1 e1Var = null;
        s0Var = null;
        s0 s0Var2 = null;
        c0Var = null;
        switch (this.f8550a) {
            case 0:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                AnnotationType annotationType = obj2 != null ? (AnnotationType) obj2 : null;
                annotationType.getClass();
                Object obj3 = list.get(2);
                Integer num = obj3 != null ? (Integer) obj3 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj4 = list.get(3);
                Integer num2 = obj4 != null ? (Integer) obj4 : null;
                num2.getClass();
                int iIntValue2 = num2.intValue();
                Object obj5 = list.get(4);
                String str = obj5 != null ? (String) obj5 : null;
                str.getClass();
                switch (p0.f8566a[annotationType.ordinal()]) {
                    case 1:
                        Object obj6 = list.get(1);
                        androidx.work.impl.model.e eVar = q0.f8620h;
                        if (!Intrinsics.e(obj6, Boolean.FALSE) && obj6 != null) {
                            c0Var = (c0) ((Function1) eVar.f12623c).invoke(obj6);
                        }
                        c0Var.getClass();
                        fVar = new f(str, iIntValue, iIntValue2, c0Var);
                        break;
                    case 2:
                        Object obj7 = list.get(1);
                        androidx.work.impl.model.e eVar2 = q0.f8621i;
                        if (!Intrinsics.e(obj7, Boolean.FALSE) && obj7 != null) {
                            s0Var2 = (s0) ((Function1) eVar2.f12623c).invoke(obj7);
                        }
                        s0Var2.getClass();
                        fVar = new f(str, iIntValue, iIntValue2, s0Var2);
                        break;
                    case 3:
                        Object obj8 = list.get(1);
                        androidx.work.impl.model.e eVar3 = q0.f8616d;
                        if (!Intrinsics.e(obj8, Boolean.FALSE) && obj8 != null) {
                            e1Var = (e1) ((Function1) eVar3.f12623c).invoke(obj8);
                        }
                        e1Var.getClass();
                        fVar = new f(str, iIntValue, iIntValue2, e1Var);
                        break;
                    case 4:
                        Object obj9 = list.get(1);
                        androidx.work.impl.model.e eVar4 = q0.f8617e;
                        if (!Intrinsics.e(obj9, Boolean.FALSE) && obj9 != null) {
                            d1Var = (d1) ((Function1) eVar4.f12623c).invoke(obj9);
                        }
                        d1Var.getClass();
                        fVar = new f(str, iIntValue, iIntValue2, d1Var);
                        break;
                    case 5:
                        Object obj10 = list.get(1);
                        androidx.work.impl.model.e eVar5 = q0.f8618f;
                        if (!Intrinsics.e(obj10, Boolean.FALSE) && obj10 != null) {
                            uVar = (u) ((Function1) eVar5.f12623c).invoke(obj10);
                        }
                        uVar.getClass();
                        fVar = new f(str, iIntValue, iIntValue2, uVar);
                        break;
                    case 6:
                        Object obj11 = list.get(1);
                        androidx.work.impl.model.e eVar6 = q0.f8619g;
                        if (!Intrinsics.e(obj11, Boolean.FALSE) && obj11 != null) {
                            tVar = (t) ((Function1) eVar6.f12623c).invoke(obj11);
                        }
                        tVar.getClass();
                        fVar = new f(str, iIntValue, iIntValue2, tVar);
                        break;
                    case 7:
                        Object obj12 = list.get(1);
                        String str2 = obj12 != null ? (String) obj12 : null;
                        str2.getClass();
                        fVar = new f(str, iIntValue, iIntValue2, u0.a(str2));
                        break;
                    default:
                        androidx.work.impl.model.p.j();
                        return null;
                }
                return fVar;
            case 1:
                return Boolean.valueOf(!(((b) obj) instanceof c0));
            case 2:
                obj.getClass();
                List list2 = (List) obj;
                Object obj13 = list2.get(0);
                Function1 function1 = (Function1) q0.f8621i.f12623c;
                Boolean bool = Boolean.FALSE;
                s0 s0Var3 = (Intrinsics.e(obj13, bool) || obj13 == null) ? null : (s0) function1.invoke(obj13);
                Object obj14 = list2.get(1);
                s0 s0Var4 = (Intrinsics.e(obj14, bool) || obj14 == null) ? null : (s0) function1.invoke(obj14);
                Object obj15 = list2.get(2);
                s0 s0Var5 = (Intrinsics.e(obj15, bool) || obj15 == null) ? null : (s0) function1.invoke(obj15);
                Object obj16 = list2.get(3);
                if (!Intrinsics.e(obj16, bool) && obj16 != null) {
                    s0Var = (s0) function1.invoke(obj16);
                }
                return new y0(s0Var3, s0Var4, s0Var5, s0Var);
            case 3:
                obj.getClass();
                List list3 = (List) obj;
                Object obj17 = list3.get(1);
                List list4 = (Intrinsics.e(obj17, Boolean.FALSE) || obj17 == null) ? null : (List) ((Function1) q0.b.f12623c).invoke(obj17);
                Object obj18 = list3.get(0);
                String str3 = obj18 != null ? (String) obj18 : null;
                str3.getClass();
                return new h(list4, str3);
            case 4:
                obj.getClass();
                return new androidx.compose.ui.text.style.k(((Integer) obj).intValue());
            case 5:
                obj.getClass();
                List list5 = (List) obj;
                return new androidx.compose.ui.text.style.o(((Number) list5.get(0)).floatValue(), ((Number) list5.get(1)).floatValue());
            case 6:
                obj.getClass();
                List list6 = (List) obj;
                Object obj19 = list6.get(0);
                androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
                Function1 function2 = q0.x.b;
                Boolean bool2 = Boolean.FALSE;
                Intrinsics.e(obj19, bool2);
                androidx.compose.ui.unit.o oVar = obj19 != null ? (androidx.compose.ui.unit.o) function2.invoke(obj19) : null;
                oVar.getClass();
                long j2 = oVar.f8740a;
                Object obj20 = list6.get(1);
                Intrinsics.e(obj20, bool2);
                androidx.compose.ui.unit.o oVar2 = obj20 != null ? (androidx.compose.ui.unit.o) function2.invoke(obj20) : null;
                oVar2.getClass();
                return new androidx.compose.ui.text.style.p(j2, oVar2.f8740a);
            case 7:
                obj.getClass();
                return new androidx.compose.ui.text.font.t(((Integer) obj).intValue());
            case 8:
                obj.getClass();
                return new androidx.compose.ui.text.style.a(((Float) obj).floatValue());
            case 9:
                obj.getClass();
                List list7 = (List) obj;
                Object obj21 = list7.get(0);
                Integer num3 = obj21 != null ? (Integer) obj21 : null;
                num3.getClass();
                int iIntValue3 = num3.intValue();
                Object obj22 = list7.get(1);
                Integer num4 = obj22 != null ? (Integer) obj22 : null;
                num4.getClass();
                return new a1(com.facebook.appevents.j.e(iIntValue3, num4.intValue()));
            case 10:
                obj.getClass();
                List list8 = (List) obj;
                Object obj23 = list8.get(0);
                int i3 = androidx.compose.ui.graphics.a0.f7016l;
                Boolean bool3 = Boolean.FALSE;
                Intrinsics.e(obj23, bool3);
                if (obj23 != null) {
                    a0Var = Intrinsics.e(obj23, Boolean.FALSE) ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7015k) : new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(((Integer) obj23).intValue()));
                } else {
                    a0Var = null;
                }
                a0Var.getClass();
                long j3 = a0Var.f7017a;
                Object obj24 = list8.get(1);
                o0 o0Var = q0.z;
                Intrinsics.e(obj24, bool3);
                androidx.compose.ui.geometry.b bVar = obj24 != null ? (androidx.compose.ui.geometry.b) o0Var.b.invoke(obj24) : null;
                bVar.getClass();
                long j4 = bVar.f6991a;
                Object obj25 = list8.get(2);
                Float f2 = obj25 != null ? (Float) obj25 : null;
                f2.getClass();
                return new androidx.compose.ui.graphics.y0(f2.floatValue(), j3, j4);
            case 11:
                obj.getClass();
                return new androidx.compose.ui.text.style.j(((Integer) obj).intValue());
            case 12:
                obj.getClass();
                List list9 = (List) obj;
                Object obj26 = list9.get(0);
                String str4 = obj26 != null ? (String) obj26 : null;
                str4.getClass();
                Object obj27 = list9.get(1);
                androidx.work.impl.model.e eVar7 = q0.f8622j;
                if (!Intrinsics.e(obj27, Boolean.FALSE) && obj27 != null) {
                    y0Var2 = (y0) ((Function1) eVar7.f12623c).invoke(obj27);
                }
                return new u(str4, y0Var2);
            case 13:
                obj.getClass();
                return new androidx.compose.ui.text.style.l(((Integer) obj).intValue());
            case 14:
                obj.getClass();
                return new androidx.compose.ui.text.style.d(((Integer) obj).intValue());
            case 15:
                obj.getClass();
                List list10 = (List) obj;
                ArrayList arrayList = new ArrayList(list10.size());
                int size = list10.size();
                while (i2 < size) {
                    Object obj28 = list10.get(i2);
                    f fVar2 = (Intrinsics.e(obj28, Boolean.FALSE) || obj28 == null) ? null : (f) ((Function1) q0.f8615c.f12623c).invoke(obj28);
                    fVar2.getClass();
                    arrayList.add(fVar2);
                    i2++;
                }
                return arrayList;
            case 16:
                obj.getClass();
                return new androidx.compose.ui.text.font.p(((Integer) obj).intValue());
            case 17:
                obj.getClass();
                return new androidx.compose.ui.text.font.q(((Integer) obj).intValue());
            case 18:
                Boolean bool4 = Boolean.FALSE;
                if (Intrinsics.e(obj, bool4)) {
                    return new androidx.compose.ui.unit.o(androidx.compose.ui.unit.o.f8739c);
                }
                obj.getClass();
                List list11 = (List) obj;
                Object obj29 = list11.get(0);
                Float f3 = obj29 != null ? (Float) obj29 : null;
                f3.getClass();
                float fFloatValue = f3.floatValue();
                Object obj30 = list11.get(1);
                o0 o0Var2 = q0.y;
                Intrinsics.e(obj30, bool4);
                androidx.compose.ui.unit.p pVar = obj30 != null ? (androidx.compose.ui.unit.p) o0Var2.b.invoke(obj30) : null;
                pVar.getClass();
                return new androidx.compose.ui.unit.o(com.google.android.gms.dynamite.f.F0(pVar.f8741a, fFloatValue));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (Intrinsics.e(obj, 0)) {
                    return new androidx.compose.ui.unit.p(8589934592L);
                }
                return Intrinsics.e(obj, 1) ? new androidx.compose.ui.unit.p(4294967296L) : new androidx.compose.ui.unit.p(0L);
            case 20:
                if (Intrinsics.e(obj, Boolean.FALSE)) {
                    return new androidx.compose.ui.geometry.b(9205357640488583168L);
                }
                obj.getClass();
                List list12 = (List) obj;
                Object obj31 = list12.get(0);
                Float f4 = obj31 != null ? (Float) obj31 : null;
                f4.getClass();
                float fFloatValue2 = f4.floatValue();
                Object obj32 = list12.get(1);
                Float f5 = obj32 != null ? (Float) obj32 : null;
                f5.getClass();
                return new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(f5.floatValue())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloatValue2)) << 32));
            case 21:
                obj.getClass();
                List list13 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list13.size());
                int size2 = list13.size();
                while (i2 < size2) {
                    Object obj33 = list13.get(i2);
                    androidx.compose.ui.text.intl.a aVar = (Intrinsics.e(obj33, Boolean.FALSE) || obj33 == null) ? null : (androidx.compose.ui.text.intl.a) ((Function1) q0.B.f12623c).invoke(obj33);
                    aVar.getClass();
                    arrayList2.add(aVar);
                    i2++;
                }
                return new androidx.compose.ui.text.intl.b(arrayList2);
            case 22:
                obj.getClass();
                return new androidx.compose.ui.text.intl.a(androidx.camera.core.c.e((String) obj));
            case 23:
                obj.getClass();
                List list14 = (List) obj;
                Object obj34 = list14.get(0);
                String str5 = obj34 != null ? (String) obj34 : null;
                str5.getClass();
                Object obj35 = list14.get(1);
                androidx.work.impl.model.e eVar8 = q0.f8622j;
                if (!Intrinsics.e(obj35, Boolean.FALSE) && obj35 != null) {
                    y0Var = (y0) ((Function1) eVar8.f12623c).invoke(obj35);
                }
                return new t(str5, y0Var);
            case 24:
                obj.getClass();
                List list15 = (List) obj;
                Object obj36 = list15.get(0);
                float f6 = androidx.compose.ui.text.style.f.b;
                o0 o0Var3 = q0.D;
                Boolean bool5 = Boolean.FALSE;
                Intrinsics.e(obj36, bool5);
                androidx.compose.ui.text.style.f fVar3 = obj36 != null ? (androidx.compose.ui.text.style.f) o0Var3.b.invoke(obj36) : null;
                fVar3.getClass();
                float f7 = fVar3.f8653a;
                Object obj37 = list15.get(1);
                o0 o0Var4 = q0.E;
                Intrinsics.e(obj37, bool5);
                androidx.compose.ui.text.style.h hVar = obj37 != null ? (androidx.compose.ui.text.style.h) o0Var4.b.invoke(obj37) : null;
                hVar.getClass();
                int i4 = hVar.f8655a;
                Object obj38 = list15.get(2);
                o0 o0Var5 = q0.F;
                Intrinsics.e(obj38, bool5);
                androidx.compose.ui.text.style.g gVar = obj38 != null ? (androidx.compose.ui.text.style.g) o0Var5.b.invoke(obj38) : null;
                gVar.getClass();
                return new androidx.compose.ui.text.style.i(f7, i4, gVar.f8654a);
            case 25:
                obj.getClass();
                float fFloatValue3 = ((Float) obj).floatValue();
                androidx.compose.ui.text.style.f.a(fFloatValue3);
                return new androidx.compose.ui.text.style.f(fFloatValue3);
            case 26:
                obj.getClass();
                return new androidx.compose.ui.text.style.h(((Integer) obj).intValue());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                obj.getClass();
                return new androidx.compose.ui.text.style.g(((Integer) obj).intValue());
            case 28:
                String str6 = obj != null ? (String) obj : null;
                str6.getClass();
                return new e1(str6);
            default:
                String str7 = obj != null ? (String) obj : null;
                str7.getClass();
                return new d1(str7);
        }
    }
}
