package in.swiggy.android.mvvm.home.services;

import in.swiggy.android.mvvm.home.viewmodel.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57671a;
    public final /* synthetic */ o b;

    public /* synthetic */ l(o oVar, int i2) {
        this.f57671a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f57671a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                w wVarW = oVar.w();
                if (wVarW != null) {
                    wVarW.D4 = true;
                    wVarW.D5();
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.donetwork.repositories.a aVar = oVar.A0;
                if (aVar == null) {
                    Intrinsics.l("itemsRepository");
                    throw null;
                }
                aVar.f47196a.clear();
                in.swiggy.android.donetwork.repositories.b bVar = oVar.C0;
                if (bVar == null) {
                    Intrinsics.l("messageIdRepository");
                    throw null;
                }
                bVar.f47198c = null;
                bVar.f47199d.clear();
                bVar.f47197a = "";
                bVar.b = "";
                dagger.a aVar2 = oVar.X;
                if (aVar2 == null) {
                    Intrinsics.l("eventPauseResumeUseCase");
                    throw null;
                }
                ((in.swiggy.android.eventMigration.b) aVar2.get()).a(false);
                ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar.p().get())).b = null;
                in.swiggy.android.foodcartcommons.services.c.q(oVar.f57674a);
                dagger.a aVar3 = oVar.z;
                if (aVar3 == null) {
                    Intrinsics.l("contextualTriggerDataResetter");
                    throw null;
                }
                ((in.swiggy.android.discovery.contextualtrigger.triggers.a) aVar3.get()).a();
                in.swiggy.android.discovery.helpers.c.f42003d = null;
                in.swiggy.android.discovery.pageviewmodels.n.b();
                dagger.a aVar4 = oVar.C;
                if (aVar4 == null) {
                    Intrinsics.l("memoryStorage");
                    throw null;
                }
                ((in.swiggy.android.mndutils.h) aVar4.get()).a();
                in.swiggy.android.widget.compact.item.compose.factory.j.f69686d = null;
                dagger.a aVar5 = oVar.A;
                if (aVar5 != null) {
                    ((in.swiggy.android.mndutils.locationintelligence.a) aVar5.get()).f57182c = true;
                    return Unit.f87273a;
                }
                Intrinsics.l("locationIntelligenceUseCase");
                throw null;
            case 2:
                dagger.a aVar6 = oVar.X;
                if (aVar6 == null) {
                    Intrinsics.l("eventPauseResumeUseCase");
                    throw null;
                }
                ((in.swiggy.android.eventMigration.b) aVar6.get()).a(false);
                ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar.p().get())).b = null;
                in.swiggy.android.discovery.pageviewmodels.n.b();
                in.swiggy.android.discovery.helpers.c.f42003d = null;
                in.swiggy.android.widget.compact.item.compose.factory.j.f69686d = null;
                in.swiggy.android.foodcartcommons.services.c.q(oVar.f57674a);
                dagger.a aVar7 = oVar.z;
                if (aVar7 == null) {
                    Intrinsics.l("contextualTriggerDataResetter");
                    throw null;
                }
                ((in.swiggy.android.discovery.contextualtrigger.triggers.a) aVar7.get()).a();
                dagger.a aVar8 = oVar.C;
                if (aVar8 == null) {
                    Intrinsics.l("memoryStorage");
                    throw null;
                }
                ((in.swiggy.android.mndutils.h) aVar8.get()).a();
                dagger.a aVar9 = oVar.A;
                if (aVar9 != null) {
                    ((in.swiggy.android.mndutils.locationintelligence.a) aVar9.get()).f57182c = true;
                    return Unit.f87273a;
                }
                Intrinsics.l("locationIntelligenceUseCase");
                throw null;
            default:
                in.swiggy.android.donetwork.repositories.a aVar10 = oVar.A0;
                if (aVar10 == null) {
                    Intrinsics.l("itemsRepository");
                    throw null;
                }
                aVar10.f47196a.clear();
                in.swiggy.android.donetwork.repositories.b bVar2 = oVar.C0;
                if (bVar2 == null) {
                    Intrinsics.l("messageIdRepository");
                    throw null;
                }
                bVar2.f47198c = null;
                bVar2.f47199d.clear();
                bVar2.f47197a = "";
                bVar2.b = "";
                dagger.a aVar11 = oVar.X;
                if (aVar11 == null) {
                    Intrinsics.l("eventPauseResumeUseCase");
                    throw null;
                }
                ((in.swiggy.android.eventMigration.b) aVar11.get()).a(false);
                ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) oVar.p().get())).b = null;
                in.swiggy.android.foodcartcommons.services.c.q(oVar.f57674a);
                dagger.a aVar12 = oVar.z;
                if (aVar12 == null) {
                    Intrinsics.l("contextualTriggerDataResetter");
                    throw null;
                }
                ((in.swiggy.android.discovery.contextualtrigger.triggers.a) aVar12.get()).a();
                in.swiggy.android.discovery.pageviewmodels.n.b();
                in.swiggy.android.discovery.helpers.c.f42003d = null;
                in.swiggy.android.widget.compact.item.compose.factory.j.f69686d = null;
                dagger.a aVar13 = oVar.C;
                if (aVar13 == null) {
                    Intrinsics.l("memoryStorage");
                    throw null;
                }
                ((in.swiggy.android.mndutils.h) aVar13.get()).a();
                dagger.a aVar14 = oVar.A;
                if (aVar14 != null) {
                    ((in.swiggy.android.mndutils.locationintelligence.a) aVar14.get()).f57182c = true;
                    return Unit.f87273a;
                }
                Intrinsics.l("locationIntelligenceUseCase");
                throw null;
        }
    }
}
