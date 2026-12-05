package in.swiggy.android.discovery.splitpage;

import android.net.Uri;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.splitcard.request.SplitCardRequestData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.splitpage.SplitCardViewModel$makeApiCall$$inlined$ioScope$1", f = "SplitCardViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SplitCardViewModel$makeApiCall$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42496a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f42497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f42498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f42499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.splitcard.model.f f42500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ApiSource f42501g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitCardViewModel$makeApiCall$$inlined$ioScope$1(kotlin.coroutines.d dVar, s sVar, String str, int i2, in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar, ApiSource apiSource) {
        super(2, dVar);
        this.f42497c = sVar;
        this.f42498d = str;
        this.f42499e = i2;
        this.f42500f = fVar;
        this.f42501g = apiSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SplitCardViewModel$makeApiCall$$inlined$ioScope$1 splitCardViewModel$makeApiCall$$inlined$ioScope$1 = new SplitCardViewModel$makeApiCall$$inlined$ioScope$1(dVar, this.f42497c, this.f42498d, this.f42499e, this.f42500f, this.f42501g);
        splitCardViewModel$makeApiCall$$inlined$ioScope$1.b = obj;
        return splitCardViewModel$makeApiCall$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SplitCardViewModel$makeApiCall$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String screenName;
        SplitCardRequestData splitCardRequestData;
        Object objK;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42496a;
        s sVar = this.f42497c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = null;
            this.f42496a = 1;
            dagger.a aVar = sVar.u;
            if (aVar == null) {
                Intrinsics.l("instamartMndRepository");
                throw null;
            }
            in.swiggy.android.instamart.repository.e eVar = (in.swiggy.android.instamart.repository.e) aVar.get();
            AnalyticsData analyticsData = sVar.f42591e;
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = "IM";
            }
            dagger.a aVar2 = sVar.z;
            if (aVar2 == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            String strC = ((in.swiggy.android.instamart.repository.k) aVar2.get()).c();
            String str = this.f42498d;
            if (StringsKt.K(str, "instamart/category_listing_filter", false) || StringsKt.K(str, "instamart/items_collection", false)) {
                Uri uri = Uri.parse(str);
                List listZ3 = sVar.Z3(sVar.r2, sVar.s2);
                String str2 = sVar.u2;
                String strK4 = s.k4(uri, "categoryName");
                String strK5 = s.k4(uri, "filterName");
                String strK6 = s.k4(uri, "taxonomyType");
                splitCardRequestData = new SplitCardRequestData(listZ3, str2, s.k4(uri, "itemsOffset"), s.k4(uri, "filterId"), strK6, strK5, strK4, s.k4(uri, "collection.id"), Boolean.valueOf(s.k4(uri, "collection.is_monetised").equals("true")), s.k4(uri, "collection.view_context"), s.k4(uri, "collection.theme"), null, Barcode.FORMAT_PDF417);
            } else {
                splitCardRequestData = null;
            }
            objK = kotlinx.coroutines.flow.i.k(eVar.e(str, screenName, splitCardRequestData, strC), this);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            objK = obj;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(sVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new SplitCardViewModel$makeApiCall$lambda$0$$inlined$uiScope$1(null, sVar, (in.swiggy.android.tejas.f) objK, this.f42499e, this.f42500f, this.f42501g), 2);
        return Unit.f87273a;
    }
}
