package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.android.commonsFeature.notification.ScreenStatus;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class u implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57858a;
    public final /* synthetic */ w b;

    public /* synthetic */ u(w wVar, int i2) {
        this.f57858a = i2;
        this.b = wVar;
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
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        Object objD;
        String str;
        int i2 = this.f57858a;
        w wVar = this.b;
        switch (i2) {
            case 0:
                String str2 = (String) obj;
                dagger.a aVar = wVar.O2;
                if (aVar == null) {
                    Intrinsics.l("screenVisibilityHelper");
                    throw null;
                }
                if (((in.swiggy.android.commonsFeature.notification.c) aVar.get()).f32077a == ScreenStatus.ACTIVE || (str = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) wVar.d5().get())).b) == null || !(StringsKt.K(str, "swiggy://stores/instamart", true) || com.bumptech.glide.e.E(str) || wVar.N5())) {
                    objD = Unit.f87273a;
                } else {
                    ((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).a(((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).f(9999, in.swiggy.android.analytics.gtm.b.b, "impression-order-status-pn-force-refresh", str2, "-"));
                    objD = kotlinx.coroutines.n.D(in.swiggy.android.commons.utils.f.b().R0(), new HomeActivityViewModel$handleOrderStatusPnForceRefreshOnHome$2(wVar, null), dVar);
                    if (objD != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        objD = Unit.f87273a;
                    }
                }
                return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
            default:
                if (((Number) obj).intValue() == 1 && ((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).T()) {
                    in.swiggy.android.payment.services.eligibility.f fVar = (in.swiggy.android.payment.services.eligibility.f) wVar.J4().get();
                    fVar.getClass();
                    in.swiggy.android.payment.utility.eligibility.b bVar = in.swiggy.android.payment.utility.eligibility.b.f61776g;
                    if (bVar.equals(bVar)) {
                        fVar.f61768a.a(true);
                    } else {
                        if (!bVar.equals(in.swiggy.android.payment.utility.eligibility.c.f61777g)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        fVar.f61769c.a(true);
                    }
                }
                return Unit.f87273a;
        }
    }
}
