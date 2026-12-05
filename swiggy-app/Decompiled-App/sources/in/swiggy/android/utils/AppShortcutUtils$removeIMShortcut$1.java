package in.swiggy.android.utils;

import android.content.Context;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.AppShortcutUtils", f = "AppShortcutUtils.kt", l = {346}, m = "removeIMShortcut", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AppShortcutUtils$removeIMShortcut$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f67955a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f67956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f67957d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppShortcutUtils$removeIMShortcut$1(j jVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f67956c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f67957d |= Integer.MIN_VALUE;
        return this.f67956c.n(null, this);
    }
}
