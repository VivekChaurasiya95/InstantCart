package in.swiggy.android.utils;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.LaunchersUseCase", f = "LaunchersUseCase.kt", l = {20, 22, 34, 43, 52}, m = "appearOrDisAppearLauncherIcon", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LaunchersUseCase$appearOrDisAppearLauncherIcon$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f67979a;
    public s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f67980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f67981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f67982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f67983f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchersUseCase$appearOrDisAppearLauncherIcon$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f67982e = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f67981d = obj;
        this.f67983f |= Integer.MIN_VALUE;
        return this.f67982e.a(null, null, this);
    }
}
