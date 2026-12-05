package app.rive;

import app.rive.core.CommandQueue;
import defpackage.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function1;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "", ""}, k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@c(c = "app.rive.RiveFile$getViewModelInstanceNames$2$1$1", f = "RiveFile.kt", l = {116}, m = "invokeSuspend")
public final class RiveFile$getViewModelInstanceNames$2$1$1 extends SuspendLambda implements Function1<d<? super List<? extends String>>, Object> {
    final /* synthetic */ String $viewModel;
    int label;
    final /* synthetic */ RiveFile this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiveFile$getViewModelInstanceNames$2$1$1(RiveFile riveFile, String str, d<? super RiveFile$getViewModelInstanceNames$2$1$1> dVar) {
        super(1, dVar);
        this.this$0 = riveFile;
        this.$viewModel = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final d<Unit> create(@NotNull d<?> dVar) {
        return new RiveFile$getViewModelInstanceNames$2$1$1(this.this$0, this.$viewModel, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(d<? super List<String>> dVar) {
        return ((RiveFile$getViewModelInstanceNames$2$1$1) create(dVar)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        CommandQueue riveWorker = this.this$0.getRiveWorker();
        long fileHandle = this.this$0.getFileHandle();
        String str = this.$viewModel;
        this.label = 1;
        Object objM155getViewModelInstanceNamesmgMojzc = riveWorker.m155getViewModelInstanceNamesmgMojzc(fileHandle, str, this);
        return objM155getViewModelInstanceNamesmgMojzc == coroutineSingletons ? coroutineSingletons : objM155getViewModelInstanceNamesmgMojzc;
    }
}
