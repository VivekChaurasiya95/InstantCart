package in.swiggy.dls.do_component_kit.offerwidget.v3;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83181a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.do_component_kit.offerwidget.model.j f83182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.do_component_kit.offerwidget.model.g f83183d;

    public /* synthetic */ h(boolean z, in.swiggy.dls.do_component_kit.offerwidget.model.j jVar, in.swiggy.dls.do_component_kit.offerwidget.model.g gVar, int i2) {
        this.f83181a = i2;
        this.b = z;
        this.f83182c = jVar;
        this.f83183d = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f83181a;
        in.swiggy.dls.do_component_kit.offerwidget.model.g gVar = this.f83183d;
        in.swiggy.dls.do_component_kit.offerwidget.model.j jVar = this.f83182c;
        boolean z = this.b;
        Context context = (Context) obj;
        switch (i2) {
            case 0:
                context.getClass();
                return new AddonOfferItemV3(context, z, new in.swiggy.dls.do_component_kit.offerwidget.v1.a(jVar, gVar, 8));
            default:
                context.getClass();
                return new AddonOfferItemV3(context, z, new in.swiggy.dls.do_component_kit.offerwidget.v1.a(jVar, gVar, 9));
        }
    }
}
