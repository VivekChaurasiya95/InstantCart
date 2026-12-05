package in.swiggy.android.instamart.repository;

import android.content.SharedPreferences;
import defpackage.w;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f54092a;
    public final LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f54093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f54094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f54095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f54096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f54097g;

    public k(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f54092a = sharedPreferences;
        this.b = new LinkedHashMap();
        this.f54097g = EmptyList.f87280a;
    }

    public static String b(StoreType storeType) {
        return w.k("KEY_STORE_TYPE", storeType.name());
    }

    public final void a() {
        this.b.clear();
        this.f54093c = null;
        this.f54096f = null;
        if (!h()) {
            return;
        }
        Iterator<E> it = StoreType.getEntries().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            SharedPreferences sharedPreferences = this.f54092a;
            if (!zHasNext) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.remove("KEY_META_INFO");
                editorEdit.remove("KEY_PAGE_CONFIG_JSON");
                editorEdit.apply();
                return;
            }
            StoreType storeType = (StoreType) it.next();
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            editorEdit2.remove(b(storeType));
            editorEdit2.apply();
        }
    }

    public final String c() {
        boolean zH = h();
        String str = this.f54093c;
        return (zH && str == null) ? this.f54092a.getString("KEY_META_INFO", null) : str;
    }

    public final String d() {
        String str = this.f54095e;
        return str == null ? "" : str;
    }

    public final List e() {
        boolean zH = h();
        LinkedHashMap linkedHashMap = this.b;
        if (!zH) {
            List list = (List) linkedHashMap.get(StoreType.SECONDARY);
            return list == null ? EmptyList.f87280a : list;
        }
        StoreType storeType = StoreType.SECONDARY;
        List listSplit$default = (List) linkedHashMap.get(storeType);
        if (listSplit$default == null) {
            String string = this.f54092a.getString(b(storeType), null);
            listSplit$default = string != null ? StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null) : null;
            if (listSplit$default == null) {
                return EmptyList.f87280a;
            }
        }
        return listSplit$default;
    }

    public final String f(StoreType storeType) {
        List listSplit$default;
        storeType.getClass();
        List list = (List) this.b.get(storeType);
        String str = list != null ? (String) CollectionsKt.firstOrNull(list) : null;
        if (str != null || !h()) {
            return str;
        }
        String string = this.f54092a.getString(b(storeType), null);
        if (string == null || (listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null)) == null) {
            return null;
        }
        return (String) CollectionsKt.firstOrNull(listSplit$default);
    }

    public final String g(String str) {
        if (Intrinsics.e(str, f(StoreType.PRIMARY))) {
            return "Primary";
        }
        if (CollectionsKt.N(e(), str)) {
            return "Secondary";
        }
        return null;
    }

    public final boolean h() {
        return com.facebook.appevents.j.O(this.f54092a.getString("enable_store_id_localization", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
    }

    public final void i(String str) {
        this.f54093c = str;
        if (h()) {
            SharedPreferences.Editor editorEdit = this.f54092a.edit();
            editorEdit.putString("KEY_META_INFO", str);
            editorEdit.apply();
        }
    }

    public final void j(List list, StoreType storeType) {
        list.getClass();
        storeType.getClass();
        if (storeType != StoreType.INVALID) {
            this.b.put(storeType, list);
            if (h()) {
                SharedPreferences.Editor editorEdit = this.f54092a.edit();
                editorEdit.putString(b(storeType), CollectionsKt.b0(list, ",", null, null, null, 62));
                editorEdit.apply();
            }
        }
    }
}
