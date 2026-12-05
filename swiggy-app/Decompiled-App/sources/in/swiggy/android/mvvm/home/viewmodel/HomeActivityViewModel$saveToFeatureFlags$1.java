package in.swiggy.android.mvvm.home.viewmodel;

import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel", f = "HomeActivityViewModel.kt", l = {2654, 2663}, m = "saveToFeatureFlags", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HomeActivityViewModel$saveToFeatureFlags$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map f57788a;
    public Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f57789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f57791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f57792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57793g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$saveToFeatureFlags$1(w wVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f57792f = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f57791e = obj;
        this.f57793g |= Integer.MIN_VALUE;
        return w.Z3(this.f57792f, null, this);
    }
}
