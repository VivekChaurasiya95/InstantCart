package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.stackedwidget.tabs.TabGroupViewModel", f = "TabGroupViewModel.kt", l = {532}, m = "checkIfShimmerToShow", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TabGroupViewModel$checkIfShimmerToShow$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f59216a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f59218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f59219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59220f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabGroupViewModel$checkIfShimmerToShow$1(r rVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f59219e = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f59218d = obj;
        this.f59220f |= Integer.MIN_VALUE;
        return this.f59219e.R3(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, this);
    }
}
