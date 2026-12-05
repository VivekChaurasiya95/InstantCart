package in.swiggy.android.menupage.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuSearchViewModel", f = "MenuSearchViewModel.kt", l = {543, 548}, m = "handleResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuSearchViewModel$handleResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f56896a;
    public in.swiggy.android.tejas.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f56897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f56898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f56899e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuSearchViewModel$handleResponse$1(v vVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f56898d = vVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f56897c = obj;
        this.f56899e |= Integer.MIN_VALUE;
        return this.f56898d.Y3(null, null, this);
    }
}
