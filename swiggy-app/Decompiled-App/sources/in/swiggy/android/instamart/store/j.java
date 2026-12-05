package in.swiggy.android.instamart.store;

import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import java.io.Serializable;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.q;
import okhttp3.internal._UtilCommonKt;
import org.mobilenativefoundation.store.store5.n;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.api.b f54140a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.a f54141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f54142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f54143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public org.mobilenativefoundation.store.store5.impl.c f54144f;

    public j(in.swiggy.android.instamart.api.b bVar, IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f54140a = bVar;
        this.b = iFeatureFlags;
        this.f54143e = kotlinx.coroutines.sync.d.a();
    }

    public final org.mobilenativefoundation.store.store5.impl.c a(in.swiggy.android.instamart.api.b bVar) {
        String value = this.b.getValue("presearch_cache_duration");
        if (value == null) {
            value = "300000";
        }
        long longOrDefault = _UtilCommonKt.toLongOrDefault(value, Long.parseLong("300000"));
        long j2 = org.mobilenativefoundation.store.store5.e.f90509h;
        long jK0 = com.google.android.play.core.appupdate.b.K0(longOrDefault, DurationUnit.MILLISECONDS);
        if (!kotlin.time.f.d(j2, j2)) {
            defpackage.e.f("Cannot set expireAfterWrite with expireAfterAccess already set");
            return null;
        }
        org.mobilenativefoundation.store.store5.e eVar = new org.mobilenativefoundation.store.store5.e(jK0, j2, -1L);
        org.mobilenativefoundation.store.store5.impl.a aVar = new org.mobilenativefoundation.store.store5.impl.a(new io.github.jamsesso.jsonlogic.evaluator.b(new org.mobilenativefoundation.store.store5.a(new org.mobilenativefoundation.store.store5.a(new InstamartSearchStoreManager$createStore$1(this, bVar, null), 1), 0)));
        aVar.b = eVar;
        return aVar.a();
    }

    public final Boolean b() {
        dagger.a aVar = this.f54141c;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar.get())).a();
        IFeatureFlags iFeatureFlags = this.b;
        iFeatureFlags.getClass();
        appTypeA.getClass();
        return Boolean.valueOf(in.swiggy.android.restaurantlistingpage.repeatitems.e.v(iFeatureFlags, appTypeA));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:64:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0105  */
    /* JADX WARN: Code duplicated, block: B:68:0x0115 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a5, code lost:
    
        if (r10 == r1) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(in.swiggy.android.instamart.models.i iVar, ContinuationImpl continuationImpl) throws UnknownHostException {
        InstamartSearchStoreManager$getAPIResponse$1 instamartSearchStoreManager$getAPIResponse$1;
        boolean zBooleanValue;
        String str;
        int i2;
        int i3;
        Object objE;
        Object objA;
        in.swiggy.android.instamart.models.i iVar2;
        int i4;
        in.swiggy.android.instamart.models.i iVar3;
        int i5;
        Object objE2;
        if (continuationImpl instanceof InstamartSearchStoreManager$getAPIResponse$1) {
            instamartSearchStoreManager$getAPIResponse$1 = (InstamartSearchStoreManager$getAPIResponse$1) continuationImpl;
            int i6 = instamartSearchStoreManager$getAPIResponse$1.f54116f;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                instamartSearchStoreManager$getAPIResponse$1.f54116f = i6 - Integer.MIN_VALUE;
            } else {
                instamartSearchStoreManager$getAPIResponse$1 = new InstamartSearchStoreManager$getAPIResponse$1(this, continuationImpl);
            }
        } else {
            instamartSearchStoreManager$getAPIResponse$1 = new InstamartSearchStoreManager$getAPIResponse$1(this, continuationImpl);
        }
        Object objB = instamartSearchStoreManager$getAPIResponse$1.f54114d;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i7 = instamartSearchStoreManager$getAPIResponse$1.f54116f;
        in.swiggy.android.instamart.api.b bVar = this.f54140a;
        switch (i7) {
            case 0:
                kotlin.l.b(objB);
                instamartSearchStoreManager$getAPIResponse$1.f54112a = iVar;
                instamartSearchStoreManager$getAPIResponse$1.f54116f = 1;
                objB = b();
                if (objB != obj) {
                    zBooleanValue = ((Boolean) objB).booleanValue();
                    str = iVar.f54006f;
                    if (str != null || StringsKt.T(str)) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    i3 = i2 ^ 1;
                    if (i2 != 0 || iVar.f54010j != null) {
                        instamartSearchStoreManager$getAPIResponse$1.f54112a = null;
                        instamartSearchStoreManager$getAPIResponse$1.b = zBooleanValue;
                        instamartSearchStoreManager$getAPIResponse$1.f54113c = i3;
                        instamartSearchStoreManager$getAPIResponse$1.f54116f = 2;
                        objE = e(bVar, iVar, instamartSearchStoreManager$getAPIResponse$1);
                        if (objE != obj) {
                            return objE;
                        }
                    } else if (zBooleanValue) {
                        instamartSearchStoreManager$getAPIResponse$1.f54112a = iVar;
                        instamartSearchStoreManager$getAPIResponse$1.b = zBooleanValue;
                        instamartSearchStoreManager$getAPIResponse$1.f54113c = i3;
                        instamartSearchStoreManager$getAPIResponse$1.f54116f = 3;
                        objB = f(bVar, instamartSearchStoreManager$getAPIResponse$1);
                        if (objB != obj) {
                            iVar3 = iVar;
                            i5 = i3;
                            instamartSearchStoreManager$getAPIResponse$1.f54112a = null;
                            instamartSearchStoreManager$getAPIResponse$1.b = zBooleanValue;
                            instamartSearchStoreManager$getAPIResponse$1.f54113c = i5;
                            instamartSearchStoreManager$getAPIResponse$1.f54116f = 4;
                            objB = org.mobilenativefoundation.store.store5.impl.extensions.a.a((org.mobilenativefoundation.store.store5.f) objB, iVar3, instamartSearchStoreManager$getAPIResponse$1);
                        }
                    } else {
                        instamartSearchStoreManager$getAPIResponse$1.f54112a = iVar;
                        instamartSearchStoreManager$getAPIResponse$1.b = zBooleanValue;
                        instamartSearchStoreManager$getAPIResponse$1.f54113c = i3;
                        instamartSearchStoreManager$getAPIResponse$1.f54116f = 5;
                        org.mobilenativefoundation.store.store5.impl.c cVar = this.f54144f;
                        if (cVar == null || (objA = cVar.a()) != obj) {
                            objA = Unit.f87273a;
                        }
                        if (objA != obj) {
                            iVar2 = iVar;
                            i4 = i3;
                            instamartSearchStoreManager$getAPIResponse$1.f54112a = null;
                            instamartSearchStoreManager$getAPIResponse$1.b = zBooleanValue;
                            instamartSearchStoreManager$getAPIResponse$1.f54113c = i4;
                            instamartSearchStoreManager$getAPIResponse$1.f54116f = 6;
                            objE2 = e(bVar, iVar2, instamartSearchStoreManager$getAPIResponse$1);
                            if (objE2 != obj) {
                                return objE2;
                            }
                        }
                    }
                    break;
                }
                return obj;
            case 1:
                iVar = instamartSearchStoreManager$getAPIResponse$1.f54112a;
                kotlin.l.b(objB);
                zBooleanValue = ((Boolean) objB).booleanValue();
                str = iVar.f54006f;
                if (str != null) {
                    i2 = 1;
                } else {
                    i2 = 1;
                }
                i3 = i2 ^ 1;
                if (i2 != 0) {
                    instamartSearchStoreManager$getAPIResponse$1.f54112a = null;
                    instamartSearchStoreManager$getAPIResponse$1.b = zBooleanValue;
                    instamartSearchStoreManager$getAPIResponse$1.f54113c = i3;
                    instamartSearchStoreManager$getAPIResponse$1.f54116f = 2;
                    objE = e(bVar, iVar, instamartSearchStoreManager$getAPIResponse$1);
                    if (objE != obj) {
                        return objE;
                    }
                } else {
                    instamartSearchStoreManager$getAPIResponse$1.f54112a = null;
                    instamartSearchStoreManager$getAPIResponse$1.b = zBooleanValue;
                    instamartSearchStoreManager$getAPIResponse$1.f54113c = i3;
                    instamartSearchStoreManager$getAPIResponse$1.f54116f = 2;
                    objE = e(bVar, iVar, instamartSearchStoreManager$getAPIResponse$1);
                    if (objE != obj) {
                        return objE;
                    }
                }
                return obj;
            case 2:
                kotlin.l.b(objB);
                return objB;
            case 3:
                i5 = instamartSearchStoreManager$getAPIResponse$1.f54113c;
                zBooleanValue = instamartSearchStoreManager$getAPIResponse$1.b;
                iVar3 = instamartSearchStoreManager$getAPIResponse$1.f54112a;
                kotlin.l.b(objB);
                instamartSearchStoreManager$getAPIResponse$1.f54112a = null;
                instamartSearchStoreManager$getAPIResponse$1.b = zBooleanValue;
                instamartSearchStoreManager$getAPIResponse$1.f54113c = i5;
                instamartSearchStoreManager$getAPIResponse$1.f54116f = 4;
                objB = org.mobilenativefoundation.store.store5.impl.extensions.a.a((org.mobilenativefoundation.store.store5.f) objB, iVar3, instamartSearchStoreManager$getAPIResponse$1);
                break;
            case 4:
                kotlin.l.b(objB);
                kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) objB;
                dagger.a aVar = this.f54142d;
                if (aVar == null) {
                    Intrinsics.l("locationContext");
                    throw null;
                }
                in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a;
                in.swiggy.android.restaurantlistingpage.repeatitems.e.f62869a = false;
                in.swiggy.android.restaurantlistingpage.repeatitems.e.b = true;
                if (eVar != null) {
                    in.swiggy.android.restaurantlistingpage.repeatitems.e.f62870c = eVar;
                    in.swiggy.android.restaurantlistingpage.repeatitems.e.f62871d = System.currentTimeMillis();
                }
                return gVar;
            case 5:
                i4 = instamartSearchStoreManager$getAPIResponse$1.f54113c;
                zBooleanValue = instamartSearchStoreManager$getAPIResponse$1.b;
                iVar2 = instamartSearchStoreManager$getAPIResponse$1.f54112a;
                kotlin.l.b(objB);
                instamartSearchStoreManager$getAPIResponse$1.f54112a = null;
                instamartSearchStoreManager$getAPIResponse$1.b = zBooleanValue;
                instamartSearchStoreManager$getAPIResponse$1.f54113c = i4;
                instamartSearchStoreManager$getAPIResponse$1.f54116f = 6;
                objE2 = e(bVar, iVar2, instamartSearchStoreManager$getAPIResponse$1);
                if (objE2 != obj) {
                    return obj;
                }
                return objE2;
            case 6:
                kotlin.l.b(objB);
                return objB;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:65:0x010d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0114 A[Catch: Exception -> 0x0183, UnknownHostException -> 0x019c, TryCatch #0 {UnknownHostException -> 0x019c, blocks: (B:14:0x0038, B:89:0x0178, B:17:0x0043, B:66:0x010e, B:68:0x0114, B:70:0x0122, B:72:0x013a, B:73:0x0142, B:75:0x0150, B:76:0x0155, B:77:0x0156, B:79:0x015a, B:82:0x0160, B:84:0x0164, B:86:0x0168, B:91:0x0180, B:20:0x004e, B:62:0x00ea, B:58:0x00d7), top: B:106:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0122 A[Catch: Exception -> 0x0183, UnknownHostException -> 0x019c, TryCatch #0 {UnknownHostException -> 0x019c, blocks: (B:14:0x0038, B:89:0x0178, B:17:0x0043, B:66:0x010e, B:68:0x0114, B:70:0x0122, B:72:0x013a, B:73:0x0142, B:75:0x0150, B:76:0x0155, B:77:0x0156, B:79:0x015a, B:82:0x0160, B:84:0x0164, B:86:0x0168, B:91:0x0180, B:20:0x004e, B:62:0x00ea, B:58:0x00d7), top: B:106:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x013a A[Catch: Exception -> 0x0183, UnknownHostException -> 0x019c, TryCatch #0 {UnknownHostException -> 0x019c, blocks: (B:14:0x0038, B:89:0x0178, B:17:0x0043, B:66:0x010e, B:68:0x0114, B:70:0x0122, B:72:0x013a, B:73:0x0142, B:75:0x0150, B:76:0x0155, B:77:0x0156, B:79:0x015a, B:82:0x0160, B:84:0x0164, B:86:0x0168, B:91:0x0180, B:20:0x004e, B:62:0x00ea, B:58:0x00d7), top: B:106:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0150 A[Catch: Exception -> 0x0183, UnknownHostException -> 0x019c, TryCatch #0 {UnknownHostException -> 0x019c, blocks: (B:14:0x0038, B:89:0x0178, B:17:0x0043, B:66:0x010e, B:68:0x0114, B:70:0x0122, B:72:0x013a, B:73:0x0142, B:75:0x0150, B:76:0x0155, B:77:0x0156, B:79:0x015a, B:82:0x0160, B:84:0x0164, B:86:0x0168, B:91:0x0180, B:20:0x004e, B:62:0x00ea, B:58:0x00d7), top: B:106:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0156 A[Catch: Exception -> 0x0183, UnknownHostException -> 0x019c, TryCatch #0 {UnknownHostException -> 0x019c, blocks: (B:14:0x0038, B:89:0x0178, B:17:0x0043, B:66:0x010e, B:68:0x0114, B:70:0x0122, B:72:0x013a, B:73:0x0142, B:75:0x0150, B:76:0x0155, B:77:0x0156, B:79:0x015a, B:82:0x0160, B:84:0x0164, B:86:0x0168, B:91:0x0180, B:20:0x004e, B:62:0x00ea, B:58:0x00d7), top: B:106:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x015a A[Catch: Exception -> 0x0183, UnknownHostException -> 0x019c, TryCatch #0 {UnknownHostException -> 0x019c, blocks: (B:14:0x0038, B:89:0x0178, B:17:0x0043, B:66:0x010e, B:68:0x0114, B:70:0x0122, B:72:0x013a, B:73:0x0142, B:75:0x0150, B:76:0x0155, B:77:0x0156, B:79:0x015a, B:82:0x0160, B:84:0x0164, B:86:0x0168, B:91:0x0180, B:20:0x004e, B:62:0x00ea, B:58:0x00d7), top: B:106:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x015d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0160 A[Catch: Exception -> 0x0183, UnknownHostException -> 0x019c, TryCatch #0 {UnknownHostException -> 0x019c, blocks: (B:14:0x0038, B:89:0x0178, B:17:0x0043, B:66:0x010e, B:68:0x0114, B:70:0x0122, B:72:0x013a, B:73:0x0142, B:75:0x0150, B:76:0x0155, B:77:0x0156, B:79:0x015a, B:82:0x0160, B:84:0x0164, B:86:0x0168, B:91:0x0180, B:20:0x004e, B:62:0x00ea, B:58:0x00d7), top: B:106:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0163  */
    /* JADX WARN: Code duplicated, block: B:86:0x0168 A[Catch: Exception -> 0x0183, UnknownHostException -> 0x019c, TryCatch #0 {UnknownHostException -> 0x019c, blocks: (B:14:0x0038, B:89:0x0178, B:17:0x0043, B:66:0x010e, B:68:0x0114, B:70:0x0122, B:72:0x013a, B:73:0x0142, B:75:0x0150, B:76:0x0155, B:77:0x0156, B:79:0x015a, B:82:0x0160, B:84:0x0164, B:86:0x0168, B:91:0x0180, B:20:0x004e, B:62:0x00ea, B:58:0x00d7), top: B:106:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0177  */
    /* JADX WARN: Code duplicated, block: B:91:0x0180 A[Catch: Exception -> 0x0183, UnknownHostException -> 0x019c, TRY_LEAVE, TryCatch #0 {UnknownHostException -> 0x019c, blocks: (B:14:0x0038, B:89:0x0178, B:17:0x0043, B:66:0x010e, B:68:0x0114, B:70:0x0122, B:72:0x013a, B:73:0x0142, B:75:0x0150, B:76:0x0155, B:77:0x0156, B:79:0x015a, B:82:0x0160, B:84:0x0164, B:86:0x0168, B:91:0x0180, B:20:0x004e, B:62:0x00ea, B:58:0x00d7), top: B:106:0x0024 }] */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01aa, code lost:
    
        if (r12 == r1) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cb, code lost:
    
        if (r12 == r1) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0191, code lost:
    
        if (r12 == r1) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [in.swiggy.android.instamart.store.j] */
    /* JADX WARN: Type inference failed for: r11v0, types: [in.swiggy.android.instamart.models.i] */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [int] */
    /* JADX WARN: Type inference failed for: r11v16, types: [int] */
    /* JADX WARN: Type inference failed for: r11v17, types: [int] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v4, types: [in.swiggy.android.instamart.models.i] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [in.swiggy.android.instamart.models.i] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [in.swiggy.android.instamart.models.i] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [in.swiggy.android.instamart.models.i] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [in.swiggy.android.instamart.models.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [in.swiggy.android.instamart.models.i] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable d(in.swiggy.android.instamart.models.i iVar, ContinuationImpl continuationImpl) throws Throwable {
        InstamartSearchStoreManager$getAPIResponseWithCacheHit$1 instamartSearchStoreManager$getAPIResponseWithCacheHit$1;
        ?? r11;
        String str;
        int i2;
        int i3;
        ?? r5;
        Unit unitA;
        ?? r3;
        int i4;
        ?? r2;
        ?? r4;
        ?? r12;
        ?? r6;
        org.mobilenativefoundation.store.store5.m mVar;
        org.mobilenativefoundation.store.store5.j jVar;
        Throwable th;
        org.mobilenativefoundation.store.store5.i iVar2;
        boolean zE;
        dagger.a aVar;
        in.swiggy.koordinates.core.e eVar;
        if (continuationImpl instanceof InstamartSearchStoreManager$getAPIResponseWithCacheHit$1) {
            instamartSearchStoreManager$getAPIResponseWithCacheHit$1 = (InstamartSearchStoreManager$getAPIResponseWithCacheHit$1) continuationImpl;
            int i5 = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = i5 - Integer.MIN_VALUE;
            } else {
                instamartSearchStoreManager$getAPIResponseWithCacheHit$1 = new InstamartSearchStoreManager$getAPIResponseWithCacheHit$1(this, continuationImpl);
            }
        } else {
            instamartSearchStoreManager$getAPIResponseWithCacheHit$1 = new InstamartSearchStoreManager$getAPIResponseWithCacheHit$1(this, continuationImpl);
        }
        Object objC = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54119d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? BooleanValue = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f;
        ?? r7 = 2;
        in.swiggy.android.instamart.api.b bVar = this.f54140a;
        try {
            try {
                switch (BooleanValue) {
                    case 0:
                        kotlin.l.b(objC);
                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = iVar;
                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 1;
                        objC = b();
                        r11 = iVar;
                        if (objC != coroutineSingletons) {
                            BooleanValue = ((Boolean) objC).booleanValue();
                            str = r11.f54006f;
                            if (str != null || StringsKt.T(str)) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            i3 = i2 ^ 1;
                            if (i2 != 0 || r11.f54010j != null) {
                                instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = null;
                                instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = BooleanValue;
                                instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = i3;
                                instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 2;
                                objC = e(bVar, r11, instamartSearchStoreManager$getAPIResponseWithCacheHit$1);
                            } else if (BooleanValue != 0) {
                                try {
                                    instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = r11;
                                    instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = BooleanValue;
                                    instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = i3;
                                    instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 5;
                                    objC = f(bVar, instamartSearchStoreManager$getAPIResponseWithCacheHit$1);
                                    if (objC != coroutineSingletons) {
                                        r5 = r11;
                                        iVar = i3;
                                        BooleanValue = BooleanValue;
                                        q qVarB = ((org.mobilenativefoundation.store.store5.impl.c) ((org.mobilenativefoundation.store.store5.f) objC)).b(new org.mobilenativefoundation.store.store5.h(r5, true));
                                        InstamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1 instamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1 = new InstamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1(2, null);
                                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = r5;
                                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = BooleanValue;
                                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = iVar;
                                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 6;
                                        objC = kotlinx.coroutines.flow.i.l(qVarB, instamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1, instamartSearchStoreManager$getAPIResponseWithCacheHit$1);
                                        if (objC != coroutineSingletons) {
                                            r4 = r5;
                                            r6 = BooleanValue;
                                            r12 = iVar;
                                            mVar = (org.mobilenativefoundation.store.store5.m) objC;
                                            if (mVar instanceof org.mobilenativefoundation.store.store5.i) {
                                                iVar2 = (org.mobilenativefoundation.store.store5.i) mVar;
                                                zE = Intrinsics.e(iVar2.b, n.f90623a);
                                                aVar = this.f54142d;
                                                if (aVar == null) {
                                                    Intrinsics.l("locationContext");
                                                    throw null;
                                                }
                                                eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a;
                                                in.swiggy.android.restaurantlistingpage.repeatitems.e.f62869a = false;
                                                in.swiggy.android.restaurantlistingpage.repeatitems.e.b = true;
                                                if (eVar != null) {
                                                    in.swiggy.android.restaurantlistingpage.repeatitems.e.f62870c = eVar;
                                                    in.swiggy.android.restaurantlistingpage.repeatitems.e.f62871d = System.currentTimeMillis();
                                                }
                                                return new Pair(iVar2.b(), Boolean.valueOf(zE));
                                            }
                                            if (mVar instanceof org.mobilenativefoundation.store.store5.j) {
                                                jVar = (org.mobilenativefoundation.store.store5.j) mVar;
                                            } else {
                                                jVar = null;
                                            }
                                            if (jVar != null) {
                                                th = jVar.f90620a;
                                            } else {
                                                th = null;
                                            }
                                            if (th instanceof UnknownHostException) {
                                                throw th;
                                            }
                                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = r4;
                                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = r6;
                                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = r12;
                                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 7;
                                            objC = c(r4, instamartSearchStoreManager$getAPIResponseWithCacheHit$1);
                                            if (objC == coroutineSingletons) {
                                            }
                                            return new Pair(objC, Boolean.FALSE);
                                        }
                                    }
                                } catch (Exception unused) {
                                    r7 = r11;
                                    iVar = i3;
                                    instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = null;
                                    instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = BooleanValue;
                                    instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = iVar;
                                    instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 8;
                                    objC = c(r7, instamartSearchStoreManager$getAPIResponseWithCacheHit$1);
                                }
                            } else {
                                instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = r11;
                                instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = BooleanValue;
                                instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = i3;
                                instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 3;
                                org.mobilenativefoundation.store.store5.impl.c cVar = this.f54144f;
                                if (cVar == null || (unitA = cVar.a()) != coroutineSingletons) {
                                    unitA = Unit.f87273a;
                                }
                                if (unitA != coroutineSingletons) {
                                    r3 = r11;
                                    i4 = i3;
                                    r2 = BooleanValue;
                                    instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = null;
                                    instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = r2;
                                    instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = i4;
                                    instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 4;
                                    objC = e(bVar, r3, instamartSearchStoreManager$getAPIResponseWithCacheHit$1);
                                }
                            }
                            break;
                        }
                        return coroutineSingletons;
                    case 1:
                        in.swiggy.android.instamart.models.i iVar3 = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a;
                        kotlin.l.b(objC);
                        r11 = iVar3;
                        BooleanValue = ((Boolean) objC).booleanValue();
                        str = r11.f54006f;
                        if (str != null) {
                            i2 = 1;
                        } else {
                            i2 = 1;
                        }
                        i3 = i2 ^ 1;
                        if (i2 != 0) {
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = null;
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = BooleanValue;
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = i3;
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 2;
                            objC = e(bVar, r11, instamartSearchStoreManager$getAPIResponseWithCacheHit$1);
                            break;
                        } else {
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = null;
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = BooleanValue;
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = i3;
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 2;
                            objC = e(bVar, r11, instamartSearchStoreManager$getAPIResponseWithCacheHit$1);
                            break;
                        }
                        return coroutineSingletons;
                    case 2:
                        kotlin.l.b(objC);
                        return new Pair(objC, Boolean.FALSE);
                    case 3:
                        i4 = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c;
                        boolean z = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b;
                        in.swiggy.android.instamart.models.i iVar4 = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a;
                        kotlin.l.b(objC);
                        r2 = z;
                        r3 = iVar4;
                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = null;
                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = r2;
                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = i4;
                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 4;
                        objC = e(bVar, r3, instamartSearchStoreManager$getAPIResponseWithCacheHit$1);
                        break;
                    case 4:
                        kotlin.l.b(objC);
                        return new Pair(objC, Boolean.FALSE);
                    case 5:
                        iVar = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c;
                        BooleanValue = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b;
                        r5 = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a;
                        try {
                            kotlin.l.b(objC);
                            BooleanValue = BooleanValue;
                            r5 = r5;
                            iVar = iVar;
                            q qVarB2 = ((org.mobilenativefoundation.store.store5.impl.c) ((org.mobilenativefoundation.store.store5.f) objC)).b(new org.mobilenativefoundation.store.store5.h(r5, true));
                            InstamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1 instamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$2 = new InstamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$1(2, null);
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = r5;
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = BooleanValue;
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = iVar;
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 6;
                            objC = kotlinx.coroutines.flow.i.l(qVarB2, instamartSearchStoreManager$getAPIResponseWithCacheHit$terminalResponse$2, instamartSearchStoreManager$getAPIResponseWithCacheHit$1);
                            if (objC != coroutineSingletons) {
                                r4 = r5;
                                r6 = BooleanValue;
                                r12 = iVar;
                                mVar = (org.mobilenativefoundation.store.store5.m) objC;
                                if (mVar instanceof org.mobilenativefoundation.store.store5.i) {
                                    iVar2 = (org.mobilenativefoundation.store.store5.i) mVar;
                                    zE = Intrinsics.e(iVar2.b, n.f90623a);
                                    aVar = this.f54142d;
                                    if (aVar == null) {
                                        Intrinsics.l("locationContext");
                                        throw null;
                                    }
                                    eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a;
                                    in.swiggy.android.restaurantlistingpage.repeatitems.e.f62869a = false;
                                    in.swiggy.android.restaurantlistingpage.repeatitems.e.b = true;
                                    if (eVar != null) {
                                        in.swiggy.android.restaurantlistingpage.repeatitems.e.f62870c = eVar;
                                        in.swiggy.android.restaurantlistingpage.repeatitems.e.f62871d = System.currentTimeMillis();
                                    }
                                    return new Pair(iVar2.b(), Boolean.valueOf(zE));
                                }
                                if (mVar instanceof org.mobilenativefoundation.store.store5.j) {
                                    jVar = (org.mobilenativefoundation.store.store5.j) mVar;
                                } else {
                                    jVar = null;
                                }
                                if (jVar != null) {
                                    th = jVar.f90620a;
                                } else {
                                    th = null;
                                }
                                if (th instanceof UnknownHostException) {
                                    throw th;
                                }
                                instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = r4;
                                instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = r6;
                                instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = r12;
                                instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 7;
                                objC = c(r4, instamartSearchStoreManager$getAPIResponseWithCacheHit$1);
                                if (objC == coroutineSingletons) {
                                }
                                return new Pair(objC, Boolean.FALSE);
                            }
                        } catch (Exception unused2) {
                            r7 = r5;
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = null;
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = BooleanValue;
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = iVar;
                            instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 8;
                            objC = c(r7, instamartSearchStoreManager$getAPIResponseWithCacheHit$1);
                            break;
                        }
                        return coroutineSingletons;
                    case 6:
                        int i6 = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c;
                        boolean z2 = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b;
                        in.swiggy.android.instamart.models.i iVar5 = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a;
                        kotlin.l.b(objC);
                        r6 = z2;
                        r4 = iVar5;
                        r12 = i6;
                        mVar = (org.mobilenativefoundation.store.store5.m) objC;
                        if (mVar instanceof org.mobilenativefoundation.store.store5.i) {
                            iVar2 = (org.mobilenativefoundation.store.store5.i) mVar;
                            zE = Intrinsics.e(iVar2.b, n.f90623a);
                            aVar = this.f54142d;
                            if (aVar == null) {
                                Intrinsics.l("locationContext");
                                throw null;
                            }
                            eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a;
                            in.swiggy.android.restaurantlistingpage.repeatitems.e.f62869a = false;
                            in.swiggy.android.restaurantlistingpage.repeatitems.e.b = true;
                            if (eVar != null) {
                                in.swiggy.android.restaurantlistingpage.repeatitems.e.f62870c = eVar;
                                in.swiggy.android.restaurantlistingpage.repeatitems.e.f62871d = System.currentTimeMillis();
                            }
                            return new Pair(iVar2.b(), Boolean.valueOf(zE));
                        }
                        if (mVar instanceof org.mobilenativefoundation.store.store5.j) {
                            jVar = (org.mobilenativefoundation.store.store5.j) mVar;
                        } else {
                            jVar = null;
                        }
                        if (jVar != null) {
                            th = jVar.f90620a;
                        } else {
                            th = null;
                        }
                        if (th instanceof UnknownHostException) {
                            throw th;
                        }
                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a = r4;
                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b = r6;
                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c = r12;
                        instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54121f = 7;
                        objC = c(r4, instamartSearchStoreManager$getAPIResponseWithCacheHit$1);
                        if (objC == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return new Pair(objC, Boolean.FALSE);
                    case 7:
                        int i7 = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54118c;
                        boolean z3 = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.b;
                        in.swiggy.android.instamart.models.i iVar6 = instamartSearchStoreManager$getAPIResponseWithCacheHit$1.f54117a;
                        kotlin.l.b(objC);
                        return new Pair(objC, Boolean.FALSE);
                    case 8:
                        kotlin.l.b(objC);
                        return new Pair(objC, Boolean.FALSE);
                    default:
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (UnknownHostException e2) {
                throw e2;
            }
        } catch (Exception unused3) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object e(in.swiggy.android.instamart.api.b bVar, in.swiggy.android.instamart.models.i iVar, ContinuationImpl continuationImpl) throws UnknownHostException {
        InstamartSearchStoreManager$getActiveAPIResponse$1 instamartSearchStoreManager$getActiveAPIResponse$1;
        if (continuationImpl instanceof InstamartSearchStoreManager$getActiveAPIResponse$1) {
            instamartSearchStoreManager$getActiveAPIResponse$1 = (InstamartSearchStoreManager$getActiveAPIResponse$1) continuationImpl;
            int i2 = instamartSearchStoreManager$getActiveAPIResponse$1.f54124c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartSearchStoreManager$getActiveAPIResponse$1.f54124c = i2 - Integer.MIN_VALUE;
            } else {
                instamartSearchStoreManager$getActiveAPIResponse$1 = new InstamartSearchStoreManager$getActiveAPIResponse$1(this, continuationImpl);
            }
        } else {
            instamartSearchStoreManager$getActiveAPIResponse$1 = new InstamartSearchStoreManager$getActiveAPIResponse$1(this, continuationImpl);
        }
        Object objK = instamartSearchStoreManager$getActiveAPIResponse$1.f54123a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartSearchStoreManager$getActiveAPIResponse$1.f54124c;
        if (i3 == 0) {
            kotlin.l.b(objK);
            AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
            if (in.swiggy.android.apputils.network.f.d(this.b) && (in.swiggy.android.apputils.network.f.b() instanceof in.swiggy.android.apputils.network.b)) {
                throw new UnknownHostException("Network unavailable (guard)");
            }
            String strValueOf = String.valueOf(iVar.f54002a);
            String strValueOf2 = String.valueOf(iVar.b);
            String str = iVar.f54003c;
            String str2 = iVar.f54004d;
            String str3 = iVar.f54005e;
            String str4 = iVar.f54006f;
            String strValueOf3 = String.valueOf(iVar.f54007g);
            boolean zBooleanValue = iVar.f54008h.booleanValue();
            kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarA = bVar.a(strValueOf, strValueOf2, str, str2, str3, str4, strValueOf3, Boolean.valueOf(zBooleanValue), iVar.f54010j, "store-menu-pre-search-instamart");
            instamartSearchStoreManager$getActiveAPIResponse$1.f54124c = 1;
            objK = kotlinx.coroutines.flow.i.k(gVarA, instamartSearchStoreManager$getActiveAPIResponse$1);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objK);
        }
        return new kotlinx.coroutines.flow.j((Response) objK, 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(in.swiggy.android.instamart.api.b bVar, ContinuationImpl continuationImpl) {
        InstamartSearchStoreManager$getStore$1 instamartSearchStoreManager$getStore$1;
        kotlinx.coroutines.sync.c cVar;
        if (continuationImpl instanceof InstamartSearchStoreManager$getStore$1) {
            instamartSearchStoreManager$getStore$1 = (InstamartSearchStoreManager$getStore$1) continuationImpl;
            int i2 = instamartSearchStoreManager$getStore$1.f54128e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                instamartSearchStoreManager$getStore$1.f54128e = i2 - Integer.MIN_VALUE;
            } else {
                instamartSearchStoreManager$getStore$1 = new InstamartSearchStoreManager$getStore$1(this, continuationImpl);
            }
        } else {
            instamartSearchStoreManager$getStore$1 = new InstamartSearchStoreManager$getStore$1(this, continuationImpl);
        }
        Object obj = instamartSearchStoreManager$getStore$1.f54126c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = instamartSearchStoreManager$getStore$1.f54128e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            instamartSearchStoreManager$getStore$1.f54125a = bVar;
            cVar = this.f54143e;
            instamartSearchStoreManager$getStore$1.b = cVar;
            instamartSearchStoreManager$getStore$1.f54128e = 1;
            if (cVar.a(instamartSearchStoreManager$getStore$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlinx.coroutines.sync.c cVar2 = instamartSearchStoreManager$getStore$1.b;
            in.swiggy.android.instamart.api.b bVar2 = instamartSearchStoreManager$getStore$1.f54125a;
            kotlin.l.b(obj);
            cVar = cVar2;
            bVar = bVar2;
        }
        try {
            org.mobilenativefoundation.store.store5.impl.c cVarA = this.f54144f;
            if (cVarA == null) {
                cVarA = a(bVar);
                this.f54144f = cVarA;
            }
            return cVarA;
        } finally {
            cVar.e(null);
        }
    }
}
