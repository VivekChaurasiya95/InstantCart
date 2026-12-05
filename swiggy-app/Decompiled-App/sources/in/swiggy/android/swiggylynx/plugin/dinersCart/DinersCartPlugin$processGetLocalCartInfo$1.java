package in.swiggy.android.swiggylynx.plugin.dinersCart;

import com.google.mlkit.common.MlKitException;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DealCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DinersCartStorageData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.dinersCart.DinersCartPlugin$processGetLocalCartInfo$1", f = "DinersCartPlugin.kt", l = {194}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DinersCartPlugin$processGetLocalCartInfo$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65238a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f65239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f65241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Boolean f65242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ DinersCartPayLoad f65243g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DinersCartPlugin$processGetLocalCartInfo$1(d dVar, String str, SwiggyLynxWebView swiggyLynxWebView, String str2, Boolean bool, DinersCartPayLoad dinersCartPayLoad, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f65239c = str;
        this.f65240d = swiggyLynxWebView;
        this.f65241e = str2;
        this.f65242f = bool;
        this.f65243g = dinersCartPayLoad;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DinersCartPlugin$processGetLocalCartInfo$1(this.b, this.f65239c, this.f65240d, this.f65241e, this.f65242f, this.f65243g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DinersCartPlugin$processGetLocalCartInfo$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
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
        int i2 = this.f65238a;
        SwiggyLynxWebView swiggyLynxWebView = this.f65240d;
        String str = this.f65239c;
        d dVar = this.b;
        try {
            if (i2 == 0) {
                l.b(obj);
                g gVar = dVar.f65256c;
                this.f65238a = 1;
                obj = ((in.swiggy.android.docart.persistance.a) gVar).b(str);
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
            DinersCartStorageData dinersCartStorageDataQ = (DinersCartStorageData) obj;
            if (dinersCartStorageDataQ == null) {
                dinersCartStorageDataQ = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.q(dVar.f65260g, str);
            }
            if (dinersCartStorageDataQ == null) {
                String str2 = this.f65241e;
                com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.b(str2, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, "EMPTY_CART", aVar, aVar.serializer());
                return Unit.f87273a;
            }
            c cVar = d.Companion;
            dVar.getClass();
            if (Intrinsics.e(str, "TABLE_RESERVATION_CART")) {
                DealCartData dealCartData = dinersCartStorageDataQ instanceof DealCartData ? (DealCartData) dinersCartStorageDataQ : null;
                if (dealCartData != null) {
                    in.swiggy.android.notificationkit.processors.b.E(dVar.f65257d, "diners_cart_plugin_get_local_cart", dealCartData);
                }
            }
            DinersCartPayLoad dinersCartPayLoadA = dVar.f65258e.a(str, dinersCartStorageDataQ, this.f65242f);
            if (dinersCartPayLoadA != null) {
                com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, this.f65241e, null, dinersCartPayLoadA, DinersCartPayLoad.INSTANCE.serializer(), 6);
                return Unit.f87273a;
            }
            try {
                this.b.E(this.f65241e, swiggyLynxWebView, this.f65243g, "dineout_get_local_cart", "TRANSFORMATION_FAILED", "Failed to transform cart data to payload");
                return Unit.f87273a;
            } catch (Exception e2) {
                e = e2;
                swiggyLynxWebView = swiggyLynxWebView;
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown storage fetch error";
                }
                String str3 = message;
                c cVar2 = d.Companion;
                this.b.E(this.f65241e, swiggyLynxWebView, this.f65243g, "dineout_get_local_cart", "LOCAL_STORAGE_FETCH_FAILED", str3);
                return Unit.f87273a;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
