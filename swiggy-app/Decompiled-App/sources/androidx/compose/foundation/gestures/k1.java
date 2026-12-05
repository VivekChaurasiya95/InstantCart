package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.jvm.functions.c f3389a = new TapGestureDetectorKt$NoPressGesture$1(3, null);

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0047 -> B:18:0x004a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(androidx.compose.ui.input.pointer.g0 r5, boolean r6, androidx.compose.ui.input.pointer.PointerEventPass r7, kotlin.coroutines.jvm.internal.BaseContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2 r0 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2) r0
            int r1 = r0.f3254e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3254e = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f3253d
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f3254e
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            boolean r5 = r0.f3252c
            androidx.compose.ui.input.pointer.PointerEventPass r6 = r0.b
            androidx.compose.ui.input.pointer.g0 r7 = r0.f3251a
            kotlin.l.b(r8)
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L4a
        L31:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r5)
            r5 = 0
            return r5
        L38:
            kotlin.l.b(r8)
        L3b:
            r0.f3251a = r5
            r0.b = r7
            r0.f3252c = r6
            r0.f3254e = r3
            java.lang.Object r8 = r5.a(r7, r0)
            if (r8 != r1) goto L4a
            return r1
        L4a:
            androidx.compose.ui.input.pointer.j r8 = (androidx.compose.ui.input.pointer.j) r8
            boolean r2 = f(r8, r6)
            if (r2 == 0) goto L3b
            java.util.List r5 = r8.f7545a
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.k1.a(androidx.compose.ui.input.pointer.g0, boolean, androidx.compose.ui.input.pointer.PointerEventPass, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static /* synthetic */ Object b(androidx.compose.ui.input.pointer.g0 g0Var, BaseContinuationImpl baseContinuationImpl, int i2) {
        return a(g0Var, (i2 & 1) != 0, PointerEventPass.Main, baseContinuationImpl);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004d A[LOOP:0: B:19:0x004b->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f A[LOOP:1: B:22:0x0062->B:26:0x006f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003b -> B:18:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0064
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(androidx.compose.ui.input.pointer.g0 r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1 r0 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1) r0
            int r1 = r0.f3259c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3259c = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f3259c
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            androidx.compose.ui.input.pointer.g0 r8 = r0.f3258a
            kotlin.l.b(r9)
            goto L3e
        L29:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            r8 = 0
            return r8
        L30:
            kotlin.l.b(r9)
        L33:
            r0.f3258a = r8
            r0.f3259c = r3
            java.lang.Object r9 = androidx.compose.ui.input.pointer.g0.d(r8, r0)
            if (r9 != r1) goto L3e
            return r1
        L3e:
            androidx.compose.ui.input.pointer.j r9 = (androidx.compose.ui.input.pointer.j) r9
            java.util.List r2 = r9.f7545a
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
            r6 = r5
        L4b:
            if (r6 >= r4) goto L59
            java.lang.Object r7 = r2.get(r6)
            androidx.compose.ui.input.pointer.q r7 = (androidx.compose.ui.input.pointer.q) r7
            r7.a()
            int r6 = r6 + 1
            goto L4b
        L59:
            java.util.List r9 = r9.f7545a
            r2 = r9
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
        L62:
            if (r5 >= r2) goto L72
            java.lang.Object r4 = r9.get(r5)
            androidx.compose.ui.input.pointer.q r4 = (androidx.compose.ui.input.pointer.q) r4
            boolean r4 = r4.f7556d
            if (r4 == 0) goto L6f
            goto L33
        L6f:
            int r5 = r5 + 1
            goto L62
        L72:
            kotlin.Unit r8 = kotlin.Unit.f87273a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.k1.c(androidx.compose.ui.input.pointer.g0, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Object d(androidx.compose.ui.input.pointer.v vVar, kotlin.jvm.functions.c cVar, androidx.compose.foundation.text.n nVar, kotlin.coroutines.d dVar) throws Throwable {
        Object objK = kotlinx.coroutines.n.k(new TapGestureDetectorKt$detectTapAndPress$2(vVar, cVar, nVar, new t0(vVar), null), dVar);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f87273a;
    }

    public static Object e(androidx.compose.ui.input.pointer.v vVar, kotlin.jvm.functions.c cVar, Function1 function1, kotlin.coroutines.d dVar, int i2) throws Throwable {
        if ((i2 & 4) != 0) {
            cVar = f3389a;
        }
        if ((i2 & 8) != 0) {
            function1 = null;
        }
        Object objK = kotlinx.coroutines.n.k(new TapGestureDetectorKt$detectTapGestures$2(vVar, cVar, function1, null), dVar);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f87273a;
    }

    public static boolean f(androidx.compose.ui.input.pointer.j jVar, boolean z) {
        List list = jVar.f7545a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) list.get(i2);
            if (!(z ? androidx.compose.ui.input.pointer.y.a(qVar) : androidx.compose.ui.input.pointer.y.b(qVar))) {
                return false;
            }
        }
        return true;
    }

    public static u1 g(kotlinx.coroutines.d0 d0Var, kotlinx.coroutines.g1 g1Var, Function2 function2) {
        return kotlinx.coroutines.n.w(d0Var, null, CoroutineStart.UNDISPATCHED, new TapGestureDetectorKt$launchAwaitingReset$1(g1Var, function2, null), 1);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x037f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0386  */
    /* JADX WARN: Code duplicated, block: B:26:0x0174  */
    /* JADX WARN: Code duplicated, block: B:28:0x017e  */
    /* JADX WARN: Code duplicated, block: B:31:0x019b  */
    /* JADX WARN: Code duplicated, block: B:33:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:36:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x01de  */
    /* JADX WARN: Code duplicated, block: B:42:0x0205  */
    /* JADX WARN: Code duplicated, block: B:45:0x0212  */
    /* JADX WARN: Code duplicated, block: B:47:0x0216  */
    /* JADX WARN: Code duplicated, block: B:48:0x021b  */
    /* JADX WARN: Code duplicated, block: B:50:0x021f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0227  */
    /* JADX WARN: Code duplicated, block: B:54:0x0231  */
    /* JADX WARN: Code duplicated, block: B:56:0x023f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0241 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0243  */
    /* JADX WARN: Code duplicated, block: B:59:0x024f  */
    /* JADX WARN: Code duplicated, block: B:62:0x027b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0285 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0287  */
    /* JADX WARN: Code duplicated, block: B:67:0x0293  */
    /* JADX WARN: Code duplicated, block: B:69:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:71:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:74:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0306  */
    /* JADX WARN: Code duplicated, block: B:85:0x032d  */
    /* JADX WARN: Code duplicated, block: B:88:0x033b  */
    /* JADX WARN: Code duplicated, block: B:90:0x033f  */
    /* JADX WARN: Code duplicated, block: B:92:0x034a  */
    /* JADX WARN: Code duplicated, block: B:94:0x034e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0354  */
    /* JADX WARN: Code duplicated, block: B:97:0x036a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0374  */
    public static final Object h(androidx.compose.ui.input.pointer.g0 g0Var, kotlinx.coroutines.d0 d0Var, t0 t0Var, kotlin.jvm.functions.c cVar, Function1 function1, BaseContinuationImpl baseContinuationImpl) throws Throwable {
        TapGestureDetectorKt$processTapGesture$1 tapGestureDetectorKt$processTapGesture$1;
        kotlin.jvm.functions.c cVar2;
        Function1 function2;
        androidx.compose.ui.input.pointer.g0 g0Var2;
        kotlinx.coroutines.d0 d0Var2;
        Function1 function3;
        t0 t0Var2;
        Function1 function4;
        androidx.compose.ui.input.pointer.q qVar;
        u1 u1VarW;
        Object objI;
        Function1 function5;
        kotlinx.coroutines.g1 g1Var;
        Function1 function6;
        androidx.compose.ui.input.pointer.q qVar2;
        androidx.compose.ui.input.pointer.g0 g0Var3;
        Function1 function7;
        Function1 function8;
        kotlin.jvm.functions.c cVar3;
        Function1 function9;
        Function1 function10;
        androidx.compose.ui.input.pointer.q qVar3;
        kotlinx.coroutines.g1 g1VarG;
        Function1 function11;
        Object objK;
        kotlin.jvm.functions.c cVar4;
        Function1 function12;
        androidx.compose.ui.input.pointer.q qVar4;
        Function1 function13;
        o0 o0Var;
        t0 t0Var3;
        kotlinx.coroutines.d0 d0Var3;
        androidx.compose.ui.input.pointer.q qVar5;
        u1 u1VarW2;
        Object objI2;
        Function1 function14;
        Function1 function15;
        t0 t0Var4;
        kotlinx.coroutines.d0 d0Var4;
        androidx.compose.ui.input.pointer.g0 g0Var4;
        kotlinx.coroutines.g1 g1Var2;
        androidx.compose.ui.input.pointer.q qVar6;
        Function1 function16;
        Function1 function17;
        t0 t0Var5;
        kotlinx.coroutines.d0 d0Var5;
        androidx.compose.ui.input.pointer.q qVar7;
        o0 o0Var2;
        kotlinx.coroutines.g1 g1Var3;
        t0 t0Var6;
        kotlinx.coroutines.d0 d0Var6;
        if (baseContinuationImpl instanceof TapGestureDetectorKt$processTapGesture$1) {
            tapGestureDetectorKt$processTapGesture$1 = (TapGestureDetectorKt$processTapGesture$1) baseContinuationImpl;
            int i2 = tapGestureDetectorKt$processTapGesture$1.f3298k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tapGestureDetectorKt$processTapGesture$1.f3298k = i2 - Integer.MIN_VALUE;
            } else {
                tapGestureDetectorKt$processTapGesture$1 = new TapGestureDetectorKt$processTapGesture$1(baseContinuationImpl);
            }
        } else {
            tapGestureDetectorKt$processTapGesture$1 = new TapGestureDetectorKt$processTapGesture$1(baseContinuationImpl);
        }
        Object objJ = tapGestureDetectorKt$processTapGesture$1.f3297j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = tapGestureDetectorKt$processTapGesture$1.f3298k;
        n0 n0Var = n0.f3401a;
        kotlin.jvm.functions.c cVar5 = f3389a;
        switch (i3) {
            case 0:
                kotlin.l.b(objJ);
                tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var;
                tapGestureDetectorKt$processTapGesture$1.b = d0Var;
                tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var;
                tapGestureDetectorKt$processTapGesture$1.f3291d = null;
                tapGestureDetectorKt$processTapGesture$1.f3292e = null;
                cVar2 = cVar;
                tapGestureDetectorKt$processTapGesture$1.f3293f = cVar2;
                function2 = function1;
                tapGestureDetectorKt$processTapGesture$1.f3294g = function2;
                tapGestureDetectorKt$processTapGesture$1.f3298k = 1;
                Object objB = b(g0Var, tapGestureDetectorKt$processTapGesture$1, 3);
                if (objB != coroutineSingletons) {
                    g0Var2 = g0Var;
                    d0Var2 = d0Var;
                    function3 = null;
                    objJ = objB;
                    t0Var2 = t0Var;
                    function4 = null;
                    qVar = (androidx.compose.ui.input.pointer.q) objJ;
                    qVar.a();
                    u1VarW = kotlinx.coroutines.n.w(d0Var2, null, CoroutineStart.UNDISPATCHED, new TapGestureDetectorKt$processTapGesture$resetJob$1(t0Var2, null), 1);
                    if (cVar2 != cVar5) {
                        g(d0Var2, u1VarW, new TapGestureDetectorKt$processTapGesture$2(cVar2, t0Var2, qVar, null));
                    }
                    if (function3 == null) {
                        tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                        tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                        tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                        tapGestureDetectorKt$processTapGesture$1.f3291d = function4;
                        tapGestureDetectorKt$processTapGesture$1.f3292e = function3;
                        tapGestureDetectorKt$processTapGesture$1.f3293f = cVar2;
                        tapGestureDetectorKt$processTapGesture$1.f3294g = function2;
                        tapGestureDetectorKt$processTapGesture$1.f3295h = u1VarW;
                        tapGestureDetectorKt$processTapGesture$1.f3298k = 2;
                        objJ = j(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                        if (objJ != coroutineSingletons) {
                            kotlin.jvm.functions.c cVar6 = cVar2;
                            function8 = function3;
                            g1Var = u1VarW;
                            cVar3 = cVar6;
                            Function1 function18 = function2;
                            function9 = function4;
                            function10 = function18;
                            qVar3 = (androidx.compose.ui.input.pointer.q) objJ;
                            if (qVar3 == null) {
                                g1VarG = g(d0Var2, g1Var, new TapGestureDetectorKt$processTapGesture$4(t0Var2, null));
                            } else {
                                qVar3.a();
                                g1VarG = g(d0Var2, g1Var, new TapGestureDetectorKt$processTapGesture$5(t0Var2, null));
                            }
                            if (qVar3 != null) {
                                if (function9 == null) {
                                    tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                                    tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                                    tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                                    tapGestureDetectorKt$processTapGesture$1.f3291d = function9;
                                    tapGestureDetectorKt$processTapGesture$1.f3292e = function8;
                                    tapGestureDetectorKt$processTapGesture$1.f3293f = cVar3;
                                    tapGestureDetectorKt$processTapGesture$1.f3294g = function10;
                                    tapGestureDetectorKt$processTapGesture$1.f3295h = qVar3;
                                    tapGestureDetectorKt$processTapGesture$1.f3296i = g1VarG;
                                    tapGestureDetectorKt$processTapGesture$1.f3298k = 5;
                                    function11 = function8;
                                    objK = g0Var2.k(g0Var2.g().a(), new TapGestureDetectorKt$awaitSecondDown$2(qVar3, null), tapGestureDetectorKt$processTapGesture$1);
                                    if (objK != coroutineSingletons) {
                                        cVar4 = cVar3;
                                        function12 = function10;
                                        qVar4 = qVar3;
                                        objJ = objK;
                                        function13 = function11;
                                        qVar5 = (androidx.compose.ui.input.pointer.q) objJ;
                                        if (qVar5 != null) {
                                            u1VarW2 = kotlinx.coroutines.n.w(d0Var2, null, CoroutineStart.UNDISPATCHED, new TapGestureDetectorKt$processTapGesture$6(g1VarG, t0Var2, null), 1);
                                            if (cVar4 != cVar5) {
                                                g(d0Var2, u1VarW2, new TapGestureDetectorKt$processTapGesture$7(cVar4, t0Var2, qVar5, null));
                                            }
                                            if (function13 == null) {
                                                tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var2;
                                                tapGestureDetectorKt$processTapGesture$1.b = t0Var2;
                                                tapGestureDetectorKt$processTapGesture$1.f3290c = function9;
                                                tapGestureDetectorKt$processTapGesture$1.f3291d = function12;
                                                tapGestureDetectorKt$processTapGesture$1.f3292e = u1VarW2;
                                                tapGestureDetectorKt$processTapGesture$1.f3293f = qVar4;
                                                tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                                                tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                                                tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                                                tapGestureDetectorKt$processTapGesture$1.f3298k = 6;
                                                objJ = j(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                                                if (objJ != coroutineSingletons) {
                                                    g1Var2 = u1VarW2;
                                                    qVar4 = qVar4;
                                                    function16 = function12;
                                                    function17 = function9;
                                                    t0Var5 = t0Var2;
                                                    d0Var5 = d0Var2;
                                                    qVar7 = (androidx.compose.ui.input.pointer.q) objJ;
                                                    if (qVar7 != null) {
                                                        qVar7.a();
                                                        g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                                        function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                                                    } else {
                                                        g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                                        if (function16 != null) {
                                                            function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                                        }
                                                    }
                                                }
                                            } else {
                                                tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                                                tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                                                tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                                                tapGestureDetectorKt$processTapGesture$1.f3291d = function9;
                                                tapGestureDetectorKt$processTapGesture$1.f3292e = function13;
                                                tapGestureDetectorKt$processTapGesture$1.f3293f = function12;
                                                tapGestureDetectorKt$processTapGesture$1.f3294g = u1VarW2;
                                                tapGestureDetectorKt$processTapGesture$1.f3295h = qVar4;
                                                tapGestureDetectorKt$processTapGesture$1.f3296i = qVar5;
                                                tapGestureDetectorKt$processTapGesture$1.f3298k = 7;
                                                objI2 = i(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                                                if (objI2 != coroutineSingletons) {
                                                    function14 = function12;
                                                    function15 = function9;
                                                    t0Var4 = t0Var2;
                                                    d0Var4 = d0Var2;
                                                    g0Var4 = g0Var2;
                                                    g1Var2 = u1VarW2;
                                                    qVar6 = qVar5;
                                                    objJ = objI2;
                                                    o0Var2 = (o0) objJ;
                                                    if (Intrinsics.e(o0Var2, n0Var)) {
                                                        function13.invoke(new androidx.compose.ui.geometry.b(qVar6.f7555c));
                                                        tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var4;
                                                        tapGestureDetectorKt$processTapGesture$1.b = t0Var4;
                                                        tapGestureDetectorKt$processTapGesture$1.f3290c = g1Var2;
                                                        tapGestureDetectorKt$processTapGesture$1.f3291d = null;
                                                        tapGestureDetectorKt$processTapGesture$1.f3292e = null;
                                                        tapGestureDetectorKt$processTapGesture$1.f3293f = null;
                                                        tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                                                        tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                                                        tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                                                        tapGestureDetectorKt$processTapGesture$1.f3298k = 8;
                                                        if (c(g0Var4, tapGestureDetectorKt$processTapGesture$1) != coroutineSingletons) {
                                                            g1Var3 = g1Var2;
                                                            t0Var6 = t0Var4;
                                                            d0Var6 = d0Var4;
                                                            g(d0Var6, g1Var3, new TapGestureDetectorKt$processTapGesture$secondUp$1(t0Var6, null));
                                                            return Unit.f87273a;
                                                        }
                                                    } else {
                                                        if (o0Var2 instanceof m0) {
                                                            qVar7 = ((m0) o0Var2).f3398a;
                                                        } else {
                                                            if (o0Var2 instanceof l0) {
                                                                androidx.work.impl.model.p.j();
                                                                return null;
                                                            }
                                                            qVar7 = null;
                                                        }
                                                        function16 = function14;
                                                        function17 = function15;
                                                        t0Var5 = t0Var4;
                                                        d0Var5 = d0Var4;
                                                        if (qVar7 != null) {
                                                            qVar7.a();
                                                            g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                                            function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                                                        } else {
                                                            g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                                            if (function16 != null) {
                                                                function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (function12 != null) {
                                            function12.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                        }
                                    }
                                } else if (function10 != null) {
                                    function10.invoke(new androidx.compose.ui.geometry.b(qVar3.f7555c));
                                }
                            }
                            return Unit.f87273a;
                        }
                    } else {
                        tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                        tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                        tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                        tapGestureDetectorKt$processTapGesture$1.f3291d = function4;
                        tapGestureDetectorKt$processTapGesture$1.f3292e = function3;
                        tapGestureDetectorKt$processTapGesture$1.f3293f = cVar2;
                        tapGestureDetectorKt$processTapGesture$1.f3294g = function2;
                        tapGestureDetectorKt$processTapGesture$1.f3295h = qVar;
                        tapGestureDetectorKt$processTapGesture$1.f3296i = u1VarW;
                        tapGestureDetectorKt$processTapGesture$1.f3298k = 3;
                        objI = i(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                        if (objI != coroutineSingletons) {
                            Function1 function19 = function2;
                            function5 = function3;
                            g1Var = u1VarW;
                            function6 = function19;
                            Function1 function20 = function4;
                            qVar2 = qVar;
                            objJ = objI;
                            g0Var3 = g0Var2;
                            function7 = function20;
                            o0Var = (o0) objJ;
                            if (!Intrinsics.e(o0Var, n0Var)) {
                                if (o0Var instanceof m0) {
                                    qVar3 = ((m0) o0Var).f3398a;
                                } else {
                                    if (!(o0Var instanceof l0)) {
                                        androidx.work.impl.model.p.j();
                                        return null;
                                    }
                                    qVar3 = null;
                                }
                                function10 = function6;
                                cVar3 = cVar2;
                                function8 = function5;
                                function9 = function7;
                                g0Var2 = g0Var3;
                                if (qVar3 == null) {
                                    g1VarG = g(d0Var2, g1Var, new TapGestureDetectorKt$processTapGesture$4(t0Var2, null));
                                } else {
                                    qVar3.a();
                                    g1VarG = g(d0Var2, g1Var, new TapGestureDetectorKt$processTapGesture$5(t0Var2, null));
                                }
                                if (qVar3 != null) {
                                    if (function9 == null) {
                                        tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                                        tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                                        tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                                        tapGestureDetectorKt$processTapGesture$1.f3291d = function9;
                                        tapGestureDetectorKt$processTapGesture$1.f3292e = function8;
                                        tapGestureDetectorKt$processTapGesture$1.f3293f = cVar3;
                                        tapGestureDetectorKt$processTapGesture$1.f3294g = function10;
                                        tapGestureDetectorKt$processTapGesture$1.f3295h = qVar3;
                                        tapGestureDetectorKt$processTapGesture$1.f3296i = g1VarG;
                                        tapGestureDetectorKt$processTapGesture$1.f3298k = 5;
                                        function11 = function8;
                                        objK = g0Var2.k(g0Var2.g().a(), new TapGestureDetectorKt$awaitSecondDown$2(qVar3, null), tapGestureDetectorKt$processTapGesture$1);
                                        if (objK != coroutineSingletons) {
                                            cVar4 = cVar3;
                                            function12 = function10;
                                            qVar4 = qVar3;
                                            objJ = objK;
                                            function13 = function11;
                                            qVar5 = (androidx.compose.ui.input.pointer.q) objJ;
                                            if (qVar5 != null) {
                                                u1VarW2 = kotlinx.coroutines.n.w(d0Var2, null, CoroutineStart.UNDISPATCHED, new TapGestureDetectorKt$processTapGesture$6(g1VarG, t0Var2, null), 1);
                                                if (cVar4 != cVar5) {
                                                    g(d0Var2, u1VarW2, new TapGestureDetectorKt$processTapGesture$7(cVar4, t0Var2, qVar5, null));
                                                }
                                                if (function13 == null) {
                                                    tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var2;
                                                    tapGestureDetectorKt$processTapGesture$1.b = t0Var2;
                                                    tapGestureDetectorKt$processTapGesture$1.f3290c = function9;
                                                    tapGestureDetectorKt$processTapGesture$1.f3291d = function12;
                                                    tapGestureDetectorKt$processTapGesture$1.f3292e = u1VarW2;
                                                    tapGestureDetectorKt$processTapGesture$1.f3293f = qVar4;
                                                    tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                                                    tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                                                    tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                                                    tapGestureDetectorKt$processTapGesture$1.f3298k = 6;
                                                    objJ = j(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                                                    if (objJ != coroutineSingletons) {
                                                        g1Var2 = u1VarW2;
                                                        qVar4 = qVar4;
                                                        function16 = function12;
                                                        function17 = function9;
                                                        t0Var5 = t0Var2;
                                                        d0Var5 = d0Var2;
                                                        qVar7 = (androidx.compose.ui.input.pointer.q) objJ;
                                                        if (qVar7 != null) {
                                                            qVar7.a();
                                                            g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                                            function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                                                        } else {
                                                            g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                                            if (function16 != null) {
                                                                function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                                                    tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                                                    tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                                                    tapGestureDetectorKt$processTapGesture$1.f3291d = function9;
                                                    tapGestureDetectorKt$processTapGesture$1.f3292e = function13;
                                                    tapGestureDetectorKt$processTapGesture$1.f3293f = function12;
                                                    tapGestureDetectorKt$processTapGesture$1.f3294g = u1VarW2;
                                                    tapGestureDetectorKt$processTapGesture$1.f3295h = qVar4;
                                                    tapGestureDetectorKt$processTapGesture$1.f3296i = qVar5;
                                                    tapGestureDetectorKt$processTapGesture$1.f3298k = 7;
                                                    objI2 = i(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                                                    if (objI2 != coroutineSingletons) {
                                                        function14 = function12;
                                                        function15 = function9;
                                                        t0Var4 = t0Var2;
                                                        d0Var4 = d0Var2;
                                                        g0Var4 = g0Var2;
                                                        g1Var2 = u1VarW2;
                                                        qVar6 = qVar5;
                                                        objJ = objI2;
                                                        o0Var2 = (o0) objJ;
                                                        if (Intrinsics.e(o0Var2, n0Var)) {
                                                            function13.invoke(new androidx.compose.ui.geometry.b(qVar6.f7555c));
                                                            tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var4;
                                                            tapGestureDetectorKt$processTapGesture$1.b = t0Var4;
                                                            tapGestureDetectorKt$processTapGesture$1.f3290c = g1Var2;
                                                            tapGestureDetectorKt$processTapGesture$1.f3291d = null;
                                                            tapGestureDetectorKt$processTapGesture$1.f3292e = null;
                                                            tapGestureDetectorKt$processTapGesture$1.f3293f = null;
                                                            tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                                                            tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                                                            tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                                                            tapGestureDetectorKt$processTapGesture$1.f3298k = 8;
                                                            if (c(g0Var4, tapGestureDetectorKt$processTapGesture$1) != coroutineSingletons) {
                                                                g1Var3 = g1Var2;
                                                                t0Var6 = t0Var4;
                                                                d0Var6 = d0Var4;
                                                                g(d0Var6, g1Var3, new TapGestureDetectorKt$processTapGesture$secondUp$1(t0Var6, null));
                                                                return Unit.f87273a;
                                                            }
                                                        } else {
                                                            if (o0Var2 instanceof m0) {
                                                                qVar7 = ((m0) o0Var2).f3398a;
                                                            } else {
                                                                if (o0Var2 instanceof l0) {
                                                                    androidx.work.impl.model.p.j();
                                                                    return null;
                                                                }
                                                                qVar7 = null;
                                                            }
                                                            function16 = function14;
                                                            function17 = function15;
                                                            t0Var5 = t0Var4;
                                                            d0Var5 = d0Var4;
                                                            if (qVar7 != null) {
                                                                qVar7.a();
                                                                g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                                                function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                                                            } else {
                                                                g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                                                if (function16 != null) {
                                                                    function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (function12 != null) {
                                                function12.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                            }
                                        }
                                    } else if (function10 != null) {
                                        function10.invoke(new androidx.compose.ui.geometry.b(qVar3.f7555c));
                                    }
                                }
                                return Unit.f87273a;
                            }
                            function5.invoke(new androidx.compose.ui.geometry.b(qVar2.f7555c));
                            tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var2;
                            tapGestureDetectorKt$processTapGesture$1.b = t0Var2;
                            tapGestureDetectorKt$processTapGesture$1.f3290c = g1Var;
                            tapGestureDetectorKt$processTapGesture$1.f3291d = null;
                            tapGestureDetectorKt$processTapGesture$1.f3292e = null;
                            tapGestureDetectorKt$processTapGesture$1.f3293f = null;
                            tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                            tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                            tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                            tapGestureDetectorKt$processTapGesture$1.f3298k = 4;
                            if (c(g0Var3, tapGestureDetectorKt$processTapGesture$1) != coroutineSingletons) {
                                t0Var3 = t0Var2;
                                d0Var3 = d0Var2;
                                g(d0Var3, g1Var, new TapGestureDetectorKt$processTapGesture$3(t0Var3, null));
                                return Unit.f87273a;
                            }
                        }
                    }
                }
                return coroutineSingletons;
            case 1:
                Function1 function21 = (Function1) tapGestureDetectorKt$processTapGesture$1.f3294g;
                kotlin.jvm.functions.c cVar7 = (kotlin.jvm.functions.c) tapGestureDetectorKt$processTapGesture$1.f3293f;
                Function1 function22 = (Function1) tapGestureDetectorKt$processTapGesture$1.f3292e;
                Function1 function23 = tapGestureDetectorKt$processTapGesture$1.f3291d;
                t0Var2 = (t0) tapGestureDetectorKt$processTapGesture$1.f3290c;
                d0Var2 = (kotlinx.coroutines.d0) tapGestureDetectorKt$processTapGesture$1.b;
                g0Var2 = (androidx.compose.ui.input.pointer.g0) tapGestureDetectorKt$processTapGesture$1.f3289a;
                kotlin.l.b(objJ);
                function2 = function21;
                function3 = function22;
                cVar2 = cVar7;
                function4 = function23;
                qVar = (androidx.compose.ui.input.pointer.q) objJ;
                qVar.a();
                u1VarW = kotlinx.coroutines.n.w(d0Var2, null, CoroutineStart.UNDISPATCHED, new TapGestureDetectorKt$processTapGesture$resetJob$1(t0Var2, null), 1);
                if (cVar2 != cVar5) {
                    g(d0Var2, u1VarW, new TapGestureDetectorKt$processTapGesture$2(cVar2, t0Var2, qVar, null));
                }
                if (function3 == null) {
                    tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                    tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                    tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                    tapGestureDetectorKt$processTapGesture$1.f3291d = function4;
                    tapGestureDetectorKt$processTapGesture$1.f3292e = function3;
                    tapGestureDetectorKt$processTapGesture$1.f3293f = cVar2;
                    tapGestureDetectorKt$processTapGesture$1.f3294g = function2;
                    tapGestureDetectorKt$processTapGesture$1.f3295h = u1VarW;
                    tapGestureDetectorKt$processTapGesture$1.f3298k = 2;
                    objJ = j(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                    if (objJ != coroutineSingletons) {
                        kotlin.jvm.functions.c cVar8 = cVar2;
                        function8 = function3;
                        g1Var = u1VarW;
                        cVar3 = cVar8;
                        Function1 function110 = function2;
                        function9 = function4;
                        function10 = function110;
                        qVar3 = (androidx.compose.ui.input.pointer.q) objJ;
                        if (qVar3 == null) {
                            g1VarG = g(d0Var2, g1Var, new TapGestureDetectorKt$processTapGesture$4(t0Var2, null));
                        } else {
                            qVar3.a();
                            g1VarG = g(d0Var2, g1Var, new TapGestureDetectorKt$processTapGesture$5(t0Var2, null));
                        }
                        if (qVar3 != null) {
                            if (function9 == null) {
                                tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                                tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                                tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                                tapGestureDetectorKt$processTapGesture$1.f3291d = function9;
                                tapGestureDetectorKt$processTapGesture$1.f3292e = function8;
                                tapGestureDetectorKt$processTapGesture$1.f3293f = cVar3;
                                tapGestureDetectorKt$processTapGesture$1.f3294g = function10;
                                tapGestureDetectorKt$processTapGesture$1.f3295h = qVar3;
                                tapGestureDetectorKt$processTapGesture$1.f3296i = g1VarG;
                                tapGestureDetectorKt$processTapGesture$1.f3298k = 5;
                                function11 = function8;
                                objK = g0Var2.k(g0Var2.g().a(), new TapGestureDetectorKt$awaitSecondDown$2(qVar3, null), tapGestureDetectorKt$processTapGesture$1);
                                if (objK != coroutineSingletons) {
                                    cVar4 = cVar3;
                                    function12 = function10;
                                    qVar4 = qVar3;
                                    objJ = objK;
                                    function13 = function11;
                                    qVar5 = (androidx.compose.ui.input.pointer.q) objJ;
                                    if (qVar5 != null) {
                                        u1VarW2 = kotlinx.coroutines.n.w(d0Var2, null, CoroutineStart.UNDISPATCHED, new TapGestureDetectorKt$processTapGesture$6(g1VarG, t0Var2, null), 1);
                                        if (cVar4 != cVar5) {
                                            g(d0Var2, u1VarW2, new TapGestureDetectorKt$processTapGesture$7(cVar4, t0Var2, qVar5, null));
                                        }
                                        if (function13 == null) {
                                            tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var2;
                                            tapGestureDetectorKt$processTapGesture$1.b = t0Var2;
                                            tapGestureDetectorKt$processTapGesture$1.f3290c = function9;
                                            tapGestureDetectorKt$processTapGesture$1.f3291d = function12;
                                            tapGestureDetectorKt$processTapGesture$1.f3292e = u1VarW2;
                                            tapGestureDetectorKt$processTapGesture$1.f3293f = qVar4;
                                            tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                                            tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                                            tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                                            tapGestureDetectorKt$processTapGesture$1.f3298k = 6;
                                            objJ = j(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                                            if (objJ != coroutineSingletons) {
                                                g1Var2 = u1VarW2;
                                                qVar4 = qVar4;
                                                function16 = function12;
                                                function17 = function9;
                                                t0Var5 = t0Var2;
                                                d0Var5 = d0Var2;
                                                qVar7 = (androidx.compose.ui.input.pointer.q) objJ;
                                                if (qVar7 != null) {
                                                    qVar7.a();
                                                    g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                                    function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                                                } else {
                                                    g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                                    if (function16 != null) {
                                                        function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                                    }
                                                }
                                            }
                                        } else {
                                            tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                                            tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                                            tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                                            tapGestureDetectorKt$processTapGesture$1.f3291d = function9;
                                            tapGestureDetectorKt$processTapGesture$1.f3292e = function13;
                                            tapGestureDetectorKt$processTapGesture$1.f3293f = function12;
                                            tapGestureDetectorKt$processTapGesture$1.f3294g = u1VarW2;
                                            tapGestureDetectorKt$processTapGesture$1.f3295h = qVar4;
                                            tapGestureDetectorKt$processTapGesture$1.f3296i = qVar5;
                                            tapGestureDetectorKt$processTapGesture$1.f3298k = 7;
                                            objI2 = i(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                                            if (objI2 != coroutineSingletons) {
                                                function14 = function12;
                                                function15 = function9;
                                                t0Var4 = t0Var2;
                                                d0Var4 = d0Var2;
                                                g0Var4 = g0Var2;
                                                g1Var2 = u1VarW2;
                                                qVar6 = qVar5;
                                                objJ = objI2;
                                                o0Var2 = (o0) objJ;
                                                if (Intrinsics.e(o0Var2, n0Var)) {
                                                    function13.invoke(new androidx.compose.ui.geometry.b(qVar6.f7555c));
                                                    tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var4;
                                                    tapGestureDetectorKt$processTapGesture$1.b = t0Var4;
                                                    tapGestureDetectorKt$processTapGesture$1.f3290c = g1Var2;
                                                    tapGestureDetectorKt$processTapGesture$1.f3291d = null;
                                                    tapGestureDetectorKt$processTapGesture$1.f3292e = null;
                                                    tapGestureDetectorKt$processTapGesture$1.f3293f = null;
                                                    tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                                                    tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                                                    tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                                                    tapGestureDetectorKt$processTapGesture$1.f3298k = 8;
                                                    if (c(g0Var4, tapGestureDetectorKt$processTapGesture$1) != coroutineSingletons) {
                                                        g1Var3 = g1Var2;
                                                        t0Var6 = t0Var4;
                                                        d0Var6 = d0Var4;
                                                        g(d0Var6, g1Var3, new TapGestureDetectorKt$processTapGesture$secondUp$1(t0Var6, null));
                                                        return Unit.f87273a;
                                                    }
                                                } else {
                                                    if (o0Var2 instanceof m0) {
                                                        qVar7 = ((m0) o0Var2).f3398a;
                                                    } else {
                                                        if (o0Var2 instanceof l0) {
                                                            androidx.work.impl.model.p.j();
                                                            return null;
                                                        }
                                                        qVar7 = null;
                                                    }
                                                    function16 = function14;
                                                    function17 = function15;
                                                    t0Var5 = t0Var4;
                                                    d0Var5 = d0Var4;
                                                    if (qVar7 != null) {
                                                        qVar7.a();
                                                        g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                                        function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                                                    } else {
                                                        g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                                        if (function16 != null) {
                                                            function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (function12 != null) {
                                        function12.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                    }
                                }
                            } else if (function10 != null) {
                                function10.invoke(new androidx.compose.ui.geometry.b(qVar3.f7555c));
                            }
                        }
                        return Unit.f87273a;
                    }
                } else {
                    tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                    tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                    tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                    tapGestureDetectorKt$processTapGesture$1.f3291d = function4;
                    tapGestureDetectorKt$processTapGesture$1.f3292e = function3;
                    tapGestureDetectorKt$processTapGesture$1.f3293f = cVar2;
                    tapGestureDetectorKt$processTapGesture$1.f3294g = function2;
                    tapGestureDetectorKt$processTapGesture$1.f3295h = qVar;
                    tapGestureDetectorKt$processTapGesture$1.f3296i = u1VarW;
                    tapGestureDetectorKt$processTapGesture$1.f3298k = 3;
                    objI = i(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                    if (objI != coroutineSingletons) {
                        Function1 function111 = function2;
                        function5 = function3;
                        g1Var = u1VarW;
                        function6 = function111;
                        Function1 function24 = function4;
                        qVar2 = qVar;
                        objJ = objI;
                        g0Var3 = g0Var2;
                        function7 = function24;
                        o0Var = (o0) objJ;
                        if (!Intrinsics.e(o0Var, n0Var)) {
                            if (o0Var instanceof m0) {
                                qVar3 = ((m0) o0Var).f3398a;
                            } else {
                                if (!(o0Var instanceof l0)) {
                                    androidx.work.impl.model.p.j();
                                    return null;
                                }
                                qVar3 = null;
                            }
                            function10 = function6;
                            cVar3 = cVar2;
                            function8 = function5;
                            function9 = function7;
                            g0Var2 = g0Var3;
                            if (qVar3 == null) {
                                g1VarG = g(d0Var2, g1Var, new TapGestureDetectorKt$processTapGesture$4(t0Var2, null));
                            } else {
                                qVar3.a();
                                g1VarG = g(d0Var2, g1Var, new TapGestureDetectorKt$processTapGesture$5(t0Var2, null));
                            }
                            if (qVar3 != null) {
                                if (function9 == null) {
                                    tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                                    tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                                    tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                                    tapGestureDetectorKt$processTapGesture$1.f3291d = function9;
                                    tapGestureDetectorKt$processTapGesture$1.f3292e = function8;
                                    tapGestureDetectorKt$processTapGesture$1.f3293f = cVar3;
                                    tapGestureDetectorKt$processTapGesture$1.f3294g = function10;
                                    tapGestureDetectorKt$processTapGesture$1.f3295h = qVar3;
                                    tapGestureDetectorKt$processTapGesture$1.f3296i = g1VarG;
                                    tapGestureDetectorKt$processTapGesture$1.f3298k = 5;
                                    function11 = function8;
                                    objK = g0Var2.k(g0Var2.g().a(), new TapGestureDetectorKt$awaitSecondDown$2(qVar3, null), tapGestureDetectorKt$processTapGesture$1);
                                    if (objK != coroutineSingletons) {
                                        cVar4 = cVar3;
                                        function12 = function10;
                                        qVar4 = qVar3;
                                        objJ = objK;
                                        function13 = function11;
                                        qVar5 = (androidx.compose.ui.input.pointer.q) objJ;
                                        if (qVar5 != null) {
                                            u1VarW2 = kotlinx.coroutines.n.w(d0Var2, null, CoroutineStart.UNDISPATCHED, new TapGestureDetectorKt$processTapGesture$6(g1VarG, t0Var2, null), 1);
                                            if (cVar4 != cVar5) {
                                                g(d0Var2, u1VarW2, new TapGestureDetectorKt$processTapGesture$7(cVar4, t0Var2, qVar5, null));
                                            }
                                            if (function13 == null) {
                                                tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var2;
                                                tapGestureDetectorKt$processTapGesture$1.b = t0Var2;
                                                tapGestureDetectorKt$processTapGesture$1.f3290c = function9;
                                                tapGestureDetectorKt$processTapGesture$1.f3291d = function12;
                                                tapGestureDetectorKt$processTapGesture$1.f3292e = u1VarW2;
                                                tapGestureDetectorKt$processTapGesture$1.f3293f = qVar4;
                                                tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                                                tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                                                tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                                                tapGestureDetectorKt$processTapGesture$1.f3298k = 6;
                                                objJ = j(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                                                if (objJ != coroutineSingletons) {
                                                    g1Var2 = u1VarW2;
                                                    qVar4 = qVar4;
                                                    function16 = function12;
                                                    function17 = function9;
                                                    t0Var5 = t0Var2;
                                                    d0Var5 = d0Var2;
                                                    qVar7 = (androidx.compose.ui.input.pointer.q) objJ;
                                                    if (qVar7 != null) {
                                                        qVar7.a();
                                                        g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                                        function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                                                    } else {
                                                        g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                                        if (function16 != null) {
                                                            function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                                        }
                                                    }
                                                }
                                            } else {
                                                tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                                                tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                                                tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                                                tapGestureDetectorKt$processTapGesture$1.f3291d = function9;
                                                tapGestureDetectorKt$processTapGesture$1.f3292e = function13;
                                                tapGestureDetectorKt$processTapGesture$1.f3293f = function12;
                                                tapGestureDetectorKt$processTapGesture$1.f3294g = u1VarW2;
                                                tapGestureDetectorKt$processTapGesture$1.f3295h = qVar4;
                                                tapGestureDetectorKt$processTapGesture$1.f3296i = qVar5;
                                                tapGestureDetectorKt$processTapGesture$1.f3298k = 7;
                                                objI2 = i(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                                                if (objI2 != coroutineSingletons) {
                                                    function14 = function12;
                                                    function15 = function9;
                                                    t0Var4 = t0Var2;
                                                    d0Var4 = d0Var2;
                                                    g0Var4 = g0Var2;
                                                    g1Var2 = u1VarW2;
                                                    qVar6 = qVar5;
                                                    objJ = objI2;
                                                    o0Var2 = (o0) objJ;
                                                    if (Intrinsics.e(o0Var2, n0Var)) {
                                                        function13.invoke(new androidx.compose.ui.geometry.b(qVar6.f7555c));
                                                        tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var4;
                                                        tapGestureDetectorKt$processTapGesture$1.b = t0Var4;
                                                        tapGestureDetectorKt$processTapGesture$1.f3290c = g1Var2;
                                                        tapGestureDetectorKt$processTapGesture$1.f3291d = null;
                                                        tapGestureDetectorKt$processTapGesture$1.f3292e = null;
                                                        tapGestureDetectorKt$processTapGesture$1.f3293f = null;
                                                        tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                                                        tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                                                        tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                                                        tapGestureDetectorKt$processTapGesture$1.f3298k = 8;
                                                        if (c(g0Var4, tapGestureDetectorKt$processTapGesture$1) != coroutineSingletons) {
                                                            g1Var3 = g1Var2;
                                                            t0Var6 = t0Var4;
                                                            d0Var6 = d0Var4;
                                                            g(d0Var6, g1Var3, new TapGestureDetectorKt$processTapGesture$secondUp$1(t0Var6, null));
                                                            return Unit.f87273a;
                                                        }
                                                    } else {
                                                        if (o0Var2 instanceof m0) {
                                                            qVar7 = ((m0) o0Var2).f3398a;
                                                        } else {
                                                            if (o0Var2 instanceof l0) {
                                                                androidx.work.impl.model.p.j();
                                                                return null;
                                                            }
                                                            qVar7 = null;
                                                        }
                                                        function16 = function14;
                                                        function17 = function15;
                                                        t0Var5 = t0Var4;
                                                        d0Var5 = d0Var4;
                                                        if (qVar7 != null) {
                                                            qVar7.a();
                                                            g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                                            function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                                                        } else {
                                                            g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                                            if (function16 != null) {
                                                                function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (function12 != null) {
                                            function12.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                        }
                                    }
                                } else if (function10 != null) {
                                    function10.invoke(new androidx.compose.ui.geometry.b(qVar3.f7555c));
                                }
                            }
                            return Unit.f87273a;
                        }
                        function5.invoke(new androidx.compose.ui.geometry.b(qVar2.f7555c));
                        tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var2;
                        tapGestureDetectorKt$processTapGesture$1.b = t0Var2;
                        tapGestureDetectorKt$processTapGesture$1.f3290c = g1Var;
                        tapGestureDetectorKt$processTapGesture$1.f3291d = null;
                        tapGestureDetectorKt$processTapGesture$1.f3292e = null;
                        tapGestureDetectorKt$processTapGesture$1.f3293f = null;
                        tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                        tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                        tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                        tapGestureDetectorKt$processTapGesture$1.f3298k = 4;
                        if (c(g0Var3, tapGestureDetectorKt$processTapGesture$1) != coroutineSingletons) {
                            t0Var3 = t0Var2;
                            d0Var3 = d0Var2;
                            g(d0Var3, g1Var, new TapGestureDetectorKt$processTapGesture$3(t0Var3, null));
                            return Unit.f87273a;
                        }
                    }
                }
                return coroutineSingletons;
            case 2:
                g1Var = (kotlinx.coroutines.g1) tapGestureDetectorKt$processTapGesture$1.f3295h;
                function10 = (Function1) tapGestureDetectorKt$processTapGesture$1.f3294g;
                cVar3 = (kotlin.jvm.functions.c) tapGestureDetectorKt$processTapGesture$1.f3293f;
                function8 = (Function1) tapGestureDetectorKt$processTapGesture$1.f3292e;
                function9 = tapGestureDetectorKt$processTapGesture$1.f3291d;
                t0Var2 = (t0) tapGestureDetectorKt$processTapGesture$1.f3290c;
                d0Var2 = (kotlinx.coroutines.d0) tapGestureDetectorKt$processTapGesture$1.b;
                g0Var2 = (androidx.compose.ui.input.pointer.g0) tapGestureDetectorKt$processTapGesture$1.f3289a;
                kotlin.l.b(objJ);
                qVar3 = (androidx.compose.ui.input.pointer.q) objJ;
                if (qVar3 == null) {
                    g1VarG = g(d0Var2, g1Var, new TapGestureDetectorKt$processTapGesture$4(t0Var2, null));
                } else {
                    qVar3.a();
                    g1VarG = g(d0Var2, g1Var, new TapGestureDetectorKt$processTapGesture$5(t0Var2, null));
                }
                if (qVar3 != null) {
                    if (function9 == null) {
                        tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                        tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                        tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                        tapGestureDetectorKt$processTapGesture$1.f3291d = function9;
                        tapGestureDetectorKt$processTapGesture$1.f3292e = function8;
                        tapGestureDetectorKt$processTapGesture$1.f3293f = cVar3;
                        tapGestureDetectorKt$processTapGesture$1.f3294g = function10;
                        tapGestureDetectorKt$processTapGesture$1.f3295h = qVar3;
                        tapGestureDetectorKt$processTapGesture$1.f3296i = g1VarG;
                        tapGestureDetectorKt$processTapGesture$1.f3298k = 5;
                        function11 = function8;
                        objK = g0Var2.k(g0Var2.g().a(), new TapGestureDetectorKt$awaitSecondDown$2(qVar3, null), tapGestureDetectorKt$processTapGesture$1);
                        if (objK != coroutineSingletons) {
                            cVar4 = cVar3;
                            function12 = function10;
                            qVar4 = qVar3;
                            objJ = objK;
                            function13 = function11;
                            qVar5 = (androidx.compose.ui.input.pointer.q) objJ;
                            if (qVar5 != null) {
                                u1VarW2 = kotlinx.coroutines.n.w(d0Var2, null, CoroutineStart.UNDISPATCHED, new TapGestureDetectorKt$processTapGesture$6(g1VarG, t0Var2, null), 1);
                                if (cVar4 != cVar5) {
                                    g(d0Var2, u1VarW2, new TapGestureDetectorKt$processTapGesture$7(cVar4, t0Var2, qVar5, null));
                                }
                                if (function13 == null) {
                                    tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var2;
                                    tapGestureDetectorKt$processTapGesture$1.b = t0Var2;
                                    tapGestureDetectorKt$processTapGesture$1.f3290c = function9;
                                    tapGestureDetectorKt$processTapGesture$1.f3291d = function12;
                                    tapGestureDetectorKt$processTapGesture$1.f3292e = u1VarW2;
                                    tapGestureDetectorKt$processTapGesture$1.f3293f = qVar4;
                                    tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                                    tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                                    tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                                    tapGestureDetectorKt$processTapGesture$1.f3298k = 6;
                                    objJ = j(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                                    if (objJ != coroutineSingletons) {
                                        g1Var2 = u1VarW2;
                                        qVar4 = qVar4;
                                        function16 = function12;
                                        function17 = function9;
                                        t0Var5 = t0Var2;
                                        d0Var5 = d0Var2;
                                        qVar7 = (androidx.compose.ui.input.pointer.q) objJ;
                                        if (qVar7 != null) {
                                            qVar7.a();
                                            g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                            function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                                        } else {
                                            g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                            if (function16 != null) {
                                                function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                            }
                                        }
                                    }
                                } else {
                                    tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                                    tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                                    tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                                    tapGestureDetectorKt$processTapGesture$1.f3291d = function9;
                                    tapGestureDetectorKt$processTapGesture$1.f3292e = function13;
                                    tapGestureDetectorKt$processTapGesture$1.f3293f = function12;
                                    tapGestureDetectorKt$processTapGesture$1.f3294g = u1VarW2;
                                    tapGestureDetectorKt$processTapGesture$1.f3295h = qVar4;
                                    tapGestureDetectorKt$processTapGesture$1.f3296i = qVar5;
                                    tapGestureDetectorKt$processTapGesture$1.f3298k = 7;
                                    objI2 = i(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                                    if (objI2 != coroutineSingletons) {
                                        function14 = function12;
                                        function15 = function9;
                                        t0Var4 = t0Var2;
                                        d0Var4 = d0Var2;
                                        g0Var4 = g0Var2;
                                        g1Var2 = u1VarW2;
                                        qVar6 = qVar5;
                                        objJ = objI2;
                                        o0Var2 = (o0) objJ;
                                        if (Intrinsics.e(o0Var2, n0Var)) {
                                            function13.invoke(new androidx.compose.ui.geometry.b(qVar6.f7555c));
                                            tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var4;
                                            tapGestureDetectorKt$processTapGesture$1.b = t0Var4;
                                            tapGestureDetectorKt$processTapGesture$1.f3290c = g1Var2;
                                            tapGestureDetectorKt$processTapGesture$1.f3291d = null;
                                            tapGestureDetectorKt$processTapGesture$1.f3292e = null;
                                            tapGestureDetectorKt$processTapGesture$1.f3293f = null;
                                            tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                                            tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                                            tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                                            tapGestureDetectorKt$processTapGesture$1.f3298k = 8;
                                            if (c(g0Var4, tapGestureDetectorKt$processTapGesture$1) != coroutineSingletons) {
                                                g1Var3 = g1Var2;
                                                t0Var6 = t0Var4;
                                                d0Var6 = d0Var4;
                                                g(d0Var6, g1Var3, new TapGestureDetectorKt$processTapGesture$secondUp$1(t0Var6, null));
                                                return Unit.f87273a;
                                            }
                                        } else {
                                            if (o0Var2 instanceof m0) {
                                                qVar7 = ((m0) o0Var2).f3398a;
                                            } else {
                                                if (o0Var2 instanceof l0) {
                                                    androidx.work.impl.model.p.j();
                                                    return null;
                                                }
                                                qVar7 = null;
                                            }
                                            function16 = function14;
                                            function17 = function15;
                                            t0Var5 = t0Var4;
                                            d0Var5 = d0Var4;
                                            if (qVar7 != null) {
                                                qVar7.a();
                                                g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                                function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                                            } else {
                                                g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                                if (function16 != null) {
                                                    function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (function12 != null) {
                                function12.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (function10 != null) {
                        function10.invoke(new androidx.compose.ui.geometry.b(qVar3.f7555c));
                    }
                }
                return Unit.f87273a;
            case 3:
                g1Var = (kotlinx.coroutines.g1) tapGestureDetectorKt$processTapGesture$1.f3296i;
                qVar2 = (androidx.compose.ui.input.pointer.q) tapGestureDetectorKt$processTapGesture$1.f3295h;
                function6 = (Function1) tapGestureDetectorKt$processTapGesture$1.f3294g;
                cVar2 = (kotlin.jvm.functions.c) tapGestureDetectorKt$processTapGesture$1.f3293f;
                function5 = (Function1) tapGestureDetectorKt$processTapGesture$1.f3292e;
                Function1 function25 = tapGestureDetectorKt$processTapGesture$1.f3291d;
                t0 t0Var7 = (t0) tapGestureDetectorKt$processTapGesture$1.f3290c;
                kotlinx.coroutines.d0 d0Var7 = (kotlinx.coroutines.d0) tapGestureDetectorKt$processTapGesture$1.b;
                g0Var3 = (androidx.compose.ui.input.pointer.g0) tapGestureDetectorKt$processTapGesture$1.f3289a;
                kotlin.l.b(objJ);
                function7 = function25;
                t0Var2 = t0Var7;
                d0Var2 = d0Var7;
                o0Var = (o0) objJ;
                if (!Intrinsics.e(o0Var, n0Var)) {
                    if (o0Var instanceof m0) {
                        qVar3 = ((m0) o0Var).f3398a;
                    } else {
                        if (!(o0Var instanceof l0)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        qVar3 = null;
                    }
                    function10 = function6;
                    cVar3 = cVar2;
                    function8 = function5;
                    function9 = function7;
                    g0Var2 = g0Var3;
                    if (qVar3 == null) {
                        g1VarG = g(d0Var2, g1Var, new TapGestureDetectorKt$processTapGesture$4(t0Var2, null));
                    } else {
                        qVar3.a();
                        g1VarG = g(d0Var2, g1Var, new TapGestureDetectorKt$processTapGesture$5(t0Var2, null));
                    }
                    if (qVar3 != null) {
                        if (function9 == null) {
                            tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                            tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                            tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                            tapGestureDetectorKt$processTapGesture$1.f3291d = function9;
                            tapGestureDetectorKt$processTapGesture$1.f3292e = function8;
                            tapGestureDetectorKt$processTapGesture$1.f3293f = cVar3;
                            tapGestureDetectorKt$processTapGesture$1.f3294g = function10;
                            tapGestureDetectorKt$processTapGesture$1.f3295h = qVar3;
                            tapGestureDetectorKt$processTapGesture$1.f3296i = g1VarG;
                            tapGestureDetectorKt$processTapGesture$1.f3298k = 5;
                            function11 = function8;
                            objK = g0Var2.k(g0Var2.g().a(), new TapGestureDetectorKt$awaitSecondDown$2(qVar3, null), tapGestureDetectorKt$processTapGesture$1);
                            if (objK != coroutineSingletons) {
                                cVar4 = cVar3;
                                function12 = function10;
                                qVar4 = qVar3;
                                objJ = objK;
                                function13 = function11;
                                qVar5 = (androidx.compose.ui.input.pointer.q) objJ;
                                if (qVar5 != null) {
                                    u1VarW2 = kotlinx.coroutines.n.w(d0Var2, null, CoroutineStart.UNDISPATCHED, new TapGestureDetectorKt$processTapGesture$6(g1VarG, t0Var2, null), 1);
                                    if (cVar4 != cVar5) {
                                        g(d0Var2, u1VarW2, new TapGestureDetectorKt$processTapGesture$7(cVar4, t0Var2, qVar5, null));
                                    }
                                    if (function13 == null) {
                                        tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var2;
                                        tapGestureDetectorKt$processTapGesture$1.b = t0Var2;
                                        tapGestureDetectorKt$processTapGesture$1.f3290c = function9;
                                        tapGestureDetectorKt$processTapGesture$1.f3291d = function12;
                                        tapGestureDetectorKt$processTapGesture$1.f3292e = u1VarW2;
                                        tapGestureDetectorKt$processTapGesture$1.f3293f = qVar4;
                                        tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                                        tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                                        tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                                        tapGestureDetectorKt$processTapGesture$1.f3298k = 6;
                                        objJ = j(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                                        if (objJ != coroutineSingletons) {
                                            g1Var2 = u1VarW2;
                                            qVar4 = qVar4;
                                            function16 = function12;
                                            function17 = function9;
                                            t0Var5 = t0Var2;
                                            d0Var5 = d0Var2;
                                            qVar7 = (androidx.compose.ui.input.pointer.q) objJ;
                                            if (qVar7 != null) {
                                                qVar7.a();
                                                g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                                function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                                            } else {
                                                g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                                if (function16 != null) {
                                                    function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                                }
                                            }
                                        }
                                    } else {
                                        tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                                        tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                                        tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                                        tapGestureDetectorKt$processTapGesture$1.f3291d = function9;
                                        tapGestureDetectorKt$processTapGesture$1.f3292e = function13;
                                        tapGestureDetectorKt$processTapGesture$1.f3293f = function12;
                                        tapGestureDetectorKt$processTapGesture$1.f3294g = u1VarW2;
                                        tapGestureDetectorKt$processTapGesture$1.f3295h = qVar4;
                                        tapGestureDetectorKt$processTapGesture$1.f3296i = qVar5;
                                        tapGestureDetectorKt$processTapGesture$1.f3298k = 7;
                                        objI2 = i(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                                        if (objI2 != coroutineSingletons) {
                                            function14 = function12;
                                            function15 = function9;
                                            t0Var4 = t0Var2;
                                            d0Var4 = d0Var2;
                                            g0Var4 = g0Var2;
                                            g1Var2 = u1VarW2;
                                            qVar6 = qVar5;
                                            objJ = objI2;
                                            o0Var2 = (o0) objJ;
                                            if (Intrinsics.e(o0Var2, n0Var)) {
                                                function13.invoke(new androidx.compose.ui.geometry.b(qVar6.f7555c));
                                                tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var4;
                                                tapGestureDetectorKt$processTapGesture$1.b = t0Var4;
                                                tapGestureDetectorKt$processTapGesture$1.f3290c = g1Var2;
                                                tapGestureDetectorKt$processTapGesture$1.f3291d = null;
                                                tapGestureDetectorKt$processTapGesture$1.f3292e = null;
                                                tapGestureDetectorKt$processTapGesture$1.f3293f = null;
                                                tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                                                tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                                                tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                                                tapGestureDetectorKt$processTapGesture$1.f3298k = 8;
                                                if (c(g0Var4, tapGestureDetectorKt$processTapGesture$1) != coroutineSingletons) {
                                                    g1Var3 = g1Var2;
                                                    t0Var6 = t0Var4;
                                                    d0Var6 = d0Var4;
                                                    g(d0Var6, g1Var3, new TapGestureDetectorKt$processTapGesture$secondUp$1(t0Var6, null));
                                                    return Unit.f87273a;
                                                }
                                            } else {
                                                if (o0Var2 instanceof m0) {
                                                    qVar7 = ((m0) o0Var2).f3398a;
                                                } else {
                                                    if (o0Var2 instanceof l0) {
                                                        androidx.work.impl.model.p.j();
                                                        return null;
                                                    }
                                                    qVar7 = null;
                                                }
                                                function16 = function14;
                                                function17 = function15;
                                                t0Var5 = t0Var4;
                                                d0Var5 = d0Var4;
                                                if (qVar7 != null) {
                                                    qVar7.a();
                                                    g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                                    function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                                                } else {
                                                    g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                                    if (function16 != null) {
                                                        function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (function12 != null) {
                                    function12.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                }
                            }
                        } else if (function10 != null) {
                            function10.invoke(new androidx.compose.ui.geometry.b(qVar3.f7555c));
                        }
                    }
                    return Unit.f87273a;
                }
                function5.invoke(new androidx.compose.ui.geometry.b(qVar2.f7555c));
                tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var2;
                tapGestureDetectorKt$processTapGesture$1.b = t0Var2;
                tapGestureDetectorKt$processTapGesture$1.f3290c = g1Var;
                tapGestureDetectorKt$processTapGesture$1.f3291d = null;
                tapGestureDetectorKt$processTapGesture$1.f3292e = null;
                tapGestureDetectorKt$processTapGesture$1.f3293f = null;
                tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                tapGestureDetectorKt$processTapGesture$1.f3298k = 4;
                if (c(g0Var3, tapGestureDetectorKt$processTapGesture$1) != coroutineSingletons) {
                    t0Var3 = t0Var2;
                    d0Var3 = d0Var2;
                    g(d0Var3, g1Var, new TapGestureDetectorKt$processTapGesture$3(t0Var3, null));
                    return Unit.f87273a;
                }
                return coroutineSingletons;
            case 4:
                g1Var = (kotlinx.coroutines.g1) tapGestureDetectorKt$processTapGesture$1.f3290c;
                t0Var3 = (t0) tapGestureDetectorKt$processTapGesture$1.b;
                d0Var3 = (kotlinx.coroutines.d0) tapGestureDetectorKt$processTapGesture$1.f3289a;
                kotlin.l.b(objJ);
                g(d0Var3, g1Var, new TapGestureDetectorKt$processTapGesture$3(t0Var3, null));
                return Unit.f87273a;
            case 5:
                g1VarG = (kotlinx.coroutines.g1) tapGestureDetectorKt$processTapGesture$1.f3296i;
                qVar4 = (androidx.compose.ui.input.pointer.q) tapGestureDetectorKt$processTapGesture$1.f3295h;
                function12 = (Function1) tapGestureDetectorKt$processTapGesture$1.f3294g;
                cVar4 = (kotlin.jvm.functions.c) tapGestureDetectorKt$processTapGesture$1.f3293f;
                Function1 function26 = (Function1) tapGestureDetectorKt$processTapGesture$1.f3292e;
                Function1 function27 = tapGestureDetectorKt$processTapGesture$1.f3291d;
                t0 t0Var8 = (t0) tapGestureDetectorKt$processTapGesture$1.f3290c;
                kotlinx.coroutines.d0 d0Var8 = (kotlinx.coroutines.d0) tapGestureDetectorKt$processTapGesture$1.b;
                androidx.compose.ui.input.pointer.g0 g0Var5 = (androidx.compose.ui.input.pointer.g0) tapGestureDetectorKt$processTapGesture$1.f3289a;
                kotlin.l.b(objJ);
                function13 = function26;
                function9 = function27;
                t0Var2 = t0Var8;
                d0Var2 = d0Var8;
                g0Var2 = g0Var5;
                qVar5 = (androidx.compose.ui.input.pointer.q) objJ;
                if (qVar5 != null) {
                    u1VarW2 = kotlinx.coroutines.n.w(d0Var2, null, CoroutineStart.UNDISPATCHED, new TapGestureDetectorKt$processTapGesture$6(g1VarG, t0Var2, null), 1);
                    if (cVar4 != cVar5) {
                        g(d0Var2, u1VarW2, new TapGestureDetectorKt$processTapGesture$7(cVar4, t0Var2, qVar5, null));
                    }
                    if (function13 == null) {
                        tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var2;
                        tapGestureDetectorKt$processTapGesture$1.b = t0Var2;
                        tapGestureDetectorKt$processTapGesture$1.f3290c = function9;
                        tapGestureDetectorKt$processTapGesture$1.f3291d = function12;
                        tapGestureDetectorKt$processTapGesture$1.f3292e = u1VarW2;
                        tapGestureDetectorKt$processTapGesture$1.f3293f = qVar4;
                        tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                        tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                        tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                        tapGestureDetectorKt$processTapGesture$1.f3298k = 6;
                        objJ = j(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                        if (objJ != coroutineSingletons) {
                            g1Var2 = u1VarW2;
                            qVar4 = qVar4;
                            function16 = function12;
                            function17 = function9;
                            t0Var5 = t0Var2;
                            d0Var5 = d0Var2;
                            qVar7 = (androidx.compose.ui.input.pointer.q) objJ;
                            if (qVar7 != null) {
                                qVar7.a();
                                g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                            } else {
                                g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                if (function16 != null) {
                                    function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                }
                            }
                        }
                    } else {
                        tapGestureDetectorKt$processTapGesture$1.f3289a = g0Var2;
                        tapGestureDetectorKt$processTapGesture$1.b = d0Var2;
                        tapGestureDetectorKt$processTapGesture$1.f3290c = t0Var2;
                        tapGestureDetectorKt$processTapGesture$1.f3291d = function9;
                        tapGestureDetectorKt$processTapGesture$1.f3292e = function13;
                        tapGestureDetectorKt$processTapGesture$1.f3293f = function12;
                        tapGestureDetectorKt$processTapGesture$1.f3294g = u1VarW2;
                        tapGestureDetectorKt$processTapGesture$1.f3295h = qVar4;
                        tapGestureDetectorKt$processTapGesture$1.f3296i = qVar5;
                        tapGestureDetectorKt$processTapGesture$1.f3298k = 7;
                        objI2 = i(g0Var2, PointerEventPass.Main, tapGestureDetectorKt$processTapGesture$1);
                        if (objI2 != coroutineSingletons) {
                            function14 = function12;
                            function15 = function9;
                            t0Var4 = t0Var2;
                            d0Var4 = d0Var2;
                            g0Var4 = g0Var2;
                            g1Var2 = u1VarW2;
                            qVar6 = qVar5;
                            objJ = objI2;
                            o0Var2 = (o0) objJ;
                            if (Intrinsics.e(o0Var2, n0Var)) {
                                function13.invoke(new androidx.compose.ui.geometry.b(qVar6.f7555c));
                                tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var4;
                                tapGestureDetectorKt$processTapGesture$1.b = t0Var4;
                                tapGestureDetectorKt$processTapGesture$1.f3290c = g1Var2;
                                tapGestureDetectorKt$processTapGesture$1.f3291d = null;
                                tapGestureDetectorKt$processTapGesture$1.f3292e = null;
                                tapGestureDetectorKt$processTapGesture$1.f3293f = null;
                                tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                                tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                                tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                                tapGestureDetectorKt$processTapGesture$1.f3298k = 8;
                                if (c(g0Var4, tapGestureDetectorKt$processTapGesture$1) != coroutineSingletons) {
                                    g1Var3 = g1Var2;
                                    t0Var6 = t0Var4;
                                    d0Var6 = d0Var4;
                                    g(d0Var6, g1Var3, new TapGestureDetectorKt$processTapGesture$secondUp$1(t0Var6, null));
                                    return Unit.f87273a;
                                }
                            } else {
                                if (o0Var2 instanceof m0) {
                                    qVar7 = ((m0) o0Var2).f3398a;
                                } else {
                                    if (o0Var2 instanceof l0) {
                                        androidx.work.impl.model.p.j();
                                        return null;
                                    }
                                    qVar7 = null;
                                }
                                function16 = function14;
                                function17 = function15;
                                t0Var5 = t0Var4;
                                d0Var5 = d0Var4;
                                if (qVar7 != null) {
                                    qVar7.a();
                                    g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                                    function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                                } else {
                                    g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                                    if (function16 != null) {
                                        function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                                    }
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                }
                if (function12 != null) {
                    function12.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                }
                return Unit.f87273a;
            case 6:
                qVar4 = (androidx.compose.ui.input.pointer.q) tapGestureDetectorKt$processTapGesture$1.f3293f;
                g1Var2 = (kotlinx.coroutines.g1) tapGestureDetectorKt$processTapGesture$1.f3292e;
                function16 = tapGestureDetectorKt$processTapGesture$1.f3291d;
                function17 = (Function1) tapGestureDetectorKt$processTapGesture$1.f3290c;
                t0Var5 = (t0) tapGestureDetectorKt$processTapGesture$1.b;
                d0Var5 = (kotlinx.coroutines.d0) tapGestureDetectorKt$processTapGesture$1.f3289a;
                kotlin.l.b(objJ);
                qVar7 = (androidx.compose.ui.input.pointer.q) objJ;
                if (qVar7 != null) {
                    qVar7.a();
                    g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                    function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                } else {
                    g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                    if (function16 != null) {
                        function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                    }
                }
                return Unit.f87273a;
            case 7:
                qVar6 = (androidx.compose.ui.input.pointer.q) tapGestureDetectorKt$processTapGesture$1.f3296i;
                qVar4 = (androidx.compose.ui.input.pointer.q) tapGestureDetectorKt$processTapGesture$1.f3295h;
                g1Var2 = (kotlinx.coroutines.g1) tapGestureDetectorKt$processTapGesture$1.f3294g;
                function14 = (Function1) tapGestureDetectorKt$processTapGesture$1.f3293f;
                function13 = (Function1) tapGestureDetectorKt$processTapGesture$1.f3292e;
                function15 = tapGestureDetectorKt$processTapGesture$1.f3291d;
                t0Var4 = (t0) tapGestureDetectorKt$processTapGesture$1.f3290c;
                d0Var4 = (kotlinx.coroutines.d0) tapGestureDetectorKt$processTapGesture$1.b;
                g0Var4 = (androidx.compose.ui.input.pointer.g0) tapGestureDetectorKt$processTapGesture$1.f3289a;
                kotlin.l.b(objJ);
                o0Var2 = (o0) objJ;
                if (Intrinsics.e(o0Var2, n0Var)) {
                    function13.invoke(new androidx.compose.ui.geometry.b(qVar6.f7555c));
                    tapGestureDetectorKt$processTapGesture$1.f3289a = d0Var4;
                    tapGestureDetectorKt$processTapGesture$1.b = t0Var4;
                    tapGestureDetectorKt$processTapGesture$1.f3290c = g1Var2;
                    tapGestureDetectorKt$processTapGesture$1.f3291d = null;
                    tapGestureDetectorKt$processTapGesture$1.f3292e = null;
                    tapGestureDetectorKt$processTapGesture$1.f3293f = null;
                    tapGestureDetectorKt$processTapGesture$1.f3294g = null;
                    tapGestureDetectorKt$processTapGesture$1.f3295h = null;
                    tapGestureDetectorKt$processTapGesture$1.f3296i = null;
                    tapGestureDetectorKt$processTapGesture$1.f3298k = 8;
                    if (c(g0Var4, tapGestureDetectorKt$processTapGesture$1) != coroutineSingletons) {
                        g1Var3 = g1Var2;
                        t0Var6 = t0Var4;
                        d0Var6 = d0Var4;
                        g(d0Var6, g1Var3, new TapGestureDetectorKt$processTapGesture$secondUp$1(t0Var6, null));
                        return Unit.f87273a;
                    }
                    return coroutineSingletons;
                }
                if (o0Var2 instanceof m0) {
                    qVar7 = ((m0) o0Var2).f3398a;
                } else {
                    if (o0Var2 instanceof l0) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    qVar7 = null;
                }
                function16 = function14;
                function17 = function15;
                t0Var5 = t0Var4;
                d0Var5 = d0Var4;
                if (qVar7 != null) {
                    qVar7.a();
                    g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$8(t0Var5, null));
                    function17.invoke(new androidx.compose.ui.geometry.b(qVar7.f7555c));
                } else {
                    g(d0Var5, g1Var2, new TapGestureDetectorKt$processTapGesture$9(t0Var5, null));
                    if (function16 != null) {
                        function16.invoke(new androidx.compose.ui.geometry.b(qVar4.f7555c));
                    }
                }
                return Unit.f87273a;
            case 8:
                g1Var3 = (kotlinx.coroutines.g1) tapGestureDetectorKt$processTapGesture$1.f3290c;
                t0Var6 = (t0) tapGestureDetectorKt$processTapGesture$1.b;
                d0Var6 = (kotlinx.coroutines.d0) tapGestureDetectorKt$processTapGesture$1.f3289a;
                kotlin.l.b(objJ);
                g(d0Var6, g1Var3, new TapGestureDetectorKt$processTapGesture$secondUp$1(t0Var6, null));
                return Unit.f87273a;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object i(androidx.compose.ui.input.pointer.g0 g0Var, PointerEventPass pointerEventPass, ContinuationImpl continuationImpl) {
        TapGestureDetectorKt$waitForLongPress$1 tapGestureDetectorKt$waitForLongPress$1;
        Ref$ObjectRef ref$ObjectRef;
        if (continuationImpl instanceof TapGestureDetectorKt$waitForLongPress$1) {
            tapGestureDetectorKt$waitForLongPress$1 = (TapGestureDetectorKt$waitForLongPress$1) continuationImpl;
            int i2 = tapGestureDetectorKt$waitForLongPress$1.f3315c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tapGestureDetectorKt$waitForLongPress$1.f3315c = i2 - Integer.MIN_VALUE;
            } else {
                tapGestureDetectorKt$waitForLongPress$1 = new TapGestureDetectorKt$waitForLongPress$1(continuationImpl);
            }
        } else {
            tapGestureDetectorKt$waitForLongPress$1 = new TapGestureDetectorKt$waitForLongPress$1(continuationImpl);
        }
        Object obj = tapGestureDetectorKt$waitForLongPress$1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = tapGestureDetectorKt$waitForLongPress$1.f3315c;
        try {
            if (i3 == 0) {
                Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj);
                ref$ObjectRefZ.f87429a = l0.f3395a;
                long jB = g0Var.g().b();
                Function2 tapGestureDetectorKt$waitForLongPress$2 = new TapGestureDetectorKt$waitForLongPress$2(pointerEventPass, ref$ObjectRefZ, null);
                tapGestureDetectorKt$waitForLongPress$1.f3314a = ref$ObjectRefZ;
                tapGestureDetectorKt$waitForLongPress$1.f3315c = 1;
                if (g0Var.i(jB, tapGestureDetectorKt$waitForLongPress$2, tapGestureDetectorKt$waitForLongPress$1) == obj2) {
                    return obj2;
                }
                ref$ObjectRef = ref$ObjectRefZ;
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ref$ObjectRef = tapGestureDetectorKt$waitForLongPress$1.f3314a;
                kotlin.l.b(obj);
            }
            return ref$ObjectRef.f87429a;
        } catch (PointerEventTimeoutCancellationException unused) {
            return n0.f3401a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7 A[LOOP:1: B:23:0x0071->B:44:0x00d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b3 -> B:13:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object j(androidx.compose.ui.input.pointer.g0 r17, androidx.compose.ui.input.pointer.PointerEventPass r18, kotlin.coroutines.jvm.internal.BaseContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.k1.j(androidx.compose.ui.input.pointer.g0, androidx.compose.ui.input.pointer.PointerEventPass, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }
}
