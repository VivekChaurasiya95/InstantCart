package in.swiggy.android.discovery.pageviewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.mndutils.navigation.j3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$observeFullScreenAnimationTriggers$1", f = "DiscoveryViewModel.kt", l = {2269}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryViewModel$observeFullScreenAnimationTriggers$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42106a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$observeFullScreenAnimationTriggers$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.DiscoveryViewModel$observeFullScreenAnimationTriggers$1$1", f = "DiscoveryViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Unit, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f42107a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(k kVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f42107a = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f42107a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Unit) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            k kVar = this.f42107a;
            in.swiggy.android.mndutils.model.e eVar = (in.swiggy.android.mndutils.model.e) kVar.o2.getF87262a();
            if (eVar != null) {
                Long l2 = eVar.f57195a;
                String str = eVar.f57196c;
                if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.k(((in.swiggy.android.commons.utils.contextservice.b) kVar.l4()).s(), str)) {
                    in.swiggy.android.mndutils.d dVar = kVar.y2;
                    if (dVar == null) {
                        Intrinsics.l("fullHomeScreenAnimationUtils");
                        throw null;
                    }
                    SharedPreferences sharedPreferences = dVar.f57093a;
                    Long l3 = eVar.b;
                    long jLongValue = l2 != null ? l2.longValue() : 1584873000000L;
                    long jLongValue2 = l3 != 0 ? l3.longValue() : 1584878400000L;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jLongValue <= jCurrentTimeMillis && jCurrentTimeMillis <= jLongValue2 && str != null && !StringsKt.T(str)) {
                        Object obj2 = l2;
                        if (l2 == null) {
                            obj2 = "";
                        }
                        if (l3 == 0) {
                            l3 = "";
                        }
                        String str2 = obj2 + "_" + l3 + "_" + str;
                        String string = sharedPreferences.getString("im_full_screen_animation_config_signature", "");
                        if (!(string != null ? string : "").equals(str2)) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putString("im_full_screen_animation_config_signature", str2).putInt("im_full_screen_animation_shown_count", 0);
                            editorEdit.apply();
                        }
                        Integer num = eVar.f57197d;
                        int iIntValue = num != null ? num.intValue() : 0;
                        if ((iIntValue <= 0 || sharedPreferences.getInt("im_full_screen_animation_shown_count", 0) < iIntValue) && !dVar.f57094c) {
                            in.swiggy.android.mndutils.d dVar2 = kVar.y2;
                            if (dVar2 == null) {
                                Intrinsics.l("fullHomeScreenAnimationUtils");
                                throw null;
                            }
                            dVar2.f57094c = true;
                            if (dVar2 == null) {
                                Intrinsics.l("fullHomeScreenAnimationUtils");
                                throw null;
                            }
                            SharedPreferences sharedPreferences2 = dVar2.f57093a;
                            int i2 = sharedPreferences2.getInt("im_full_screen_animation_shown_count", 0);
                            SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                            editorEdit2.putInt("im_full_screen_animation_shown_count", i2 + 1);
                            editorEdit2.apply();
                            kVar.y3.setValue(new in.swiggy.android.commons.utils.l(new j3(eVar, kVar.f42242d.c())));
                        }
                    }
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryViewModel$observeFullScreenAnimationTriggers$1(k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryViewModel$observeFullScreenAnimationTriggers$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryViewModel$observeFullScreenAnimationTriggers$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42106a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            k kVar = this.b;
            kotlinx.coroutines.flow.j0 j0Var = kVar.f4;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(kVar, null);
            this.f42106a = 1;
            if (kotlinx.coroutines.flow.i.h(j0Var, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
