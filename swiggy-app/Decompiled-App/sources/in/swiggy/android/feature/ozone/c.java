package in.swiggy.android.feature.ozone;

import androidx.concurrent.futures.q;
import com.facebook.appevents.j;
import com.moengage.core.internal.repository.e;
import in.swiggy.android.repositories.saveablecontexts.f;
import java.util.Date;
import java.util.HashMap;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.l;
import kotlin.reflect.k;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.sync.d;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes.dex */
public final class c implements in.swiggy.android.commons.ozone.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f49680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ k[] f49681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f49682j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f49683a;
    public final in.swiggy.android.tejas.ozone.usecase.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.ozone.usecase.a f49684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f49685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f49686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f49687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f49688g;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(c.class, "<v#0>");
        kotlin.jvm.internal.q.f87457a.getClass();
        f49681i = new k[]{mutablePropertyReference0Impl, new MutablePropertyReference0Impl(c.class, "<v#1>")};
        f49680h = new e();
        f49682j = c.class.getSimpleName();
    }

    public c(a aVar, in.swiggy.android.tejas.ozone.usecase.b bVar, in.swiggy.android.tejas.ozone.usecase.a aVar2, in.swiggy.android.repositories.interfaces.a aVar3, in.swiggy.android.analytics.newrelic.b bVar2) {
        aVar.getClass();
        aVar3.getClass();
        bVar2.getClass();
        this.f49683a = aVar;
        this.b = bVar;
        this.f49684c = aVar2;
        this.f49685d = aVar3;
        this.f49686e = bVar2;
        this.f49687f = d.a();
        w1 w1VarD = n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f49688g = n.a(g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
    }

    public final void a(String str) {
        if (this.f49683a.e()) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            n.w(this.f49688g, kotlinx.coroutines.scheduling.d.f88225a.plus(new androidx.compose.ui.text.font.n(a0.f87708a, 4)), null, new OzoneTokenFetchAndRefreshManager$fetchAndRefreshTokensUtil$1(this, str, null), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:63:0x00f5, B:65:0x00fc, B:67:0x0107, B:70:0x010e, B:35:0x0087, B:37:0x009a, B:54:0x00ce, B:57:0x00d5, B:59:0x00db, B:42:0x00a5, B:44:0x00ae, B:47:0x00b5), top: B:80:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0107 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:63:0x00f5, B:65:0x00fc, B:67:0x0107, B:70:0x010e, B:35:0x0087, B:37:0x009a, B:54:0x00ce, B:57:0x00d5, B:59:0x00db, B:42:0x00a5, B:44:0x00ae, B:47:0x00b5), top: B:80:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x011f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [in.swiggy.android.feature.ozone.c] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [in.swiggy.android.feature.ozone.OzoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1, kotlin.coroutines.d, kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.sync.a, kotlinx.coroutines.sync.c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r4v3, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r4v4, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object b(String str, ContinuationImpl continuationImpl) throws Throwable {
        ?? ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1;
        String str2;
        int i2;
        ?? r4;
        in.swiggy.android.commons.ozone.g gVar;
        ?? r2;
        Object objD;
        int i3;
        int i4;
        int i5;
        String strK;
        ?? r3;
        ?? r5;
        if (continuationImpl instanceof OzoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1) {
            OzoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1 ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$2 = (OzoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1) continuationImpl;
            int i6 = ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$2.f49653g;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$2.f49653g = i6 - Integer.MIN_VALUE;
                ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1 = ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$2;
            } else {
                ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1 = new OzoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1(this, continuationImpl);
            }
        } else {
            ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1 = new OzoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1(this, continuationImpl);
        }
        Object objE = ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49651e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i7 = ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49653g;
        in.swiggy.android.repositories.interfaces.a aVar = this.f49685d;
        a aVar2 = this.f49683a;
        try {
            try {
                if (i7 == 0) {
                    l.b(objE);
                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49648a = str;
                    ?? r6 = this.f49687f;
                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.b = r6;
                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49649c = 0;
                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49653g = 1;
                    if (r6.a(ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1) != coroutineSingletons) {
                        str2 = str;
                        i2 = 0;
                        r4 = r6;
                    }
                    return coroutineSingletons;
                }
                if (i7 != 1) {
                    if (i7 == 2) {
                        kotlinx.coroutines.sync.a aVar3 = ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.b;
                        l.b(objE);
                        r2 = aVar3;
                        gVar = (in.swiggy.android.commons.ozone.g) objE;
                        r5 = r2;
                        r4 = r5;
                        r4.e(null);
                        return gVar;
                    }
                    if (i7 == 3) {
                        int i8 = ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49650d;
                        int i9 = ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49649c;
                        kotlinx.coroutines.sync.a aVar4 = ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.b;
                        try {
                            l.b(objE);
                            i3 = i8;
                            i4 = i9;
                            r4 = aVar4;
                            i5 = i3;
                            gVar = (in.swiggy.android.commons.ozone.g) objE;
                            if (gVar instanceof in.swiggy.android.commons.ozone.e) {
                                aVar2.a();
                                strK = ((f) aVar).K();
                                if (strK != null && !StringsKt.T(strK)) {
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49648a = null;
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.b = r4;
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49649c = i4;
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49650d = i5;
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49653g = 4;
                                    objE = e(ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1);
                                    if (objE != coroutineSingletons) {
                                        r3 = r4;
                                    }
                                    return coroutineSingletons;
                                }
                            }
                            r4.e(null);
                            return gVar;
                        } catch (Throwable th) {
                            th = th;
                            ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1 = aVar4;
                            ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.e(null);
                            throw th;
                        }
                    }
                    if (i7 != 4) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlinx.coroutines.sync.a aVar5 = ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.b;
                    l.b(objE);
                    r3 = aVar5;
                    gVar = (in.swiggy.android.commons.ozone.g) objE;
                    r5 = r3;
                    r4 = r5;
                    r4.e(null);
                    return gVar;
                }
                int i10 = ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49649c;
                kotlinx.coroutines.sync.a aVar6 = ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.b;
                str2 = ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49648a;
                l.b(objE);
                i2 = i10;
                r4 = aVar6;
                gVar = in.swiggy.android.commons.ozone.b.f31901a;
                String string = aVar2.c().getString("refresh_token", null);
                String strB = aVar2.b();
                if (strB != null && !StringsKt.T(strB)) {
                    if (string != null) {
                        c(str2);
                        ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49648a = null;
                        ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.b = r4;
                        ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49649c = i2;
                        ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49650d = 0;
                        ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49653g = 3;
                        objD = d(string, ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1);
                        if (objD == coroutineSingletons) {
                            i3 = 0;
                            i4 = i2;
                            objE = objD;
                            r4 = r4;
                            i5 = i3;
                            gVar = (in.swiggy.android.commons.ozone.g) objE;
                            if (gVar instanceof in.swiggy.android.commons.ozone.e) {
                                aVar2.a();
                                strK = ((f) aVar).K();
                                if (strK != null) {
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49648a = null;
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.b = r4;
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49649c = i4;
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49650d = i5;
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49653g = 4;
                                    objE = e(ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1);
                                    if (objE != coroutineSingletons) {
                                        r3 = r4;
                                        gVar = (in.swiggy.android.commons.ozone.g) objE;
                                        r5 = r3;
                                    }
                                }
                            }
                        }
                        return coroutineSingletons;
                    }
                    r4.e(null);
                    return gVar;
                }
                String strK2 = ((f) aVar).K();
                if (strK2 == null || StringsKt.T(strK2)) {
                    if (string != null && string.length() != 0 && aVar2.d()) {
                        c(str2);
                        ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49648a = null;
                        ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.b = r4;
                        ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49649c = i2;
                        ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49650d = 0;
                        ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49653g = 3;
                        objD = d(string, ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1);
                        if (objD == coroutineSingletons) {
                            i3 = 0;
                            i4 = i2;
                            objE = objD;
                            r4 = r4;
                            i5 = i3;
                            gVar = (in.swiggy.android.commons.ozone.g) objE;
                            if (gVar instanceof in.swiggy.android.commons.ozone.e) {
                                aVar2.a();
                                strK = ((f) aVar).K();
                                if (strK != null) {
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49648a = null;
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.b = r4;
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49649c = i4;
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49650d = i5;
                                    ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49653g = 4;
                                    objE = e(ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1);
                                    if (objE != coroutineSingletons) {
                                        r3 = r4;
                                        gVar = (in.swiggy.android.commons.ozone.g) objE;
                                        r5 = r3;
                                    }
                                }
                            }
                        }
                    }
                    r4.e(null);
                    return gVar;
                }
                ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49648a = null;
                ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.b = r4;
                ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49649c = i2;
                ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49650d = 0;
                ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.f49653g = 2;
                objE = e(ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1);
                if (objE != coroutineSingletons) {
                    r2 = r4;
                    gVar = (in.swiggy.android.commons.ozone.g) objE;
                    r5 = r2;
                }
                return coroutineSingletons;
                r4 = r5;
                r4.e(null);
                return gVar;
            } catch (Throwable th2) {
                th = th2;
                ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1 = r4;
                ozoneTokenFetchAndRefreshManager$fetchAndRefreshTokens$1.e(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void c(String str) {
        String strValueOf;
        HashMap mapP = androidx.compose.ui.unit.a.p("source_refresh_initiated", str);
        String string = this.f49683a.c().getString("access_token_expiry_time", null);
        if (string != null) {
            strValueOf = String.valueOf((new Date(j.U(new Date().getTime() / 1000, string) * 1000).getTime() - new Date((long) (Math.floor(new Date().getTime() / 1000) * 1000.0d)).getTime()) / 86400000);
        } else {
            strValueOf = "";
        }
        mapP.put("time_elapsed_in_days_for_refresh", strValueOf);
        this.f49686e.a("ozone_source_and_refresh_time", mapP);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, ContinuationImpl continuationImpl) {
        OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1 ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1;
        in.swiggy.android.tejas.ozone.b bVar;
        if (continuationImpl instanceof OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1) {
            ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1 = (OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1) continuationImpl;
            int i2 = ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1.f49659c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1.f49659c = i2 - Integer.MIN_VALUE;
            } else {
                ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1 = new OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1(this, continuationImpl);
            }
        } else {
            ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1 = new OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1(this, continuationImpl);
        }
        Object objK = ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1.f49658a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1.f49659c;
        int i4 = 1;
        if (i3 == 0) {
            l.b(objK);
            kotlin.properties.a.f87470a.getClass();
            kotlin.properties.b bVarA = kotlin.properties.a.a();
            f fVar = (f) this.f49685d;
            int i5 = 2;
            if (fVar.T()) {
                String strT = fVar.t();
                strT.getClass();
                bVar = new in.swiggy.android.tejas.ozone.b(strT, str, null, 8);
            } else {
                String strT2 = fVar.t();
                strT2.getClass();
                bVar = new in.swiggy.android.tejas.ozone.b(strT2, null, this.f49683a.b(), 2);
            }
            b bVar2 = new b(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.q(this.f49684c.b(bVar), new OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$1(this, null), 3), new OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$2(this, bVarA, null), i5), new OzoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$status$3(), i4), 0);
            ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1.f49659c = 1;
            objK = i.k(bVar2, ozoneTokenFetchAndRefreshManager$refreshAccessTokenHandling$1);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objK);
        }
        return (in.swiggy.android.commons.ozone.g) objK;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ContinuationImpl continuationImpl) {
        OzoneTokenFetchAndRefreshManager$signInWithTidHandling$1 ozoneTokenFetchAndRefreshManager$signInWithTidHandling$1;
        if (continuationImpl instanceof OzoneTokenFetchAndRefreshManager$signInWithTidHandling$1) {
            ozoneTokenFetchAndRefreshManager$signInWithTidHandling$1 = (OzoneTokenFetchAndRefreshManager$signInWithTidHandling$1) continuationImpl;
            int i2 = ozoneTokenFetchAndRefreshManager$signInWithTidHandling$1.f49670c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ozoneTokenFetchAndRefreshManager$signInWithTidHandling$1.f49670c = i2 - Integer.MIN_VALUE;
            } else {
                ozoneTokenFetchAndRefreshManager$signInWithTidHandling$1 = new OzoneTokenFetchAndRefreshManager$signInWithTidHandling$1(this, continuationImpl);
            }
        } else {
            ozoneTokenFetchAndRefreshManager$signInWithTidHandling$1 = new OzoneTokenFetchAndRefreshManager$signInWithTidHandling$1(this, continuationImpl);
        }
        Object objK = ozoneTokenFetchAndRefreshManager$signInWithTidHandling$1.f49669a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = ozoneTokenFetchAndRefreshManager$signInWithTidHandling$1.f49670c;
        int i4 = 1;
        if (i3 == 0) {
            l.b(objK);
            kotlin.properties.a.f87470a.getClass();
            kotlin.properties.b bVarA = kotlin.properties.a.a();
            f fVar = (f) this.f49685d;
            String strT = fVar.t();
            strT.getClass();
            String strK = fVar.K();
            strK.getClass();
            String strL = fVar.L();
            strL.getClass();
            b bVar = new b(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.q(this.b.b(new in.swiggy.android.tejas.ozone.c(strT, strK, strL)), new OzoneTokenFetchAndRefreshManager$signInWithTidHandling$status$1(this, null), 3), new OzoneTokenFetchAndRefreshManager$signInWithTidHandling$status$2(this, bVarA, null), 2), new OzoneTokenFetchAndRefreshManager$signInWithTidHandling$status$3(), i4), i4);
            ozoneTokenFetchAndRefreshManager$signInWithTidHandling$1.f49670c = 1;
            objK = i.k(bVar, ozoneTokenFetchAndRefreshManager$signInWithTidHandling$1);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objK);
        }
        return (in.swiggy.android.commons.ozone.g) objK;
    }
}
