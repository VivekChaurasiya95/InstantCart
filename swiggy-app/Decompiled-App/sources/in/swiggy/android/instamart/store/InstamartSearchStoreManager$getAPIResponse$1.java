package in.swiggy.android.instamart.store;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.store.InstamartSearchStoreManager", f = "InstamartSearchStoreManager.kt", l = {66, JPAKEParticipant.STATE_ROUND_3_VALIDATED, 72, 73, 79, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION}, m = "getAPIResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartSearchStoreManager$getAPIResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.instamart.models.i f54112a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f54114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f54115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f54116f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartSearchStoreManager$getAPIResponse$1(j jVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f54115e = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f54114d = obj;
        this.f54116f |= Integer.MIN_VALUE;
        return this.f54115e.c(null, this);
    }
}
