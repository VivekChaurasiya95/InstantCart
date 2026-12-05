package in.swiggy.android.imCart.utils;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_base.store.f;
import in.swiggy.android.instamart_base.store.l;
import in.swiggy.android.instamart_base.store.p;
import in.swiggy.android.tejas.im.configs.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f52480a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.a f52481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart.provider.a f52482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f52483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f52484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f52485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f52486h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f52487i;

    public b(y yVar, k kVar, in.swiggy.android.instamart.repository.a aVar, in.swiggy.android.instamart.provider.a aVar2, in.swiggy.android.analytics.newrelic.b bVar, c cVar, IFeatureFlags iFeatureFlags) {
        yVar.getClass();
        kVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        cVar.getClass();
        iFeatureFlags.getClass();
        this.f52480a = yVar;
        this.b = kVar;
        this.f52481c = aVar;
        this.f52482d = aVar2;
        this.f52483e = bVar;
        this.f52484f = cVar;
        this.f52485g = iFeatureFlags;
        this.f52486h = new LinkedHashMap();
        this.f52487i = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 7));
    }

    public final void a(String str, boolean z, Function0 function0) {
        boolean zC;
        String str2;
        String strF;
        List listSplit$default;
        str.getClass();
        k kVar = this.b;
        if (kVar.f54094d) {
            return;
        }
        if (z || ((Boolean) this.f52487i.getF87262a()).booleanValue()) {
            LinkedHashMap linkedHashMap = this.f52486h;
            String strF2 = null;
            if (!linkedHashMap.isEmpty()) {
                StoreType storeType = StoreType.PRIMARY;
                List list = (List) linkedHashMap.get(storeType);
                if (list == null || (str2 = (String) CollectionsKt.firstOrNull(list)) == null || (strF = kVar.f(storeType)) == null || !strF.equals(str2)) {
                    zC = false;
                } else {
                    StoreType storeType2 = StoreType.SECONDARY;
                    List list2 = (List) linkedHashMap.get(storeType2);
                    if (list2 == null) {
                        list2 = EmptyList.f87280a;
                    }
                    storeType2.getClass();
                    boolean zH = kVar.h();
                    LinkedHashMap linkedHashMap2 = kVar.b;
                    if (zH) {
                        listSplit$default = (List) linkedHashMap2.get(storeType2);
                        if (listSplit$default == null) {
                            String string = kVar.f54092a.getString(k.b(storeType2), null);
                            listSplit$default = string != null ? StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null) : null;
                            if (listSplit$default == null) {
                                listSplit$default = EmptyList.f87280a;
                            }
                        }
                    } else {
                        listSplit$default = (List) linkedHashMap2.get(storeType2);
                        if (listSplit$default == null) {
                            listSplit$default = EmptyList.f87280a;
                        }
                    }
                    zC = in.swiggy.android.discovery.b.C(listSplit$default, list2);
                }
                if (!zC) {
                    ArrayList arrayListR = b0.r(linkedHashMap.values());
                    c cVar = this.f52484f;
                    cVar.getClass();
                    if (j.O(cVar.f52489c.getString("store_id_logging_enabled", "true"), false) && !arrayListR.isEmpty()) {
                        in.swiggy.android.analytics.newrelic.b bVar = cVar.f52488a;
                        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t(PaymentConstants.Event.SCREEN, str);
                        linkedHashMapT.put("old_ids", arrayListR.toString());
                        linkedHashMapT.put("new_ids", b0.r(cVar.b.b.values()).toString());
                        bVar.a("store-id-mismatch", linkedHashMapT);
                    }
                    strF2 = kVar.f(storeType);
                }
            }
            if (strF2 != null) {
                function0.invoke();
            }
        }
    }

    public final void b(i iVar, in.swiggy.koordinates.compass.core.dataModels.j jVar, String str) {
        jVar.getClass();
        str.getClass();
        if (iVar == null) {
            w.e("IM_CART", "Error : No store id present");
            return;
        }
        List listJ = iVar.j();
        if (listJ.isEmpty()) {
            this.f52483e.a("empty-pod-details-list", new LinkedHashMap());
        }
        boolean zIsEmpty = listJ.isEmpty();
        k kVar = this.b;
        LinkedHashMap linkedHashMap = this.f52486h;
        if (!zIsEmpty) {
            linkedHashMap.clear();
            kVar.a();
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj : listJ) {
            StoreType storeType = ((l) obj).f54250h;
            Object arrayList = linkedHashMap2.get(storeType);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap2.put(storeType, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList2 = new ArrayList(b0.q(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(((l) it.next()).f54244a);
            }
            linkedHashMap.put(entry.getKey(), arrayList2);
            kVar.j(arrayList2, (StoreType) entry.getKey());
        }
        String strE = iVar.e();
        if (strE == null || strE.length() == 0) {
            w.e("IM_CART", "Error : No metaInfo present");
        } else {
            kVar.i(strE);
        }
        String strG = iVar.g();
        if (strG == null || strG.length() == 0) {
            w.e("IM_CART", "Error : No metaInfo present");
        } else {
            kVar.f54096f = strG;
            if (kVar.h()) {
                SharedPreferences.Editor editorEdit = kVar.f54092a.edit();
                editorEdit.putString("KEY_PAGE_CONFIG_JSON", strG);
                editorEdit.apply();
            }
        }
        f fVarC = iVar.c();
        kVar.f54094d = fVarC != null ? fVarC.f54236a : false;
        this.f52481c.f54063a = iVar.b();
        if (!iVar.m().isEmpty()) {
            List listM = iVar.m();
            listM.getClass();
            kVar.f54097g = listM;
        }
        p pVarK = iVar.k();
        y yVar = this.f52480a;
        yVar.r(pVarK);
        yVar.J(in.swiggy.android.discovery.viewmodels.l.L(iVar.j()), jVar, str);
    }

    public final void c(List list) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            in.swiggy.android.instamart_base.store.i iVar = lVar.f54251i;
            if (iVar != null) {
                String str = lVar.f54244a;
                in.swiggy.android.instamart.provider.a aVar = this.f52482d;
                aVar.getClass();
                str.getClass();
                aVar.f54052a.put(str, iVar);
            }
        }
    }
}
