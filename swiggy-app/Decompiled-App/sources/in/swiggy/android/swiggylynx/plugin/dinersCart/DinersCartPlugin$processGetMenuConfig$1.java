package in.swiggy.android.swiggylynx.plugin.dinersCart;

import com.google.mlkit.common.MlKitException;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.MenuConfigPayLoad;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.dinersCart.DinersCartPlugin$processGetMenuConfig$1", f = "DinersCartPlugin.kt", l = {249}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DinersCartPlugin$processGetMenuConfig$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65244a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f65246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MenuConfigPayLoad f65247e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DinersCartPlugin$processGetMenuConfig$1(d dVar, SwiggyLynxWebView swiggyLynxWebView, String str, MenuConfigPayLoad menuConfigPayLoad, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f65245c = swiggyLynxWebView;
        this.f65246d = str;
        this.f65247e = menuConfigPayLoad;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DinersCartPlugin$processGetMenuConfig$1(this.b, this.f65245c, this.f65246d, this.f65247e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DinersCartPlugin$processGetMenuConfig$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65244a;
        SwiggyLynxWebView swiggyLynxWebView = this.f65245c;
        try {
            if (i2 == 0) {
                l.b(obj);
                i iVar = this.b.f65259f;
                this.f65244a = 1;
                obj = iVar.a();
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
            RestaurantMenuConfig restaurantMenuConfig = (RestaurantMenuConfig) obj;
            if (restaurantMenuConfig != null) {
                com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, this.f65246d, null, new MenuConfigPayLoad(restaurantMenuConfig.f65271a.toString(), restaurantMenuConfig.b.toString(), restaurantMenuConfig.f65273d.toString(), restaurantMenuConfig.f65274e, restaurantMenuConfig.f65275f), MenuConfigPayLoad.INSTANCE.serializer(), 6);
                return Unit.f87273a;
            }
            String str = this.f65246d;
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, "EMPTY_CART", aVar, aVar.serializer());
            return Unit.f87273a;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "Unknown storage fetch error";
            }
            String str2 = message;
            c cVar = d.Companion;
            this.b.E(this.f65246d, swiggyLynxWebView, this.f65247e, "get_digital_menu_config", "LOCAL_STORAGE_FETCH_FAILED", str2);
        }
    }
}
