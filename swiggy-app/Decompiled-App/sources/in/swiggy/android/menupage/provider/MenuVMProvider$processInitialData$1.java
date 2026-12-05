package in.swiggy.android.menupage.provider;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.provider.MenuVMProvider", f = "MenuVMProvider.kt", l = {757}, m = "processInitialData", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuVMProvider$processInitialData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f56500a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f56501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f56502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f56503e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuVMProvider$processInitialData$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f56502d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f56501c = obj;
        this.f56503e |= Integer.MIN_VALUE;
        return this.f56502d.u(null, null, this);
    }
}
