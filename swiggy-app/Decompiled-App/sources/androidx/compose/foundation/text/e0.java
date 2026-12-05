package androidx.compose.foundation.text;

import android.content.Context;
import androidx.compose.runtime.w2;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.swiggylytics.core.eventHandler.EventHandler;
import in.swiggy.swiggylytics.core.eventHandler.EventRouterWrapper;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.utils.OnNextObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4692a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4694d;

    public /* synthetic */ e0(int i2, Object obj, Object obj2, Object obj3) {
        this.f4692a = i2;
        this.b = obj;
        this.f4693c = obj2;
        this.f4694d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x02db  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:116:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:119:0x0305  */
    /* JADX WARN: Code duplicated, block: B:78:0x0236  */
    /* JADX WARN: Code duplicated, block: B:79:0x0239  */
    /* JADX WARN: Code duplicated, block: B:86:0x024c  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String string;
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        String strConcat;
        CharSequence charSequence5;
        String string2;
        int i2 = this.f4692a;
        boolean z = false;
        Object obj2 = this.f4694d;
        Object obj3 = this.f4693c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                i1 i1Var = (i1) obj4;
                androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) obj3;
                androidx.compose.ui.text.input.r rVar = (androidx.compose.ui.text.input.r) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                m2 m2VarD = i1Var.d();
                if (m2VarD != null) {
                    androidx.compose.ui.graphics.y yVarK = dVar.x0().k();
                    long j2 = ((androidx.compose.ui.text.a1) ((w2) i1Var.A).getValue()).f8309a;
                    long j3 = ((androidx.compose.ui.text.a1) ((w2) i1Var.B).getValue()).f8309a;
                    androidx.compose.ui.text.x0 x0Var = m2VarD.f4920a;
                    androidx.compose.ui.graphics.j jVar = i1Var.y;
                    long j4 = i1Var.z;
                    if (!androidx.compose.ui.text.a1.c(j2)) {
                        jVar.e(j4);
                        int iB = rVar.b(androidx.compose.ui.text.a1.f(j2));
                        int iB2 = rVar.b(androidx.compose.ui.text.a1.e(j2));
                        if (iB != iB2) {
                            yVarK.r(x0Var.i(iB, iB2), jVar);
                        }
                    } else if (!androidx.compose.ui.text.a1.c(j3)) {
                        long jC = x0Var.f8700a.b.c();
                        androidx.compose.ui.graphics.a0 a0Var = new androidx.compose.ui.graphics.a0(jC);
                        if (jC == 16) {
                            a0Var = null;
                        }
                        long j5 = a0Var != null ? a0Var.f7017a : androidx.compose.ui.graphics.a0.b;
                        jVar.e(androidx.compose.ui.graphics.a0.c(androidx.compose.ui.graphics.a0.e(j5) * 0.2f, j5, 14));
                        int iB3 = rVar.b(androidx.compose.ui.text.a1.f(j3));
                        int iB4 = rVar.b(androidx.compose.ui.text.a1.e(j3));
                        if (iB3 != iB4) {
                            yVarK.r(x0Var.i(iB3, iB4), jVar);
                        }
                    } else if (!androidx.compose.ui.text.a1.c(yVar.b)) {
                        jVar.e(j4);
                        long j6 = yVar.b;
                        int iB5 = rVar.b(androidx.compose.ui.text.a1.f(j6));
                        int iB6 = rVar.b(androidx.compose.ui.text.a1.e(j6));
                        if (iB5 != iB6) {
                            yVarK.r(x0Var.i(iB5, iB6), jVar);
                        }
                    }
                    androidx.compose.ui.text.x xVar = x0Var.b;
                    boolean zD = x0Var.d();
                    androidx.compose.ui.text.w0 w0Var = x0Var.f8700a;
                    if (zD && w0Var.f8688f != 3) {
                        z = true;
                    }
                    if (z) {
                        long j7 = x0Var.f8701c;
                        androidx.compose.ui.geometry.c cVarA = kotlin.jvm.internal.u.a(0L, (((long) Float.floatToRawIntBits((int) (j7 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j7 & 4294967295L))) & 4294967295L));
                        yVarK.save();
                        androidx.compose.ui.graphics.y.e(yVarK, cVarA);
                    }
                    androidx.compose.ui.text.s0 s0Var = w0Var.b.f8379a;
                    androidx.compose.ui.text.style.k kVar = s0Var.f8644m;
                    androidx.compose.ui.text.style.n nVar = s0Var.f8633a;
                    if (kVar == null) {
                        kVar = androidx.compose.ui.text.style.k.b;
                    }
                    androidx.compose.ui.text.style.k kVar2 = kVar;
                    androidx.compose.ui.graphics.y0 y0Var = s0Var.n;
                    if (y0Var == null) {
                        y0Var = androidx.compose.ui.graphics.y0.f7445d;
                    }
                    androidx.compose.ui.graphics.y0 y0Var2 = y0Var;
                    androidx.compose.ui.graphics.drawscope.e eVar = s0Var.p;
                    if (eVar == null) {
                        eVar = androidx.compose.ui.graphics.drawscope.g.f7088a;
                    }
                    androidx.compose.ui.graphics.drawscope.e eVar2 = eVar;
                    try {
                        androidx.compose.ui.graphics.w wVarC = nVar.c();
                        androidx.compose.ui.text.style.m mVar = androidx.compose.ui.text.style.m.f8664a;
                        if (wVarC != null) {
                            in.swiggy.android.nux.loginlimit.h.v(xVar, yVarK, wVarC, nVar != mVar ? nVar.a() : 1.0f, y0Var2, kVar2, eVar2);
                        } else {
                            xVar.i(yVarK, nVar != mVar ? nVar.b() : androidx.compose.ui.graphics.a0.b, y0Var2, kVar2, eVar2);
                        }
                    } finally {
                        if (z) {
                            yVarK.a();
                        }
                    }
                }
                return Unit.f87273a;
            case 1:
                Function1 function1 = (Function1) obj3;
                androidx.compose.ui.text.input.f0 f0Var = (androidx.compose.ui.text.input.f0) ((Ref$ObjectRef) obj2).f87429a;
                androidx.compose.ui.text.input.y yVarC = ((androidx.work.impl.model.c) obj4).c((List) obj);
                if (f0Var != null) {
                    f0Var.a(null, yVarC);
                }
                function1.invoke(yVarC);
                return Unit.f87273a;
            case 2:
                androidx.navigation.fragment.g gVar = (androidx.navigation.fragment.g) obj4;
                Fragment fragment = (Fragment) obj3;
                androidx.navigation.l lVar = (androidx.navigation.l) obj2;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
                ArrayList arrayList = gVar.f10970g;
                if (arrayList == null || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.e(((Pair) it.next()).f87263a, fragment.getTag())) {
                            z = true;
                        }
                    }
                }
                if (lifecycleOwner != null && !z) {
                    Lifecycle lifecycle = fragment.getViewLifecycleOwner().getLifecycle();
                    if (lifecycle.getState().isAtLeast(Lifecycle.State.CREATED)) {
                        lifecycle.addObserver((LifecycleObserver) gVar.f10972i.invoke(lVar));
                    }
                }
                return Unit.f87273a;
            case 3:
                Function1 function2 = (Function1) obj3;
                in.swiggy.android.dls.compose.inputfield.model.r rVar2 = (in.swiggy.android.dls.compose.inputfield.model.r) obj2;
                FocusStateImpl focusStateImpl = (FocusStateImpl) obj;
                focusStateImpl.getClass();
                ((androidx.compose.runtime.h1) obj4).setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                if (focusStateImpl.isFocused()) {
                    function2.invoke(Boolean.TRUE);
                }
                rVar2.f44426f.invoke(Boolean.valueOf(focusStateImpl.isFocused()));
                return Unit.f87273a;
            case 4:
                com.facebook.appevents.j jVar2 = (com.facebook.appevents.j) obj4;
                Context context = (Context) obj3;
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                String str = ((androidx.compose.ui.text.input.y) ((androidx.compose.runtime.h1) obj2).getValue()).f8540a.b;
                context.getClass();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                ref$ObjectRef2.f87429a = str;
                Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                ref$BooleanRef.f87424a = true;
                Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                String string3 = context.getString(in.swiggy.android.dls.p.input_field_seperator);
                string3.getClass();
                if (!(jVar2 instanceof in.swiggy.android.dls.compose.inputfield.model.o)) {
                    if (jVar2 instanceof in.swiggy.android.dls.compose.inputfield.model.n) {
                        string = context.getString(in.swiggy.android.dls.p.content_field);
                        string.getClass();
                        in.swiggy.android.dls.compose.inputfield.model.n nVar2 = (in.swiggy.android.dls.compose.inputfield.model.n) jVar2;
                        String strC = (String) ref$ObjectRef2.f87429a;
                        in.swiggy.android.dls.compose.inputfield.model.h hVarA = nVar2.b0().a();
                        if (hVarA instanceof in.swiggy.android.dls.compose.inputfield.model.g) {
                            String strD = nVar2.b0().d();
                            strD.getClass();
                            ref$ObjectRef.f87429a = strD;
                            if (strC == null) {
                                strC = nVar2.b0().c();
                            }
                            strC.getClass();
                            ref$ObjectRef2.f87429a = strC;
                            in.swiggy.android.dls.compose.inputfield.model.g gVar2 = (in.swiggy.android.dls.compose.inputfield.model.g) hVarA;
                            ref$ObjectRef3.f87429a = gVar2.a();
                            ref$BooleanRef.f87424a = gVar2.b();
                        } else if (hVarA instanceof in.swiggy.android.dls.compose.inputfield.model.f) {
                            String strD2 = nVar2.b0().d();
                            strD2.getClass();
                            ref$ObjectRef.f87429a = strD2;
                            if (strC == null) {
                                strC = nVar2.b0().c();
                            }
                            strC.getClass();
                            ref$ObjectRef2.f87429a = strC;
                            in.swiggy.android.dls.compose.inputfield.model.f fVar = (in.swiggy.android.dls.compose.inputfield.model.f) hVarA;
                            if (fVar.b()) {
                                String string4 = context.getString(in.swiggy.android.dls.p.invalid_data);
                                string4.getClass();
                                ref$ObjectRef4.f87429a = string4;
                            }
                            ref$ObjectRef3.f87429a = fVar.a();
                            ref$BooleanRef2.f87424a = true;
                        } else if (hVarA instanceof in.swiggy.android.dls.compose.inputfield.model.e) {
                            String strD3 = nVar2.b0().d();
                            strD3.getClass();
                            ref$ObjectRef.f87429a = strD3;
                            if (strC == null) {
                                strC = nVar2.b0().c();
                            }
                            strC.getClass();
                            ref$ObjectRef2.f87429a = strC;
                            in.swiggy.android.dls.compose.inputfield.model.e eVar3 = (in.swiggy.android.dls.compose.inputfield.model.e) hVarA;
                            if (eVar3.c()) {
                                String string5 = context.getString(in.swiggy.android.dls.p.invalid_data);
                                string5.getClass();
                                ref$ObjectRef4.f87429a = string5;
                            }
                            ref$ObjectRef3.f87429a = eVar3.a();
                            ref$BooleanRef.f87424a = eVar3.b();
                        } else {
                            androidx.work.impl.model.p.j();
                        }
                        if (ref$BooleanRef.f87424a) {
                            charSequence = (CharSequence) ref$ObjectRef.f87429a;
                            if (charSequence != null) {
                                if (ref$BooleanRef2.f87424a) {
                                    string = androidx.camera.camera2.internal.l.o(string, context.getString(in.swiggy.android.dls.p.input_text_editing));
                                }
                                string = string + string3 + " " + ref$ObjectRef.f87429a;
                            }
                            charSequence2 = (CharSequence) ref$ObjectRef2.f87429a;
                            if (charSequence2 != null) {
                                string = string + string3 + " " + ref$ObjectRef2.f87429a;
                            }
                            charSequence3 = (CharSequence) ref$ObjectRef4.f87429a;
                            if (charSequence3 != null) {
                                string = string + string3 + " " + ref$ObjectRef4.f87429a;
                            }
                            charSequence4 = (CharSequence) ref$ObjectRef3.f87429a;
                            if (charSequence4 != null) {
                                strConcat = string;
                            } else {
                                strConcat = string;
                            }
                            if (ref$BooleanRef2.f87424a) {
                                charSequence5 = (CharSequence) ref$ObjectRef2.f87429a;
                                if (charSequence5 != null) {
                                    string2 = context.getString(in.swiggy.android.dls.p.input_text_insertion_at_the_start);
                                } else {
                                    string2 = context.getString(in.swiggy.android.dls.p.input_text_insertion_at_the_start);
                                }
                                strConcat = strConcat.concat(defpackage.w.m(string3, " ", string2));
                            }
                        } else {
                            strConcat = null;
                        }
                        if (strConcat != null) {
                            androidx.compose.ui.semantics.y.h(b0Var, strConcat);
                        }
                        return Unit.f87273a;
                    }
                    androidx.work.impl.model.p.j();
                    return null;
                }
                string = context.getString(in.swiggy.android.dls.p.text_field);
                string.getClass();
                String str2 = (String) ref$ObjectRef2.f87429a;
                in.swiggy.android.dls.compose.inputfield.model.q qVar = ((in.swiggy.android.dls.compose.inputfield.model.o) jVar2).f44415c;
                in.swiggy.android.dls.compose.inputfield.model.z zVar = qVar.f44421c;
                String str3 = qVar.b;
                String str4 = qVar.f44420a;
                if (zVar instanceof in.swiggy.android.dls.compose.inputfield.model.y) {
                    str4.getClass();
                    ref$ObjectRef.f87429a = str4;
                    if (str2 == null) {
                        str2 = str3;
                    }
                    str2.getClass();
                    ref$ObjectRef2.f87429a = str2;
                    in.swiggy.android.dls.compose.inputfield.model.y yVar2 = (in.swiggy.android.dls.compose.inputfield.model.y) zVar;
                    ref$ObjectRef3.f87429a = yVar2.f44439a;
                    ref$BooleanRef.f87424a = yVar2.b;
                } else if (zVar instanceof in.swiggy.android.dls.compose.inputfield.model.x) {
                    str4.getClass();
                    ref$ObjectRef.f87429a = str4;
                    if (str2 == null) {
                        str2 = str3;
                    }
                    str2.getClass();
                    ref$ObjectRef2.f87429a = str2;
                    in.swiggy.android.dls.compose.inputfield.model.x xVar2 = (in.swiggy.android.dls.compose.inputfield.model.x) zVar;
                    if (xVar2.f44437c) {
                        String string6 = context.getString(in.swiggy.android.dls.p.invalid_data);
                        string6.getClass();
                        ref$ObjectRef4.f87429a = string6;
                    }
                    ref$ObjectRef3.f87429a = xVar2.f44436a;
                    ref$BooleanRef2.f87424a = true;
                } else {
                    if (!(zVar instanceof in.swiggy.android.dls.compose.inputfield.model.w)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    str4.getClass();
                    ref$ObjectRef.f87429a = str4;
                    if (str2 == null) {
                        str2 = str3;
                    }
                    str2.getClass();
                    ref$ObjectRef2.f87429a = str2;
                    in.swiggy.android.dls.compose.inputfield.model.w wVar = (in.swiggy.android.dls.compose.inputfield.model.w) zVar;
                    if (wVar.f44434d) {
                        String string7 = context.getString(in.swiggy.android.dls.p.invalid_data);
                        string7.getClass();
                        ref$ObjectRef4.f87429a = string7;
                    }
                    ref$ObjectRef3.f87429a = wVar.f44432a;
                    ref$BooleanRef.f87424a = wVar.b;
                }
                if (ref$BooleanRef.f87424a) {
                    strConcat = null;
                } else {
                    charSequence = (CharSequence) ref$ObjectRef.f87429a;
                    if (charSequence != null && !StringsKt.T(charSequence)) {
                        if (ref$BooleanRef2.f87424a) {
                            string = androidx.camera.camera2.internal.l.o(string, context.getString(in.swiggy.android.dls.p.input_text_editing));
                        }
                        string = string + string3 + " " + ref$ObjectRef.f87429a;
                    }
                    charSequence2 = (CharSequence) ref$ObjectRef2.f87429a;
                    if (charSequence2 != null && !StringsKt.T(charSequence2)) {
                        string = string + string3 + " " + ref$ObjectRef2.f87429a;
                    }
                    charSequence3 = (CharSequence) ref$ObjectRef4.f87429a;
                    if (charSequence3 != null && !StringsKt.T(charSequence3)) {
                        string = string + string3 + " " + ref$ObjectRef4.f87429a;
                    }
                    charSequence4 = (CharSequence) ref$ObjectRef3.f87429a;
                    if (charSequence4 != null || StringsKt.T(charSequence4)) {
                        strConcat = string;
                    } else {
                        strConcat = string + string3 + " " + ref$ObjectRef3.f87429a;
                    }
                    if (ref$BooleanRef2.f87424a) {
                        charSequence5 = (CharSequence) ref$ObjectRef2.f87429a;
                        if (charSequence5 != null || StringsKt.T(charSequence5)) {
                            string2 = context.getString(in.swiggy.android.dls.p.input_text_insertion_at_the_start);
                        } else {
                            string2 = context.getString(in.swiggy.android.dls.p.input_text_insertion_at_the_end);
                        }
                        strConcat = strConcat.concat(defpackage.w.m(string3, " ", string2));
                    }
                }
                if (strConcat != null) {
                    androidx.compose.ui.semantics.y.h(b0Var, strConcat);
                }
                return Unit.f87273a;
            case 5:
                Function1 function3 = (Function1) obj4;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj3;
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) obj2;
                FocusStateImpl focusStateImpl2 = (FocusStateImpl) obj;
                focusStateImpl2.getClass();
                if (focusStateImpl2.isFocused()) {
                    Boolean bool = Boolean.TRUE;
                    function3.invoke(bool);
                    h1Var2.setValue(bool);
                } else if (((Boolean) h1Var2.getValue()).booleanValue()) {
                    function3.invoke(h1Var.getValue());
                    h1Var2.setValue(Boolean.FALSE);
                }
                return Unit.f87273a;
            case 6:
                return MroCartService.observeFoodCartEvents$lambda$4((MroCartService) obj4, (ICartService) obj3, (MroCartContext) obj2, (MenuItemInCart) obj);
            default:
                final EventHandler eventHandler = (EventHandler) obj4;
                final EventRouterWrapper eventRouterWrapper = (EventRouterWrapper) obj3;
                final in.swiggy.swiggylytics.core.impl.m mVar2 = (in.swiggy.swiggylytics.core.impl.m) obj2;
                final Batch batch = (Batch) obj;
                eventHandler.l(true);
                eventHandler.f85422f.getClass();
                LogInstrumentation.d("SwiggylyticsCore", "noPendingInNonConfigDispatch called");
                if (batch.b() && batch.b) {
                    eventHandler.j().k(batch).subscribe(new OnNextObserver<Boolean>() { // from class: in.swiggy.swiggylytics.core.eventHandler.EventRouterWrapper$observeDispatchNoPending$1$1$1
                        @Override // io.reactivex.n
                        public final void onNext(Object obj5) {
                            ((Boolean) obj5).getClass();
                            Batch batch2 = batch;
                            batch2.getClass();
                            eventRouterWrapper.getClass();
                            EventRouterWrapper.a(eventHandler, batch2, mVar2);
                        }
                    });
                } else {
                    eventRouterWrapper.getClass();
                    EventRouterWrapper.a(eventHandler, batch, mVar2);
                }
                return Unit.f87273a;
        }
    }
}
