package androidx.compose.ui.input.pointer;

import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.camera.camera2.internal.u1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PointerInteropFilter$DispatchToViewState f7591a = PointerInteropFilter$DispatchToViewState.Unknown;
    public j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f7592c;

    public w(x xVar) {
        this.f7592c = xVar;
    }

    public final void a(j jVar, boolean z) {
        List list = jVar.f7545a;
        List list2 = list;
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((q) list.get(i2)).l()) {
                b(jVar);
                return;
            }
        }
        androidx.compose.ui.layout.c0 layoutCoordinates$ui = getLayoutCoordinates$ui();
        if (layoutCoordinates$ui == null) {
            defpackage.e.f("layoutCoordinates not set");
            return;
        }
        long jE0 = layoutCoordinates$ui.e0(0L);
        final x xVar = this.f7592c;
        in.swiggy.android.orderdetails.utils.b.l0(jVar, jE0, new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$dispatchToView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                x xVar2 = xVar;
                if (actionMasked == 0) {
                    Function1 function1 = xVar2.b;
                    if (function1 == null) {
                        Intrinsics.l("onTouchEvent");
                        throw null;
                    }
                    this.b.f7591a = ((Boolean) function1.invoke(motionEvent)).booleanValue() ? PointerInteropFilter$DispatchToViewState.Dispatching : PointerInteropFilter$DispatchToViewState.NotDispatching;
                } else {
                    Function1 function2 = xVar2.b;
                    if (function2 == null) {
                        Intrinsics.l("onTouchEvent");
                        throw null;
                    }
                    function2.invoke(motionEvent);
                }
                return Unit.f87273a;
            }
        }, false);
        if (this.f7591a == PointerInteropFilter$DispatchToViewState.Dispatching) {
            if (z) {
                int size2 = list2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    ((q) list.get(i3)).a();
                }
            }
            u1 u1Var = jVar.b;
            if (u1Var != null) {
                u1Var.b = !xVar.f7594d;
            }
        }
    }

    public final void b(j jVar) {
        if (this.f7591a == PointerInteropFilter$DispatchToViewState.Dispatching) {
            androidx.compose.ui.layout.c0 layoutCoordinates$ui = getLayoutCoordinates$ui();
            if (layoutCoordinates$ui == null) {
                defpackage.e.f("layoutCoordinates not set");
                return;
            } else {
                long jE0 = layoutCoordinates$ui.e0(0L);
                final x xVar = this.f7592c;
                in.swiggy.android.orderdetails.utils.b.l0(jVar, jE0, new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$stopDispatching$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        MotionEvent motionEvent = (MotionEvent) obj;
                        Function1 function1 = xVar.b;
                        if (function1 != null) {
                            function1.invoke(motionEvent);
                            return Unit.f87273a;
                        }
                        Intrinsics.l("onTouchEvent");
                        throw null;
                    }
                }, true);
            }
        }
        this.f7591a = PointerInteropFilter$DispatchToViewState.NotDispatching;
    }

    @Override // androidx.compose.ui.input.pointer.t
    public final boolean getShareWithSiblings() {
        return true;
    }

    @Override // androidx.compose.ui.input.pointer.t
    public final void onCancel() {
        if (this.f7591a == PointerInteropFilter$DispatchToViewState.Dispatching) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            final x xVar = this.f7592c;
            Function1<MotionEvent, Unit> function1 = new Function1<MotionEvent, Unit>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1$onCancel$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    MotionEvent motionEvent = (MotionEvent) obj;
                    Function1 function2 = xVar.b;
                    if (function2 != null) {
                        function2.invoke(motionEvent);
                        return Unit.f87273a;
                    }
                    Intrinsics.l("onTouchEvent");
                    throw null;
                }
            };
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
            motionEventObtain.setSource(0);
            function1.invoke(motionEventObtain);
            motionEventObtain.recycle();
            this.f7591a = PointerInteropFilter$DispatchToViewState.Unknown;
            xVar.f7594d = false;
            this.b = null;
        }
    }

    @Override // androidx.compose.ui.input.pointer.t
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public final void mo7onPointerEventH0pRuoY(j jVar, PointerEventPass pointerEventPass, long j2) {
        boolean z;
        boolean z2;
        boolean z3;
        List list = jVar.f7545a;
        List list2 = list;
        int size = list2.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z = true;
                break;
            }
            q qVar = (q) list.get(i2);
            if (y.b(qVar) || y.d(qVar)) {
                z = false;
                break;
            }
            i2++;
        }
        if (!z) {
            z2 = false;
            break;
        }
        int size2 = list2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                z2 = true;
                break;
            } else {
                if (((q) list.get(i3)).l()) {
                    z2 = false;
                    break;
                }
                i3++;
            }
        }
        x xVar = this.f7592c;
        if (xVar.f7594d) {
            z3 = true;
            break;
        }
        int size3 = list2.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                if (!z2) {
                    z3 = false;
                    break;
                }
                break;
            } else {
                q qVar2 = (q) list.get(i4);
                if (!y.b(qVar2) && !y.d(qVar2)) {
                    i4++;
                }
            }
            z3 = true;
            break;
        }
        if (this.f7591a != PointerInteropFilter$DispatchToViewState.NotDispatching) {
            if (pointerEventPass == PointerEventPass.Initial && z3) {
                this.b = jVar;
                a(jVar, !z || xVar.f7594d);
            }
            if (pointerEventPass == PointerEventPass.Main && z && jVar == this.b && xVar.f7594d) {
                int size4 = list2.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    ((q) list.get(i5)).a();
                }
            }
            if (pointerEventPass == PointerEventPass.Final && !z3 && jVar != this.b) {
                a(jVar, true);
            }
        }
        if (pointerEventPass == PointerEventPass.Final) {
            int size5 = list2.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size5) {
                    this.f7591a = PointerInteropFilter$DispatchToViewState.Unknown;
                    xVar.f7594d = false;
                    this.b = null;
                    break;
                } else if (!y.d((q) list.get(i6))) {
                    break;
                } else {
                    i6++;
                }
            }
            if (jVar == this.b && z) {
                int size6 = list2.size();
                for (int i7 = 0; i7 < size6; i7++) {
                    if (((q) list.get(i7)).l()) {
                        if (xVar.f7594d) {
                            break;
                        }
                        b(jVar);
                        return;
                    }
                }
                int size7 = list2.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    ((q) list.get(i8)).a();
                }
            }
        }
    }
}
