package in.swiggy.android.tejas.feature.userConsent.api;

import defpackage.e;
import in.swiggy.android.tejas.feature.userConsent.model.h;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements IUserConsentResultApi {

    @NotNull
    private final IUserConsentAPI api;

    public b(IUserConsentAPI iUserConsentAPI) {
        this.api = iUserConsentAPI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // in.swiggy.android.tejas.feature.userConsent.api.IUserConsentResultApi
    public final Object getUserConsent(d dVar) {
        UserConsentResultApi$getUserConsent$1 userConsentResultApi$getUserConsent$1;
        if (dVar instanceof UserConsentResultApi$getUserConsent$1) {
            userConsentResultApi$getUserConsent$1 = (UserConsentResultApi$getUserConsent$1) dVar;
            int i2 = userConsentResultApi$getUserConsent$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                userConsentResultApi$getUserConsent$1.label = i2 - Integer.MIN_VALUE;
            } else {
                userConsentResultApi$getUserConsent$1 = new UserConsentResultApi$getUserConsent$1(this, dVar);
            }
        } else {
            userConsentResultApi$getUserConsent$1 = new UserConsentResultApi$getUserConsent$1(this, dVar);
        }
        Object userConsent = userConsentResultApi$getUserConsent$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = userConsentResultApi$getUserConsent$1.label;
        if (i3 == 0) {
            l.b(userConsent);
            IUserConsentAPI iUserConsentAPI = this.api;
            userConsentResultApi$getUserConsent$1.label = 1;
            userConsent = iUserConsentAPI.getUserConsent(userConsentResultApi$getUserConsent$1);
            if (userConsent == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(userConsent);
        }
        return (Response) userConsent;
    }

    @Override // in.swiggy.android.tejas.feature.userConsent.api.IUserConsentResultApi
    public final Object updateUserConsent(boolean z, d dVar) {
        return this.api.updateUserConsent(new h(z), dVar);
    }
}
