package in.swiggy.android.menu.footer;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.menu.footer.GroupCartMenuCroutonViewModel", f = "GroupCartMenuCroutonViewModel.kt", l = {257}, m = "updateCurrentUserLocalCart", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GroupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.grouporder.data.models.b f55786a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f55787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f55788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f55789e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCartMenuCroutonViewModel$updateCurrentUserLocalCart$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f55788d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f55787c = obj;
        this.f55789e |= Integer.MIN_VALUE;
        return this.f55788d.Z3(null, false, this);
    }
}
