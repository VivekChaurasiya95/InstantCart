package in.swiggy.android.feature.collection.titleBar.controller;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.collection.titleBar.controller.CollectionTitleBarController$special$$inlined$map$1$2", f = "CollectionTitleBarController.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CollectionTitleBarController$special$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f48201a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f48202c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionTitleBarController$special$$inlined$map$1$2$1(a aVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f48202c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48201a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f48202c.emit(null, this);
    }
}
