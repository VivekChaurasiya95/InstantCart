package in.swiggy.android.dodigitalmenu.usecase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.usecase.FetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2", f = "FetchAndSaveMenuConfigUseCase.kt", l = {53, 50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f46218a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.bureau.base.extensions.a f46219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.flow.h f46220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f46221e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchAndSaveMenuConfigUseCase$invoke$$inlined$map$1$2$1(com.bureau.base.extensions.a aVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f46219c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f46218a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f46219c.emit(null, this);
    }
}
