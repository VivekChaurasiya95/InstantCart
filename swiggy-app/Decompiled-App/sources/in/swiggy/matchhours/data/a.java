package in.swiggy.matchhours.data;

import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.ipl.IMatchHoursAPI;
import in.swiggy.android.tejas.feature.matchhours.c;
import in.swiggy.android.tejas.feature.matchhours.f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMatchHoursAPI f85094a;
    public in.swiggy.android.repositories.interfaces.a b;

    public a(IMatchHoursAPI iMatchHoursAPI) {
        this.f85094a = iMatchHoursAPI;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) throws IOException {
        MatchRepository$fetchMatchState$1 matchRepository$fetchMatchState$1;
        if (continuationImpl instanceof MatchRepository$fetchMatchState$1) {
            matchRepository$fetchMatchState$1 = (MatchRepository$fetchMatchState$1) continuationImpl;
            int i2 = matchRepository$fetchMatchState$1.f85086c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                matchRepository$fetchMatchState$1.f85086c = i2 - Integer.MIN_VALUE;
            } else {
                matchRepository$fetchMatchState$1 = new MatchRepository$fetchMatchState$1(this, continuationImpl);
            }
        } else {
            matchRepository$fetchMatchState$1 = new MatchRepository$fetchMatchState$1(this, continuationImpl);
        }
        Object objFetchMatchState = matchRepository$fetchMatchState$1.f85085a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = matchRepository$fetchMatchState$1.f85086c;
        if (i3 == 0) {
            l.b(objFetchMatchState);
            matchRepository$fetchMatchState$1.f85086c = 1;
            objFetchMatchState = this.f85094a.fetchMatchState(matchRepository$fetchMatchState$1);
            if (objFetchMatchState == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objFetchMatchState);
        }
        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) objFetchMatchState;
        if (!aVar.h()) {
            kotlinx.io.a.B(aVar.getStatusMessage());
            return null;
        }
        c cVar = (c) aVar.getData();
        if (cVar != null) {
            return cVar;
        }
        kotlinx.io.a.B("Empty Data");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c1 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:16:0x0041, B:38:0x00b9, B:40:0x00c1, B:43:0x00ca, B:44:0x00cf, B:45:0x00d0, B:46:0x00d9, B:35:0x00a5), top: B:77:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:16:0x0041, B:38:0x00b9, B:40:0x00c1, B:43:0x00ca, B:44:0x00cf, B:45:0x00d0, B:46:0x00d9, B:35:0x00a5), top: B:77:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d0 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:16:0x0041, B:38:0x00b9, B:40:0x00c1, B:43:0x00ca, B:44:0x00cf, B:45:0x00d0, B:46:0x00d9, B:35:0x00a5), top: B:77:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x012a, code lost:
    
        if (r14 == r1) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [in.swiggy.matchhours.data.a, int] */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.swiggy.platform.shared.marketplace.v1.BusinessLine, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r13v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r2v1, types: [in.swiggy.android.tejas.feature.matchhours.e] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [in.swiggy.android.tejas.feature.ipl.IMatchHoursAPI] */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, boolean z, BusinessLine businessLine, ContinuationImpl continuationImpl) throws Exception {
        MatchRepository$fetchMultiEventStatus$1 matchRepository$fetchMultiEventStatus$1;
        String name;
        int i2;
        ?? ref$ObjectRef;
        ?? r11;
        ?? r2;
        in.swiggy.android.tejas.commons.api.models.a aVar;
        f fVar;
        in.swiggy.android.tejas.feature.matchhours.e eVar;
        if (continuationImpl instanceof MatchRepository$fetchMultiEventStatus$1) {
            matchRepository$fetchMultiEventStatus$1 = (MatchRepository$fetchMultiEventStatus$1) continuationImpl;
            int i3 = matchRepository$fetchMultiEventStatus$1.f85093h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                matchRepository$fetchMultiEventStatus$1.f85093h = i3 - Integer.MIN_VALUE;
            } else {
                matchRepository$fetchMultiEventStatus$1 = new MatchRepository$fetchMultiEventStatus$1(this, continuationImpl);
            }
        } else {
            matchRepository$fetchMultiEventStatus$1 = new MatchRepository$fetchMultiEventStatus$1(this, continuationImpl);
        }
        Object objFetchMultiEventStatus = matchRepository$fetchMultiEventStatus$1.f85091f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = matchRepository$fetchMultiEventStatus$1.f85093h;
        ?? r3 = this.f85094a;
        try {
            if (i4 == 0) {
                l.b(objFetchMultiEventStatus);
                List list2 = list;
                ArrayList arrayList = new ArrayList(b0.q(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new in.swiggy.android.tejas.feature.matchhours.a((String) it.next(), businessLine));
                }
                in.swiggy.android.repositories.interfaces.a aVar2 = this.b;
                if (z) {
                    if (aVar2 == null) {
                        Intrinsics.l("mUser");
                        throw null;
                    }
                    eVar = new in.swiggy.android.tejas.feature.matchhours.e(((in.swiggy.android.repositories.saveablecontexts.f) aVar2).t(), arrayList);
                } else {
                    if (aVar2 == null) {
                        Intrinsics.l("mUser");
                        throw null;
                    }
                    eVar = new in.swiggy.android.tejas.feature.matchhours.e(((in.swiggy.android.repositories.saveablecontexts.f) aVar2).t(), arrayList);
                }
                if (z) {
                    r2 = eVar;
                    r11 = 3;
                    ref$ObjectRef = new Ref$ObjectRef();
                    i2 = 0;
                    if (i2 >= r11) {
                        Exception exc = (Exception) ref$ObjectRef.f87429a;
                        if (exc != null) {
                            throw exc;
                        }
                        throw new IOException("Empty Data");
                    }
                    matchRepository$fetchMultiEventStatus$1.f85087a = r2;
                    matchRepository$fetchMultiEventStatus$1.b = ref$ObjectRef;
                    matchRepository$fetchMultiEventStatus$1.f85088c = z;
                    matchRepository$fetchMultiEventStatus$1.f85089d = r11;
                    matchRepository$fetchMultiEventStatus$1.f85090e = i2;
                    matchRepository$fetchMultiEventStatus$1.f85093h = 1;
                    objFetchMultiEventStatus = r3.fetchMultiEventStatus(r2, matchRepository$fetchMultiEventStatus$1);
                    if (objFetchMultiEventStatus == coroutineSingletons) {
                    }
                    aVar = (in.swiggy.android.tejas.commons.api.models.a) objFetchMultiEventStatus;
                    if (aVar.h()) {
                        throw new IOException(aVar.getStatusMessage());
                    }
                    fVar = (f) aVar.getData();
                    if (fVar != null) {
                        return fVar;
                    }
                    throw new IOException("Empty Data");
                }
                matchRepository$fetchMultiEventStatus$1.f85087a = null;
                matchRepository$fetchMultiEventStatus$1.f85088c = z;
                matchRepository$fetchMultiEventStatus$1.f85093h = 2;
                objFetchMultiEventStatus = r3.fetchMultiEventStatus(eVar, matchRepository$fetchMultiEventStatus$1);
                return coroutineSingletons;
            }
            if (i4 == 1) {
                int i5 = matchRepository$fetchMultiEventStatus$1.f85090e;
                int i6 = matchRepository$fetchMultiEventStatus$1.f85089d;
                boolean z2 = matchRepository$fetchMultiEventStatus$1.f85088c;
                Ref$ObjectRef ref$ObjectRef2 = matchRepository$fetchMultiEventStatus$1.b;
                in.swiggy.android.tejas.feature.matchhours.e eVar2 = matchRepository$fetchMultiEventStatus$1.f85087a;
                l.b(objFetchMultiEventStatus);
                aVar = (in.swiggy.android.tejas.commons.api.models.a) objFetchMultiEventStatus;
                if (aVar.h()) {
                    throw new IOException(aVar.getStatusMessage());
                }
                fVar = (f) aVar.getData();
                if (fVar != null) {
                    return fVar;
                }
                throw new IOException("Empty Data");
            }
            if (i4 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objFetchMultiEventStatus);
            in.swiggy.android.tejas.commons.api.models.a aVar3 = (in.swiggy.android.tejas.commons.api.models.a) objFetchMultiEventStatus;
            if (!aVar3.h()) {
                kotlinx.io.a.B(aVar3.getStatusMessage());
                return null;
            }
            f fVar2 = (f) aVar3.getData();
            if (fVar2 != null) {
                return fVar2;
            }
            kotlinx.io.a.B("Empty Data");
            return null;
        } catch (Exception e2) {
            businessLine.f87429a = e2;
            if (a.class.isAnonymousClass()) {
                name = a.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = a.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
            i2 = this + 1;
            r2 = i4;
            r11 = list;
            ref$ObjectRef = businessLine;
        }
    }
}
