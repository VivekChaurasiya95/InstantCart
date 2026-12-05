package in.swiggy.android.feature.collection.titleBar.controller;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.collection.titleBar.controller.CollectionTitleBarController$special$$inlined$transform$1$1", f = "CollectionTitleBarController.kt", l = {39, 40}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CollectionTitleBarController$special$$inlined$transform$1$1$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48208a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f48209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.flow.h f48210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f48211e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionTitleBarController$special$$inlined$transform$1$1$1(a aVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f48209c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48208a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f48209c.emit(null, this);
    }
}
