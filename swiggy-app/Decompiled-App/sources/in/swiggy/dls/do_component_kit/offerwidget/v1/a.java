package in.swiggy.dls.do_component_kit.offerwidget.v1;

import android.content.Context;
import in.swiggy.dls.do_component_kit.offerwidget.model.g;
import in.swiggy.dls.do_component_kit.offerwidget.model.j;
import in.swiggy.dls.do_component_kit.offerwidget.v2.AddonOfferItemV2;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferPanelV2;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83067a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f83068c;

    public /* synthetic */ a(j jVar, g gVar, int i2) {
        this.f83067a = i2;
        this.b = jVar;
        this.f83068c = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f83067a;
        g gVar = this.f83068c;
        j jVar = this.b;
        switch (i2) {
            case 0:
                Context context = (Context) obj;
                int i3 = OfferPanelV1.n;
                context.getClass();
                return new AddonOfferItemV1(context, new a(jVar, gVar, 2));
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                int i4 = OfferPanelV1.n;
                in.swiggy.dls.do_component_kit.offerwidget.model.d dVar = (in.swiggy.dls.do_component_kit.offerwidget.model.d) CollectionsKt.W(iIntValue, jVar.f83011e);
                if (dVar == null) {
                    return Unit.f87273a;
                }
                jVar.f83017k.invoke(gVar.f82984a, dVar.f82961a);
                return Unit.f87273a;
            case 2:
                String str = (String) obj;
                int i5 = OfferPanelV1.n;
                str.getClass();
                jVar.f83018l.invoke(gVar.f82984a, str);
                return Unit.f87273a;
            case 3:
                String str2 = (String) obj;
                int i6 = OfferPanelV2.q;
                str2.getClass();
                jVar.f83018l.invoke(gVar.f82984a, str2);
                return Unit.f87273a;
            case 4:
                Context context2 = (Context) obj;
                int i7 = OfferPanelV2.q;
                context2.getClass();
                return new AddonOfferItemV2(context2, new a(jVar, gVar, 3));
            case 5:
                int iIntValue2 = ((Integer) obj).intValue();
                int i8 = OfferPanelV2.q;
                in.swiggy.dls.do_component_kit.offerwidget.model.d dVar2 = (in.swiggy.dls.do_component_kit.offerwidget.model.d) CollectionsKt.W(iIntValue2, jVar.f83011e);
                if (dVar2 == null) {
                    return Unit.f87273a;
                }
                jVar.f83017k.invoke(gVar.f82984a, dVar2.f82961a);
                return Unit.f87273a;
            case 6:
                in.swiggy.dls.do_component_kit.offerwidget.model.d dVar3 = (in.swiggy.dls.do_component_kit.offerwidget.model.d) CollectionsKt.W(((Integer) obj).intValue(), jVar.f83011e);
                if (dVar3 == null) {
                    return Unit.f87273a;
                }
                jVar.f83017k.invoke(gVar.f82984a, dVar3.f82961a);
                return Unit.f87273a;
            case 7:
                in.swiggy.dls.do_component_kit.offerwidget.model.d dVar4 = (in.swiggy.dls.do_component_kit.offerwidget.model.d) CollectionsKt.W(((Integer) obj).intValue(), jVar.f83011e);
                if (dVar4 == null) {
                    return Unit.f87273a;
                }
                jVar.f83017k.invoke(gVar.f82984a, dVar4.f82961a);
                return Unit.f87273a;
            case 8:
                String str3 = (String) obj;
                str3.getClass();
                jVar.f83018l.invoke(gVar.f82984a, str3);
                return Unit.f87273a;
            default:
                String str4 = (String) obj;
                str4.getClass();
                jVar.f83018l.invoke(gVar.f82984a, str4);
                return Unit.f87273a;
        }
    }
}
