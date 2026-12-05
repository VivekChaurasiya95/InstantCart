package in.swiggy.android.menupage.provider;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.provider.MenuVMProvider", f = "MenuVMProvider.kt", l = {736}, m = "buildInitialFilteredDataSetIfNeeded", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuVMProvider$buildInitialFilteredDataSetIfNeeded$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f56491a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f56492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f56493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f56494e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuVMProvider$buildInitialFilteredDataSetIfNeeded$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f56493d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f56492c = obj;
        this.f56494e |= Integer.MIN_VALUE;
        return this.f56493d.d(null, null, this);
    }
}
