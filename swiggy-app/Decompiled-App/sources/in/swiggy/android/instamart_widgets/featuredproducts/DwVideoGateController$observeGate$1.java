package in.swiggy.android.instamart_widgets.featuredproducts;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart_widgets.featuredproducts.DwVideoGateController$observeGate$1", f = "DwVideoGateController.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "attached", "", "railAtRest", "showCard", "sectionPercentage"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DwVideoGateController$observeGate$1 extends SuspendLambda implements kotlin.jvm.functions.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f54527a;
    public /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f54528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f54529d;

    @Override // kotlin.jvm.functions.e
    public final Object c0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        int iIntValue = ((Number) obj4).intValue();
        DwVideoGateController$observeGate$1 dwVideoGateController$observeGate$1 = new DwVideoGateController$observeGate$1(5, (kotlin.coroutines.d) obj5);
        dwVideoGateController$observeGate$1.f54527a = zBooleanValue;
        dwVideoGateController$observeGate$1.b = zBooleanValue2;
        dwVideoGateController$observeGate$1.f54528c = zBooleanValue3;
        dwVideoGateController$observeGate$1.f54529d = iIntValue;
        return dwVideoGateController$observeGate$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.f54527a;
        boolean z2 = this.b;
        boolean z3 = this.f54528c;
        int i2 = this.f54529d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (!z || !z2 || !z3 || i2 <= 0) {
            i2 = 0;
        }
        return new Integer(i2);
    }
}
