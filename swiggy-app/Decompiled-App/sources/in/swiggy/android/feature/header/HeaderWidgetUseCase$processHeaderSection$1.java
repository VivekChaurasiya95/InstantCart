package in.swiggy.android.feature.header;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.header.HeaderWidgetUseCase", f = "HeaderWidgetUseCase.kt", l = {JPAKEParticipant.STATE_ROUND_3_CREATED, 73}, m = "processHeaderSection", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HeaderWidgetUseCase$processHeaderSection$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f48897a;
    public BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f48898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f48899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f48900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f48901f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderWidgetUseCase$processHeaderSection$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f48900e = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48899d = obj;
        this.f48901f |= Integer.MIN_VALUE;
        return this.f48900e.h(null, null, false, this);
    }
}
