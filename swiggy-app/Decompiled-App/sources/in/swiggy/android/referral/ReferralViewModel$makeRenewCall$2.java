package in.swiggy.android.referral;

import androidx.compose.runtime.h1;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralListModel;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.referral.ReferralViewModel$makeRenewCall$2", f = "ReferralViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralListModel;", "apiResponse", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralViewModel$makeRenewCall$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f62550a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f62551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f62552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f62553e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralViewModel$makeRenewCall$2(h1 h1Var, a0 a0Var, String str, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = h1Var;
        this.f62551c = a0Var;
        this.f62552d = str;
        this.f62553e = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ReferralViewModel$makeRenewCall$2 referralViewModel$makeRenewCall$2 = new ReferralViewModel$makeRenewCall$2(this.b, this.f62551c, this.f62552d, this.f62553e, dVar);
        referralViewModel$makeRenewCall$2.f62550a = obj;
        return referralViewModel$makeRenewCall$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralViewModel$makeRenewCall$2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        Object next2;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f62550a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        this.b.setValue(Boolean.FALSE);
        a0 a0Var = this.f62551c;
        MutableLiveData mutableLiveData = a0Var.o;
        fVar.getClass();
        String str = this.f62552d;
        str.getClass();
        String str2 = this.f62553e;
        str2.getClass();
        if (fVar instanceof in.swiggy.android.tejas.h) {
            ReferralListModel referralListModel = (ReferralListModel) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData();
            if (referralListModel != null) {
                Iterator it = a0Var.f62574h.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!((in.swiggy.android.composer.feature.referral.data.e0) next2).f38196e.equals(str));
                in.swiggy.android.composer.feature.referral.data.e0 e0Var = (in.swiggy.android.composer.feature.referral.data.e0) next2;
                if (e0Var != null) {
                    String title = referralListModel.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    e0Var.f38193a = title;
                }
                if (e0Var != null) {
                    String subTitle = referralListModel.getSubTitle();
                    if (subTitle == null) {
                        subTitle = "";
                    }
                    e0Var.b = subTitle;
                }
                if (e0Var != null) {
                    String ctaText = referralListModel.getCtaText();
                    if (ctaText == null) {
                        ctaText = "";
                    }
                    e0Var.f38194c = ctaText;
                }
                if (e0Var != null) {
                    String state = referralListModel.getState();
                    if (state == null) {
                        state = "";
                    }
                    e0Var.f38195d = state;
                }
                if (e0Var != null) {
                    e0Var.f38197f = "";
                }
            }
            mutableLiveData.setValue(new in.swiggy.android.composer.feature.referral.data.s(a0Var.n, null));
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            Iterator it2 = a0Var.f62574h.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((in.swiggy.android.composer.feature.referral.data.e0) next).f38196e.equals(str));
            in.swiggy.android.composer.feature.referral.data.e0 e0Var2 = (in.swiggy.android.composer.feature.referral.data.e0) next;
            if (e0Var2 != null) {
                e0Var2.f38197f = str2;
            }
            mutableLiveData.setValue(new in.swiggy.android.composer.feature.referral.data.s(a0Var.n, null));
        }
        return Unit.f87273a;
    }
}
