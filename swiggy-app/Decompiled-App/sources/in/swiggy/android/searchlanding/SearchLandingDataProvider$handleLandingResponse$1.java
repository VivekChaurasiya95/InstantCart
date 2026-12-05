package in.swiggy.android.searchlanding;

import in.swiggy.android.searchutils.SearchEntryPoint;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider", f = "SearchLandingDataProvider.kt", l = {420, 421}, m = "handleLandingResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SearchLandingDataProvider$handleLandingResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SearchEntryPoint f63640a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f63641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f63642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f63643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f63644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f63645g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$handleLandingResponse$1(u uVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f63644f = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f63643e = obj;
        this.f63645g |= Integer.MIN_VALUE;
        return this.f63644f.i(null, null, false, false, this);
    }
}
