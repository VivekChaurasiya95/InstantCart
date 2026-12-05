package in.swiggy.android.dodigitalmenu.viewmodel;

import android.os.Build;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.ondevicellm.food.DietaryPreference;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$runOnDeviceCuration$1$picks$1", f = "DoDigitalMenuViewModel.kt", l = {2158, 2159}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/ondevicellm/food/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuViewModel$runOnDeviceCuration$1$picks$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.ondevicellm.food.a>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46363a;
    public final /* synthetic */ e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DietaryPreference f46364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f46365d;

    /* JADX INFO: renamed from: in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$runOnDeviceCuration$1$picks$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$runOnDeviceCuration$1$picks$1$1", f = "DoDigitalMenuViewModel.kt", l = {2160}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/ondevicellm/food/a;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.ondevicellm.food.a>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46366a;
        public final /* synthetic */ e0 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ DietaryPreference f46367c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Map f46368d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e0 e0Var, DietaryPreference dietaryPreference, Map map, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = e0Var;
            this.f46367c = dietaryPreference;
            this.f46368d = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f46367c, this.f46368d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f46366a;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.l.b(obj);
                    return obj;
                }
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            e0 e0Var = this.b;
            in.swiggy.android.dodigitalmenu.curation.f fVar = e0Var.D;
            if (fVar == null) {
                Intrinsics.l("curationUseCase");
                throw null;
            }
            IFeatureFlags iFeatureFlags = e0Var.z;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            String value = iFeatureFlags.getValue("wp_dm_llm_curation_config");
            if (value == null) {
                value = "{\"enabled\":false,\"header_asset\":\"\",\"ai_disclaimer\":\"✨ Recommendations powered by Gemini\",\"ai_info_message\":\"On supported Android devices, Gemini Nano ranks these menu picks on your device. Your menu and taste profile are not sent to a cloud AI model. AI can occasionally miss the mark.\",\"max_suggestions\":8}";
            }
            in.swiggy.android.dodigitalmenu.curation.h.Companion.getClass();
            int i3 = in.swiggy.android.dodigitalmenu.curation.g.a(value).f45882e;
            this.f46366a = 1;
            in.swiggy.android.dodigitalmenu.curation.i iVar = in.swiggy.android.dodigitalmenu.curation.j.Companion;
            IFeatureFlags iFeatureFlags2 = fVar.f45878c;
            iVar.getClass();
            Serializable serializableA = (in.swiggy.android.dodigitalmenu.curation.i.a(iFeatureFlags2) && Build.VERSION.SDK_INT >= 26) ? fVar.a(this.f46367c, this.f46368d, i3, this) : EmptyList.f87280a;
            return serializableA == coroutineSingletons ? coroutineSingletons : serializableA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$runOnDeviceCuration$1$picks$1(e0 e0Var, DietaryPreference dietaryPreference, Map map, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = e0Var;
        this.f46364c = dietaryPreference;
        this.f46365d = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DoDigitalMenuViewModel$runOnDeviceCuration$1$picks$1(this.b, this.f46364c, this.f46365d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuViewModel$runOnDeviceCuration$1$picks$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46363a;
        e0 e0Var = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f46363a = 1;
            obj = e0.T3(e0Var, this);
            if (obj != coroutineSingletons) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        if (!((Boolean) obj).booleanValue()) {
            return null;
        }
        kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
        kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(e0Var, this.f46364c, this.f46365d, null);
        this.f46363a = 2;
        Object objD = kotlinx.coroutines.n.D(dVar, anonymousClass1, this);
        return objD == coroutineSingletons ? coroutineSingletons : objD;
    }
}
