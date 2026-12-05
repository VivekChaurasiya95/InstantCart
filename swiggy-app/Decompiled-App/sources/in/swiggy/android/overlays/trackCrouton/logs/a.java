package in.swiggy.android.overlays.trackCrouton.logs;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.home.viewmodel.t;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonOrderStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f61494a;
    public u1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f61495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f61496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f61497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile d f61498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile List f61499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile in.swiggy.android.overlays.trackCrouton.f f61500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile in.swiggy.android.overlays.trackCrouton.dataSource.a f61501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile i f61502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile String f61503k;

    public a(z zVar) {
        this.f61494a = zVar;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(null);
        this.f61495c = q0VarA;
        this.f61496d = q0VarA;
        this.f61499g = EmptyList.f87280a;
        this.f61503k = "DEFAULT_INIT";
    }

    public static void b(d dVar, in.swiggy.android.analytics.newrelic.b bVar) {
        dVar.getClass();
        kotlinx.serialization.properties.a aVar = kotlinx.serialization.properties.a.b;
        aVar.getClass();
        LinkedHashMap linkedHashMapA = aVar.a(d.Companion.serializer(), dVar);
        bVar.a("overlay_track_multi_crouton_log", linkedHashMapA);
        w.e("overlay_track_multi_crouton_log", linkedHashMapA.toString());
    }

    public final void a(d dVar, in.swiggy.android.analytics.newrelic.b bVar, d0 d0Var) {
        dVar.getClass();
        bVar.getClass();
        d0Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        i iVar = this.f61502j;
        if (iVar != null && Intrinsics.e(iVar.a(), dVar) && jCurrentTimeMillis - iVar.b() < 200) {
            return;
        }
        this.f61502j = new i(dVar, jCurrentTimeMillis);
        u1 u1Var = this.b;
        if (u1Var != null) {
            u1Var.e(null);
        }
        boolean z = dVar.f61508e;
        d dVar2 = this.f61498f;
        if (z) {
            if (dVar2 != null && !d.a(dVar2, null, 14319).equals(dVar)) {
                b(d.a(dVar2, "NOT_VISIBILITY_VISIBLE_CASE", 28671), bVar);
            }
            this.f61498f = null;
            b(dVar, bVar);
            return;
        }
        if (dVar2 != null && !dVar2.equals(dVar)) {
            b(d.a(dVar2, "NOT_VISIBILITY_INVISIBLE_CASE", 28671), bVar);
        }
        this.f61498f = dVar;
        this.b = n.w(d0Var, this.f61494a, null, new BaseTrackCroutonLogManager$processCroutonLogs$3(this, dVar, bVar, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0199  */
    /* JADX WARN: Code duplicated, block: B:114:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0142 A[EDGE_INSN: B:115:0x0142->B:78:0x0142 BREAK  A[LOOP:1: B:66:0x0122->B:79:0x0145], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0128  */
    /* JADX WARN: Code duplicated, block: B:70:0x0130  */
    /* JADX WARN: Code duplicated, block: B:71:0x0133  */
    /* JADX WARN: Code duplicated, block: B:74:0x0138  */
    /* JADX WARN: Code duplicated, block: B:75:0x013b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0145 A[LOOP:1: B:66:0x0122->B:79:0x0145, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x0150 A[EDGE_INSN: B:83:0x0150->B:104:0x0195 BREAK  A[LOOP:2: B:88:0x0160->B:120:0x0160]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0166  */
    /* JADX WARN: Code duplicated, block: B:95:0x017c  */
    /* JADX WARN: Code duplicated, block: B:97:0x017f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0186  */
    public final void c(String str, boolean z) {
        boolean z2;
        String strD;
        String str2;
        String str3;
        Iterator it;
        int i2;
        Iterator it2;
        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar;
        String lowerCase;
        String id;
        String str4;
        String str5;
        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar2;
        String str6;
        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar3;
        String str7;
        this.f61497e = z;
        if (!z) {
            this.f61503k = str;
        }
        e eVar = (e) this;
        List list = eVar.f61499g;
        in.swiggy.android.overlays.trackCrouton.f fVar = eVar.f61500h;
        if (list.isEmpty() || fVar == null) {
            return;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        Iterator it3 = list2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            in.swiggy.android.overlays.trackCrouton.dataSource.a aVar4 = (in.swiggy.android.overlays.trackCrouton.dataSource.a) next;
            if ((aVar4 != null ? aVar4.f61462f : null) == CroutonOrderStatus.ACTIVE) {
                arrayList.add(next);
            }
        }
        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar5 = eVar.f61501i;
        String id2 = aVar5 != null ? aVar5.f61463g.getId() : null;
        if (id2 == null) {
            id2 = "";
        }
        if (eVar.f61497e) {
            strD = "VISIBLE";
        } else if (arrayList.isEmpty()) {
            strD = "NO_ACTIVE_CROUTONS";
        } else if (!fVar.f61485e) {
            strD = "NOT_LOGGED_IN";
        } else if (!fVar.f61486f) {
            strD = "SPLASH_NOT_ENDED";
        } else if (id2.length() == 0) {
            strD = "NO_CURRENT_CROUTON";
        } else if (!id2.equals("FOOD") || fVar.f61490j) {
            if (id2.equals("FOOD")) {
                z2 = fVar.f61482a;
            } else {
                z2 = id2.equals("GIFTING") ? fVar.f61483c : fVar.b;
            }
            strD = !z2 ? defpackage.w.D("BL_GATE_FALSE(", id2, ")") : "UNKNOWN";
        } else {
            strD = "NOT_HOME_OR_FOOD_PAGE";
        }
        q0 q0Var = eVar.f61495c;
        boolean z3 = fVar.f61485e;
        String strB0 = CollectionsKt.b0(arrayList, CLConstants.SALT_DELIMETER, null, null, new t(5), 30);
        String strB1 = CollectionsKt.b0(arrayList, CLConstants.SALT_DELIMETER, null, null, new t(6), 30);
        String strB2 = CollectionsKt.b0(arrayList, CLConstants.SALT_DELIMETER, null, null, new t(7), 30);
        boolean z4 = eVar.f61497e;
        String str8 = fVar.f61484d;
        String strB3 = CollectionsKt.b0(list2, CLConstants.SALT_DELIMETER, null, null, new t(8), 30);
        String strB4 = CollectionsKt.b0(list2, CLConstants.SALT_DELIMETER, null, null, new t(9), 30);
        boolean z5 = fVar.f61486f;
        if (fVar.f61489i) {
            str3 = "LOCAL_CART_VISIBLE";
        } else {
            if (!fVar.f61487g) {
                if (fVar.f61488h) {
                    str3 = "GIFTING_CART_CROUTON_VISIBLE";
                } else {
                    str2 = "";
                }
                it = list.iterator();
                i2 = 0;
                while (true) {
                    if (it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    aVar2 = (in.swiggy.android.overlays.trackCrouton.dataSource.a) it.next();
                    if (aVar2 != null) {
                        str6 = aVar2.f61458a;
                    } else {
                        str6 = null;
                    }
                    aVar3 = eVar.f61501i;
                    if (aVar3 != null) {
                        str7 = aVar3.f61458a;
                    } else {
                        str7 = null;
                    }
                    if (Intrinsics.e(str6, str7)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                int i3 = i2;
                if (eVar.f61497e || !strD.equals("UNKNOWN")) {
                    str4 = "FALSE";
                    break;
                }
                it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        str4 = "FALSE";
                        break;
                    }
                    aVar = (in.swiggy.android.overlays.trackCrouton.dataSource.a) it2.next();
                    if (aVar != null || (str5 = aVar.f61465i) == null) {
                        lowerCase = null;
                    } else {
                        lowerCase = str5.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    }
                    if (aVar != null) {
                        id = aVar.f61463g.getId();
                    } else {
                        id = null;
                    }
                    if (lowerCase == null && e.f61517l.contains(lowerCase) && id != null) {
                        str4 = id;
                        break;
                    }
                }
                d dVar = new d(z3, strB0, strB1, strB2, z4, str8, strB3, strB4, z5, str2, i3, strD, "", str4, eVar.f61497e ? "" : eVar.f61503k);
                q0Var.getClass();
                q0Var.l(null, dVar);
            }
            str3 = "INSTAMART_CART_CROUTON_VISIBLE";
        }
        str2 = str3;
        it = list.iterator();
        i2 = 0;
        while (true) {
            if (it.hasNext()) {
                i2 = -1;
                break;
            }
            aVar2 = (in.swiggy.android.overlays.trackCrouton.dataSource.a) it.next();
            if (aVar2 != null) {
                str6 = aVar2.f61458a;
            } else {
                str6 = null;
            }
            aVar3 = eVar.f61501i;
            if (aVar3 != null) {
                str7 = aVar3.f61458a;
            } else {
                str7 = null;
            }
            if (Intrinsics.e(str6, str7)) {
                break;
                break;
            }
            i2++;
        }
        int i4 = i2;
        if (eVar.f61497e) {
            it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    str4 = "FALSE";
                    break;
                }
                aVar = (in.swiggy.android.overlays.trackCrouton.dataSource.a) it2.next();
                if (aVar != null) {
                    lowerCase = null;
                } else {
                    lowerCase = null;
                }
                if (aVar != null) {
                    id = aVar.f61463g.getId();
                } else {
                    id = null;
                }
                if (lowerCase == null) {
                }
            }
        } else {
            str4 = "FALSE";
            break;
        }
        d dVar2 = new d(z3, strB0, strB1, strB2, z4, str8, strB3, strB4, z5, str2, i4, strD, "", str4, eVar.f61497e ? "" : eVar.f61503k);
        q0Var.getClass();
        q0Var.l(null, dVar2);
    }
}
