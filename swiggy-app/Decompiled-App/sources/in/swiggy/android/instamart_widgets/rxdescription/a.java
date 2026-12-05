package in.swiggy.android.instamart_widgets.rxdescription;

import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.span.e;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_widgets.pdp.infocard.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.im.feature.model.cartdata.MetaDetails;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.n;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f54883a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.imCart.shipment.a f54884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f54885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f54886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f54887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f54888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f54889h;

    public a(j jVar, IFeatureFlags iFeatureFlags, i iVar, in.swiggy.android.imCart.shipment.a aVar, k kVar) {
        jVar.getClass();
        iVar.getClass();
        aVar.getClass();
        kVar.getClass();
        this.f54883a = jVar;
        this.b = iFeatureFlags;
        this.f54884c = aVar;
        this.f54885d = kVar;
        this.f54886e = new ObservableField(new e(""));
        this.f54887f = new ObservableField("");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f54888g = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new d(this, 3));
        this.f54889h = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.instamart_widgets.kycdescription.a(iVar, 1));
    }

    public final void a() {
        String value;
        String str;
        MetaDetails metaDetails;
        in.swiggy.android.imCart.shipment.a aVar = this.f54884c;
        aVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = aVar.f52449c;
        if (!linkedHashMap2.isEmpty()) {
            linkedHashMap.putAll(linkedHashMap2);
        }
        Object value2 = null;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            MetaDetails metaDetails2 = ((in.swiggy.android.imCart.shipment.b) entry.getValue()).f52452d;
            String description = metaDetails2 != null ? metaDetails2.getDescription() : null;
            if (description != null && !StringsKt.T(description)) {
                MetaDetails metaDetails3 = ((in.swiggy.android.imCart.shipment.b) entry.getValue()).f52452d;
                if (metaDetails3 != null ? Intrinsics.e(metaDetails3.getRxShipment(), Boolean.TRUE) : false) {
                    value2 = entry.getValue();
                }
            }
        }
        in.swiggy.android.imCart.shipment.b bVar = (in.swiggy.android.imCart.shipment.b) value2;
        if (bVar == null || (metaDetails = bVar.f52452d) == null || (value = metaDetails.getDescription()) == null) {
            value = "";
        }
        if (StringsKt.T(value) && (value = this.b.getValue("rx_tag_description")) == null) {
            value = "";
        }
        Regex regex = new Regex("<b>(.*?)</b>");
        n nVarB = regex.b(value);
        if (nVarB == null || (str = (String) CollectionsKt.W(1, nVarB.a())) == null) {
            str = "";
        }
        String string = StringsKt.u0(regex.replace(value, "")).toString();
        e eVar = new e();
        eVar.i(str);
        eVar.h(TextStyleV2.OVERLINE_NEUTRAL_BOLD);
        TextColor textColor = TextColor.COLOR_PHARMA_GREEN;
        eVar.b(textColor);
        eVar.i(string);
        eVar.h(TextStyleV2.OVERLINE_NEUTRAL_MEDIUM);
        eVar.b(textColor);
        this.f54886e.f(eVar);
    }
}
