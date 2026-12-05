package in.swiggy.android.dovoucher.viewmodels;

import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47539a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DealInformation f47540c;

    public /* synthetic */ i(j jVar, DealInformation dealInformation, int i2) {
        this.f47539a = i2;
        this.b = jVar;
        this.f47540c = dealInformation;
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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CTA buttonCTA;
        CTA buttonCTA2;
        CTA buttonCTA3;
        int i2 = this.f47539a;
        analytics = null;
        AnalyticsData analytics = null;
        DealInformation dealInformation = this.f47540c;
        j jVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.repositories.interfaces.a aVar = jVar.s;
                if (aVar == null) {
                    Intrinsics.l(LogSubCategory.Action.USER);
                    throw null;
                }
                if (((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()) {
                    kotlinx.coroutines.n.w(jVar.f47515f, null, null, new BaseVoucherCardViewModel$handleIncrementClick$1(jVar, dealInformation, (dealInformation == null || (buttonCTA2 = dealInformation.getButtonCTA()) == null) ? null : buttonCTA2.getLink(), null), 3);
                    jVar.P0((dealInformation == null || (buttonCTA = dealInformation.getButtonCTA()) == null) ? null : buttonCTA.getAnalytics());
                    in.swiggy.android.analytics.impl.a aVar2 = jVar.n;
                    if (aVar2 == null) {
                        Intrinsics.l("swiggyEventLogger");
                        throw null;
                    }
                    SkuInfoData info = jVar.f47511a.getInfo();
                    String voucherId = info != null ? info.getVoucherId() : null;
                    if (voucherId == null) {
                        voucherId = "";
                    }
                    aVar2.f(voucherId);
                } else {
                    jVar.T0();
                }
                return Unit.f87273a;
            default:
                kotlinx.coroutines.n.w(jVar.f47515f, null, null, new BaseVoucherCardViewModel$handleDecrementClick$1(jVar, dealInformation, null), 3);
                if (dealInformation != null && (buttonCTA3 = dealInformation.getButtonCTA()) != null) {
                    analytics = buttonCTA3.getAnalytics();
                }
                jVar.P0(analytics);
                return Unit.f87273a;
        }
    }
}
