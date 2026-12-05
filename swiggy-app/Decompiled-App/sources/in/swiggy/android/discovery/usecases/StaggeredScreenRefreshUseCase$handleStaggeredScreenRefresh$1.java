package in.swiggy.android.discovery.usecases;

import android.net.Uri;
import android.os.Bundle;
import in.swiggy.android.tejas.feature.home.model.dynamicinfov2.StaggeredRefreshInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.StaggeredScreenRefreshUseCase$handleStaggeredScreenRefresh$1", f = "StaggeredScreenRefreshUseCase.kt", l = {28}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class StaggeredScreenRefreshUseCase$handleStaggeredScreenRefresh$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42754a;
    public final /* synthetic */ w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StaggeredRefreshInfo f42755c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaggeredScreenRefreshUseCase$handleStaggeredScreenRefresh$1(w1 w1Var, StaggeredRefreshInfo staggeredRefreshInfo, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = w1Var;
        this.f42755c = staggeredRefreshInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new StaggeredScreenRefreshUseCase$handleStaggeredScreenRefresh$1(this.b, this.f42755c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StaggeredScreenRefreshUseCase$handleStaggeredScreenRefresh$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:96:0x01ea  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StaggeredRefreshInfo staggeredRefreshInfo;
        String path;
        Uri uri;
        String strI;
        Uri uri2;
        Bundle bundle;
        String queryParameter;
        String str;
        w1 w1Var = this.b;
        q qVar = w1Var.f43007c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42754a;
        String str2 = null;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Random.Default r4 = Random.f87473a;
            long jMax = Math.max(w1Var.f43008d, 1L);
            r4.getClass();
            long jF = Random.b.f(jMax) * 1000;
            this.f42754a = 1;
            if (kotlinx.coroutines.n.l(jF, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (qVar.B() && (path = (staggeredRefreshInfo = this.f42755c).getPath()) != null && path.length() != 0) {
            String path2 = staggeredRefreshInfo.getPath();
            qVar.getClass();
            if (path2 != null && (uri = Uri.parse(path2)) != null && (strI = qVar.i()) != null && (uri2 = Uri.parse(strI)) != null) {
                Uri.Builder builderClearQuery = uri2.buildUpon().clearQuery();
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                queryParameterNames.getClass();
                Set<String> set = queryParameterNames;
                int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(set, 10));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                for (Object obj2 : set) {
                    linkedHashMap.put(obj2, uri.getQueryParameter((String) obj2));
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str3 = (String) entry.getValue();
                    if (str3 != null && str3.length() != 0) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                String str4 = (String) linkedHashMap2.get("layoutId");
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    if (!Intrinsics.e((String) entry2.getKey(), "layoutId")) {
                        linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                    }
                }
                ArrayList arrayList = new ArrayList(linkedHashMap3.size());
                for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
                    arrayList.add(entry3.getKey() + "=" + entry3.getValue());
                }
                String strB0 = CollectionsKt.b0(arrayList, "&", null, null, null, 62);
                if (strB0.length() <= 0) {
                    strB0 = null;
                }
                List<String> pathSegments = uri.getPathSegments();
                int iIndexOf = pathSegments.indexOf("instamart");
                if (iIndexOf != -1 && (str = (String) CollectionsKt.W(iIndexOf + 1, pathSegments)) != null && !StringsKt.T(str)) {
                    str2 = str;
                }
                for (String str5 : uri2.getQueryParameterNames()) {
                    if (str5 == null) {
                        queryParameter = uri2.getQueryParameter(str5);
                    } else {
                        int iHashCode = str5.hashCode();
                        if (iHashCode != -1465699778) {
                            if (iHashCode != -1291263515) {
                                if (iHashCode == 900216717 && str5.equals("customerPage")) {
                                    queryParameter = str2 == null ? uri2.getQueryParameter("customerPage") : str2;
                                } else {
                                    queryParameter = uri2.getQueryParameter(str5);
                                }
                            } else if (str5.equals("layoutId")) {
                                queryParameter = str4 == null ? uri2.getQueryParameter("layoutId") : str4;
                            } else {
                                queryParameter = uri2.getQueryParameter(str5);
                            }
                        } else if (str5.equals("extraQueryParams")) {
                            queryParameter = strB0 == null ? uri2.getQueryParameter("extraQueryParams") : strB0;
                        } else {
                            queryParameter = uri2.getQueryParameter(str5);
                        }
                    }
                    if (queryParameter != null) {
                        builderClearQuery.appendQueryParameter(str5, queryParameter);
                    }
                }
                if (strB0 != null && !uri2.getQueryParameterNames().contains("extraQueryParams")) {
                    builderClearQuery.appendQueryParameter("extraQueryParams", strB0);
                }
                String string = builderClearQuery.build().toString();
                if (string != null && (bundle = qVar.f42935a) != null) {
                    bundle.putString("deeplink", string);
                }
            }
        }
        o0.u5(w1Var.f43006a);
        return Unit.f87273a;
    }
}
