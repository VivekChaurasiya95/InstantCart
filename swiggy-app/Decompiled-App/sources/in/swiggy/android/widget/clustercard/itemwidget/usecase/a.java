package in.swiggy.android.widget.clustercard.itemwidget.usecase;

import android.net.Uri;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.instamart.models.j;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.l;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.r;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.e f69415a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f69416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f69417d;

    public a(in.swiggy.android.instamart.repository.e eVar, k kVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.analytics.newrelic.b bVar2) {
        eVar.getClass();
        kVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        this.f69415a = eVar;
        this.b = kVar;
        this.f69416c = bVar;
        this.f69417d = bVar2;
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException
        */
    public static final in.swiggy.android.widget.clustercard.itemwidget.usecase.f a(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r19v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException
        */

    public static final Object b(a aVar, f fVar, String str, kotlin.coroutines.d dVar) {
        in.swiggy.android.instamart.repository.e eVar = aVar.f69415a;
        String str2 = fVar.f69423a;
        String strC = aVar.b.c();
        j jVar = fVar.b;
        eVar.getClass();
        g<Response<EvaluatePageResponse>> gVarN = eVar.f54067a.n(str2, str, jVar, strC);
        in.swiggy.android.instamart.transformers.b bVar = eVar.b;
        if (str == null) {
            str = "";
        }
        bVar.c(str2, str, "");
        return i.k(r.d(r.INSTANCE, gVarN, eVar.f54068c, bVar, eVar.f54069d, eVar.f54070e, null, 66), dVar);
    }

    public static final e c(a aVar, l lVar) {
        in.swiggy.android.tejas.im.itemscard.data.a data;
        List listG;
        CTA ctaE;
        AnalyticsData analyticsDataA;
        List listI = lVar.i();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (obj instanceof ItemsCollectionCardEntity) {
                arrayList.add(obj);
            }
        }
        ItemsCollectionCardEntity itemsCollectionCardEntity = (ItemsCollectionCardEntity) CollectionsKt.firstOrNull(arrayList);
        Object obj2 = null;
        if (itemsCollectionCardEntity == null || (data = itemsCollectionCardEntity.getData()) == null) {
            return new c(null, new NoSuchElementException("ItemsCollection card not found in tab response"), null, 5);
        }
        for (Object obj3 : data.i()) {
            if (((in.swiggy.android.tejas.im.itemscard.data.b) obj3).e().k()) {
                obj2 = obj3;
                break;
            }
        }
        in.swiggy.android.tejas.im.itemscard.data.b bVar = (in.swiggy.android.tejas.im.itemscard.data.b) obj2;
        if (bVar == null) {
            bVar = (in.swiggy.android.tejas.im.itemscard.data.b) CollectionsKt.firstOrNull(data.i());
        }
        if (bVar == null || (listG = bVar.d()) == null) {
            listG = data.g();
        }
        if (bVar == null || (ctaE = bVar.b()) == null) {
            ctaE = data.e();
        }
        if (bVar == null || (analyticsDataA = bVar.a()) == null) {
            analyticsDataA = data.a();
        }
        return new d(listG, ctaE, analyticsDataA);
    }

    public static void d(Uri.Builder builder, LinkedHashSet linkedHashSet, String str, String str2) {
        if (str2 == null || StringsKt.T(str2) || linkedHashSet.contains(str)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
        linkedHashSet.add(str);
    }

    public final Object e(CTA cta, String str, kotlin.coroutines.d dVar) {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new FetchItemsCollectionTabUseCase$invoke$2(cta, this, str, null), dVar);
    }
}
