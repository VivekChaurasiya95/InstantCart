package in.swiggy.android.cappingsdk.data.repo;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.cappingsdk.data.repo.CappingSDKDatabaseRepo", f = "CappingSDKDatabaseRepo.kt", l = {31, 45, 54}, m = "addWidgetDetails", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CappingSDKDatabaseRepo$addWidgetDetails$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.cappingsdk.data.models.a f30899a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f30900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30901d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CappingSDKDatabaseRepo$addWidgetDetails$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f30900c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f30901d |= Integer.MIN_VALUE;
        return this.f30900c.a(null, this);
    }
}
