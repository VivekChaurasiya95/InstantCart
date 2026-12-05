package in.swiggy.android.instamart_widgets.crossitems;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.rv.d;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dash.timeline.list.viewModel.l;
import in.swiggy.android.imCart.listeners.j;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_widgets.f;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.multisizemxn.item.n;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54508a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f54508a = i2;
        this.b = bVar;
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
        float left;
        ContainerStyle containerStyle;
        ContainerStyle containerStyle2;
        String clickObjectName;
        int i2 = this.f54508a;
        containerPadding = null;
        Padding containerPadding = null;
        b bVar = this.b;
        switch (i2) {
            case 0:
                y yVar = bVar.f54516k;
                if (yVar == null) {
                    Intrinsics.l("imCart");
                    throw null;
                }
                k kVar = bVar.o;
                if (kVar == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                SharedPreferences sharedPreferences = bVar.t;
                if (sharedPreferences != null) {
                    return new j(yVar, kVar, sharedPreferences);
                }
                Intrinsics.l("lynxSharedPreferences");
                throw null;
            case 1:
                HashMap map = new HashMap();
                in.swiggy.android.gridsectionfactory.view.a aVar = bVar.f54517l;
                if (aVar == null) {
                    Intrinsics.l("gridWidgetViewMappingRegistry");
                    throw null;
                }
                map.putAll(aVar.f51724a);
                map.put(b.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, f.layout_cross_sell_item));
                return map;
            case 2:
                HashMap map2 = bVar.f54515j;
                return Boolean.valueOf((map2 != null ? (WidgetVariant) map2.get(q.a(b.class)) : null) == WidgetVariant.VARIANT_PDP);
            case 3:
                in.swiggy.android.commonsui.utils.dls.j jVar = bVar.q;
                if (jVar != null) {
                    return in.swiggy.android.commonsui.utils.dls.j.a(jVar, BusinessLine.Instamart, Integer.valueOf(bVar.S3().n(g.dimen_40dp)), Integer.valueOf(bVar.S3().n(g.dimen_40dp)), false, false, 992);
                }
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            case 4:
                float right = 12.0f;
                float itemSpacing = 16.0f;
                if (bVar.V3()) {
                    GridLayout layout = bVar.f54509d.getData().getLayout();
                    Padding containerPadding2 = (layout == null || (containerStyle2 = layout.getContainerStyle()) == null) ? null : containerStyle2.getContainerPadding();
                    left = containerPadding2 != null ? containerPadding2.getLeft() : 0.0f;
                } else {
                    left = bVar.U3() ? 16.0f : 12.0f;
                }
                if (bVar.V3()) {
                    GridLayout layout2 = bVar.f54509d.getData().getLayout();
                    if (layout2 != null && (containerStyle = layout2.getContainerStyle()) != null) {
                        containerPadding = containerStyle.getContainerPadding();
                    }
                    right = containerPadding != null ? containerPadding.getRight() : 0.0f;
                } else if (bVar.U3()) {
                    right = 16.0f;
                }
                if (bVar.V3()) {
                    GridLayout layout3 = bVar.f54509d.getData().getLayout();
                    itemSpacing = layout3 != null ? layout3.getItemSpacing() : 0.0f;
                } else if (!bVar.U3()) {
                    itemSpacing = 4.0f;
                }
                return new d(left, right, itemSpacing);
            case 5:
                return new l(bVar, 3);
            case 6:
                ObservableField observableField = bVar.G;
                if (Intrinsics.e(observableField.b, Boolean.TRUE)) {
                    AnalyticsData analyticsData = bVar.f54512g;
                    if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                        clickObjectName = "";
                    }
                    in.swiggy.android.analytics.gtm.c cVarR3 = bVar.R3(clickObjectName);
                    if (cVarR3 != null) {
                        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f54518m;
                        if (aVar2 == null) {
                            Intrinsics.l("eventHandler");
                            throw null;
                        }
                        aVar2.d(cVarR3);
                    }
                }
                Boolean bool = (Boolean) observableField.b;
                observableField.f(bool != null ? Boolean.valueOf(!bool.booleanValue()) : null);
                return Unit.f87273a;
            default:
                IFeatureFlags iFeatureFlags = bVar.r;
                if (iFeatureFlags != null) {
                    return new in.swiggy.android.instamart_widgets_kit.usecase.a(n.L(iFeatureFlags, bVar.D));
                }
                Intrinsics.l("featureFlags");
                throw null;
        }
    }
}
