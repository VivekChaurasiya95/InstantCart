package in.swiggy.android.feature.logout;

import android.content.Context;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.feature.logout.LogoutUseCase", f = "LogoutUseCase.kt", l = {235, 236}, m = "logoutInternal", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LogoutUseCase$logoutInternal$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f49540a;
    public Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f49541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f49542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f49543e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogoutUseCase$logoutInternal$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f49542d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f49541c = obj;
        this.f49543e |= Integer.MIN_VALUE;
        return this.f49542d.b(null, this);
    }
}
