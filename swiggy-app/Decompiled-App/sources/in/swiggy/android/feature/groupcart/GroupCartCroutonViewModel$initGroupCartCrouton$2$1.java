package in.swiggy.android.feature.groupcart;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.grouporder.data.config.u;
import in.swiggy.grouporder.data.config.x;
import in.swiggy.grouporder.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.groupcart.GroupCartCroutonViewModel$initGroupCartCrouton$2$1", f = "GroupCartCroutonViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GroupCartCroutonViewModel$initGroupCartCrouton$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.overlays.groupOrderCrouton.store.c f48853a;
    public final /* synthetic */ c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupCartCroutonViewModel$initGroupCartCrouton$2$1(in.swiggy.android.overlays.groupOrderCrouton.store.c cVar, c cVar2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f48853a = cVar;
        this.b = cVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GroupCartCroutonViewModel$initGroupCartCrouton$2$1(this.f48853a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupCartCroutonViewModel$initGroupCartCrouton$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        x xVar;
        String str3;
        x xVar2;
        x xVar3;
        in.swiggy.android.overlays.groupOrderCrouton.store.c cVar;
        String str4;
        x xVar4;
        String str5;
        x xVar5;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        in.swiggy.android.overlays.groupOrderCrouton.store.c cVar2 = this.f48853a;
        c cVar3 = this.b;
        if (cVar2 != null) {
            String str6 = cVar2.f61360a;
            CTA cta = cVar2.f61366h;
            Integer num = cVar2.f61364f;
            k kVar = cVar3.f48859d;
            MutableLiveData mutableLiveData = cVar3.x;
            MutableLiveData mutableLiveData2 = cVar3.w;
            m mVar = cVar3.b;
            String str7 = "";
            if (num.intValue() == 0) {
                cVar3.q = false;
                mVar.t = cVar2.f61363e;
                mVar.s = cVar2.f61362d;
                String link = cta.getLink();
                if (link == null) {
                    link = "";
                }
                mVar.p = link;
                mVar.l(str6);
                SharedPreferences.Editor editorEdit = mVar.f84530f.edit();
                editorEdit.putString("active_group_cart_id", mVar.t);
                editorEdit.putString("active_group_cart_restaurant_id", mVar.s);
                editorEdit.apply();
                mVar.f84537m.f(true);
                mutableLiveData2.setValue(Boolean.FALSE);
                mutableLiveData.setValue(null);
                MutableLiveData mutableLiveData3 = cVar3.r;
                u uVarE = mVar.e();
                if (uVarE == null || (xVar5 = uVarE.f84466g) == null || (str4 = xVar5.b) == null) {
                    str4 = "";
                }
                mutableLiveData3.setValue(str4);
                MutableLiveData mutableLiveData4 = cVar3.s;
                if (str6 == null) {
                    str6 = "";
                }
                mutableLiveData4.setValue(str6);
                MutableLiveData mutableLiveData5 = cVar3.t;
                String text = cta.getText();
                if (text == null) {
                    text = "";
                }
                mutableLiveData5.setValue(text);
                MutableLiveData mutableLiveData6 = cVar3.v;
                u uVarE2 = mVar.e();
                if (uVarE2 != null && (xVar4 = uVarE2.f84466g) != null && (str5 = xVar4.f84473a) != null) {
                    str7 = str5;
                }
                mutableLiveData6.setValue(str7);
                String str8 = cVar2.f61361c;
                cVar3.y = str8;
                if (str8 != null) {
                    cVar3.u.setValue(in.swiggy.android.commons.utils.contextservice.c.i(kVar.n(g.dimen_40dp), kVar.n(g.dimen_40dp), 224, cVar3.f48860e, null, str8, false, false));
                }
            } else if (num.intValue() != 94 || cVar3.q) {
                mutableLiveData2.setValue(Boolean.FALSE);
                mutableLiveData.setValue(null);
                mVar.m();
                mVar.f84537m.f(false);
                cVar3.b();
            } else {
                mVar.f84537m.f(true);
                mutableLiveData2.setValue(Boolean.TRUE);
                u uVarE3 = mVar.e();
                if (uVarE3 == null || (xVar3 = uVarE3.f84466g) == null || (str = xVar3.f84475d) == null) {
                    str = "";
                }
                u uVarE4 = mVar.e();
                if (uVarE4 == null || (xVar2 = uVarE4.f84466g) == null || (str2 = xVar2.f84476e) == null) {
                    str2 = "";
                }
                u uVarE5 = mVar.e();
                if (uVarE5 != null && (xVar = uVarE5.f84466g) != null && (str3 = xVar.f84477f) != null) {
                    str7 = str3;
                }
                mutableLiveData.setValue(new in.swiggy.android.overlays.groupOrderCrouton.ui.a(str2, str, str7, new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(cVar3, 25)));
            }
            in.swiggy.android.overlays.groupOrderCrouton.store.c cVar4 = cVar3.p;
            if ((cVar4 == null || cVar4.f61364f.intValue() != 0) && ((cVar = cVar3.p) == null || cVar.f61364f.intValue() != 94)) {
                cVar3.b();
            } else {
                cVar3.d();
            }
        } else {
            cVar3.b();
        }
        return Unit.f87273a;
    }
}
