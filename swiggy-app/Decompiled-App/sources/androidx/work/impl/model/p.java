package androidx.work.impl.model;

import android.app.ApplicationExitInfo;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import com.facebook.HttpMethod;
import com.facebook.LoggingBehavior;
import com.google.mlkit.genai.common.GenAiException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements androidx.arch.core.util.a, com.facebook.internal.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12640a;

    public /* synthetic */ p(int i2) {
        this.f12640a = i2;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo a(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* synthetic */ void e() {
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ void g(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void h(Object obj, String str, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void j() {
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ void k() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.arch.core.util.a
    /* JADX INFO: renamed from: apply */
    public Object mo2apply(Object obj) {
        ArrayList arrayList = null;
        switch (this.f12640a) {
            case 0:
                List list = (List) obj;
                if (list != null) {
                    List list2 = list;
                    arrayList = new ArrayList(b0.q(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((r) it.next()).a());
                    }
                }
                return arrayList;
            default:
                String str = RemoteWorkManagerClient.f12849j;
                return null;
        }
    }

    @Override // com.facebook.internal.g
    public void b(boolean z) {
        HashSet hashSet;
        HashSet hashSetG;
        int i2 = 1;
        switch (this.f12640a) {
            case 16:
                com.facebook.k kVar = com.facebook.k.f16347a;
                if (z) {
                    in.swiggy.android.commons.utils.c.Y();
                }
                break;
            case 17:
                com.facebook.k kVar2 = com.facebook.k.f16347a;
                if (z && !com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.j.class)) {
                    try {
                        com.facebook.internal.q.f16326e.add(new com.facebook.appevents.i());
                        com.facebook.internal.q.d();
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.j.class);
                        return;
                    }
                    break;
                }
                break;
            case 18:
                com.facebook.k kVar3 = com.facebook.k.f16347a;
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (z && !com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.aam.a.class)) {
                    try {
                        try {
                            com.facebook.k.c().execute(new androidx.camera.camera2.internal.i(3));
                        } catch (Exception unused) {
                            com.facebook.k kVar4 = com.facebook.k.f16347a;
                            return;
                        }
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.aam.a.class);
                        return;
                    }
                    break;
                }
                break;
            case 20:
                if (z) {
                    com.facebook.appevents.integrity.a aVar = com.facebook.appevents.integrity.a.f16118a;
                    Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
                    if (!set.contains(com.facebook.appevents.integrity.a.class)) {
                        try {
                            if (!com.facebook.appevents.integrity.a.b) {
                                com.facebook.appevents.integrity.a aVar2 = com.facebook.appevents.integrity.a.f16118a;
                                if (!set.contains(aVar2)) {
                                    try {
                                        com.facebook.internal.o oVarK = com.facebook.internal.q.k(com.facebook.k.b(), false);
                                        if (oVarK != null) {
                                            JSONArray jSONArray = oVarK.r;
                                            HashSet hashSet2 = null;
                                            if (!set.contains(aVar2)) {
                                                try {
                                                    try {
                                                        hashSet = com.facebook.internal.x.G(jSONArray);
                                                        if (hashSet == null) {
                                                            hashSet = new HashSet();
                                                        }
                                                    } catch (Exception unused2) {
                                                        hashSet = new HashSet();
                                                    }
                                                    hashSet2 = hashSet;
                                                } catch (Throwable th3) {
                                                    com.facebook.internal.instrument.crashshield.a.a(th3, aVar2);
                                                }
                                            }
                                            com.facebook.appevents.integrity.a.f16119c = hashSet2;
                                            break;
                                        }
                                    } catch (Throwable th4) {
                                        com.facebook.internal.instrument.crashshield.a.a(th4, aVar2);
                                    }
                                }
                                com.facebook.appevents.integrity.a.b = !com.facebook.appevents.integrity.a.f16119c.isEmpty();
                            }
                        } catch (Throwable th5) {
                            com.facebook.internal.instrument.crashshield.a.a(th5, com.facebook.appevents.integrity.a.class);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 21:
                if (z) {
                    com.facebook.appevents.iap.r.a();
                }
                break;
            case 22:
                if (z) {
                    com.facebook.appevents.integrity.h hVar = com.facebook.appevents.integrity.h.f16135a;
                    Set set2 = com.facebook.internal.instrument.crashshield.a.f16296a;
                    if (!set2.contains(com.facebook.appevents.integrity.h.class)) {
                        try {
                            if (!com.facebook.appevents.integrity.h.b) {
                                com.facebook.appevents.integrity.h hVar2 = com.facebook.appevents.integrity.h.f16135a;
                                if (!set2.contains(hVar2)) {
                                    try {
                                        com.facebook.internal.o oVarK2 = com.facebook.internal.q.k(com.facebook.k.b(), false);
                                        if (oVarK2 != null) {
                                            hVar2.a(oVarK2.q);
                                            break;
                                        }
                                    } catch (Throwable th6) {
                                        com.facebook.internal.instrument.crashshield.a.a(th6, hVar2);
                                    }
                                }
                                com.facebook.appevents.integrity.h.b = (com.facebook.appevents.integrity.h.f16136c.isEmpty() && com.facebook.appevents.integrity.h.f16137d.isEmpty()) ? false : true;
                            }
                        } catch (Throwable th7) {
                            com.facebook.internal.instrument.crashshield.a.a(th7, com.facebook.appevents.integrity.h.class);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 23:
                if (z) {
                    com.facebook.appevents.integrity.e eVar = com.facebook.appevents.integrity.e.f16127a;
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.integrity.e.class)) {
                        try {
                            com.facebook.appevents.integrity.e.b = true;
                            com.facebook.appevents.integrity.e.f16127a.a();
                        } catch (Throwable th8) {
                            com.facebook.internal.instrument.crashshield.a.a(th8, com.facebook.appevents.integrity.e.class);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 24:
                if (z) {
                    Set set3 = com.facebook.internal.instrument.crashshield.a.f16296a;
                    if (!set3.contains(com.facebook.appevents.integrity.d.class)) {
                        try {
                            com.facebook.appevents.integrity.d dVar = com.facebook.appevents.integrity.d.f16124a;
                            if (!set3.contains(dVar)) {
                                try {
                                    com.facebook.internal.o oVarK3 = com.facebook.internal.q.k(com.facebook.k.b(), false);
                                    if (oVarK3 != null) {
                                        com.facebook.appevents.integrity.d.f16125c = oVarK3.f16321m;
                                        break;
                                    }
                                } catch (Throwable th9) {
                                    com.facebook.internal.instrument.crashshield.a.a(th9, dVar);
                                }
                            }
                            if (com.facebook.appevents.integrity.d.f16125c != null) {
                                com.facebook.appevents.integrity.d.b = true;
                            }
                        } catch (Throwable th10) {
                            com.facebook.internal.instrument.crashshield.a.a(th10, com.facebook.appevents.integrity.d.class);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 25:
                if (z) {
                    com.facebook.appevents.integrity.b bVar = com.facebook.appevents.integrity.b.f16120a;
                    Set set4 = com.facebook.internal.instrument.crashshield.a.f16296a;
                    if (!set4.contains(com.facebook.appevents.integrity.b.class)) {
                        try {
                            com.facebook.appevents.integrity.b bVar2 = com.facebook.appevents.integrity.b.f16120a;
                            if (!set4.contains(bVar2)) {
                                try {
                                    com.facebook.internal.o oVarK4 = com.facebook.internal.q.k(com.facebook.k.b(), false);
                                    if (oVarK4 != null && (hashSetG = com.facebook.internal.x.G(oVarK4.n)) != null) {
                                        com.facebook.appevents.integrity.b.f16121c = hashSetG;
                                    }
                                } catch (Throwable th11) {
                                    com.facebook.internal.instrument.crashshield.a.a(th11, bVar2);
                                }
                            }
                            HashSet hashSet3 = com.facebook.appevents.integrity.b.f16121c;
                            if (hashSet3 != null && !hashSet3.isEmpty()) {
                                com.facebook.appevents.integrity.b.b = true;
                            }
                        } catch (Throwable th12) {
                            com.facebook.internal.instrument.crashshield.a.a(th12, com.facebook.appevents.integrity.b.class);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 26:
                if (z) {
                    com.facebook.appevents.integrity.f fVar = com.facebook.appevents.integrity.f.f16130a;
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.integrity.f.class)) {
                        try {
                            com.facebook.appevents.integrity.f.f16130a.a();
                            if (!com.facebook.appevents.integrity.f.f16131c.isEmpty()) {
                                com.facebook.appevents.integrity.f.b = true;
                            }
                        } catch (Throwable th13) {
                            com.facebook.internal.instrument.crashshield.a.a(th13, com.facebook.appevents.integrity.f.class);
                            return;
                        }
                        break;
                    }
                }
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (z) {
                    com.facebook.appevents.integrity.g gVar = com.facebook.appevents.integrity.g.f16132a;
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.integrity.g.class)) {
                        try {
                            com.facebook.appevents.integrity.g.f16132a.a();
                            if (com.facebook.appevents.integrity.g.f16133c.isEmpty() && com.facebook.appevents.integrity.g.f16134d.isEmpty()) {
                                com.facebook.appevents.integrity.g.b = false;
                            } else {
                                com.facebook.appevents.integrity.g.b = true;
                            }
                        } catch (Throwable th14) {
                            com.facebook.internal.instrument.crashshield.a.a(th14, com.facebook.appevents.integrity.g.class);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 28:
                if (z) {
                    try {
                        com.facebook.p pVar = new com.facebook.p(null, com.facebook.k.b().concat("/cloudbridge_settings"), null, HttpMethod.GET, new com.facebook.n(i2));
                        com.moengage.pushbase.a aVar3 = com.facebook.internal.r.f16328d;
                        com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "com.facebook.appevents.cloudbridge.c", " \n\nCreating Graph Request: \n=============\n%s\n\n ", pVar);
                        pVar.d();
                    } catch (JSONException e2) {
                        com.moengage.pushbase.a aVar4 = com.facebook.internal.r.f16328d;
                        com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "com.facebook.appevents.cloudbridge.c", " \n\nGraph Request Exception: \n=============\n%s\n\n ", kotlin.e.b(e2));
                        return;
                    }
                }
                break;
            default:
                if (z) {
                    com.facebook.appevents.gps.ara.c.b();
                }
                break;
        }
    }
}
