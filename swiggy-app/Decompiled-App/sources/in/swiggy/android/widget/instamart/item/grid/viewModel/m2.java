package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.im.topPicks.data.TopPickMediaType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m2 extends n2 implements in.swiggy.android.widget.instamart.item.utils.c {
    public final ObservableField A0;
    public final Lazy A1;
    public final ObservableField C0;
    public final in.swiggy.android.tejas.im.topPicks.data.d H;
    public final BusinessLine I;
    public final Function0 J;
    public final in.swiggy.android.tejas.im.topPicks.data.a K;
    public final boolean L;
    public final boolean M;
    public final ObservableBoolean N;
    public final ObservableBoolean O;
    public final ObservableBoolean P;
    public final ObservableField Q;
    public final ObservableField R;
    public final ObservableField S;
    public final ObservableField T;
    public final ObservableField U;
    public final ObservableField V;
    public final ObservableField W;
    public final ObservableField X;
    public final ObservableField Y;
    public final ObservableField Z;
    public final ObservableField c0;
    public final ObservableField c1;
    public final ObservableField e1;
    public final ObservableField g1;
    public final ObservableField p0;
    public final ObservableInt p1;
    public final ObservableInt x1;
    public final ObservableInt y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(in.swiggy.android.tejas.im.topPicks.data.d dVar, AnalyticsData analyticsData, HashMap map, in.swiggy.android.widget.clustercard.o oVar, in.swiggy.android.widget.clustercard.n nVar, in.swiggy.android.imCart.listeners.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.widget.clustercard.o oVar2, ObservableInt observableInt, boolean z, boolean z2, in.swiggy.android.widget.instamart.item.dependencies.a aVar2, int i2, int i3) {
        String strA;
        String strA2;
        String strA3;
        super(dVar, analyticsData, map, oVar, nVar, kVar, aVar, str, businessLine, bVar, function0, yVar, kVar2, oVar2, observableInt, z, z2, aVar2);
        dVar.getClass();
        oVar.getClass();
        nVar.getClass();
        kVar.getClass();
        str.getClass();
        businessLine.getClass();
        this.H = dVar;
        this.I = businessLine;
        this.J = function0;
        in.swiggy.android.tejas.im.topPicks.data.a aVarA = dVar.a();
        this.K = aVarA;
        boolean z3 = false;
        boolean z4 = ((aVarA != null ? aVarA.b() : null) != TopPickMediaType.MEDIA_TYPE_VIDEO || (strA3 = aVarA.a()) == null || strA3.length() == 0) ? false : true;
        this.L = z4;
        boolean z5 = ((aVarA != null ? aVarA.b() : null) != TopPickMediaType.MEDIA_TYPE_LOTTIE || (strA2 = aVarA.a()) == null || strA2.length() == 0) ? false : true;
        this.M = z5;
        if ((aVarA != null ? aVarA.b() : null) == TopPickMediaType.MEDIA_TYPE_IMAGE && (strA = aVarA.a()) != null && strA.length() != 0) {
            z3 = true;
        }
        this.N = new ObservableBoolean(z4);
        this.O = new ObservableBoolean(z5);
        this.P = new ObservableBoolean(true);
        in.swiggy.android.tejas.im.topPicks.data.a aVarA2 = dVar.a();
        String strA4 = aVarA2 != null ? aVarA2.a() : null;
        String str2 = "";
        this.Q = new ObservableField(!z3 ? "" : in.swiggy.android.commonsui.utils.dls.j.a(this.G.f74128f, businessLine, Integer.valueOf(i2), Integer.valueOf(i3), false, false, 994).b(i3, i2, strA4 == null ? "" : strA4));
        if (z5) {
            String strA5 = aVarA != null ? aVarA.a() : null;
            if (strA5 != null) {
                str2 = strA5;
            }
        }
        this.R = new ObservableField(str2);
        this.S = new ObservableField(Boolean.TRUE);
        this.T = new ObservableField(Boolean.FALSE);
        this.U = new ObservableField(LifeCycleVideoViewConstants.ON_IDLE);
        this.V = new ObservableField();
        this.W = new ObservableField();
        this.X = new ObservableField();
        this.Y = new ObservableField();
        this.Z = new ObservableField();
        this.c0 = new ObservableField();
        this.p0 = new ObservableField();
        this.A0 = new ObservableField();
        this.C0 = new ObservableField();
        this.c1 = new ObservableField();
        this.e1 = new ObservableField();
        this.g1 = new ObservableField();
        this.p1 = new ObservableInt(8);
        this.x1 = new ObservableInt(i2);
        this.y1 = new ObservableInt(i3);
        this.A1 = LazyKt.lazy(new f(this, 9));
    }

    public final Variation F1() {
        Object next;
        in.swiggy.android.tejas.im.topPicks.data.d dVar = this.H;
        Iterator<T> it = dVar.c().getVariations().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((Variation) next).isListingVariant());
        Variation variation = (Variation) next;
        return variation == null ? (Variation) CollectionsKt.firstOrNull(dVar.c().getVariations()) : variation;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.n2, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final List f1(View view) {
        view.getClass();
        return kotlin.collections.z.c(new in.swiggy.android.mndutils.model.j(view, "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"));
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        DlsFontV2 dlsFontV2B0;
        Price price;
        Price price2;
        Price price3;
        Price price4;
        Variation variationF1 = F1();
        String strI = "";
        this.V.f((variationF1 == null || (price4 = variationF1.getPrice()) == null) ? "" : androidx.camera.camera2.internal.l.i((int) price4.getDiscounted(), "₹"));
        Variation variationF2 = F1();
        TextStyleV2 textStyleV2L0 = null;
        if (!Intrinsics.e((variationF2 == null || (price3 = variationF2.getPrice()) == null) ? null : Integer.valueOf((int) price3.getActual()), (variationF2 == null || (price2 = variationF2.getPrice()) == null) ? null : Integer.valueOf((int) price2.getDiscounted())) && variationF2 != null && (price = variationF2.getPrice()) != null) {
            strI = androidx.camera.camera2.internal.l.i((int) price.getActual(), "₹");
        }
        this.W.f(strI);
        in.swiggy.android.tejas.im.topPicks.data.d dVar = this.H;
        this.X.f(dVar.c().getDisplayName());
        this.Y.f(Q0(in.swiggy.android.dls.addbutton.u.f43985c));
        in.swiggy.android.tejas.im.topPicks.data.b bVarD = dVar.d();
        if (bVarD != null) {
            this.A0.f(bVarD.c());
            this.C0.f(bVarD.d());
            String strE = bVarD.e();
            if (strE != null) {
                LabelFont.INSTANCE.getClass();
                LabelFont labelFontA = LabelFont.Companion.a(strE);
                if (labelFontA != null && (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontA, null)) != null) {
                    textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0);
                }
            }
            this.c1.f(textStyleV2L0);
            this.e1.f(bVarD.a());
            this.g1.f(bVarD.b());
            String strC = bVarD.c();
            this.p1.f((strC == null || strC.length() == 0) ? 8 : 0);
        }
        in.swiggy.android.tejas.im.topPicks.data.c cVarE = dVar.e();
        if (cVarE != null) {
            this.Z.f(cVarE.c());
            this.c0.f(cVarE.a());
            this.p0.f(cVarE.b());
        }
        super.init();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final Map u1(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(linkedHashMap);
        in.swiggy.android.widget.instamart.item.kit.b bVar = this.f74183i;
        linkedHashMap2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(bVar.f74366c));
        linkedHashMap2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, String.valueOf(bVar.f74366c));
        linkedHashMap2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(bVar.f74367d));
        linkedHashMap2.put("bl", "IM");
        return linkedHashMap2;
    }
}
