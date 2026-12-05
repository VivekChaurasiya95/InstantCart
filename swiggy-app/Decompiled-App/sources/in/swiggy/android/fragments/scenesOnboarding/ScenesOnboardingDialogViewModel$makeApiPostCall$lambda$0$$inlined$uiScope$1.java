package in.swiggy.android.fragments.scenesOnboarding;

import android.content.SharedPreferences;
import com.facebook.appevents.internal.e;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.h;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogViewModel$makeApiPostCall$lambda$0$$inlined$uiScope$1", f = "ScenesOnboardingDialogViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ScenesOnboardingDialogViewModel$makeApiPostCall$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f51521a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f51522c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScenesOnboardingDialogViewModel$makeApiPostCall$lambda$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, f fVar, d dVar2) {
        super(2, dVar);
        this.b = fVar;
        this.f51522c = dVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ScenesOnboardingDialogViewModel$makeApiPostCall$lambda$0$$inlined$uiScope$1 scenesOnboardingDialogViewModel$makeApiPostCall$lambda$0$$inlined$uiScope$1 = new ScenesOnboardingDialogViewModel$makeApiPostCall$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f51522c);
        scenesOnboardingDialogViewModel$makeApiPostCall$lambda$0$$inlined$uiScope$1.f51521a = obj;
        return scenesOnboardingDialogViewModel$makeApiPostCall$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScenesOnboardingDialogViewModel$makeApiPostCall$lambda$0$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        boolean z = this.b instanceof h;
        d dVar = this.f51522c;
        if (z) {
            try {
                dagger.a aVar = dVar.f51533l;
                if (aVar == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                HashMap map = (HashMap) in.swiggy.android.tejas.commons.utils.a.a().b(((SharedPreferences) aVar.get()).getString("LAST_SAVED_USER_ID", ""), new ScenesOnboardingDialogViewModel$makeApiPostCall$1$1$type$1().getType());
                if (map == null) {
                    map = new HashMap();
                }
                in.swiggy.android.repositories.interfaces.a aVar2 = dVar.n;
                if (aVar2 == null) {
                    Intrinsics.l(LogSubCategory.Action.USER);
                    throw null;
                }
                map.put(((in.swiggy.android.repositories.saveablecontexts.f) aVar2).t(), new Long(System.currentTimeMillis()));
                String strC = in.swiggy.android.tejas.commons.utils.a.a().c(map);
                dagger.a aVar3 = dVar.f51533l;
                if (aVar3 == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                Object obj2 = aVar3.get();
                obj2.getClass();
                e.P((SharedPreferences) obj2, "LAST_SAVED_USER_ID", strC);
            } catch (Exception e2) {
                w.l("SCENES_ONBOARDING", e2);
            }
        } else {
            dVar.G = false;
            dVar.p.setValue(Boolean.TRUE);
        }
        dVar.p.setValue(Boolean.TRUE);
        dVar.G = false;
        return Unit.f87273a;
    }
}
