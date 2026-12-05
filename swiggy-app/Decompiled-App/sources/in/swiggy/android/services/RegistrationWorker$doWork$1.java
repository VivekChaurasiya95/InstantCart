package in.swiggy.android.services;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.services.RegistrationWorker", f = "RegistrationWorker.kt", l = {93}, m = "doWork", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class RegistrationWorker$doWork$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f64303a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RegistrationWorker f64304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f64305d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationWorker$doWork$1(RegistrationWorker registrationWorker, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f64304c = registrationWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f64305d |= Integer.MIN_VALUE;
        return this.f64304c.a(this);
    }
}
