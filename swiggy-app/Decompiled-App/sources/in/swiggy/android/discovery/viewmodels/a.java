package in.swiggy.android.discovery.viewmodels;

import androidx.databinding.ObservableField;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43243a;
    public final /* synthetic */ e b;

    public /* synthetic */ a(e eVar, int i2) {
        this.f43243a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f43243a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                eVar.p2();
                if (zBooleanValue) {
                    eVar.q2();
                }
                break;
            case 1:
                in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) obj;
                nVar.getClass();
                eVar.D = null;
                in.swiggy.android.facets.a aVar = eVar.d2;
                if (aVar != null) {
                    in.swiggy.android.facets.a.Y(aVar, eVar.c0, nVar.e(), eVar.p0, false, 16);
                }
                break;
            default:
                ((in.swiggy.android.tejas.feature.home.model.pageconfig.m) obj).getClass();
                WidgetVariant widgetVariant = eVar.n2;
                WidgetVariant widgetVariant2 = WidgetVariant.EVENTS;
                ObservableField observableField = eVar.N2;
                if (widgetVariant == widgetVariant2) {
                    observableField.f(Integer.valueOf(in.swiggy.android.commonsui.ui.f.transparent));
                } else {
                    observableField.f(Integer.valueOf(in.swiggy.android.commonsui.ui.f.white));
                }
                break;
        }
        return Unit.f87273a;
    }
}
