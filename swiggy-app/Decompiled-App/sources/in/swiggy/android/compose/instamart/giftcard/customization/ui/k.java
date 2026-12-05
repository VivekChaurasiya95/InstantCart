package in.swiggy.android.compose.instamart.giftcard.customization.ui;

import androidx.compose.foundation.gestures.k1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.v;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j1;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33302a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33303c;

    public /* synthetic */ k(int i2, Object obj, Object obj2) {
        this.f33302a = i2;
        this.b = obj;
        this.f33303c = obj2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(v vVar, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f33302a;
        final int i3 = 1;
        Object obj = this.f33303c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                final androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) obj2;
                final f2 f2Var = (f2) obj;
                final int i4 = 0;
                Object objE = k1.e(vVar, null, new Function1() { // from class: in.swiggy.android.compose.instamart.giftcard.customization.ui.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        int i5 = i4;
                        f2 f2Var2 = f2Var;
                        androidx.compose.ui.focus.j jVar2 = jVar;
                        switch (i5) {
                            case 0:
                                ((androidx.compose.ui.focus.m) jVar2).c(false);
                                if (f2Var2 != null) {
                                    ((j1) f2Var2).a();
                                }
                                break;
                            default:
                                ((androidx.compose.ui.focus.m) jVar2).c(false);
                                if (f2Var2 != null) {
                                    ((j1) f2Var2).a();
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, dVar, 7);
                return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
            case 1:
                final androidx.compose.ui.focus.j jVar2 = (androidx.compose.ui.focus.j) obj2;
                final f2 f2Var2 = (f2) obj;
                Object objE2 = k1.e(vVar, null, new Function1() { // from class: in.swiggy.android.compose.instamart.giftcard.customization.ui.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        int i5 = i3;
                        f2 f2Var3 = f2Var2;
                        androidx.compose.ui.focus.j jVar3 = jVar2;
                        switch (i5) {
                            case 0:
                                ((androidx.compose.ui.focus.m) jVar3).c(false);
                                if (f2Var3 != null) {
                                    ((j1) f2Var3).a();
                                }
                                break;
                            default:
                                ((androidx.compose.ui.focus.m) jVar3).c(false);
                                if (f2Var3 != null) {
                                    ((j1) f2Var3).a();
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, dVar, 7);
                return objE2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objE2 : Unit.f87273a;
            default:
                Object objE3 = k1.e(vVar, null, new in.swiggy.android.widget.unserviceable.restaurant.compose.e(1, (h1) obj, (y2) obj2), dVar, 7);
                return objE3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objE3 : Unit.f87273a;
        }
    }
}
