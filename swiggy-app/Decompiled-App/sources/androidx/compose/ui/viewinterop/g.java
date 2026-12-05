package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.runtime.g0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y1;
import androidx.compose.ui.focus.x;
import androidx.compose.ui.node.c2;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.o1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Function1 f8790a = null;

    public static final void a(final Function1 function1, q qVar, Function1 function2, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        final q qVar2;
        final Function1 function3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1783766393);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(function1) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= i0Var.g(qVar) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= i0Var.i(function2) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            if (i5 != 0) {
                qVar = androidx.compose.ui.n.b;
            }
            q qVar3 = qVar;
            AndroidView_androidKt$NoOpUpdate$1 androidView_androidKt$NoOpUpdate$1 = AndroidView_androidKt$NoOpUpdate$1.b;
            Function1 function4 = i6 != 0 ? androidView_androidKt$NoOpUpdate$1 : function2;
            b(function1, qVar3, null, androidView_androidKt$NoOpUpdate$1, function4, i0Var, (i4 & 14) | 3072 | (i4 & 112) | (57344 & (i4 << 6)), 4);
            qVar2 = qVar3;
            function3 = function4;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            function3 = function2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    g.a(function1, qVar2, function3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:70:0x0106  */
    /* JADX WARN: Code duplicated, block: B:72:0x0112  */
    /* JADX WARN: Code duplicated, block: B:74:0x0130  */
    /* JADX WARN: Code duplicated, block: B:76:0x0134  */
    /* JADX WARN: Code duplicated, block: B:78:0x014a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0151  */
    /* JADX WARN: Code duplicated, block: B:81:0x0155  */
    /* JADX WARN: Code duplicated, block: B:84:0x0171  */
    /* JADX WARN: Code duplicated, block: B:86:0x0175  */
    /* JADX WARN: Code duplicated, block: B:89:0x0181  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final void b(final Function1 function1, final q qVar, Function1 function2, Function1 function3, Function1 function4, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        Function1 function5;
        int i5;
        Function1 function6;
        int i6;
        int i7;
        Function1 function7;
        int i8;
        boolean z;
        final Function1 function8;
        final Function1 function9;
        final Function1 function10;
        y1 y1VarW;
        Function1 function11;
        int iHashCode;
        q qVarD;
        androidx.compose.ui.unit.d dVar;
        LayoutDirection layoutDirection;
        androidx.compose.runtime.internal.k kVarM;
        LifecycleOwner lifecycleOwner;
        androidx.savedstate.h hVar;
        Function1 function12;
        Function0 function0D;
        Function0 function0D2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-180024211);
        androidx.compose.runtime.a aVar = i0Var.f6539a;
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(function1) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(qVar) ? 32 : 16;
        }
        int i9 = i3 & 4;
        if (i9 == 0) {
            if ((i2 & 384) == 0) {
                function5 = function2;
                i4 |= i0Var.i(function5) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    function6 = function3;
                    if (i0Var.i(function6)) {
                        i6 = Barcode.FORMAT_PDF417;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & 24576) == 0) {
                        function7 = function4;
                        if (i0Var.i(function7)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    if ((i4 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i4 & 1, z)) {
                        if (i9 != 0) {
                            function5 = null;
                        }
                        function11 = AndroidView_androidKt$NoOpUpdate$1.b;
                        if (i5 != 0) {
                            function6 = function11;
                        }
                        if (i7 == 0) {
                            function11 = function7;
                        }
                        iHashCode = Long.hashCode(i0Var.T);
                        qVarD = androidx.compose.ui.j.d(i0Var, qVar.then(j.b).then(x.b).then(n.b).then(l.b));
                        dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                        layoutDirection = (LayoutDirection) i0Var.k(i1.n);
                        kVarM = i0Var.m();
                        lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                        hVar = (androidx.savedstate.h) i0Var.k(androidx.savedstate.compose.a.f11928a);
                        if (function5 != null) {
                            i0Var.j0(1313917368);
                            function0D2 = d(function1, i0Var, i4 & 14);
                            if (aVar instanceof c2) {
                                t.m();
                                throw null;
                            }
                            i0Var.n0();
                            if (i0Var.S) {
                                i0Var.l(function0D2);
                            } else {
                                i0Var.w0();
                            }
                            function12 = function6;
                            e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                            androidx.compose.runtime.j.r(i0Var, function5, AndroidView_androidKt$AndroidView$2$1.b);
                            androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$2$2.b);
                            androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$2$3.b);
                            i0Var.s(true);
                            i0Var.s(false);
                        } else {
                            function12 = function6;
                            i0Var.j0(1314774735);
                            function0D = d(function1, i0Var, i4 & 14);
                            if (aVar instanceof c2) {
                                t.m();
                                throw null;
                            }
                            i0Var.h0();
                            if (i0Var.S) {
                                i0Var.l(function0D);
                            } else {
                                i0Var.w0();
                            }
                            e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                            androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$3$1.b);
                            androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$3$2.b);
                            i0Var.s(true);
                            i0Var.s(false);
                        }
                        function8 = function5;
                        function10 = function11;
                        function9 = function12;
                    } else {
                        i0Var.c0();
                        function8 = function5;
                        function9 = function6;
                        function10 = function7;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                g.b(function1, qVar, function8, function9, function10, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i4 |= 24576;
                function7 = function4;
                if ((i4 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    if (i9 != 0) {
                        function5 = null;
                    }
                    function11 = AndroidView_androidKt$NoOpUpdate$1.b;
                    if (i5 != 0) {
                        function6 = function11;
                    }
                    if (i7 == 0) {
                        function11 = function7;
                    }
                    iHashCode = Long.hashCode(i0Var.T);
                    qVarD = androidx.compose.ui.j.d(i0Var, qVar.then(j.b).then(x.b).then(n.b).then(l.b));
                    dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    layoutDirection = (LayoutDirection) i0Var.k(i1.n);
                    kVarM = i0Var.m();
                    lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                    hVar = (androidx.savedstate.h) i0Var.k(androidx.savedstate.compose.a.f11928a);
                    if (function5 != null) {
                        i0Var.j0(1313917368);
                        function0D2 = d(function1, i0Var, i4 & 14);
                        if (aVar instanceof c2) {
                            t.m();
                            throw null;
                        }
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0D2);
                        } else {
                            i0Var.w0();
                        }
                        function12 = function6;
                        e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                        androidx.compose.runtime.j.r(i0Var, function5, AndroidView_androidKt$AndroidView$2$1.b);
                        androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$2$2.b);
                        androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$2$3.b);
                        i0Var.s(true);
                        i0Var.s(false);
                    } else {
                        function12 = function6;
                        i0Var.j0(1314774735);
                        function0D = d(function1, i0Var, i4 & 14);
                        if (aVar instanceof c2) {
                            t.m();
                            throw null;
                        }
                        i0Var.h0();
                        if (i0Var.S) {
                            i0Var.l(function0D);
                        } else {
                            i0Var.w0();
                        }
                        e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                        androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$3$1.b);
                        androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$3$2.b);
                        i0Var.s(true);
                        i0Var.s(false);
                    }
                    function8 = function5;
                    function10 = function11;
                    function9 = function12;
                } else {
                    i0Var.c0();
                    function8 = function5;
                    function9 = function6;
                    function10 = function7;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            g.b(function1, qVar, function8, function9, function10, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 3072;
            function6 = function3;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    function7 = function4;
                    if (i0Var.i(function7)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i4 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    if (i9 != 0) {
                        function5 = null;
                    }
                    function11 = AndroidView_androidKt$NoOpUpdate$1.b;
                    if (i5 != 0) {
                        function6 = function11;
                    }
                    if (i7 == 0) {
                        function11 = function7;
                    }
                    iHashCode = Long.hashCode(i0Var.T);
                    qVarD = androidx.compose.ui.j.d(i0Var, qVar.then(j.b).then(x.b).then(n.b).then(l.b));
                    dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    layoutDirection = (LayoutDirection) i0Var.k(i1.n);
                    kVarM = i0Var.m();
                    lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                    hVar = (androidx.savedstate.h) i0Var.k(androidx.savedstate.compose.a.f11928a);
                    if (function5 != null) {
                        i0Var.j0(1313917368);
                        function0D2 = d(function1, i0Var, i4 & 14);
                        if (aVar instanceof c2) {
                            t.m();
                            throw null;
                        }
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0D2);
                        } else {
                            i0Var.w0();
                        }
                        function12 = function6;
                        e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                        androidx.compose.runtime.j.r(i0Var, function5, AndroidView_androidKt$AndroidView$2$1.b);
                        androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$2$2.b);
                        androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$2$3.b);
                        i0Var.s(true);
                        i0Var.s(false);
                    } else {
                        function12 = function6;
                        i0Var.j0(1314774735);
                        function0D = d(function1, i0Var, i4 & 14);
                        if (aVar instanceof c2) {
                            t.m();
                            throw null;
                        }
                        i0Var.h0();
                        if (i0Var.S) {
                            i0Var.l(function0D);
                        } else {
                            i0Var.w0();
                        }
                        e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                        androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$3$1.b);
                        androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$3$2.b);
                        i0Var.s(true);
                        i0Var.s(false);
                    }
                    function8 = function5;
                    function10 = function11;
                    function9 = function12;
                } else {
                    i0Var.c0();
                    function8 = function5;
                    function9 = function6;
                    function10 = function7;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            g.b(function1, qVar, function8, function9, function10, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 24576;
            function7 = function4;
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i9 != 0) {
                    function5 = null;
                }
                function11 = AndroidView_androidKt$NoOpUpdate$1.b;
                if (i5 != 0) {
                    function6 = function11;
                }
                if (i7 == 0) {
                    function11 = function7;
                }
                iHashCode = Long.hashCode(i0Var.T);
                qVarD = androidx.compose.ui.j.d(i0Var, qVar.then(j.b).then(x.b).then(n.b).then(l.b));
                dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                layoutDirection = (LayoutDirection) i0Var.k(i1.n);
                kVarM = i0Var.m();
                lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                hVar = (androidx.savedstate.h) i0Var.k(androidx.savedstate.compose.a.f11928a);
                if (function5 != null) {
                    i0Var.j0(1313917368);
                    function0D2 = d(function1, i0Var, i4 & 14);
                    if (aVar instanceof c2) {
                        t.m();
                        throw null;
                    }
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0D2);
                    } else {
                        i0Var.w0();
                    }
                    function12 = function6;
                    e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                    androidx.compose.runtime.j.r(i0Var, function5, AndroidView_androidKt$AndroidView$2$1.b);
                    androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$2$2.b);
                    androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$2$3.b);
                    i0Var.s(true);
                    i0Var.s(false);
                } else {
                    function12 = function6;
                    i0Var.j0(1314774735);
                    function0D = d(function1, i0Var, i4 & 14);
                    if (aVar instanceof c2) {
                        t.m();
                        throw null;
                    }
                    i0Var.h0();
                    if (i0Var.S) {
                        i0Var.l(function0D);
                    } else {
                        i0Var.w0();
                    }
                    e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                    androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$3$1.b);
                    androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$3$2.b);
                    i0Var.s(true);
                    i0Var.s(false);
                }
                function8 = function5;
                function10 = function11;
                function9 = function12;
            } else {
                i0Var.c0();
                function8 = function5;
                function9 = function6;
                function10 = function7;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        g.b(function1, qVar, function8, function9, function10, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 384;
        function5 = function2;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                function6 = function3;
                if (i0Var.i(function6)) {
                    i6 = Barcode.FORMAT_PDF417;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    function7 = function4;
                    if (i0Var.i(function7)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i4 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i4 & 1, z)) {
                    if (i9 != 0) {
                        function5 = null;
                    }
                    function11 = AndroidView_androidKt$NoOpUpdate$1.b;
                    if (i5 != 0) {
                        function6 = function11;
                    }
                    if (i7 == 0) {
                        function11 = function7;
                    }
                    iHashCode = Long.hashCode(i0Var.T);
                    qVarD = androidx.compose.ui.j.d(i0Var, qVar.then(j.b).then(x.b).then(n.b).then(l.b));
                    dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                    layoutDirection = (LayoutDirection) i0Var.k(i1.n);
                    kVarM = i0Var.m();
                    lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                    hVar = (androidx.savedstate.h) i0Var.k(androidx.savedstate.compose.a.f11928a);
                    if (function5 != null) {
                        i0Var.j0(1313917368);
                        function0D2 = d(function1, i0Var, i4 & 14);
                        if (aVar instanceof c2) {
                            t.m();
                            throw null;
                        }
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0D2);
                        } else {
                            i0Var.w0();
                        }
                        function12 = function6;
                        e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                        androidx.compose.runtime.j.r(i0Var, function5, AndroidView_androidKt$AndroidView$2$1.b);
                        androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$2$2.b);
                        androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$2$3.b);
                        i0Var.s(true);
                        i0Var.s(false);
                    } else {
                        function12 = function6;
                        i0Var.j0(1314774735);
                        function0D = d(function1, i0Var, i4 & 14);
                        if (aVar instanceof c2) {
                            t.m();
                            throw null;
                        }
                        i0Var.h0();
                        if (i0Var.S) {
                            i0Var.l(function0D);
                        } else {
                            i0Var.w0();
                        }
                        e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                        androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$3$1.b);
                        androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$3$2.b);
                        i0Var.s(true);
                        i0Var.s(false);
                    }
                    function8 = function5;
                    function10 = function11;
                    function9 = function12;
                } else {
                    i0Var.c0();
                    function8 = function5;
                    function9 = function6;
                    function10 = function7;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            g.b(function1, qVar, function8, function9, function10, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 24576;
            function7 = function4;
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i9 != 0) {
                    function5 = null;
                }
                function11 = AndroidView_androidKt$NoOpUpdate$1.b;
                if (i5 != 0) {
                    function6 = function11;
                }
                if (i7 == 0) {
                    function11 = function7;
                }
                iHashCode = Long.hashCode(i0Var.T);
                qVarD = androidx.compose.ui.j.d(i0Var, qVar.then(j.b).then(x.b).then(n.b).then(l.b));
                dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                layoutDirection = (LayoutDirection) i0Var.k(i1.n);
                kVarM = i0Var.m();
                lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                hVar = (androidx.savedstate.h) i0Var.k(androidx.savedstate.compose.a.f11928a);
                if (function5 != null) {
                    i0Var.j0(1313917368);
                    function0D2 = d(function1, i0Var, i4 & 14);
                    if (aVar instanceof c2) {
                        t.m();
                        throw null;
                    }
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0D2);
                    } else {
                        i0Var.w0();
                    }
                    function12 = function6;
                    e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                    androidx.compose.runtime.j.r(i0Var, function5, AndroidView_androidKt$AndroidView$2$1.b);
                    androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$2$2.b);
                    androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$2$3.b);
                    i0Var.s(true);
                    i0Var.s(false);
                } else {
                    function12 = function6;
                    i0Var.j0(1314774735);
                    function0D = d(function1, i0Var, i4 & 14);
                    if (aVar instanceof c2) {
                        t.m();
                        throw null;
                    }
                    i0Var.h0();
                    if (i0Var.S) {
                        i0Var.l(function0D);
                    } else {
                        i0Var.w0();
                    }
                    e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                    androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$3$1.b);
                    androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$3$2.b);
                    i0Var.s(true);
                    i0Var.s(false);
                }
                function8 = function5;
                function10 = function11;
                function9 = function12;
            } else {
                i0Var.c0();
                function8 = function5;
                function9 = function6;
                function10 = function7;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        g.b(function1, qVar, function8, function9, function10, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 3072;
        function6 = function3;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                function7 = function4;
                if (i0Var.i(function7)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i9 != 0) {
                    function5 = null;
                }
                function11 = AndroidView_androidKt$NoOpUpdate$1.b;
                if (i5 != 0) {
                    function6 = function11;
                }
                if (i7 == 0) {
                    function11 = function7;
                }
                iHashCode = Long.hashCode(i0Var.T);
                qVarD = androidx.compose.ui.j.d(i0Var, qVar.then(j.b).then(x.b).then(n.b).then(l.b));
                dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                layoutDirection = (LayoutDirection) i0Var.k(i1.n);
                kVarM = i0Var.m();
                lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                hVar = (androidx.savedstate.h) i0Var.k(androidx.savedstate.compose.a.f11928a);
                if (function5 != null) {
                    i0Var.j0(1313917368);
                    function0D2 = d(function1, i0Var, i4 & 14);
                    if (aVar instanceof c2) {
                        t.m();
                        throw null;
                    }
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0D2);
                    } else {
                        i0Var.w0();
                    }
                    function12 = function6;
                    e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                    androidx.compose.runtime.j.r(i0Var, function5, AndroidView_androidKt$AndroidView$2$1.b);
                    androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$2$2.b);
                    androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$2$3.b);
                    i0Var.s(true);
                    i0Var.s(false);
                } else {
                    function12 = function6;
                    i0Var.j0(1314774735);
                    function0D = d(function1, i0Var, i4 & 14);
                    if (aVar instanceof c2) {
                        t.m();
                        throw null;
                    }
                    i0Var.h0();
                    if (i0Var.S) {
                        i0Var.l(function0D);
                    } else {
                        i0Var.w0();
                    }
                    e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                    androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$3$1.b);
                    androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$3$2.b);
                    i0Var.s(true);
                    i0Var.s(false);
                }
                function8 = function5;
                function10 = function11;
                function9 = function12;
            } else {
                i0Var.c0();
                function8 = function5;
                function9 = function6;
                function10 = function7;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        g.b(function1, qVar, function8, function9, function10, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 24576;
        function7 = function4;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i9 != 0) {
                function5 = null;
            }
            function11 = AndroidView_androidKt$NoOpUpdate$1.b;
            if (i5 != 0) {
                function6 = function11;
            }
            if (i7 == 0) {
                function11 = function7;
            }
            iHashCode = Long.hashCode(i0Var.T);
            qVarD = androidx.compose.ui.j.d(i0Var, qVar.then(j.b).then(x.b).then(n.b).then(l.b));
            dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            layoutDirection = (LayoutDirection) i0Var.k(i1.n);
            kVarM = i0Var.m();
            lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            hVar = (androidx.savedstate.h) i0Var.k(androidx.savedstate.compose.a.f11928a);
            if (function5 != null) {
                i0Var.j0(1313917368);
                function0D2 = d(function1, i0Var, i4 & 14);
                if (aVar instanceof c2) {
                    t.m();
                    throw null;
                }
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0D2);
                } else {
                    i0Var.w0();
                }
                function12 = function6;
                e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                androidx.compose.runtime.j.r(i0Var, function5, AndroidView_androidKt$AndroidView$2$1.b);
                androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$2$2.b);
                androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$2$3.b);
                i0Var.s(true);
                i0Var.s(false);
            } else {
                function12 = function6;
                i0Var.j0(1314774735);
                function0D = d(function1, i0Var, i4 & 14);
                if (aVar instanceof c2) {
                    t.m();
                    throw null;
                }
                i0Var.h0();
                if (i0Var.S) {
                    i0Var.l(function0D);
                } else {
                    i0Var.w0();
                }
                e(i0Var, qVarD, iHashCode, dVar, lifecycleOwner, hVar, layoutDirection, kVarM);
                androidx.compose.runtime.j.r(i0Var, function11, AndroidView_androidKt$AndroidView$3$1.b);
                androidx.compose.runtime.j.r(i0Var, function12, AndroidView_androidKt$AndroidView$3$2.b);
                i0Var.s(true);
                i0Var.s(false);
            }
            function8 = function5;
            function10 = function11;
            function9 = function12;
        } else {
            i0Var.c0();
            function8 = function5;
            function9 = function6;
            function10 = function7;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    g.b(function1, qVar, function8, function9, function10, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final ViewFactoryHolder c(f0 f0Var) {
        c cVar = f0Var.p;
        if (cVar != null) {
            return (ViewFactoryHolder) cVar;
        }
        throw androidx.camera.camera2.internal.l.A("Required value was null.");
    }

    public static final Function0 d(final Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        final int iHashCode = Long.hashCode(i0Var.T);
        final Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        final g0 g0VarV = t.v(i0Var);
        final androidx.compose.runtime.saveable.f fVar = (androidx.compose.runtime.saveable.f) i0Var.k(androidx.compose.runtime.saveable.h.f6682a);
        final View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
        boolean zI = ((((i2 & 14) ^ 6) > 4 && i0Var.g(function1)) || (i2 & 6) == 4) | i0Var.i(context) | i0Var.i(g0VarV) | i0Var.i(fVar) | i0Var.e(iHashCode) | i0Var.i(view);
        Object objU = i0Var.U();
        if (zI || objU == androidx.compose.runtime.l.f6605a) {
            Function0<f0> function0 = new Function0<f0>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$createAndroidViewNodeFactory$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    KeyEvent.Callback callback = view;
                    callback.getClass();
                    return new ViewFactoryHolder(context, function1, g0VarV, fVar, iHashCode, (o1) callback).getLayoutNode();
                }
            };
            i0Var.t0(function0);
            objU = function0;
        }
        return (Function0) objU;
    }

    public static final void e(androidx.compose.runtime.m mVar, q qVar, int i2, androidx.compose.ui.unit.d dVar, LifecycleOwner lifecycleOwner, androidx.savedstate.h hVar, LayoutDirection layoutDirection, androidx.compose.runtime.internal.k kVar) {
        androidx.compose.ui.node.g.N0.getClass();
        androidx.compose.runtime.j.r(mVar, kVar, androidx.compose.ui.node.f.f7796f);
        androidx.compose.runtime.j.r(mVar, qVar, AndroidView_androidKt$updateViewHolderParams$1.b);
        androidx.compose.runtime.j.r(mVar, dVar, AndroidView_androidKt$updateViewHolderParams$2.b);
        androidx.compose.runtime.j.r(mVar, lifecycleOwner, AndroidView_androidKt$updateViewHolderParams$3.b);
        androidx.compose.runtime.j.r(mVar, hVar, AndroidView_androidKt$updateViewHolderParams$4.b);
        androidx.compose.runtime.j.r(mVar, layoutDirection, AndroidView_androidKt$updateViewHolderParams$5.b);
        androidx.compose.runtime.j.r(mVar, Integer.valueOf(i2), androidx.compose.ui.node.f.f7800j);
    }
}
