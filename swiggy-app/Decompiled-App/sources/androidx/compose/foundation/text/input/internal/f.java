package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.m2;
import androidx.compose.foundation.text.selection.f0;
import androidx.compose.foundation.text.selection.p0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.y;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.network.interceptors.v;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4804a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(kotlinx.coroutines.sync.c cVar, kotlinx.coroutines.sync.b bVar) {
        this.f4804a = 5;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        Object failure;
        int i2 = this.f4804a;
        boolean z = false;
        z = false;
        z = false;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                g gVar = (g) obj4;
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                if (!zBooleanValue) {
                    iIntValue = gVar.v.a(iIntValue);
                }
                if (!zBooleanValue) {
                    iIntValue2 = gVar.v.a(iIntValue2);
                }
                if (gVar.u) {
                    long j2 = gVar.r.b;
                    int i3 = a1.f8308c;
                    if (iIntValue != ((int) (j2 >> 32)) || iIntValue2 != ((int) (j2 & 4294967295L))) {
                        if (Math.min(iIntValue, iIntValue2) < 0 || Math.max(iIntValue, iIntValue2) > gVar.r.f8540a.b.length()) {
                            p0 p0Var = gVar.w;
                            p0Var.u(false);
                            p0Var.r(HandleState.None);
                        } else {
                            if (zBooleanValue || iIntValue == iIntValue2) {
                                p0 p0Var2 = gVar.w;
                                p0Var2.u(false);
                                p0Var2.r(HandleState.None);
                            } else {
                                gVar.w.h(true);
                            }
                            gVar.s.v.invoke(new y(gVar.r.f8540a, com.facebook.appevents.j.e(iIntValue, iIntValue2), (a1) null));
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                final p0 p0Var3 = (p0) obj4;
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj;
                ((Integer) obj3).getClass();
                i0 i0Var = (i0) ((androidx.compose.runtime.m) obj2);
                i0Var.j0(1980580247);
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                Object objU = i0Var.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                Object obj5 = objU;
                if (objU == w0Var) {
                    h1 h1VarP = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.m(0L));
                    i0Var.t0(h1VarP);
                    obj5 = h1VarP;
                }
                final h1 h1Var = (h1) obj5;
                boolean zI = i0Var.i(p0Var3);
                Object objU2 = i0Var.U();
                Object obj6 = objU2;
                if (zI || objU2 == w0Var) {
                    Function0 function0 = new Function0() { // from class: androidx.compose.foundation.text.selection.v0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            long j3;
                            m2 m2VarD;
                            androidx.compose.foundation.text.i1 i1Var;
                            androidx.compose.ui.text.h hVar;
                            long j4 = ((androidx.compose.ui.unit.m) h1Var.getValue()).f8737a;
                            p0 p0Var4 = p0Var3;
                            androidx.compose.ui.geometry.b bVarJ = p0Var4.j();
                            long jFloatToRawIntBits = 9205357640488583168L;
                            if (bVarJ != null) {
                                long j5 = bVarJ.f6991a;
                                androidx.compose.ui.text.h hVarN = p0Var4.n();
                                if (hVarN != null && hVarN.b.length() != 0) {
                                    Handle handle = (Handle) ((w2) p0Var4.q).getValue();
                                    int i4 = handle == null ? -1 : t0.f5216a[handle.ordinal()];
                                    if (i4 != -1) {
                                        if (i4 == 1 || i4 == 2) {
                                            long j6 = p0Var4.o().b;
                                            int i5 = androidx.compose.ui.text.a1.f8308c;
                                            j3 = j6 >> 32;
                                        } else {
                                            if (i4 != 3) {
                                                androidx.work.impl.model.p.j();
                                                return null;
                                            }
                                            long j7 = p0Var4.o().b;
                                            int i6 = androidx.compose.ui.text.a1.f8308c;
                                            j3 = j7 & 4294967295L;
                                        }
                                        int i7 = (int) j3;
                                        androidx.compose.foundation.text.i1 i1Var2 = p0Var4.f5195d;
                                        if (i1Var2 != null && (m2VarD = i1Var2.d()) != null && (i1Var = p0Var4.f5195d) != null && (hVar = i1Var.f4756a.f5006a) != null) {
                                            int iD = kotlin.ranges.r.d(p0Var4.b.b(i7), 0, hVar.b.length());
                                            float fIntBitsToFloat = Float.intBitsToFloat((int) (m2VarD.d(j5) >> 32));
                                            androidx.compose.ui.text.x0 x0Var = m2VarD.f4920a;
                                            androidx.compose.ui.text.x xVar = x0Var.b;
                                            int iD2 = xVar.d(iD);
                                            float fE = x0Var.e(iD2);
                                            float f2 = x0Var.f(iD2);
                                            float fC = kotlin.ranges.r.c(fIntBitsToFloat, Math.min(fE, f2), Math.max(fE, f2));
                                            if (androidx.compose.ui.unit.m.b(j4, 0L) || Math.abs(fIntBitsToFloat - fC) <= ((int) (j4 >> 32)) / 2) {
                                                float f3 = xVar.f(iD2);
                                                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(((xVar.b(iD2) - f3) / 2.0f) + f3)) & 4294967295L);
                                            }
                                        }
                                    }
                                }
                            }
                            return new androidx.compose.ui.geometry.b(jFloatToRawIntBits);
                        }
                    };
                    i0Var.t0(function0);
                    obj6 = function0;
                }
                final Function0 function1 = (Function0) obj6;
                boolean zG = i0Var.g(dVar);
                Object objU3 = i0Var.U();
                Object obj7 = objU3;
                if (zG || objU3 == w0Var) {
                    androidx.compose.foundation.text.selection.w0 w0Var2 = new androidx.compose.foundation.text.selection.w0(dVar, h1Var, z ? 1 : 0);
                    i0Var.t0(w0Var2);
                    obj7 = w0Var2;
                }
                final Function1 function2 = (Function1) obj7;
                androidx.compose.animation.core.l lVar = f0.f5151a;
                androidx.compose.ui.q qVarA = androidx.compose.ui.j.a(qVar, t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.foundation.text.selection.c0
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj8, Object obj9, Object obj10) {
                        ((Integer) obj10).getClass();
                        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj9);
                        i0Var2.j0(759876635);
                        Object objU4 = i0Var2.U();
                        androidx.compose.runtime.w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                        if (objU4 == w0Var3) {
                            objU4 = androidx.compose.runtime.t.h(function1);
                            i0Var2.t0(objU4);
                        }
                        y2 y2Var = (y2) objU4;
                        Object objU5 = i0Var2.U();
                        if (objU5 == w0Var3) {
                            objU5 = new androidx.compose.animation.core.b(new androidx.compose.ui.geometry.b(((androidx.compose.ui.geometry.b) y2Var.getValue()).f6991a), f0.b, new androidx.compose.ui.geometry.b(f0.f5152c), 8);
                            i0Var2.t0(objU5);
                        }
                        androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU5;
                        Unit unit = Unit.f87273a;
                        boolean zI2 = i0Var2.i(bVar);
                        Object objU6 = i0Var2.U();
                        if (zI2 || objU6 == w0Var3) {
                            objU6 = new SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1(y2Var, bVar, null);
                            i0Var2.t0(objU6);
                        }
                        androidx.compose.runtime.j.g(i0Var2, unit, (Function2) objU6);
                        androidx.compose.animation.core.j jVar = bVar.f2472c;
                        boolean zG2 = i0Var2.g(jVar);
                        Object objU7 = i0Var2.U();
                        if (zG2 || objU7 == w0Var3) {
                            objU7 = new d0(jVar, 0);
                            i0Var2.t0(objU7);
                        }
                        androidx.compose.ui.q qVar2 = (androidx.compose.ui.q) function2.invoke((Function0) objU7);
                        i0Var2.s(false);
                        return qVar2;
                    }
                });
                i0Var.s(false);
                return qVarA;
            case 2:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj4;
                String str = (String) obj;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                str.getClass();
                str2.getClass();
                str3.getClass();
                if (com.google.android.play.core.appupdate.b.t0(StringsKt.u0(str2).toString())) {
                    str2 = "direct";
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("source", str2);
                jSONObject.put("source_link", str3);
                jSONObject.put("landing_link", str);
                ref$ObjectRef.f87429a = v.q(jSONObject);
                return Unit.f87273a;
            case 3:
                in.swiggy.android.application.b bVar = (in.swiggy.android.application.b) obj4;
                String str4 = (String) obj;
                Exception exc = (Exception) obj2;
                String str5 = (String) obj3;
                str4.getClass();
                exc.getClass();
                str5.getClass();
                try {
                    kotlin.k kVar = Result.b;
                    bVar.i().h("api_response_parse_error", com.google.common.util.concurrent.c.r(str4, str5, exc));
                    failure = Unit.f87273a;
                    break;
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                Throwable thA = Result.a(failure);
                if (thA != null) {
                    w.l("b", thA);
                }
                return Unit.f87273a;
            case 4:
                return new in.swiggy.android.accounts.components.ui.screen.i(13, obj3, (kotlinx.coroutines.channels.b) obj4, (kotlinx.coroutines.selects.e) obj);
            case 5:
                kotlinx.coroutines.sync.c cVar = (kotlinx.coroutines.sync.c) obj4;
                kotlinx.coroutines.sync.c.f88262h.set(cVar, null);
                cVar.e(null);
                return Unit.f87273a;
            default:
                ((kotlinx.coroutines.sync.e) obj4).f();
                return Unit.f87273a;
        }
    }

    public /* synthetic */ f(Object obj, int i2) {
        this.f4804a = i2;
        this.b = obj;
    }
}
