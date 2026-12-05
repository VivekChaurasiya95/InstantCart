package in.swiggy.android.nux.viewmodels.loginsignup;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61065a;
    public final /* synthetic */ kotlinx.coroutines.flow.h b;

    public /* synthetic */ h(kotlinx.coroutines.flow.h hVar, int i2) {
        this.f61065a = i2;
        this.b = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        ForgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1 forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1;
        ForgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1 forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1;
        in.swiggy.android.tejas.feature.address.model.f fVar;
        in.swiggy.android.tejas.commons.api.models.a aVar;
        int i2 = this.f61065a;
        kotlinx.coroutines.flow.h hVar = this.b;
        switch (i2) {
            case 0:
                if (dVar instanceof ForgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1) {
                    forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1 = (ForgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1) dVar;
                    int i3 = forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1.b;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1.b = i3 - Integer.MIN_VALUE;
                    } else {
                        forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1 = new ForgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1 = new ForgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj2 = forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1.f61028a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1.b;
                if (i4 == 0) {
                    kotlin.l.b(obj2);
                    if (((in.swiggy.android.tejas.f) obj) instanceof in.swiggy.android.tejas.h) {
                        forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1.b = 1;
                        if (hVar.emit(obj, forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$filter$1$2$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj2);
                }
                return Unit.f87273a;
            default:
                if (dVar instanceof ForgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1) {
                    forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1 = (ForgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1) dVar;
                    int i5 = forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1.b;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1.b = i5 - Integer.MIN_VALUE;
                    } else {
                        forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1 = new ForgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1 = new ForgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1(this, dVar);
                }
                Object obj3 = forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1.f61030a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i6 = forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1.b;
                if (i6 == 0) {
                    kotlin.l.b(obj3);
                    in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) obj;
                    in.swiggy.android.tejas.h hVar2 = fVar2 instanceof in.swiggy.android.tejas.h ? (in.swiggy.android.tejas.h) fVar2 : null;
                    if (hVar2 == null || (aVar = (in.swiggy.android.tejas.commons.api.models.a) hVar2.c()) == null || (fVar = (in.swiggy.android.tejas.feature.address.model.f) aVar.getData()) == null) {
                        fVar = new in.swiggy.android.tejas.feature.address.model.f(0);
                    }
                    forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(fVar, forgotPasswordOTPViewModel$handleSignInAndAddressSync$$inlined$map$1$2$1) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (i6 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj3);
                }
                return Unit.f87273a;
        }
    }
}
