package in.swiggy.android.referral;

import androidx.compose.runtime.h1;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralListModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.referral.ReferralSearchViewModel$makeRenewCall$2", f = "ReferralSearchViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralListModel;", "apiResponse", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralSearchViewModel$makeRenewCall$2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f62540a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f62542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f62543e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralSearchViewModel$makeRenewCall$2(c0 c0Var, String str, String str2, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = c0Var;
        this.f62541c = str;
        this.f62542d = str2;
        this.f62543e = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ReferralSearchViewModel$makeRenewCall$2 referralSearchViewModel$makeRenewCall$2 = new ReferralSearchViewModel$makeRenewCall$2(this.b, this.f62541c, this.f62542d, this.f62543e, dVar);
        referralSearchViewModel$makeRenewCall$2.f62540a = obj;
        return referralSearchViewModel$makeRenewCall$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralSearchViewModel$makeRenewCall$2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f62540a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        fVar.getClass();
        String str = this.f62541c;
        str.getClass();
        String str2 = this.f62542d;
        str2.getClass();
        boolean z = fVar instanceof in.swiggy.android.tejas.h;
        c0 c0Var = this.b;
        Object obj2 = null;
        if (z) {
            ReferralListModel referralListModel = (ReferralListModel) ((in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c()).getData();
            if (referralListModel != null) {
                for (Object obj3 : c0Var.f62593g) {
                    if (((in.swiggy.android.composer.feature.referral.data.e0) obj3).f38196e.equals(str)) {
                        obj2 = obj3;
                        break;
                    }
                }
                in.swiggy.android.composer.feature.referral.data.e0 e0Var = (in.swiggy.android.composer.feature.referral.data.e0) obj2;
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
        } else if (fVar instanceof in.swiggy.android.tejas.g) {
            for (Object obj4 : c0Var.f62593g) {
                if (((in.swiggy.android.composer.feature.referral.data.e0) obj4).f38196e.equals(str)) {
                    obj2 = obj4;
                    break;
                }
            }
            in.swiggy.android.composer.feature.referral.data.e0 e0Var2 = (in.swiggy.android.composer.feature.referral.data.e0) obj2;
            if (e0Var2 != null) {
                e0Var2.f38197f = str2;
            }
        }
        this.f62543e.setValue(Boolean.FALSE);
        return Unit.f87273a;
    }
}
