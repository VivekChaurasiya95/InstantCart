package in.swiggy.android.repositories.address;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.reflect.TypeToken;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.bottombar.c;
import in.swiggy.android.repositories.saveablecontexts.EncodedLocationContextData;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.EmptyList;
import kotlin.collections.e0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f62728a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.base.a f62729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j0 f62730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f62731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f62732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SharedPreferences f62733g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f62734h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ReentrantLock f62735i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashMap f62736j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f62737k;

    public a(Application application, IFeatureFlags iFeatureFlags, in.swiggy.android.swiggylocation.base.a aVar) {
        application.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        this.f62728a = application;
        this.b = iFeatureFlags;
        this.f62729c = aVar;
        j0 j0VarB = k.b(0, 0, null, 7);
        this.f62730d = j0VarB;
        this.f62731e = i.c(j0VarB);
        this.f62732f = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(16));
        this.f62735i = new ReentrantLock();
        this.f62737k = LazyKt.lazy(new c(this, 26));
    }

    public final List a() {
        List list;
        SharedPreferences sharedPreferencesD = d();
        Type type = new TypeToken<List<? extends Address>>() { // from class: in.swiggy.android.repositories.address.AddressStoreImpl$getAddressFromStorage$type$1
        }.getType();
        String string = sharedPreferencesD.getString("ADDRESS_LIST", null);
        if (string == null) {
            list = EmptyList.f87280a;
        } else {
            try {
                Object objB = in.swiggy.android.tejas.commons.utils.a.a().b(string, type);
                objB.getClass();
                list = (List) objB;
            } catch (Exception unused) {
                list = EmptyList.f87280a;
            }
        }
        this.f62734h = list;
        return list;
    }

    public final String b(String str) {
        String strA;
        str.getClass();
        synchronized (this.f62735i) {
            try {
                HashMap mapC = this.f62736j;
                if (mapC == null) {
                    mapC = c();
                }
                EncodedLocationContextData encodedLocationContextData = (EncodedLocationContextData) mapC.get(str);
                strA = null;
                if (encodedLocationContextData != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - encodedLocationContextData.getF62815a();
                    Integer num = (Integer) this.f62737k.getF87262a();
                    if (num != null) {
                        if (jCurrentTimeMillis < num.intValue() * 60000) {
                            strA = encodedLocationContextData.getB();
                        } else {
                            HashMap map = this.f62736j;
                            if (map != null) {
                            }
                            h();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return strA;
    }

    public final HashMap c() {
        HashMap map;
        SharedPreferences sharedPreferencesD = d();
        Type type = new TypeToken<HashMap<String, EncodedLocationContextData>>() { // from class: in.swiggy.android.repositories.address.AddressStoreImpl$getLocationContextFromStorage$type$1
        }.getType();
        String string = sharedPreferencesD.getString("LOCATION_CONTEXT", null);
        if (string == null) {
            map = new HashMap();
        } else {
            try {
                map = (HashMap) in.swiggy.android.tejas.commons.utils.a.a().b(string, type);
                if (map == null) {
                    map = new HashMap();
                }
            } catch (Exception unused) {
                map = new HashMap();
            }
        }
        this.f62736j = map;
        return map;
    }

    public final SharedPreferences d() {
        SharedPreferences sharedPreferences = this.f62733g;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = this.f62728a.getSharedPreferences("address_store_impl_pref", 0);
        this.f62733g = sharedPreferences2;
        sharedPreferences2.getClass();
        return sharedPreferences2;
    }

    public final void e(List list) {
        list.getClass();
        ArrayList<Address> arrayList = new ArrayList(list);
        for (Address address : arrayList) {
            if (address.t().length() == 0) {
                address.x0("Other");
            }
            address.y0(address.p());
        }
        e0.s(arrayList);
        this.f62734h = arrayList;
        f();
        g(this.f62734h);
        n.w((kotlinx.coroutines.d0) this.f62732f.getF87262a(), null, null, new AddressStoreImpl$resetAddresses$1(this, null), 3);
    }

    public final void f() {
        n.w((kotlinx.coroutines.d0) this.f62732f.getF87262a(), null, null, new AddressStoreImpl$saveAddressesToStorage$1(this, null), 3);
    }

    public final void g(List list) {
        Set<String> setKeySet;
        Address address;
        Object next;
        synchronized (this.f62735i) {
            try {
                ArrayList<String> arrayList = new ArrayList();
                HashMap map = this.f62736j;
                if (map != null && (setKeySet = map.keySet()) != null) {
                    for (String str : setKeySet) {
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                Address address2 = (Address) next;
                                if (address2.getId() != null && Intrinsics.e(str, address2.getId())) {
                                    break;
                                }
                            }
                            address = (Address) next;
                        } else {
                            address = null;
                        }
                        if (address != null) {
                            HashMap map2 = this.f62736j;
                            EncodedLocationContextData encodedLocationContextData = map2 != null ? (EncodedLocationContextData) map2.get(str) : null;
                            if (encodedLocationContextData != null && (encodedLocationContextData.getF62816c() != address.getLatitude() || encodedLocationContextData.getF62817d() != address.getLongitude())) {
                                str.getClass();
                                arrayList.add(str);
                            }
                        } else {
                            str.getClass();
                            arrayList.add(str);
                        }
                    }
                }
                for (String str2 : arrayList) {
                    HashMap map3 = this.f62736j;
                    if (map3 != null) {
                    }
                }
                h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        n.w((kotlinx.coroutines.d0) this.f62732f.getF87262a(), null, null, new AddressStoreImpl$updateLocationCtxToPersistentStorage$1(this, null), 3);
    }
}
