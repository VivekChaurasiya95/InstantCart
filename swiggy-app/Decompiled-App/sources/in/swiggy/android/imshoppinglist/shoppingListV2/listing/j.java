package in.swiggy.android.imshoppinglist.shoppingListV2.listing;

import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.imCart.operations.BulkAdditionType;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.ShoppingListMenuAction;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.PageType;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.g0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.handlers.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f53129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f53130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f53131f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f53133h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f53135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f53136k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j0 f53137l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d0 f53138m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PageType f53132g = PageType.HALF_CARD;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f53134i = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 16));

    public j() {
        j0 j0VarB = k.b(0, 0, null, 7);
        this.f53137l = j0VarB;
        this.f53138m = kotlinx.coroutines.flow.i.c(j0VarB);
    }

    public final void R3(BulkAdditionType bulkAdditionType) {
        bulkAdditionType.getClass();
        n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new ShoppingListV2ViewModel$addToCart$$inlined$ioScope$1(null, this, bulkAdditionType), 2);
    }

    public final dagger.a S3() {
        dagger.a aVar = this.f53136k;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final g0 T3() {
        return this.f53138m;
    }

    public final dagger.a U3() {
        dagger.a aVar = this.f53129d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("selectionState");
        throw null;
    }

    public final void V3(Bundle bundle) {
        if (bundle == null || bundle.isEmpty()) {
            return;
        }
        Object obj = bundle.get("shoppingListMenuAction");
        ShoppingListMenuAction shoppingListMenuAction = obj instanceof ShoppingListMenuAction ? (ShoppingListMenuAction) obj : null;
        int i2 = shoppingListMenuAction == null ? -1 : i.f53128a[shoppingListMenuAction.ordinal()];
        if (i2 != -1) {
            if (i2 == 1) {
                X3(f.f53095a);
            } else {
                if (i2 == 2) {
                    return;
                }
                p.j();
            }
        }
    }

    public final void W3() {
        String string;
        Bundle bundle = this.f57508a;
        if (bundle == null || (string = bundle.getString("key_listId")) == null) {
            X3(b.f53084a);
            return;
        }
        this.f53131f = string;
        Bundle bundle2 = this.f57508a;
        Object obj = bundle2 != null ? bundle2.get("key_page_type") : null;
        PageType pageType = obj instanceof PageType ? (PageType) obj : null;
        if (pageType == null) {
            pageType = PageType.HALF_CARD;
        }
        this.f53132g = pageType;
        Bundle bundle3 = this.f57508a;
        this.f53133h = bundle3 != null ? bundle3.getString("listType") : null;
        X3(new c(String.valueOf(this.f53131f), this.f53132g, this.f53133h));
    }

    public final void X3(h hVar) {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new ShoppingListV2ViewModel$sendEvent$1(this, hVar, null), 3);
    }

    public final void Y3(String str) {
        ((in.swiggy.android.analytics.interfaces.a) S3().get()).d(((in.swiggy.android.analytics.interfaces.a) S3().get()).s(j(), "click-list-add-popup", str, 9999, "-", com.airbnb.lottie.compose.a.t("bl", "IM")));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        HashMap mapE = p0.e(new Pair("bl", "IM"));
        BusinessLine businessLine = BusinessLine.Instamart;
        ArrayList arrayList = (ArrayList) this.f53134i.getF87262a();
        String strJ = j();
        businessLine.getClass();
        HashMap map = new HashMap();
        map.putAll(mapE);
        map.put("screenName", strJ);
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
        map.remove("storeId");
        arrayList2.add(map);
        try {
            String strC = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList2);
            if (strC == null) {
                strC = "-";
            }
            mapE.put("parentData", strC);
        } catch (Exception unused) {
        }
        ((in.swiggy.android.analytics.interfaces.a) S3().get()).p(((in.swiggy.android.analytics.interfaces.a) S3().get()).v(9999, j(), "screen-view", "-", mapE));
    }

    public final String j() {
        String str = this.f53135j;
        if (str != null) {
            return str;
        }
        Intrinsics.l("screenName");
        throw null;
    }
}
