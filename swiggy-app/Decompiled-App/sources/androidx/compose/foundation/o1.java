package androidx.compose.foundation;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.SelectionHandleAnchor;
import androidx.compose.material.p3;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w2;
import androidx.lifecycle.viewmodel.compose.SavedStateHandleSaverKt;
import com.google.mlkit.genai.common.GenAiException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4309a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o1(int i2, Object obj, Object obj2) {
        this.f4309a = i2;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        androidx.compose.foundation.lazy.u uVar;
        androidx.compose.foundation.lazy.grid.p pVar;
        androidx.compose.foundation.lazy.staggeredgrid.q qVar;
        androidx.compose.foundation.text.i1 i1Var;
        String strConcat;
        StringBuilder sb;
        int i2;
        int i3 = this.f4309a;
        androidx.compose.foundation.lazy.u uVar2 = null;
        androidx.compose.foundation.lazy.staggeredgrid.q qVar2 = null;
        androidx.compose.foundation.lazy.grid.p pVar2 = null;
        float fP = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        objArr = 0;
        objArr = 0;
        objArr = 0;
        Object[] objArr = 0;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                ((androidx.compose.ui.node.h0) obj2).a();
                return Unit.f87273a;
            case 1:
                l2 l2Var = (l2) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                float fG = l2Var.g() + fFloatValue + l2Var.f3533f;
                float fC = kotlin.ranges.r.c(fG, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, l2Var.f());
                Object[] objArr2 = fG == fC ? 1 : 0;
                float fG2 = fC - l2Var.g();
                int iRound = Math.round(fG2);
                ((s2) l2Var.f3529a).j(l2Var.g() + iRound);
                l2Var.f3533f = fG2 - iRound;
                if (objArr2 == 0) {
                    fFloatValue = fG2;
                }
                return Float.valueOf(fFloatValue);
            case 2:
                ((androidx.compose.foundation.text.n1) obj2).invoke();
                return Unit.f87273a;
            case 3:
                androidx.compose.runtime.collection.c cVar = (androidx.compose.runtime.collection.c) obj2;
                Object[] objArr3 = cVar.f6310a;
                int i4 = cVar.f6311c;
                for (int i5 = 0; i5 < i4; i5++) {
                    ((androidx.compose.ui.layout.a1) objArr3[i5]).b();
                }
                return Unit.f87273a;
            case 4:
                androidx.compose.foundation.lazy.q qVar3 = (androidx.compose.foundation.lazy.q) obj2;
                return qVar3.J(((Integer) obj).intValue(), qVar3.f4119e);
            case 5:
                androidx.compose.foundation.lazy.d0 d0Var = (androidx.compose.foundation.lazy.d0) obj2;
                com.airbnb.lottie.network.d dVar = d0Var.r;
                androidx.compose.foundation.lazy.x xVar = d0Var.f3756a;
                boolean z = d0Var.f3765k;
                float f2 = -((Float) obj).floatValue();
                if ((f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || d0Var.d()) && (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || d0Var.b())) {
                    if (Math.abs(d0Var.f3762h) > 0.5f) {
                        androidx.compose.foundation.internal.a.c("entered drag with non-zero pending scroll");
                    }
                    d0Var.f3758d = true;
                    float f3 = d0Var.f3762h + f2;
                    d0Var.f3762h = f3;
                    if (Math.abs(f3) > 0.5f) {
                        float f4 = d0Var.f3762h;
                        int iRound2 = Math.round(f4);
                        androidx.compose.foundation.lazy.u uVarD = ((androidx.compose.foundation.lazy.u) ((w2) d0Var.f3760f).getValue()).d(iRound2, !d0Var.b);
                        if (uVarD == null || (uVar = d0Var.f3757c) == null) {
                            uVar2 = uVarD;
                        } else {
                            androidx.compose.foundation.lazy.u uVarD2 = uVar.d(iRound2, true);
                            if (uVarD2 != null) {
                                d0Var.f3757c = uVarD2;
                                uVar2 = uVarD;
                            }
                        }
                        if (uVar2 != null) {
                            d0Var.g(uVar2, d0Var.b, true);
                            androidx.compose.foundation.lazy.layout.r.j(d0Var.w);
                            float f5 = f4 - d0Var.f3762h;
                            if (z) {
                                xVar.c(dVar, f5, uVar2);
                            }
                        } else {
                            androidx.compose.ui.node.f0 f0Var = d0Var.f3766l;
                            if (f0Var != null) {
                                f0Var.k();
                            }
                            float f6 = f4 - d0Var.f3762h;
                            androidx.compose.foundation.lazy.u uVarI = d0Var.i();
                            if (z) {
                                xVar.c(dVar, f6, uVarI);
                            }
                        }
                    }
                    if (Math.abs(d0Var.f3762h) > 0.5f) {
                        f2 -= d0Var.f3762h;
                        d0Var.f3762h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    fP = f2;
                }
                return Float.valueOf(-fP);
            case 6:
                return Integer.valueOf(((androidx.compose.foundation.lazy.grid.x) obj2).c(((Integer) obj).intValue()));
            case 7:
                androidx.compose.foundation.lazy.grid.y yVar = (androidx.compose.foundation.lazy.grid.y) obj2;
                com.google.android.gms.auth.api.signin.internal.h hVar = yVar.p;
                androidx.compose.foundation.lazy.grid.t tVar = yVar.f3880a;
                boolean z2 = yVar.f3887i;
                float f7 = -((Float) obj).floatValue();
                if ((f7 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || yVar.d()) && (f7 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || yVar.b())) {
                    if (Math.abs(yVar.f3885g) > 0.5f) {
                        androidx.compose.foundation.internal.a.c("entered drag with non-zero pending scroll");
                    }
                    float f8 = yVar.f3885g + f7;
                    yVar.f3885g = f8;
                    if (Math.abs(f8) > 0.5f) {
                        float f9 = yVar.f3885g;
                        int iB = kotlin.math.c.b(f9);
                        androidx.compose.foundation.lazy.grid.p pVarD = ((androidx.compose.foundation.lazy.grid.p) ((w2) yVar.f3883e).getValue()).d(iB, !yVar.b);
                        if (pVarD == null || (pVar = yVar.f3881c) == null) {
                            pVar2 = pVarD;
                        } else {
                            androidx.compose.foundation.lazy.grid.p pVarD2 = pVar.d(iB, true);
                            if (pVarD2 != null) {
                                yVar.f3881c = pVarD2;
                                pVar2 = pVarD;
                            }
                        }
                        if (pVar2 != null) {
                            yVar.g(pVar2, yVar.b, true);
                            androidx.compose.foundation.lazy.layout.r.j(yVar.r);
                            float f10 = f9 - yVar.f3885g;
                            if (z2) {
                                tVar.d(hVar, f10, pVar2);
                            }
                        } else {
                            androidx.compose.ui.node.f0 f0Var2 = yVar.f3888j;
                            if (f0Var2 != null) {
                                f0Var2.k();
                            }
                            float f11 = f9 - yVar.f3885g;
                            androidx.compose.foundation.lazy.grid.p pVarH = yVar.h();
                            if (z2) {
                                tVar.d(hVar, f11, pVarH);
                            }
                        }
                    }
                    if (Math.abs(yVar.f3885g) > 0.5f) {
                        f7 -= yVar.f3885g;
                        yVar.f3885g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    fP = f7;
                }
                return Float.valueOf(-fP);
            case 8:
                List list = (List) obj;
                return new androidx.compose.foundation.lazy.grid.y((androidx.compose.foundation.lazy.layout.l) obj2, ((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 9:
                androidx.compose.foundation.lazy.staggeredgrid.w wVar = (androidx.compose.foundation.lazy.staggeredgrid.w) obj2;
                float f12 = -((Float) obj).floatValue();
                androidx.compose.runtime.h1 h1Var = wVar.f4246d;
                if ((f12 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || wVar.d()) && (f12 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || wVar.b())) {
                    if (Math.abs(wVar.o) > 0.5f) {
                        androidx.compose.foundation.internal.a.c("entered drag with non-zero pending scroll");
                    }
                    float f13 = wVar.o + f12;
                    wVar.o = f13;
                    if (Math.abs(f13) > 0.5f) {
                        float f14 = wVar.o;
                        int iB2 = kotlin.math.c.b(f14);
                        w2 w2Var = (w2) h1Var;
                        androidx.compose.foundation.lazy.staggeredgrid.q qVarD = ((androidx.compose.foundation.lazy.staggeredgrid.q) w2Var.getValue()).d(iB2, !wVar.f4244a);
                        if (qVarD == null || (qVar = wVar.b) == null) {
                            qVar2 = qVarD;
                        } else {
                            androidx.compose.foundation.lazy.staggeredgrid.q qVarD2 = qVar.d(iB2, true);
                            if (qVarD2 != null) {
                                wVar.b = qVarD2;
                                qVar2 = qVarD;
                            }
                        }
                        if (qVar2 != null) {
                            wVar.f(qVar2, wVar.f4244a, true);
                            androidx.compose.foundation.lazy.layout.r.j(wVar.u);
                            wVar.h(f14 - wVar.o, qVar2);
                        } else {
                            androidx.compose.ui.node.f0 f0Var3 = wVar.f4250h;
                            if (f0Var3 != null) {
                                f0Var3.k();
                            }
                            wVar.h(f14 - wVar.o, (androidx.compose.foundation.lazy.staggeredgrid.q) w2Var.getValue());
                        }
                    }
                    if (Math.abs(wVar.o) > 0.5f) {
                        f12 -= wVar.o;
                        wVar.o = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    fP = f12;
                }
                return Float.valueOf(-fP);
            case 10:
                float fFloatValue2 = ((Float) obj).floatValue();
                androidx.compose.foundation.pager.f0 f0Var4 = ((androidx.compose.foundation.pager.l0) obj2).b;
                if (f0Var4.p() != 0) {
                    fP = fFloatValue2 / f0Var4.p();
                }
                ((s2) f0Var4.q).j(f0Var4.j(f0Var4.f4370d.d() + kotlin.math.c.b(fP)));
                return Unit.f87273a;
            case 11:
                ((androidx.compose.ui.semantics.b0) obj).a(androidx.compose.foundation.text.selection.b0.f5127a, new androidx.compose.foundation.text.selection.a0(Handle.Cursor, ((androidx.compose.foundation.text.selection.l) obj2).a(), SelectionHandleAnchor.Middle, true));
                return Unit.f87273a;
            case 12:
                ((androidx.compose.foundation.text.selection.p0) obj2).s();
                return Unit.f87273a;
            case 13:
                ((Function1) obj).invoke((androidx.compose.foundation.text.contextmenu.builder.a) obj2);
                return Unit.f87273a;
            case 14:
                ((androidx.compose.foundation.text.input.internal.u) obj2).a((androidx.compose.ui.text.input.f) obj);
                return Unit.f87273a;
            case 15:
                com.bumptech.glide.manager.q qVar4 = (com.bumptech.glide.manager.q) obj2;
                androidx.compose.ui.input.pointer.q qVar5 = (androidx.compose.ui.input.pointer.q) obj;
                long j2 = qVar5.f7555c;
                androidx.compose.foundation.text.selection.p0 p0Var = (androidx.compose.foundation.text.selection.p0) qVar4.f15518d;
                if (p0Var.l() && p0Var.o().f8540a.b.length() != 0 && (i1Var = p0Var.f5195d) != null && i1Var.d() != null) {
                    qVar4.g(p0Var.o(), j2, false, androidx.compose.foundation.text.selection.v.f5222a);
                    objArr = 1;
                }
                if (objArr != 0) {
                    qVar5.a();
                }
                return Unit.f87273a;
            case 16:
                ((Float) obj).getClass();
                androidx.compose.ui.unit.d dVarA = ((androidx.compose.material.c1) obj2).a();
                androidx.compose.animation.core.w1 w1Var = androidx.compose.material.b1.f5454a;
                return Float.valueOf(dVarA.v0(56.0f));
            case 17:
                return Boolean.valueOf(Intrinsics.e(((androidx.compose.material.g1) obj).f5607a, (p3) obj2));
            case 18:
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.G(((androidx.compose.material.pullrefresh.g) obj2).f5848e.i() - Float.intBitsToFloat((int) (w0Var.r & 4294967295L)));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Boolean.valueOf(((androidx.compose.runtime.j1) obj).a() == ((androidx.compose.runtime.b1) obj2));
            case 20:
                return Integer.valueOf(((androidx.compose.runtime.composer.gapbuffer.h) obj2).a(com.facebook.appevents.c.e(((androidx.compose.runtime.b1) obj).a())));
            case 21:
                androidx.compose.runtime.saveable.f fVar = ((androidx.compose.runtime.saveable.d) obj2).f6678c;
                return Boolean.valueOf(fVar != null ? fVar.canBeSaved(obj) : true);
            case 22:
                androidx.compose.ui.text.input.f fVar2 = (androidx.compose.ui.text.input.f) obj;
                String str = ((androidx.compose.ui.text.input.f) obj2) == fVar2 ? " > " : "   ";
                if (!(fVar2 instanceof androidx.compose.ui.text.input.a)) {
                    if (fVar2 instanceof androidx.compose.ui.text.input.w) {
                        sb = new StringBuilder("SetComposingTextCommand(text.length=");
                        androidx.compose.ui.text.input.w wVar2 = (androidx.compose.ui.text.input.w) fVar2;
                        sb.append(wVar2.f8537a.b.length());
                        sb.append(", newCursorPosition=");
                        i2 = wVar2.b;
                    } else if (fVar2 instanceof androidx.compose.ui.text.input.v) {
                        strConcat = ((androidx.compose.ui.text.input.v) fVar2).toString();
                    } else if (fVar2 instanceof androidx.compose.ui.text.input.d) {
                        strConcat = ((androidx.compose.ui.text.input.d) fVar2).toString();
                    } else if (fVar2 instanceof androidx.compose.ui.text.input.e) {
                        strConcat = ((androidx.compose.ui.text.input.e) fVar2).toString();
                    } else if (fVar2 instanceof androidx.compose.ui.text.input.x) {
                        strConcat = ((androidx.compose.ui.text.input.x) fVar2).toString();
                    } else if (fVar2 instanceof androidx.compose.ui.text.input.h) {
                        strConcat = "FinishComposingTextCommand()";
                    } else if (fVar2 instanceof androidx.compose.ui.text.input.c) {
                        strConcat = "DeleteAllCommand()";
                    } else {
                        String strF = kotlin.jvm.internal.q.a(fVar2.getClass()).f();
                        if (strF == null) {
                            strF = "{anonymous EditCommand}";
                        }
                        strConcat = "Unknown EditCommand: ".concat(strF);
                    }
                    return str.concat(strConcat);
                }
                sb = new StringBuilder("CommitTextCommand(text.length=");
                androidx.compose.ui.text.input.a aVar = (androidx.compose.ui.text.input.a) fVar2;
                sb.append(aVar.f8475a.b.length());
                sb.append(", newCursorPosition=");
                i2 = aVar.b;
                strConcat = defpackage.w.o(sb, i2, ')');
                return str.concat(strConcat);
            case 23:
                return SavedStateHandleSaverKt.mutableStateSaver$lambda$0$1((androidx.compose.runtime.saveable.j) obj2, (androidx.compose.runtime.h1) obj);
            case 24:
                String str2 = (String) obj;
                str2.getClass();
                return Boolean.valueOf(!((androidx.navigation.x) obj2).d().contains(str2));
            case 25:
                org.jose4j.jwa.e eVar = (org.jose4j.jwa.e) obj2;
                Object obj3 = ((LinkedHashMap) eVar.f90187d).get(kotlin.jvm.internal.q.a(obj.getClass()));
                androidx.navigation3.runtime.d dVar2 = obj3 instanceof androidx.navigation3.runtime.d ? (androidx.navigation3.runtime.d) obj3 : null;
                ((LinkedHashMap) eVar.f90186c).get(obj);
                return dVar2 != null ? new androidx.navigation3.runtime.g(obj, dVar2.b.invoke(obj), (Map) dVar2.f11130c.invoke(obj), dVar2.f11131d) : (androidx.navigation3.runtime.g) ((Function1) eVar.b).invoke(obj);
            case 26:
                ((androidx.compose.runtime.saveable.c) obj2).b(obj);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return Boolean.valueOf(Intrinsics.e(((androidx.navigation3.runtime.g) obj).b, ((androidx.navigation3.runtime.g) obj2).b));
            case 28:
                ((androidx.compose.runtime.snapshots.s) obj2).remove(obj);
                return Unit.f87273a;
            default:
                ((w2) ((androidx.navigationevent.compose.f) obj2).f11245a).setValue((androidx.navigationevent.m) obj);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ o1(Object obj, int i2) {
        this.f4309a = i2;
        this.b = obj;
    }
}
