package in.swiggy.android.menupage.viewmodel;

import in.swiggy.android.commons.utils.e0;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel", f = "MenuFragmentViewModel.kt", l = {3685, 3794}, m = "showAnimation", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuFragmentViewModel$showAnimation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e0 f56868a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f56869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f56870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFragmentViewModel$showAnimation$1(s sVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f56869c = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f56870d |= Integer.MIN_VALUE;
        return this.f56869c.V5(null, this);
    }
}
