package in.swiggy.android.dodigitalmenu.viewmodel;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuActivityViewModel$fetchMenuConfig$3", f = "DoDigitalMenuActivityViewModel.kt", l = {115}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DoDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f46296a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f46297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f46298d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1(k kVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f46297c = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f46298d |= Integer.MIN_VALUE;
        return this.f46297c.emit(new Result(null), this);
    }
}
