package in.swiggy.android.utils;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.LauncherIconsUtility", f = "LauncherIconsUtility.kt", l = {158, 159}, m = "enableShortcutIfDisabled", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LauncherIconsUtility$enableShortcutIfDisabled$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67967a;
    public final /* synthetic */ s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67968c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LauncherIconsUtility$enableShortcutIfDisabled$1(s sVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f67967a = obj;
        this.f67968c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
