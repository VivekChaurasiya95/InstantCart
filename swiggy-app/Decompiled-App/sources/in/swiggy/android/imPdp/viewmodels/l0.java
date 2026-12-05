package in.swiggy.android.imPdp.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f52903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f52905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f52906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f52907h;
    public int n;
    public boolean o;
    public in.swiggy.android.mvvm.services.k p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f52908i = new ObservableArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableArrayList f52909j = new ObservableArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f52910k = p0.e(new Pair(m0.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.imPdp.n.item_product_highlight_tab)));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f52911l = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f52912m = new HashMap();
    public final ObservableInt q = new ObservableInt(0);
    public final Lazy r = LazyKt.lazy(new h0(this, 1));
    public final ObservableInt s = new ObservableInt(700);
    public final ObservableBoolean t = new ObservableBoolean(false);

    public l0(String str, String str2, ArrayList arrayList) {
        this.f52903d = arrayList;
        this.f52904e = str;
        this.f52905f = str2;
    }

    public static String T3(in.swiggy.android.mvvm.base.a aVar) {
        String str;
        if (aVar instanceof in.swiggy.android.instamart_widgets.pdp.tabular.b) {
            String str2 = (String) ((in.swiggy.android.instamart_widgets.pdp.tabular.b) aVar).f54851j.b;
            if (str2 == null || StringsKt.T(str2)) {
                return null;
            }
            return str2;
        }
        if (!(aVar instanceof in.swiggy.android.instamart_widgets.pdp.infocard.e) || (str = (String) ((in.swiggy.android.instamart_widgets.pdp.infocard.e) aVar).n.b) == null || StringsKt.T(str)) {
            return null;
        }
        return str;
    }

    public final void R3(int i2, String str, String str2, boolean z) {
        String strC;
        try {
            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
            String str3 = this.f52904e;
            if (str3 == null) {
                str3 = "";
            }
            strC = dVarA.c(o0.b(new Pair("storeId", str3)));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.g(e2.getMessage());
            strC = null;
        }
        String str4 = strC;
        if (str4 == null) {
            return;
        }
        in.swiggy.android.analytics.gtm.c cVarS = k().s("store-item-view-instamart", str, str2, i2 + 1, str4, p0.e(new Pair(EntityTileTextContainer.TITLE, str2), new Pair("itemId", this.f52905f), new Pair("bl", "IM")));
        if (cVarS != null) {
            if (z) {
                k().a(cVarS);
            } else {
                k().d(cVarS);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    public final void S3(String str, boolean z) {
        String strT3;
        String str2;
        m0 m0Var = (m0) CollectionsKt.W(this.n, this.f52908i);
        if (m0Var == null || (str2 = m0Var.f52914d) == null) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(this.n, this.f52903d);
            strT3 = aVar != null ? T3(aVar) : null;
            if (strT3 == null) {
                str2 = "";
            } else {
                str2 = strT3;
            }
        } else {
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(this.n, this.f52903d);
                if (aVar2 != null) {
                }
                if (strT3 == null) {
                    str2 = "";
                } else {
                    str2 = strT3;
                }
            }
        }
        in.swiggy.android.analytics.gtm.c cVarI = k().i("store-item-view-instamart", str, "", "", "", p0.e(new Pair(EntityTileTextContainer.TITLE, str2), new Pair("itemId", this.f52905f), new Pair("bl", "IM")));
        if (cVarI != null) {
            if (z) {
                k().a(cVarI);
            } else {
                k().d(cVarI);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        ObservableArrayList observableArrayList = this.f52908i;
        observableArrayList.clear();
        ObservableArrayList observableArrayList2 = this.f52909j;
        observableArrayList2.clear();
        ArrayList arrayList = this.f52903d;
        observableArrayList2.add(CollectionsKt.U(arrayList));
        int size = arrayList.size();
        Iterator it = arrayList.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                this.s.f(((Number) this.r.getF87262a()).intValue());
                if (this.o || observableArrayList.isEmpty()) {
                    return;
                }
                this.o = true;
                for (Object obj : observableArrayList) {
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    R3(i2, "impression-desc-tab", ((m0) obj).f52914d, true);
                    i2 = i4;
                }
                return;
            }
            Object next = it.next();
            int i5 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            String strT3 = T3((in.swiggy.android.mvvm.base.a) next);
            if (strT3 != null) {
                observableArrayList.add(new m0(strT3, i3, i3 == size + (-1), new androidx.compose.foundation.pager.h0(this, i3, 11)));
            }
            i3 = i5;
        }
    }

    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f52906g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }
}
