package in.swiggy.android.nux.loginsignup.giftreveal.viewmodel;

import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.h;
import in.swiggy.android.tejas.oldapi.network.responses.k;
import in.swiggy.android.tejas.oldapi.network.responses.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.GiftIntrigueFragmentViewModel$fetchGiftIntrigueApi$1", f = "GiftIntrigueFragmentViewModel.kt", l = {183}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftIntrigueFragmentViewModel$fetchGiftIntrigueApi$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60678a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f60679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f60680d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftIntrigueFragmentViewModel$fetchGiftIntrigueApi$1(b bVar, String str, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f60679c = str;
        this.f60680d = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftIntrigueFragmentViewModel$fetchGiftIntrigueApi$1(this.b, this.f60679c, this.f60680d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftIntrigueFragmentViewModel$fetchGiftIntrigueApi$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        b bVar = this.b;
        ObservableField observableField = bVar.r;
        ObservableField observableField2 = bVar.q;
        ObservableField observableField3 = bVar.x;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60678a;
        if (i2 == 0) {
            l.b(obj);
            observableField3.f(0);
            String str = this.f60679c;
            if (str == null) {
                str = "";
            }
            String str2 = this.f60680d;
            if (str2 == null) {
                str2 = "";
            }
            in.swiggy.android.tejas.feature.referee.models.a aVar = new in.swiggy.android.tejas.feature.referee.models.a(str, str2);
            in.swiggy.android.tejas.feature.referee.a aVar2 = bVar.f60687g;
            if (aVar2 == null) {
                Intrinsics.l("giftIntrigueUseCase");
                throw null;
            }
            g gVarB = aVar2.b(aVar);
            this.f60678a = 1;
            obj = i.t(gVarB, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        f fVar = (f) obj;
        if (fVar instanceof h) {
            observableField3.f(8);
            in.swiggy.android.tejas.commons.api.models.a aVar3 = (in.swiggy.android.tejas.commons.api.models.a) ((h) fVar).c();
            ObservableField observableField4 = bVar.f60691k;
            Integer statusCode = aVar3.getStatusCode();
            if (statusCode != null && statusCode.intValue() == 0) {
                y yVar = (y) aVar3.getData();
                k giftIntrigueData = yVar != null ? yVar.getGiftIntrigueData() : null;
                if (giftIntrigueData != null) {
                    bVar.y.f(0);
                    n.w(ViewModelKt.getViewModelScope(bVar), null, null, new GiftIntrigueFragmentViewModel$handleSuccessResponse$1(bVar, null), 3);
                    String type = giftIntrigueData.getType();
                    if (Intrinsics.e(type, CTAData.TYPE_REFERRAL)) {
                        String title = giftIntrigueData.getTitle();
                        String str3 = bVar.t;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = bVar.s;
                        bVar.T3(CTAData.TYPE_REFERRAL, title, str3, str4 != null ? str4 : "");
                        bVar.W3();
                        observableField2.f(8);
                        in.swiggy.android.commons.utils.contextservice.c cVar = bVar.f60688h;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        bVar.w.f(z.c(new in.swiggy.android.nux.onboarding.models.a(((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), giftIntrigueData.getImageId()), in.swiggy.android.nux.e.gift_reveal_error)));
                        bVar.n.f(giftIntrigueData.getTitle());
                        observableField4.f(giftIntrigueData.getSubTitle());
                    } else if (Intrinsics.e(type, "welcome")) {
                        String title2 = giftIntrigueData.getTitle();
                        String str5 = bVar.t;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String str6 = bVar.s;
                        bVar.T3("welcome", title2, str5, str6 != null ? str6 : "");
                        bVar.W3();
                        observableField2.f(0);
                        in.swiggy.android.tejas.oldapi.network.responses.a attributeTxt = giftIntrigueData.getAttributeTxt();
                        if (attributeTxt != null) {
                            String str7 = (String) attributeTxt.getHighLightValue().get(0);
                            List listSplit$default = StringsKt__StringsKt.split$default(attributeTxt.getText(), new String[]{str7}, false, 0, 6, null);
                            if (!listSplit$default.isEmpty()) {
                                bVar.f60693m.f(str7);
                                observableField4.f(listSplit$default.get(0));
                                bVar.f60692l.f(listSplit$default.get(1));
                            }
                        }
                    }
                }
            } else {
                q qVar = new q("", null, null, null, null, 30);
                observableField.f(0);
                in.swiggy.android.viewmodelfactoryutils.error.e eVar = bVar.C;
                if (eVar != null) {
                    in.swiggy.android.viewmodelfactoryutils.error.e.f(eVar, qVar, null, null, false, 14);
                }
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            observableField3.f(8);
            s sVarA = ((in.swiggy.android.tejas.g) fVar).a();
            sVarA.getClass();
            observableField.f(0);
            in.swiggy.android.viewmodelfactoryutils.error.e eVar2 = bVar.C;
            if (eVar2 != null) {
                in.swiggy.android.viewmodelfactoryutils.error.e.f(eVar2, sVarA, null, null, false, 14);
            }
        }
        return Unit.f87273a;
    }
}
