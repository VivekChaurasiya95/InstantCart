package in.swiggy.android.mxn.feature.stackedwidget.lazyload;

import android.net.Uri;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.doutils.DineoutMnDPage;
import in.swiggy.android.instamart.repository.e;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.utils.i;
import in.swiggy.android.mxn.feature.stackedwidget.g;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.h;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f59194a;
    public final in.swiggy.android.instamart.repository.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f59195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f59196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dosceneshome.repository.a f59197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f59198f;

    public c(e eVar, in.swiggy.android.instamart.repository.b bVar, dagger.a aVar, i iVar, in.swiggy.android.dosceneshome.repository.a aVar2, in.swiggy.koordinates.compass.core.b bVar2) {
        eVar.getClass();
        bVar.getClass();
        aVar.getClass();
        iVar.getClass();
        aVar2.getClass();
        bVar2.getClass();
        this.f59194a = eVar;
        this.b = bVar;
        this.f59195c = aVar;
        this.f59196d = iVar;
        this.f59197e = aVar2;
        this.f59198f = bVar2;
    }

    public final Object a(String str, d dVar) {
        Uri uri = Uri.parse(str);
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        String str2 = lastPathSegment;
        String queryParameter = uri.getQueryParameter("tags");
        String str3 = (queryParameter == null || StringsKt.T(queryParameter)) ? null : queryParameter;
        String queryParameter2 = uri.getQueryParameter("meta_map");
        if (queryParameter2 == null) {
            queryParameter2 = uri.getQueryParameter("metaMap");
        }
        in.swiggy.koordinates.core.e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) this.f59198f).f85010f.getValue()).f84864a;
        return kotlinx.coroutines.flow.i.k(this.f59197e.a(DineoutMnDPage.DINEOUT_MND_PAGE_COLLECTION.getPageName(), str2, eVar.f85061a, eVar.b, new in.swiggy.android.tejas.feature.restaurant.model.d(null, null, null, null, null, null, null, false, null, str3, null, null, null, null, null, null, null, "BUSINESS_LINE_DINEOUT", null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -131585, 15), false, queryParameter2), dVar);
    }

    public final Object b(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar, SuspendLambda suspendLambda) {
        if (!(cVar instanceof a)) {
            return Unit.f87273a;
        }
        Object objC = c((a) cVar, aVar, suspendLambda);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0111 A[Catch: Exception -> 0x00af, TryCatch #0 {Exception -> 0x00af, blocks: (B:58:0x00f8, B:63:0x010d, B:65:0x0111, B:66:0x013a, B:68:0x013e, B:70:0x0178, B:72:0x0189, B:62:0x010b, B:42:0x009c, B:44:0x00a8, B:50:0x00b3, B:53:0x00c4, B:55:0x00c7, B:59:0x00fb), top: B:92:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:66:0x013a A[Catch: Exception -> 0x00af, TryCatch #0 {Exception -> 0x00af, blocks: (B:58:0x00f8, B:63:0x010d, B:65:0x0111, B:66:0x013a, B:68:0x013e, B:70:0x0178, B:72:0x0189, B:62:0x010b, B:42:0x009c, B:44:0x00a8, B:50:0x00b3, B:53:0x00c4, B:55:0x00c7, B:59:0x00fb), top: B:92:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:68:0x013e A[Catch: Exception -> 0x00af, TryCatch #0 {Exception -> 0x00af, blocks: (B:58:0x00f8, B:63:0x010d, B:65:0x0111, B:66:0x013a, B:68:0x013e, B:70:0x0178, B:72:0x0189, B:62:0x010b, B:42:0x009c, B:44:0x00a8, B:50:0x00b3, B:53:0x00c4, B:55:0x00c7, B:59:0x00fb), top: B:92:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0178 A[Catch: Exception -> 0x00af, TryCatch #0 {Exception -> 0x00af, blocks: (B:58:0x00f8, B:63:0x010d, B:65:0x0111, B:66:0x013a, B:68:0x013e, B:70:0x0178, B:72:0x0189, B:62:0x010b, B:42:0x009c, B:44:0x00a8, B:50:0x00b3, B:53:0x00c4, B:55:0x00c7, B:59:0x00fb), top: B:92:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0188  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b6 A[Catch: Exception -> 0x01b1, TryCatch #2 {Exception -> 0x01b1, blocks: (B:76:0x01a7, B:81:0x01b6, B:82:0x01be), top: B:94:0x013c }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fb  */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0108, code lost:
    
        if (r3 == r7) goto L61;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x0111, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x013e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v8, types: [in.swiggy.android.mxn.feature.stackedwidget.lazyload.a] */
    /* JADX WARN: Type inference failed for: r20v0, types: [in.swiggy.android.mxn.feature.stackedwidget.lazyload.c] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2, types: [dagger.a] */
    /* JADX WARN: Type inference failed for: r9v0, types: [in.swiggy.android.listingkit.utils.i, java.lang.Object] */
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
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(a aVar, in.swiggy.android.mvvm.base.a aVar2, ContinuationImpl continuationImpl) {
        StackedContainerOnDemandUseCase$triggerItemCollection$1 stackedContainerOnDemandUseCase$triggerItemCollection$1;
        Object obj;
        Object obj2;
        in.swiggy.android.mvvm.base.a aVar3;
        a aVar4;
        in.swiggy.android.mvvm.base.a aVar5;
        a aVar6;
        ?? r5;
        f fVar;
        Object obj3;
        ?? r1;
        BusinessLine businessLine;
        ?? F;
        in.swiggy.android.mvvm.base.a aVar7;
        a aVar8;
        String strF;
        String link;
        a aVar9 = aVar;
        in.swiggy.android.mvvm.base.a aVar10 = aVar2;
        String str = "triggerItemCollection: API call failed for tab ";
        String str2 = "triggerItemCollection: API call successful for tab ";
        if (continuationImpl instanceof StackedContainerOnDemandUseCase$triggerItemCollection$1) {
            stackedContainerOnDemandUseCase$triggerItemCollection$1 = (StackedContainerOnDemandUseCase$triggerItemCollection$1) continuationImpl;
            int i2 = stackedContainerOnDemandUseCase$triggerItemCollection$1.f59191e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stackedContainerOnDemandUseCase$triggerItemCollection$1.f59191e = i2 - Integer.MIN_VALUE;
            } else {
                stackedContainerOnDemandUseCase$triggerItemCollection$1 = new StackedContainerOnDemandUseCase$triggerItemCollection$1(this, continuationImpl);
            }
        } else {
            stackedContainerOnDemandUseCase$triggerItemCollection$1 = new StackedContainerOnDemandUseCase$triggerItemCollection$1(this, continuationImpl);
        }
        Object objA = stackedContainerOnDemandUseCase$triggerItemCollection$1.f59189c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = stackedContainerOnDemandUseCase$triggerItemCollection$1.f59191e;
        ?? r9 = this.f59196d;
        dagger.a aVar11 = this.f59195c;
        if (i3 == 0) {
            l.b(objA);
            if (!(aVar10 instanceof g)) {
                w.h("StackedContainerOnDemandUseCase", "triggerItemCollection: ViewModel is not StackedContainerViewModel");
                return Unit.f87273a;
            }
            Tab tab = aVar9.f59192a;
            CTA cta = tab.getCta();
            String link2 = cta != null ? cta.getLink() : null;
            if (link2 == null || link2.length() == 0) {
                w.e("StackedContainerOnDemandUseCase", "triggerItemCollection: No CTA link found for tab " + tab.getId());
                return Unit.f87273a;
            }
            BusinessLine businessLine2 = ((g) aVar10).q;
            if (businessLine2 != BusinessLine.Dineout && businessLine2 != BusinessLine.Instamart) {
                return Unit.f87273a;
            }
            try {
                ((g) aVar10).d4();
                CTA cta2 = tab.getCta();
                if (cta2 == null || (link = cta2.getLink()) == null) {
                    link = "";
                }
                int i4 = b.f59193a[((g) aVar10).q.ordinal()];
                if (i4 == 1) {
                    stackedContainerOnDemandUseCase$triggerItemCollection$1.f59188a = aVar9;
                    stackedContainerOnDemandUseCase$triggerItemCollection$1.b = (g) aVar10;
                    stackedContainerOnDemandUseCase$triggerItemCollection$1.f59191e = 1;
                    objA = a(link, stackedContainerOnDemandUseCase$triggerItemCollection$1);
                    aVar4 = aVar9;
                    aVar3 = aVar10;
                } else {
                    if (i4 != 2) {
                        return Unit.f87273a;
                    }
                    String str3 = aVar9.b;
                    stackedContainerOnDemandUseCase$triggerItemCollection$1.f59188a = aVar9;
                    stackedContainerOnDemandUseCase$triggerItemCollection$1.b = (g) aVar10;
                    stackedContainerOnDemandUseCase$triggerItemCollection$1.f59191e = 2;
                    String strA = this.b.a(link);
                    w.e("StackedContainerOnDemandUseCase", "getInstamartItemCollectionResponse: Making API call to ".concat(strA));
                    objA = kotlinx.coroutines.flow.i.k(this.f59194a.e(strA, str3, null, ((k) aVar11.get()).c()), stackedContainerOnDemandUseCase$triggerItemCollection$1);
                    aVar6 = aVar9;
                    aVar5 = aVar10;
                    if (objA == coroutineSingletons) {
                    }
                    fVar = (f) objA;
                    aVar8 = aVar6;
                    aVar7 = aVar5;
                    if (fVar instanceof h) {
                        w.e("StackedContainerOnDemandUseCase", "triggerItemCollection: API call successful for tab " + aVar8.f59192a.getId());
                        d(aVar8, (g) aVar7, ((in.swiggy.android.tejas.feature.listing.l) ((h) fVar).c()).i());
                    } else {
                        if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        w.h("StackedContainerOnDemandUseCase", "triggerItemCollection: API call failed for tab " + aVar8.f59192a.getId() + " with error: " + ((in.swiggy.android.tejas.g) fVar).a());
                        String str4 = ((g) aVar7).f59157e;
                        String id = aVar8.f59192a.getId();
                        String str5 = aVar8.b;
                        if (((g) aVar7).q == BusinessLine.Instamart) {
                            Object obj4 = aVar11.get();
                            obj4.getClass();
                            strF = ((k) obj4).f(StoreType.PRIMARY);
                        } else {
                            strF = null;
                        }
                        Integer numC = ((in.swiggy.android.tejas.g) fVar).c();
                        BusinessLine businessLine3 = ((g) aVar7).q;
                        r9.getClass();
                        businessLine3.getClass();
                        r9.b("instamart_stacked_pagination_failed", str4, id, str5, strF, "response_failure", numC, businessLine3, null);
                        ((g) aVar7).c4();
                    }
                }
                return coroutineSingletons;
            } catch (Exception e2) {
                e = e2;
                obj2 = aVar9;
                obj = aVar10;
                r5 = aVar11;
                str = "StackedContainerOnDemandUseCase";
                fVar = null;
                r1 = obj2;
                obj3 = obj;
                g gVar = (g) obj3;
                gVar.c4();
                businessLine = gVar.q;
                w.i(str, "triggerItemCollection: Exception occurred for tab " + r1.f59192a.getId(), e);
                String str6 = gVar.f59157e;
                String id2 = r1.f59192a.getId();
                String str7 = r1.b;
                if (businessLine == BusinessLine.Instamart) {
                    Object obj5 = r5.get();
                    obj5.getClass();
                    F = ((k) obj5).f(StoreType.PRIMARY);
                } else {
                    F = fVar;
                }
                r9.getClass();
                businessLine.getClass();
                r9.b("instamart_stacked_pagination_failed", str6, id2, str7, F, LogLevel.EXCEPTION, null, businessLine, null);
                return Unit.f87273a;
            }
        }
        try {
            if (i3 == 1) {
                g gVar2 = stackedContainerOnDemandUseCase$triggerItemCollection$1.b;
                a aVar12 = stackedContainerOnDemandUseCase$triggerItemCollection$1.f59188a;
                l.b(objA);
                aVar3 = gVar2;
                aVar4 = aVar12;
                fVar = (f) objA;
                aVar8 = aVar4;
                aVar7 = aVar3;
                if (fVar instanceof h) {
                    w.e("StackedContainerOnDemandUseCase", "triggerItemCollection: API call successful for tab " + aVar8.f59192a.getId());
                    d(aVar8, (g) aVar7, ((in.swiggy.android.tejas.feature.listing.l) ((h) fVar).c()).i());
                } else {
                    if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    w.h("StackedContainerOnDemandUseCase", "triggerItemCollection: API call failed for tab " + aVar8.f59192a.getId() + " with error: " + ((in.swiggy.android.tejas.g) fVar).a());
                    String str8 = ((g) aVar7).f59157e;
                    String id3 = aVar8.f59192a.getId();
                    String str9 = aVar8.b;
                    if (((g) aVar7).q == BusinessLine.Instamart) {
                        Object obj6 = aVar11.get();
                        obj6.getClass();
                        strF = ((k) obj6).f(StoreType.PRIMARY);
                    } else {
                        strF = null;
                    }
                    Integer numC2 = ((in.swiggy.android.tejas.g) fVar).c();
                    BusinessLine businessLine4 = ((g) aVar7).q;
                    r9.getClass();
                    businessLine4.getClass();
                    r9.b("instamart_stacked_pagination_failed", str8, id3, str9, strF, "response_failure", numC2, businessLine4, null);
                    ((g) aVar7).c4();
                }
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                g gVar3 = stackedContainerOnDemandUseCase$triggerItemCollection$1.b;
                a aVar13 = stackedContainerOnDemandUseCase$triggerItemCollection$1.f59188a;
                l.b(objA);
                aVar5 = gVar3;
                aVar6 = aVar13;
                fVar = (f) objA;
                aVar8 = aVar6;
                aVar7 = aVar5;
                if (fVar instanceof h) {
                    w.e("StackedContainerOnDemandUseCase", "triggerItemCollection: API call successful for tab " + aVar8.f59192a.getId());
                    d(aVar8, (g) aVar7, ((in.swiggy.android.tejas.feature.listing.l) ((h) fVar).c()).i());
                } else {
                    try {
                        if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        w.h("StackedContainerOnDemandUseCase", "triggerItemCollection: API call failed for tab " + aVar8.f59192a.getId() + " with error: " + ((in.swiggy.android.tejas.g) fVar).a());
                        String str10 = ((g) aVar7).f59157e;
                        String id4 = aVar8.f59192a.getId();
                        String str11 = aVar8.b;
                        if (((g) aVar7).q == BusinessLine.Instamart) {
                            Object obj7 = aVar11.get();
                            obj7.getClass();
                            strF = ((k) obj7).f(StoreType.PRIMARY);
                        } else {
                            strF = null;
                        }
                        Integer numC3 = ((in.swiggy.android.tejas.g) fVar).c();
                        BusinessLine businessLine5 = ((g) aVar7).q;
                        r9.getClass();
                        businessLine5.getClass();
                        r9.b("instamart_stacked_pagination_failed", str10, id4, str11, strF, "response_failure", numC3, businessLine5, null);
                        ((g) aVar7).c4();
                    } catch (Exception e3) {
                        e = e3;
                        r1 = aVar8;
                        obj3 = aVar7;
                        r5 = str2;
                        g gVar4 = (g) obj3;
                        gVar4.c4();
                        businessLine = gVar4.q;
                        w.i(str, "triggerItemCollection: Exception occurred for tab " + r1.f59192a.getId(), e);
                        String str12 = gVar4.f59157e;
                        String id5 = r1.f59192a.getId();
                        String str13 = r1.b;
                        if (businessLine == BusinessLine.Instamart) {
                            Object obj8 = r5.get();
                            obj8.getClass();
                            F = ((k) obj8).f(StoreType.PRIMARY);
                        } else {
                            F = fVar;
                        }
                        r9.getClass();
                        businessLine.getClass();
                        r9.b("instamart_stacked_pagination_failed", str12, id5, str13, F, LogLevel.EXCEPTION, null, businessLine, null);
                    }
                }
            }
        } catch (Exception e4) {
            e = e4;
            obj = aVar9;
            obj2 = aVar10;
            r5 = aVar11;
            str = "StackedContainerOnDemandUseCase";
            fVar = null;
            r1 = obj2;
            obj3 = obj;
            g gVar5 = (g) obj3;
            gVar5.c4();
            businessLine = gVar5.q;
            w.i(str, "triggerItemCollection: Exception occurred for tab " + r1.f59192a.getId(), e);
            String str14 = gVar5.f59157e;
            String id6 = r1.f59192a.getId();
            String str15 = r1.b;
            if (businessLine == BusinessLine.Instamart) {
                Object obj9 = r5.get();
                obj9.getClass();
                F = ((k) obj9).f(StoreType.PRIMARY);
            } else {
                F = fVar;
            }
            r9.getClass();
            businessLine.getClass();
            r9.b("instamart_stacked_pagination_failed", str14, id6, str15, F, LogLevel.EXCEPTION, null, businessLine, null);
            return Unit.f87273a;
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    public final void d(a aVar, g gVar, List list) {
        in.swiggy.android.tejas.feature.home.model.stackedwidget.g gVar2;
        in.swiggy.android.tejas.feature.home.model.stackedwidget.f fVarA;
        List listK;
        Tab tab = aVar.f59192a;
        boolean zIsEmpty = list.isEmpty();
        i iVar = this.f59196d;
        dagger.a aVar2 = this.f59195c;
        String strF = null;
        if (zIsEmpty) {
            String str = gVar.f59157e;
            BusinessLine businessLine = gVar.q;
            String id = tab.getId();
            String str2 = aVar.b;
            if (businessLine == BusinessLine.Instamart) {
                Object obj = aVar2.get();
                obj.getClass();
                strF = ((k) obj).f(StoreType.PRIMARY);
            }
            iVar.getClass();
            businessLine.getClass();
            iVar.b("instamart_stacked_pagination_failed", str, id, str2, strF, "results_empty", null, businessLine, null);
            gVar.c4();
            return;
        }
        BusinessLine businessLine2 = gVar.q;
        BusinessLine businessLine3 = gVar.q;
        if (businessLine2 == BusinessLine.Dineout) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof in.swiggy.android.tejas.feature.home.model.stackedwidget.e) {
                    arrayList.add(obj2);
                }
            }
            in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar = (in.swiggy.android.tejas.feature.home.model.stackedwidget.e) CollectionsKt.firstOrNull(arrayList);
            if (eVar == null || (fVarA = eVar.a()) == null || (listK = fVarA.k()) == null) {
                gVar2 = null;
            } else {
                gVar2 = (in.swiggy.android.tejas.feature.home.model.stackedwidget.g) CollectionsKt.firstOrNull(listK);
            }
        } else {
            gVar2 = null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list) {
            if (obj3 instanceof GridEntity) {
                arrayList2.add(obj3);
            }
        }
        GridEntity gridEntity = (GridEntity) CollectionsKt.firstOrNull(arrayList2);
        if (gVar2 != null) {
            GridLayout gridLayoutE = gVar2.e();
            gridLayoutE.getClass();
            gVar.Q = gridLayoutE.getRows();
            gVar.R = gridLayoutE.getColumns();
            gVar.b4(gVar2.c(), gVar2.b());
            return;
        }
        if (gridEntity != null) {
            GridLayout layout = gridEntity.getData().getLayout();
            layout.getClass();
            gVar.Q = layout.getRows();
            gVar.R = layout.getColumns();
            gVar.b4(gridEntity.getData().getWidgetItem(), gVar.x1);
            return;
        }
        String str3 = gVar.f59157e;
        String id2 = tab.getId();
        String str4 = aVar.b;
        if (businessLine3 == BusinessLine.Instamart) {
            Object obj4 = aVar2.get();
            obj4.getClass();
            strF = ((k) obj4).f(StoreType.PRIMARY);
        }
        iVar.getClass();
        businessLine3.getClass();
        iVar.b("instamart_stacked_pagination_failed", str3, id2, str4, strF, "unexpected_card_type", null, businessLine3, null);
        gVar.c4();
    }
}
