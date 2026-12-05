package in.swiggy.android.mvvm.home.viewmodel;

import android.app.Application;
import android.content.SharedPreferences;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$getOrStoreLaunchHeaders$3", f = "HomeActivityViewModel.kt", l = {4483, 4485, 4489}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$getOrStoreLaunchHeaders$3 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f57718a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f57719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.launch.model.network.d f57721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f57722f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$getOrStoreLaunchHeaders$3(in.swiggy.android.tejas.feature.launch.model.network.d dVar, w wVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f57721e = dVar;
        this.f57722f = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$getOrStoreLaunchHeaders$3(this.f57721e, this.f57722f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$getOrStoreLaunchHeaders$3) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068 A[PHI: r0 r15
  0x0068: PHI (r0v3 java.lang.String) = (r0v2 java.lang.String), (r0v14 java.lang.String) binds: [B:19:0x0056, B:23:0x0066] A[DONT_GENERATE, DONT_INLINE]
  0x0068: PHI (r15v10 java.lang.String) = (r15v5 java.lang.String), (r15v14 java.lang.String) binds: [B:19:0x0056, B:23:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00be  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:52:0x0120  */
    /* JADX WARN: Code duplicated, block: B:55:0x012e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0140  */
    /* JADX WARN: Code duplicated, block: B:65:0x0151  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        if (r15 == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        if (r15 == r1) goto L64;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String strD;
        String str;
        String strF;
        String str2;
        String str3;
        String strC;
        String str4;
        in.swiggy.android.nux.utils.c cVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String strE;
        String strB;
        in.swiggy.android.tejas.feature.launch.model.network.d dVarA;
        String id;
        String str5;
        String str6;
        String str7;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57720d;
        in.swiggy.android.tejas.feature.launch.model.network.d dVar = this.f57721e;
        w wVar = this.f57722f;
        if (i2 == 0) {
            kotlin.l.b(obj);
            strD = dVar.getAppSetId();
            if (strD.length() == 0) {
                in.swiggy.android.nux.utils.c cVar2 = wVar.f57860f;
                this.f57720d = 1;
                obj = cVar2.b();
            } else {
                str = strD;
                strF = dVar.getFirebaseId();
                if (strF.length() == 0) {
                    in.swiggy.android.nux.utils.c cVar3 = wVar.f57860f;
                    this.f57718a = str;
                    this.f57720d = 2;
                    obj = cVar3.d(this);
                } else {
                    str2 = strF;
                    str3 = str;
                    strC = dVar.getAndroidId();
                    if (strC.length() == 0) {
                        strC = wVar.f57860f.a();
                    }
                    str4 = strC;
                    cVar = wVar.f57860f;
                    this.f57718a = str3;
                    this.b = str2;
                    this.f57719c = str4;
                    this.f57720d = 3;
                    if (((Boolean) cVar.f61020e.getF87262a()).booleanValue()) {
                        HashMap map = new HashMap();
                        if (dVar.getAppsFlyerId().length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        map.put("appsflyer", String.valueOf(z));
                        if (dVar.getAdvertisingId().length() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        map.put("advertising", String.valueOf(z2));
                        if (dVar.getFirebaseId().length() == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        map.put(RemoteConfigComponent.DEFAULT_NAMESPACE, String.valueOf(z3));
                        if (dVar.getAppSetId().length() == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        map.put("appset", String.valueOf(z4));
                        map.put("android", String.valueOf(dVar.getAndroidId().length() == 0));
                        ((in.swiggy.android.analytics.newrelic.b) cVar.f61019d.get()).a("launch_header_event", map);
                        strE = dVar.getAppsFlyerId();
                        if (strE.length() == 0) {
                            strE = cVar.c();
                        }
                        strB = dVar.getAdvertisingId();
                        if (strB.length() == 0) {
                            Application application = cVar.f61017a;
                            strB = "";
                            application.getClass();
                            id = AdvertisingIdClient.getAdvertisingIdInfo(application).getId();
                            if (id != null) {
                                strB = id;
                            }
                        }
                        dVarA = in.swiggy.android.tejas.feature.launch.model.network.d.a(dVar, strE, strB);
                    } else {
                        dVarA = dVar;
                    }
                    if (dVarA != coroutineSingletons) {
                        str5 = str3;
                        str6 = str2;
                        str7 = str4;
                        obj = dVarA;
                        in.swiggy.android.tejas.feature.launch.model.network.d dVar2 = (in.swiggy.android.tejas.feature.launch.model.network.d) obj;
                        SharedPreferences sharedPreferencesZ4 = wVar.Z4();
                        String strE2 = dVar2.getAppsFlyerId();
                        String strB2 = dVar2.getAdvertisingId();
                        strE2.getClass();
                        strB2.getClass();
                        str6.getClass();
                        str5.getClass();
                        str7.getClass();
                        sharedPreferencesZ4.edit().putString("launch_headers", kotlin.jvm.internal.m.t().c(new in.swiggy.android.tejas.feature.launch.model.network.d(strE2, strB2, str6, str5, str7))).apply();
                        return Unit.f87273a;
                    }
                }
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 == 2) {
                str = this.f57718a;
                kotlin.l.b(obj);
                strF = (String) obj;
                str2 = strF;
                str3 = str;
                strC = dVar.getAndroidId();
                if (strC.length() == 0) {
                    strC = wVar.f57860f.a();
                }
                str4 = strC;
                cVar = wVar.f57860f;
                this.f57718a = str3;
                this.b = str2;
                this.f57719c = str4;
                this.f57720d = 3;
                if (((Boolean) cVar.f61020e.getF87262a()).booleanValue()) {
                    dVarA = dVar;
                } else {
                    HashMap map2 = new HashMap();
                    if (dVar.getAppsFlyerId().length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    map2.put("appsflyer", String.valueOf(z));
                    if (dVar.getAdvertisingId().length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    map2.put("advertising", String.valueOf(z2));
                    if (dVar.getFirebaseId().length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    map2.put(RemoteConfigComponent.DEFAULT_NAMESPACE, String.valueOf(z3));
                    if (dVar.getAppSetId().length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    map2.put("appset", String.valueOf(z4));
                    map2.put("android", String.valueOf(dVar.getAndroidId().length() == 0));
                    ((in.swiggy.android.analytics.newrelic.b) cVar.f61019d.get()).a("launch_header_event", map2);
                    strE = dVar.getAppsFlyerId();
                    if (strE.length() == 0) {
                        strE = cVar.c();
                    }
                    strB = dVar.getAdvertisingId();
                    if (strB.length() == 0) {
                        Application application2 = cVar.f61017a;
                        strB = "";
                        application2.getClass();
                        try {
                            id = AdvertisingIdClient.getAdvertisingIdInfo(application2).getId();
                            if (id != null) {
                                strB = id;
                            }
                        } catch (Exception e2) {
                            in.swiggy.android.commons.utils.w.d(e2.getMessage());
                        }
                    }
                    dVarA = in.swiggy.android.tejas.feature.launch.model.network.d.a(dVar, strE, strB);
                }
                if (dVarA != coroutineSingletons) {
                    str5 = str3;
                    str6 = str2;
                    str7 = str4;
                    obj = dVarA;
                }
                return coroutineSingletons;
            }
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str8 = this.f57719c;
            String str9 = this.b;
            String str10 = this.f57718a;
            kotlin.l.b(obj);
            str5 = str10;
            str7 = str8;
            str6 = str9;
        }
        in.swiggy.android.tejas.feature.launch.model.network.d dVar3 = (in.swiggy.android.tejas.feature.launch.model.network.d) obj;
        SharedPreferences sharedPreferencesZ5 = wVar.Z4();
        String strE3 = dVar3.getAppsFlyerId();
        String strB3 = dVar3.getAdvertisingId();
        strE3.getClass();
        strB3.getClass();
        str6.getClass();
        str5.getClass();
        str7.getClass();
        sharedPreferencesZ5.edit().putString("launch_headers", kotlin.jvm.internal.m.t().c(new in.swiggy.android.tejas.feature.launch.model.network.d(strE3, strB3, str6, str5, str7))).apply();
        return Unit.f87273a;
        strD = (String) obj;
        str = strD;
        strF = dVar.getFirebaseId();
        if (strF.length() == 0) {
            in.swiggy.android.nux.utils.c cVar4 = wVar.f57860f;
            this.f57718a = str;
            this.f57720d = 2;
            obj = cVar4.d(this);
        } else {
            str2 = strF;
            str3 = str;
            strC = dVar.getAndroidId();
            if (strC.length() == 0) {
                strC = wVar.f57860f.a();
            }
            str4 = strC;
            cVar = wVar.f57860f;
            this.f57718a = str3;
            this.b = str2;
            this.f57719c = str4;
            this.f57720d = 3;
            if (((Boolean) cVar.f61020e.getF87262a()).booleanValue()) {
                dVarA = dVar;
            } else {
                HashMap map3 = new HashMap();
                if (dVar.getAppsFlyerId().length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                map3.put("appsflyer", String.valueOf(z));
                if (dVar.getAdvertisingId().length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                map3.put("advertising", String.valueOf(z2));
                if (dVar.getFirebaseId().length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                map3.put(RemoteConfigComponent.DEFAULT_NAMESPACE, String.valueOf(z3));
                if (dVar.getAppSetId().length() == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                map3.put("appset", String.valueOf(z4));
                map3.put("android", String.valueOf(dVar.getAndroidId().length() == 0));
                ((in.swiggy.android.analytics.newrelic.b) cVar.f61019d.get()).a("launch_header_event", map3);
                strE = dVar.getAppsFlyerId();
                if (strE.length() == 0) {
                    strE = cVar.c();
                }
                strB = dVar.getAdvertisingId();
                if (strB.length() == 0) {
                    Application application3 = cVar.f61017a;
                    strB = "";
                    application3.getClass();
                    id = AdvertisingIdClient.getAdvertisingIdInfo(application3).getId();
                    if (id != null) {
                        strB = id;
                    }
                }
                dVarA = in.swiggy.android.tejas.feature.launch.model.network.d.a(dVar, strE, strB);
            }
            if (dVarA != coroutineSingletons) {
                str5 = str3;
                str6 = str2;
                str7 = str4;
                obj = dVarA;
                in.swiggy.android.tejas.feature.launch.model.network.d dVar4 = (in.swiggy.android.tejas.feature.launch.model.network.d) obj;
                SharedPreferences sharedPreferencesZ6 = wVar.Z4();
                String strE4 = dVar4.getAppsFlyerId();
                String strB4 = dVar4.getAdvertisingId();
                strE4.getClass();
                strB4.getClass();
                str6.getClass();
                str5.getClass();
                str7.getClass();
                sharedPreferencesZ6.edit().putString("launch_headers", kotlin.jvm.internal.m.t().c(new in.swiggy.android.tejas.feature.launch.model.network.d(strE4, strB4, str6, str5, str7))).apply();
                return Unit.f87273a;
            }
        }
        return coroutineSingletons;
    }
}
