package in.swiggy.android.tejas.feature.menu.outletselector;

import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.tejas.api.c;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.e;
import in.swiggy.android.tejas.feature.relevance.model.k;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    @NotNull
    private final c errorChecker;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c errorTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c exceptionTransformer;

    @NotNull
    private final IOldOutletSelectorApi oldOutletApi;

    @NotNull
    private final IOutletSelectorApi outletApi;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c outletSelectorEntityTransformer;

    public a(IOldOutletSelectorApi iOldOutletSelectorApi, IOutletSelectorApi iOutletSelectorApi, c cVar, e eVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.commons.utils.a aVar) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        aVar.getClass();
        this.oldOutletApi = iOldOutletSelectorApi;
        this.outletApi = iOutletSelectorApi;
        this.errorChecker = cVar;
        this.exceptionTransformer = eVar;
        this.errorTransformer = cVar2;
        this.outletSelectorEntityTransformer = cVar3;
        this.appBuildDetails = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object a(String str, double d2, double d3, ContinuationImpl continuationImpl) {
        OutletSelectorManager$getOldOutletSelectorList$1 outletSelectorManager$getOldOutletSelectorList$1;
        if (continuationImpl instanceof OutletSelectorManager$getOldOutletSelectorList$1) {
            outletSelectorManager$getOldOutletSelectorList$1 = (OutletSelectorManager$getOldOutletSelectorList$1) continuationImpl;
            int i2 = outletSelectorManager$getOldOutletSelectorList$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                outletSelectorManager$getOldOutletSelectorList$1.label = i2 - Integer.MIN_VALUE;
            } else {
                outletSelectorManager$getOldOutletSelectorList$1 = new OutletSelectorManager$getOldOutletSelectorList$1(this, continuationImpl);
            }
        } else {
            outletSelectorManager$getOldOutletSelectorList$1 = new OutletSelectorManager$getOldOutletSelectorList$1(this, continuationImpl);
        }
        OutletSelectorManager$getOldOutletSelectorList$1 outletSelectorManager$getOldOutletSelectorList$2 = outletSelectorManager$getOldOutletSelectorList$1;
        Object oldOutletSelectorList = outletSelectorManager$getOldOutletSelectorList$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = outletSelectorManager$getOldOutletSelectorList$2.label;
        try {
            if (i3 == 0) {
                l.b(oldOutletSelectorList);
                IOldOutletSelectorApi iOldOutletSelectorApi = this.oldOutletApi;
                outletSelectorManager$getOldOutletSelectorList$2.L$0 = null;
                outletSelectorManager$getOldOutletSelectorList$2.L$1 = null;
                outletSelectorManager$getOldOutletSelectorList$2.D$0 = d2;
                outletSelectorManager$getOldOutletSelectorList$2.D$1 = d3;
                outletSelectorManager$getOldOutletSelectorList$2.Z$0 = false;
                outletSelectorManager$getOldOutletSelectorList$2.label = 1;
                oldOutletSelectorList = iOldOutletSelectorApi.getOldOutletSelectorList(str, d2, d3, null, false, outletSelectorManager$getOldOutletSelectorList$2);
                if (oldOutletSelectorList == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(oldOutletSelectorList);
            }
            return (in.swiggy.android.tejas.commons.api.models.a) oldOutletSelectorList;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        if (r0 == r8) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, double d2, double d3, k kVar, ContinuationImpl continuationImpl) {
        OutletSelectorManager$getOutlets$1 outletSelectorManager$getOutlets$1;
        Response response;
        if (continuationImpl instanceof OutletSelectorManager$getOutlets$1) {
            outletSelectorManager$getOutlets$1 = (OutletSelectorManager$getOutlets$1) continuationImpl;
            int i2 = outletSelectorManager$getOutlets$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                outletSelectorManager$getOutlets$1.label = i2 - Integer.MIN_VALUE;
            } else {
                outletSelectorManager$getOutlets$1 = new OutletSelectorManager$getOutlets$1(this, continuationImpl);
            }
        } else {
            outletSelectorManager$getOutlets$1 = new OutletSelectorManager$getOutlets$1(this, continuationImpl);
        }
        OutletSelectorManager$getOutlets$1 outletSelectorManager$getOutlets$2 = outletSelectorManager$getOutlets$1;
        Object outletSelectorsJsonList = outletSelectorManager$getOutlets$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = outletSelectorManager$getOutlets$2.label;
        try {
            if (i3 == 0) {
                l.b(outletSelectorsJsonList);
                boolean zG = ((d) this.appBuildDetails).g();
                IOutletSelectorApi iOutletSelectorApi = this.outletApi;
                if (zG) {
                    outletSelectorManager$getOutlets$2.L$0 = null;
                    outletSelectorManager$getOutlets$2.L$1 = null;
                    outletSelectorManager$getOutlets$2.D$0 = d2;
                    outletSelectorManager$getOutlets$2.D$1 = d3;
                    outletSelectorManager$getOutlets$2.label = 1;
                    outletSelectorsJsonList = iOutletSelectorApi.getOutletSelectorsList(str, d2, d3, kVar, outletSelectorManager$getOutlets$2);
                    if (outletSelectorsJsonList == coroutineSingletons) {
                    }
                    response = (Response) outletSelectorsJsonList;
                } else {
                    outletSelectorManager$getOutlets$2.L$0 = null;
                    outletSelectorManager$getOutlets$2.L$1 = null;
                    outletSelectorManager$getOutlets$2.D$0 = d2;
                    outletSelectorManager$getOutlets$2.D$1 = d3;
                    outletSelectorManager$getOutlets$2.label = 2;
                    outletSelectorsJsonList = iOutletSelectorApi.getOutletSelectorsJsonList(str, d2, d3, kVar, outletSelectorManager$getOutlets$2);
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                l.b(outletSelectorsJsonList);
                response = (Response) outletSelectorsJsonList;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(outletSelectorsJsonList);
                response = (Response) outletSelectorsJsonList;
            }
            return r.INSTANCE.b(response, this.errorChecker, this.outletSelectorEntityTransformer, this.errorTransformer);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }
}
