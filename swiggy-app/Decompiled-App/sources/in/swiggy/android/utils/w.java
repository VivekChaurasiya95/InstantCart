package in.swiggy.android.utils;

import android.content.SharedPreferences;
import android.location.Location;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f68107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f68108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final LinkedHashMap f68109i = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f68110a;
    public in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f68111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f68112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f68113e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u f68114f = new u(0);

    public final boolean a(Pair pair, boolean z) {
        Address address;
        boolean zB;
        if (pair != null) {
            int i2 = v.f68106a[((OperationType) pair.f87263a).ordinal()];
            if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && (address = (Address) pair.b) != null) {
                if (z) {
                    LinkedHashMap linkedHashMap = this.f68113e;
                    if (linkedHashMap.size() >= 50) {
                        linkedHashMap.clear();
                    }
                }
                String id = address.getId();
                if (id == null || id.length() == 0) {
                    String area = address.getArea();
                    if (area == null) {
                        area = address.J();
                    }
                    zB = b(area, z);
                } else {
                    String id2 = address.getId();
                    zB = id2 != null ? b(id2, z) : false;
                }
                if (zB) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(String str, boolean z) {
        LinkedHashMap linkedHashMap = this.f68113e;
        Integer num = (Integer) linkedHashMap.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue >= this.f68114f.getHalfCardMaxCountThreshold()) {
            return false;
        }
        if (z) {
            linkedHashMap.put(str, Integer.valueOf(iIntValue + 1));
        }
        return true;
    }

    public final Pair c() {
        Object next;
        Boolean boolValueOf;
        String contactNumber;
        in.swiggy.android.repositories.interfaces.a aVar = this.b;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        if (((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()) {
            in.swiggy.koordinates.compass.core.b bVarD = d();
            in.swiggy.android.repositories.interfaces.a aVar2 = this.b;
            if (aVar2 == null) {
                Intrinsics.l("mUser");
                throw null;
            }
            List listP = ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).p();
            listP.getClass();
            String strL = in.swiggy.android.utils.toolargetool.d.l(bVarD, listP);
            if (strL == null) {
                strL = "";
            }
            if (e(strL) && ((in.swiggy.koordinates.compass.impl.c) d()).f85012h.getValue() != null) {
                in.swiggy.koordinates.compass.core.dataModels.a aVar3 = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) d()).f85012h.getValue();
                in.swiggy.koordinates.core.e eVar = aVar3 != null ? aVar3.f84847a : null;
                if (eVar != null) {
                    in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) d()).f85010f.getValue()).f84864a;
                    eVar2.getClass();
                    Location location = new Location("");
                    location.setLatitude(eVar.f85061a);
                    location.setLongitude(eVar.b);
                    Location location2 = new Location("");
                    location2.setLatitude(eVar2.f85061a);
                    location2.setLongitude(eVar2.b);
                    if (location.distanceTo(location2) > this.f68114f.getRadius()) {
                        in.swiggy.koordinates.compass.core.dataModels.j jVar = (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) d()).f85010f.getValue();
                        in.swiggy.koordinates.compass.core.dataModels.q qVar = jVar.b;
                        in.swiggy.koordinates.core.e eVar3 = jVar.f84864a;
                        if (!(qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l)) {
                            if (!(qVar instanceof in.swiggy.koordinates.compass.core.dataModels.m)) {
                                return new Pair(OperationType.DEFAULT, null);
                            }
                            Address address = new Address();
                            address.T0(eVar3.f85061a);
                            address.U0(eVar3.b);
                            in.swiggy.koordinates.compass.core.dataModels.m mVar = (in.swiggy.koordinates.compass.core.dataModels.m) qVar;
                            address.A0(mVar.a().b());
                            address.z0(mVar.a().a());
                            address.v0(mVar.a().c());
                            return new Pair(OperationType.GPS_ON_ADD_ADDRESS, address);
                        }
                        in.swiggy.android.repositories.interfaces.a aVar4 = this.b;
                        if (aVar4 == null) {
                            Intrinsics.l("mUser");
                            throw null;
                        }
                        List listP2 = ((in.swiggy.android.repositories.saveablecontexts.f) aVar4).p();
                        listP2.getClass();
                        Iterator it = listP2.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.e(((Address) next).getId(), ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).a()));
                        Address address2 = (Address) next;
                        if (this.f68114f.getShouldExcludeHomeWorkAddress()) {
                            if (this.b == null) {
                                Intrinsics.l("mUser");
                                throw null;
                            }
                            if (address2 != null && (address2.p() == 1 || address2.p() == 2)) {
                                return new Pair(OperationType.DEFAULT, address2);
                            }
                        }
                        if (address2 == null || (contactNumber = address2.getContactNumber()) == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(contactNumber.length() > 0);
                        }
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.e(boolValueOf, bool)) {
                            dagger.a aVar5 = this.f68112d;
                            if (aVar5 == null) {
                                Intrinsics.l("userDetailsUseCase");
                                throw null;
                            }
                            if (Boolean.valueOf(((in.swiggy.android.dataencryption.userdetails.g) aVar5.get()).f().length() > 0).equals(bool)) {
                                String contactNumber2 = address2 != null ? address2.getContactNumber() : null;
                                dagger.a aVar6 = this.f68112d;
                                if (aVar6 == null) {
                                    Intrinsics.l("userDetailsUseCase");
                                    throw null;
                                }
                                if (!Intrinsics.e(contactNumber2, ((in.swiggy.android.dataencryption.userdetails.g) aVar6.get()).f())) {
                                    return new Pair(OperationType.GPS_ON_OFO, address2);
                                }
                            }
                        }
                        return new Pair(OperationType.GPS_ON_ADD_RECEIVER_DETAILS, address2);
                    }
                }
                return new Pair(OperationType.DEFAULT, null);
            }
        }
        return null;
    }

    public final in.swiggy.koordinates.compass.core.b d() {
        in.swiggy.koordinates.compass.core.b bVar = this.f68110a;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("mLocationContext");
        throw null;
    }

    public final boolean e(String str) {
        String enabledCities = this.f68114f.getEnabledCities();
        if (StringsKt.u0(enabledCities).toString().length() != 0) {
            List listSplit$default = StringsKt__StringsKt.split$default(enabledCities, new String[]{","}, false, 0, 6, null);
            if (!listSplit$default.contains("none")) {
                List list = listSplit$default;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (kotlin.text.x.q(StringsKt.u0((String) it.next()).toString(), str, true)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void f() {
        Object failure;
        SharedPreferences sharedPreferences = this.f68111c;
        if (sharedPreferences == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        String string = sharedPreferences.getString("ofo_nudge_data", "{\"enabled_cities\":\"\",\"radius\":1000,\"half_card_max_count\":1,\"should_exclude_home_work\":true}");
        if (string == null) {
            string = "";
        }
        try {
            kotlin.k kVar = Result.b;
            Object objA = in.swiggy.android.tejas.commons.utils.a.a().a(string, u.class);
            objA.getClass();
            this.f68114f = (u) objA;
            failure = Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA == null) {
            return;
        }
        this.f68114f = new u(0);
        in.swiggy.android.commons.utils.w.l("OFOUtil", thA);
    }
}
