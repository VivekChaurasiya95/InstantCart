package in.swiggy.android.nux.feature.home.helpers;

import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.nux.feature.home.helpers.IdHelper", f = "IdHelper.kt", l = {JPAKEParticipant.STATE_ROUND_3_VALIDATED, b.DEFAULT_CHILD_WIDGET_DIRECTION}, m = "getFirebaseId", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class IdHelper$getFirebaseId$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FirebaseAnalytics f60588a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f60589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f60590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f60591e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdHelper$getFirebaseId$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f60590d = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f60589c = obj;
        this.f60591e |= Integer.MIN_VALUE;
        return this.f60590d.a(null, this);
    }
}
