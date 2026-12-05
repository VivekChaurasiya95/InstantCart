package in.swiggy.android.searchlanding;

import com.newrelic.agent.android.analytics.AnalyticsEvent;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.searchutils.SearchEntryPoint;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$fetchFromLandingApi$2$responseAsync$1", f = "SearchLandingDataProvider.kt", l = {AnalyticsEvent.EVENT_TYPE_LIMIT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class SearchLandingDataProvider$fetchFromLandingApi$2$responseAsync$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63606a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SearchEntryPoint f63607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63608d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$fetchFromLandingApi$2$responseAsync$1(u uVar, SearchEntryPoint searchEntryPoint, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = uVar;
        this.f63607c = searchEntryPoint;
        this.f63608d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchLandingDataProvider$fetchFromLandingApi$2$responseAsync$1(this.b, this.f63607c, this.f63608d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingDataProvider$fetchFromLandingApi$2$responseAsync$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Map mapQ;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63606a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        u uVar = this.b;
        in.swiggy.android.searchlandingkit.repository.a aVar = uVar.f63767m;
        if (aVar == null) {
            Intrinsics.l("repository");
            throw null;
        }
        double d2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) uVar.g()).f85010f.getValue()).f84864a.f85061a;
        double d3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.b.g()).f85010f.getValue()).f84864a.b;
        String strO = o6.o(this.f63607c.name());
        in.swiggy.android.tejas.feature.listing.pagination.model.a aVar2 = new in.swiggy.android.tejas.feature.listing.pagination.model.a(6, this.f63608d, (Map) null);
        this.f63606a = 1;
        if (strO.equals("home")) {
            str = "PRE_SEARCH_HOME";
        } else if (strO.equals("dineout")) {
            str = "DINEOUT_NATIVE_PRE_SEARCH";
        } else {
            String lowerCase = "EVENTS".toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            str = strO.equals(lowerCase) ? "EVENTS_PRE_SEARCH" : "PRE_SEARCH";
        }
        if (strO.equals("dineout")) {
            mapQ = androidx.compose.ui.unit.a.q("business_line_id", "BUSINESS_LINE_DINEOUT");
        } else {
            String lowerCase2 = "EVENTS".toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            if (strO.equals(lowerCase2)) {
                mapQ = androidx.compose.ui.unit.a.q("business_line_id", "BUSINESS_LINE_DINEOUT");
            } else {
                mapQ = p0.c();
            }
        }
        Object objC = aVar.b.c(str, d2, d3, (1024 & 16) != 0 ? null : aVar2, (1024 & 32) != 0 ? null : null, (1024 & 64) != 0 ? null : null, (1024 & 128) != 0 ? null : null, (1024 & 256) != 0 ? p0.c() : mapQ, null, (1024 & 1024) != 0 ? null : strO.equals("dineout") ? new in.swiggy.android.tejas.feature.common.a(in.swiggy.android.mndutils.litemode.a.b) : null, this);
        return objC == coroutineSingletons ? coroutineSingletons : objC;
    }
}
