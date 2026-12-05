package in.swiggy.android.docombinedinventory.viewmodels.combinedinventory;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.common_component_kit.model.DealNoteType;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends a implements in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.f f45795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f45796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f45798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f45799h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f45800i;

    public i(in.swiggy.dls.common_component_kit.model.f fVar, AnalyticsData analyticsData, String str) {
        super(analyticsData);
        this.f45795d = fVar;
        this.f45796e = analyticsData;
        this.f45797f = str;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82595l.add(this);
        this.f45798g = new ObservableBoolean(false);
        this.f45799h = new ObservableField();
        this.f45800i = new ObservableBoolean(fVar.f79640g);
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d
    public final void J() {
        ObservableBoolean observableBoolean = this.f45798g;
        observableBoolean.f(false);
        observableBoolean.b();
        boolean z = this.f45795d.f79640g || observableBoolean.b;
        ObservableBoolean observableBoolean2 = this.f45800i;
        observableBoolean2.f(z);
        observableBoolean2.b();
    }

    public final void M0(String str) {
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, this.f45797f)));
        strC.getClass();
        AnalyticsData analyticsData = this.f45796e;
        a.K0(this, strC, 0, str, analyticsData != null ? analyticsData.getValue() : null, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d
    public final void P(in.swiggy.dls.common_component_kit.model.e eVar, Integer num) {
        eVar.getClass();
        DealNoteType dealNoteType = this.f45795d.f79636c;
        DealNoteType dealNoteType2 = DealNoteType.TNC;
        final int i2 = 0;
        final int i3 = 1;
        ObservableField observableField = this.f45799h;
        if (dealNoteType == dealNoteType2) {
            observableField.f(in.swiggy.dls.common_component_kit.model.f.a(eVar.f79633l, new Function1(this) { // from class: in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.h
                public final /* synthetic */ i b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = i2;
                    i iVar = this.b;
                    ((Boolean) obj).getClass();
                    switch (i4) {
                        case 0:
                            iVar.M0("tnc-click");
                            break;
                        default:
                            iVar.M0("tor-click");
                            break;
                    }
                    return Unit.f87273a;
                }
            }));
        } else {
            observableField.f(in.swiggy.dls.common_component_kit.model.f.a(eVar.f79632k, new Function1(this) { // from class: in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.h
                public final /* synthetic */ i b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = i3;
                    i iVar = this.b;
                    ((Boolean) obj).getClass();
                    switch (i4) {
                        case 0:
                            iVar.M0("tnc-click");
                            break;
                        default:
                            iVar.M0("tor-click");
                            break;
                    }
                    return Unit.f87273a;
                }
            }));
        }
        observableField.b();
        in.swiggy.dls.common_component_kit.model.f fVar = (in.swiggy.dls.common_component_kit.model.f) observableField.b;
        String str = fVar != null ? fVar.f79635a : null;
        i2 = (str == null || str.length() == 0) ? 1 : 0;
        ObservableBoolean observableBoolean = this.f45798g;
        observableBoolean.f(i2 ^ 1);
        observableBoolean.b();
        boolean z = observableBoolean.b;
        ObservableBoolean observableBoolean2 = this.f45800i;
        observableBoolean2.f(z);
        observableBoolean2.b();
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d
    public final void e0(List list) {
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82595l.remove(this);
    }
}
