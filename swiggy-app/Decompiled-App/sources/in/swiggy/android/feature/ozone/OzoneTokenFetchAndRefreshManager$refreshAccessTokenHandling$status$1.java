package in.swiggy.android.feature.ozone;

import in.swiggy.android.commons.exceptions.Swiggy5xxInternalErrorException;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.ozone.OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$1", f = "OzoneTokenFetchAndRefreshManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/ozone/a;", "response", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$1 extends SuspendLambda implements Function2<f, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f49660a;
    public final /* synthetic */ c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$1(c cVar, d dVar) {
        super(2, dVar);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$1 ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$1 = new OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$1(this.b, dVar);
        ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$1.f49660a = obj;
        return ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$1) create((f) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Swiggy5xxInternalErrorException {
        f fVar = (f) this.f49660a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (fVar instanceof h) {
            h hVar = (h) fVar;
            this.b.f49683a.f(((in.swiggy.android.tejas.ozone.a) hVar.c()).getAccessToken(), ((in.swiggy.android.tejas.ozone.a) hVar.c()).getRefreshToken(), String.valueOf(((in.swiggy.android.tejas.ozone.a) hVar.c()).getExpiresAt()));
        } else if ((fVar instanceof g) && (((g) fVar).a() instanceof in.swiggy.android.tejas.commons.error.g)) {
            throw new Swiggy5xxInternalErrorException(null);
        }
        return Unit.f87273a;
    }
}
