package in.swiggy.android.services;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.FetchUserProfileWorker$doWork$2$1", f = "FetchUserProfileWorker.kt", l = {161}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FetchUserProfileWorker$doWork$2$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.g f64279a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f64280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f64281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchUserProfileWorker$doWork$2$1$emit$1(e eVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f64280c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f64281d |= Integer.MIN_VALUE;
        return this.f64280c.emit(null, this);
    }
}
