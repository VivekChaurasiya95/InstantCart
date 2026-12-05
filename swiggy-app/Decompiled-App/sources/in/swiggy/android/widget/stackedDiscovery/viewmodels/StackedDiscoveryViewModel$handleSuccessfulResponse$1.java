package in.swiggy.android.widget.stackedDiscovery.viewmodels;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.stackedDiscovery.viewmodels.StackedDiscoveryViewModel", f = "StackedDiscoveryViewModel.kt", l = {600, 620, 627}, m = "handleSuccessfulResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class StackedDiscoveryViewModel$handleSuccessfulResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78604a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f78605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f78606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f78607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f78608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f78609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f78610h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedDiscoveryViewModel$handleSuccessfulResponse$1(l lVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f78609g = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f78608f = obj;
        this.f78610h |= Integer.MIN_VALUE;
        return l.F0(this.f78609g, 0, null, this);
    }
}
