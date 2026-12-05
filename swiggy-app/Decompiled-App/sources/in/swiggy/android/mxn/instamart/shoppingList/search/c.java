package in.swiggy.android.mxn.instamart.shoppingList.search;

import android.text.SpannableString;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import defpackage.w;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.imCart.k0;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.dls.im.componentkit.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.f0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.lifecycle.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMProductWithAnalytics f59979a;
    public final Variation b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f59980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f59981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f59982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f59983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f59984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f59985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f59986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f59987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f59988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f59989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f59990m;
    public final ObservableField n;
    public final ObservableField o;
    public final String p;
    public final boolean q;
    public final ObservableBoolean r;
    public final ObservableField s;
    public final ObservableField t;
    public final ObservableBoolean u;
    public final ObservableField v;

    public c(IMProductWithAnalytics iMProductWithAnalytics, Variation variation, boolean z, h hVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, dagger.a aVar) {
        Pair pair;
        variation.getClass();
        hVar.getClass();
        kVar.getClass();
        cVar.getClass();
        aVar.getClass();
        this.f59979a = iMProductWithAnalytics;
        this.b = variation;
        this.f59980c = z;
        this.f59981d = hVar;
        this.f59982e = kVar;
        this.f59983f = aVar;
        this.f59984g = LazyKt.lazy(new b(this, 1 == true ? 1 : 0));
        this.f59985h = in.swiggy.android.instamart.utils.b.f(variation);
        this.f59986i = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() < kVar.n(k0.smaller_device_width);
        List listC0 = StringsKt.c0(variation.getQuantityPrimaryDescription(), new String[]{" x "}, false, 2);
        int size = listC0.size();
        if (size == 0) {
            pair = new Pair("", "");
        } else if (size != 1) {
            pair = size != 2 ? new Pair(variation.getQuantityPrimaryDescription(), "") : new Pair(listC0.get(0), w.j(listC0.get(1), "x "));
        } else {
            pair = new Pair(listC0.get(0), "");
        }
        this.f59987j = (String) pair.f87263a;
        String str = (String) pair.b;
        this.f59988k = str;
        this.f59989l = !StringsKt.T(str);
        this.f59990m = variation.isSuperSaver();
        this.n = new ObservableField(SpannableString.valueOf("₹" + ((int) variation.getPrice().getDiscounted())));
        this.o = new ObservableField(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        String strI = in.swiggy.android.instamart.utils.b.i(variation.getPrice().getActual());
        this.p = strI;
        this.q = !("₹" + ((int) variation.getPrice().getDiscounted())).equals(strI);
        ObservableBoolean observableBoolean = new ObservableBoolean(StringsKt.T(variation.getPrice().getPricePerUnit()) ^ true);
        this.r = observableBoolean;
        boolean zT = StringsKt.T(variation.getPrice().getPricePerUnit());
        observableBoolean.f(!zT);
        this.s = new ObservableField(!zT ? w.k("₹", variation.getPrice().getPricePerUnit()) : variation.getPrice().getPricePerUnit());
        String strC = in.swiggy.android.instamart.utils.b.c(variation.getPrice().getOffer().getDescription());
        this.t = new ObservableField(strC);
        this.u = new ObservableBoolean(StringsKt.T(strC) ^ true);
        this.v = new ObservableField();
    }

    public final ArrayList F0() {
        List listB = ((in.swiggy.android.mxn.instamart.shoppingList.state.a) this.f59983f.get()).b();
        ArrayList arrayList = new ArrayList();
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            f0.u(((in.swiggy.android.mxn.instamart.model.b) it.next()).b.keySet(), arrayList);
        }
        return arrayList;
    }

    public final void I0() {
        boolean zContains = F0().contains(this.b.getSpinId());
        int i2 = g.im_ck_shopping_list_variation_select_button_text;
        k kVar = this.f59982e;
        this.v.f(new in.swiggy.dls.im.componentkit.items.shoppingList.c(kVar.getString(i2), kVar.getString(g.im_ck_shopping_list_variation_selected_button_text), zContains, new b(this, 0), false));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
        if (lifecycleOwner2 != null && (lifecycleOwner = lifecycleOwner2.get()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
            n.w(lifecycleScope, null, null, new ShoppingListVariantSelectionItemViewModel$collectUpdateTrigger$1(this, null), 3);
        }
        I0();
    }
}
