package in.swiggy.android.referral;

import in.swiggy.android.composer.feature.referral.data.p0;
import in.swiggy.android.composer.feature.referral.data.r0;
import in.swiggy.android.composer.feature.referral.data.s0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.referral.ToingReferralViewModel$initRiveRemoteMedia$uiStateFlow$1", f = "ToingReferralViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lin/swiggy/android/composer/feature/referral/data/a0;", "imageState", "Lin/swiggy/android/composer/feature/referral/data/s0;", "riveState", "", "fallbackEnabled", "Lin/swiggy/android/composer/feature/referral/data/m0;", "<anonymous>", "(Lin/swiggy/android/composer/feature/referral/data/a0;Lin/swiggy/android/composer/feature/referral/data/s0;Z)Lin/swiggy/android/composer/feature/referral/data/m0;"}, k = 3, mv = {2, 2, 0})
final class ToingReferralViewModel$initRiveRemoteMedia$uiStateFlow$1 extends SuspendLambda implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ in.swiggy.android.composer.feature.referral.data.a0 f62565a;
    public /* synthetic */ s0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f62566c;

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ToingReferralViewModel$initRiveRemoteMedia$uiStateFlow$1 toingReferralViewModel$initRiveRemoteMedia$uiStateFlow$1 = new ToingReferralViewModel$initRiveRemoteMedia$uiStateFlow$1(4, (kotlin.coroutines.d) obj4);
        toingReferralViewModel$initRiveRemoteMedia$uiStateFlow$1.f62565a = (in.swiggy.android.composer.feature.referral.data.a0) obj;
        toingReferralViewModel$initRiveRemoteMedia$uiStateFlow$1.b = (s0) obj2;
        toingReferralViewModel$initRiveRemoteMedia$uiStateFlow$1.f62566c = zBooleanValue;
        return toingReferralViewModel$initRiveRemoteMedia$uiStateFlow$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        if ((r0 instanceof in.swiggy.android.composer.feature.referral.data.z) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        return in.swiggy.android.composer.feature.referral.data.j0.f38240a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000f, code lost:
    
        if ((r0 instanceof in.swiggy.android.composer.feature.referral.data.z) != false) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.composer.feature.referral.data.a0 a0Var = this.f62565a;
        s0 s0Var = this.b;
        boolean z = this.f62566c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (!z) {
            if (s0Var instanceof r0) {
                return new in.swiggy.android.composer.feature.referral.data.l0(((r0) s0Var).f38279a);
            }
            if (s0Var instanceof p0) {
            }
            return in.swiggy.android.composer.feature.referral.data.k0.f38245a;
        }
    }
}
