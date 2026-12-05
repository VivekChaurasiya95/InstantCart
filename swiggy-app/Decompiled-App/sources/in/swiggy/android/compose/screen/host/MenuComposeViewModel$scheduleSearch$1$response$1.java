package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.search.PostableSearchRequest;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$scheduleSearch$1$response$1", f = "MenuComposeViewModel.kt", l = {2739}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$scheduleSearch$1$response$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34397a;
    public final /* synthetic */ pb b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f34398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuSearchInputSource f34399d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$scheduleSearch$1$response$1(pb pbVar, String str, MenuSearchInputSource menuSearchInputSource, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pbVar;
        this.f34398c = str;
        this.f34399d = menuSearchInputSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeViewModel$scheduleSearch$1$response$1(this.b, this.f34398c, this.f34399d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeViewModel$scheduleSearch$1$response$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00bf  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MenuDietaryFilterPreference menuDietaryFilterPreference;
        String str;
        FlowContext flowContext;
        pb pbVar = this.b;
        oc ocVar = pbVar.z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34397a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        in.swiggy.android.dagger.f9 f9Var = pbVar.q;
        String str2 = pbVar.b.f35390c;
        String str3 = pbVar.q3;
        xb xbVar = pbVar.c1;
        if (xbVar != null) {
            Set set = pbVar.p0;
            if (set == null) {
                set = EmptySet.f87282a;
            }
            menuDietaryFilterPreference = w9.j(xbVar, set).f34649a;
        } else {
            menuDietaryFilterPreference = null;
        }
        boolean z = menuDietaryFilterPreference == MenuDietaryFilterPreference.VEG;
        String strG = ocVar.g();
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar = ocVar.f35337c.f84375d;
        Double latitude = eVar != null ? eVar.getLatitude() : null;
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar2 = ocVar.f35337c.f84375d;
        Double longitude = eVar2 != null ? eVar2.getLongitude() : null;
        this.f34397a = 1;
        in.swiggy.koordinates.core.e eVar3 = f9Var.f39616c;
        MenuRoute menuRoute = f9Var.b;
        in.swiggy.android.tejas.feature.menu.usecase.impl.b bVar = f9Var.f39615a;
        int i3 = in.swiggy.android.dagger.e9.f39567a[this.f34399d.ordinal()];
        if (i3 == 1) {
            str = "menu_typed";
        } else {
            if (i3 != 2) {
                androidx.work.impl.model.p.j();
                return null;
            }
            str = "menu_voice_search";
        }
        String str4 = str;
        String str5 = menuRoute.f34506l;
        boolean z2 = menuRoute.f34499e;
        Boolean boolValueOf = Boolean.valueOf(z);
        String str6 = menuRoute.y;
        if (str6 == null) {
            flowContext = null;
        } else {
            String str7 = !StringsKt.T(str6) ? str6 : null;
            if (str7 == null) {
                flowContext = null;
            } else {
                Long l2 = menuRoute.C;
                long jLongValue = l2 != null ? l2.longValue() : 0L;
                Long l3 = menuRoute.D;
                flowContext = new FlowContext(str7, jLongValue, l3 != null ? l3.longValue() : 0L, menuRoute.E);
            }
        }
        Object objA = bVar.a(new PostableSearchRequest(this.f34398c, "", str4, str5, str2, z2, str3, boolValueOf, flowContext), latitude != null ? latitude.doubleValue() : eVar3.f85061a, longitude != null ? longitude.doubleValue() : eVar3.b, strG, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
