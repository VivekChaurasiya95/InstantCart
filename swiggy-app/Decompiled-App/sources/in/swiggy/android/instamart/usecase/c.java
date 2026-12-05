package in.swiggy.android.instamart.usecase;

import defpackage.e;
import in.swiggy.android.tejas.im.userPrefrence.k;
import in.swiggy.android.tejas.im.userPrefrence.l;
import in.swiggy.android.tejas.im.userPrefrence.m;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f54167a;

    public /* synthetic */ c(Object obj) {
        this.f54167a = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(l lVar, ContinuationImpl continuationImpl) {
        UserPreferenceUseCase$invoke$1 userPreferenceUseCase$invoke$1;
        List failedUpdates;
        if (continuationImpl instanceof UserPreferenceUseCase$invoke$1) {
            userPreferenceUseCase$invoke$1 = (UserPreferenceUseCase$invoke$1) continuationImpl;
            int i2 = userPreferenceUseCase$invoke$1.f54164c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                userPreferenceUseCase$invoke$1.f54164c = i2 - Integer.MIN_VALUE;
            } else {
                userPreferenceUseCase$invoke$1 = new UserPreferenceUseCase$invoke$1(this, continuationImpl);
            }
        } else {
            userPreferenceUseCase$invoke$1 = new UserPreferenceUseCase$invoke$1(this, continuationImpl);
        }
        Object objA = userPreferenceUseCase$invoke$1.f54163a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = userPreferenceUseCase$invoke$1.f54164c;
        if (i3 == 0) {
            kotlin.l.b(objA);
            k kVar = (k) this.f54167a;
            userPreferenceUseCase$invoke$1.f54164c = 1;
            objA = kVar.a(lVar, userPreferenceUseCase$invoke$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objA);
        }
        Response response = (Response) objA;
        boolean zIsSuccessful = response.isSuccessful();
        if (zIsSuccessful) {
            try {
                kotlin.k kVar2 = Result.b;
                m mVar = (m) response.body();
                zIsSuccessful = (mVar == null || (failedUpdates = mVar.getFailedUpdates()) == null) ? false : failedUpdates.isEmpty();
            } catch (Throwable th) {
                kotlin.k kVar3 = Result.b;
                new Result.Failure(th);
            }
        }
        return Boolean.valueOf(zIsSuccessful);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(List list, double d2, double d3, ContinuationImpl continuationImpl) {
        PreSelectUseCase$invoke$1 preSelectUseCase$invoke$1;
        if (continuationImpl instanceof PreSelectUseCase$invoke$1) {
            preSelectUseCase$invoke$1 = (PreSelectUseCase$invoke$1) continuationImpl;
            int i2 = preSelectUseCase$invoke$1.f54159c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                preSelectUseCase$invoke$1.f54159c = i2 - Integer.MIN_VALUE;
            } else {
                preSelectUseCase$invoke$1 = new PreSelectUseCase$invoke$1(this, continuationImpl);
            }
        } else {
            preSelectUseCase$invoke$1 = new PreSelectUseCase$invoke$1(this, continuationImpl);
        }
        Object objA = preSelectUseCase$invoke$1.f54158a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = preSelectUseCase$invoke$1.f54159c;
        if (i3 == 0) {
            kotlin.l.b(objA);
            in.swiggy.android.tejas.im.preselect.c cVar = (in.swiggy.android.tejas.im.preselect.c) this.f54167a;
            in.swiggy.android.tejas.im.preselect.d dVar = new in.swiggy.android.tejas.im.preselect.d(list, new in.swiggy.android.tejas.im.preselect.b(d2, d3));
            preSelectUseCase$invoke$1.f54159c = 1;
            objA = cVar.a(dVar, preSelectUseCase$invoke$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objA);
        }
        Response response = (Response) objA;
        if (!response.isSuccessful()) {
            return Boolean.FALSE;
        }
        in.swiggy.android.tejas.im.preselect.e eVar = (in.swiggy.android.tejas.im.preselect.e) response.body();
        if (eVar == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(eVar.getStatusCode() == 0);
    }
}
