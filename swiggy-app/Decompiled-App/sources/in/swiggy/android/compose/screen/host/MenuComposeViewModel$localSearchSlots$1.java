package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel", f = "MenuComposeViewModel.kt", l = {2998, 3000}, m = "localSearchSlots", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuComposeViewModel$localSearchSlots$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34361a;
    public Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f34363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pb f34364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34365f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$localSearchSlots$1(pb pbVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f34364e = pbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f34363d = obj;
        this.f34365f |= Integer.MIN_VALUE;
        return this.f34364e.Z3(null, null, 0, this);
    }
}
