package androidx.work.impl.model;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2", f = "WorkSpecDao.kt", l = {223}, m = "emit")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f12613a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.navigation3.ui.j f12614c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1(androidx.navigation3.ui.j jVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f12614c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12613a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f12614c.emit(null, this);
    }
}
