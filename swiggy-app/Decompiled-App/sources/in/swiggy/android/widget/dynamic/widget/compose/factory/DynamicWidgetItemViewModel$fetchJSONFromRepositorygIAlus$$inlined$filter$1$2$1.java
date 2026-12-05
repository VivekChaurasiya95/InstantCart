package in.swiggy.android.widget.dynamic.widget.compose.factory;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: renamed from: in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$fetchJSONFromRepository-gIAlu-s$$inlined$filter$1$2$1, reason: invalid class name */
/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$fetchJSONFromRepository-gIAlu-s$$inlined$filter$1$2", f = "DynamicWidgetItemViewModel.kt", l = {217}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f71165a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.crouton.compose.g f71166c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetItemViewModel$fetchJSONFromRepositorygIAlus$$inlined$filter$1$2$1(in.swiggy.android.imCart.crouton.compose.g gVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f71166c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f71165a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f71166c.emit(null, this);
    }
}
