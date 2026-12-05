package in.swiggy.android.analytics.thirdparty.moengage;

import android.net.Uri;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.semantics.b0;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoShortDesc;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import in.swiggy.android.tejas.oldapi.models.cart.x0;
import in.swiggy.android.tejas.oldapi.models.order.OrderItem;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.text.x;
import kotlinx.serialization.KSerializer;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30117a;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        switch (this.f30117a) {
            case 0:
                String str = (String) obj;
                str.getClass();
                return str;
            case 1:
                in.swiggy.android.tejas.feature.order.legacy.model.f fVar = ((OrderItem) obj).categoryDetails;
                return String.valueOf(fVar != null ? fVar.getCategory() : null);
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                return str2;
            case 3:
                return String.valueOf(((Long) obj).longValue());
            case 4:
                return String.valueOf(((x0) obj).getName());
            case 5:
                in.swiggy.android.tejas.feature.order.legacy.model.f fVar2 = ((OrderItem) obj).categoryDetails;
                return String.valueOf(fVar2 != null ? fVar2.getCategory() : null);
            case 6:
                AggregatedDiscountInfoShortDesc aggregatedDiscountInfoShortDesc = (AggregatedDiscountInfoShortDesc) obj;
                aggregatedDiscountInfoShortDesc.getClass();
                return aggregatedDiscountInfoShortDesc.getMetaInfo();
            case 7:
                ImageBadge imageBadge = (ImageBadge) obj;
                imageBadge.getClass();
                return String.valueOf(imageBadge.getImageDesc());
            case 8:
                String str3 = (String) obj;
                str3.getClass();
                return str3;
            case 9:
                String str4 = (String) obj;
                str4.getClass();
                return str4;
            case 10:
                kotlinx.serialization.json.g gVar = (kotlinx.serialization.json.g) obj;
                gVar.getClass();
                kotlinx.serialization.modules.d dVar = new kotlinx.serialization.modules.d();
                kotlin.jvm.internal.f fVarA = q.a(in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a.class);
                ArrayList<Pair> arrayList = new ArrayList();
                kotlin.jvm.internal.f fVarA2 = q.a(in.swiggy.android.swiggylocation.utils.eventmanager.c.class);
                KSerializer kSerializerSerializer = in.swiggy.android.swiggylocation.utils.eventmanager.c.Companion.serializer();
                kSerializerSerializer.getClass();
                arrayList.add(new Pair(fVarA2, kSerializerSerializer));
                for (Pair pair : arrayList) {
                    kotlin.reflect.c cVar = (kotlin.reflect.c) pair.f87263a;
                    KSerializer kSerializer = (KSerializer) pair.b;
                    cVar.getClass();
                    kSerializer.getClass();
                    kotlinx.serialization.modules.d.c(dVar, fVarA, cVar, kSerializer);
                }
                gVar.f88621i = dVar.a();
                return Unit.f87273a;
            case 11:
                w.e("SwiggyAppUpdateManagerV2", "completeUpdate(): successful request");
                return Unit.f87273a;
            case 12:
                ((com.google.android.gms.maps.model.g) obj).getClass();
                return Unit.f87273a;
            case 13:
                ((in.swiggy.android.blpathways.viewmodel.c) obj).getClass();
                return Unit.f87273a;
            case 14:
                kotlinx.serialization.json.g gVar2 = (kotlinx.serialization.json.g) obj;
                gVar2.getClass();
                gVar2.f88615c = true;
                return Unit.f87273a;
            case 15:
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1("DELETE FROM capped_data WHERE isDiscarded=1 AND isSynced=1");
                try {
                    cVarU1.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU1.close();
                }
            case 16:
                in.swiggy.android.cappingsdk.periodic.data.models.a aVar2 = (in.swiggy.android.cappingsdk.periodic.data.models.a) obj;
                aVar2.getClass();
                return in.swiggy.android.cappingsdk.periodic.data.models.a.a(aVar2, null, null, true, 0, 0L, 55);
            case 17:
                Throwable th = (Throwable) obj;
                w.e("ChatPollingViewModel", "pollingJob completed jobname ChatVmTrack " + (th != null ? th.getMessage() : null) + " " + th);
                return Unit.f87273a;
            case 18:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.G(-(w0Var.s.l0() * 80.0f));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((b0) obj).getClass();
                return Unit.f87273a;
            case 20:
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj;
                eVar.getClass();
                return eVar.e();
            case 21:
                in.swiggy.android.tejas.feature.listing.facets.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj;
                dVar2.getClass();
                return dVar2.a();
            case 22:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                w.l("LottieLoaderViewModel", th2);
                return Unit.f87273a;
            case 23:
                return new in.swiggy.android.compose.mrocart.a();
            case 24:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                w.l("SearchCardFacetMapper", th3);
                return Unit.f87273a;
            case 25:
                Throwable th4 = (Throwable) obj;
                th4.getClass();
                w.l("SearchFilterSuggestionsMapper", th4);
                return Unit.f87273a;
            case 26:
                in.swiggy.android.feature.search.presearchquery.h hVar = (in.swiggy.android.feature.search.presearchquery.h) obj;
                hVar.getClass();
                return hVar.z;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Throwable th5 = (Throwable) obj;
                th5.getClass();
                w.l("LottieLoaderViewModel", th5);
                return Unit.f87273a;
            case 28:
                String str5 = (String) obj;
                str5.getClass();
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = str5.toLowerCase(locale);
                lowerCase.getClass();
                return x.i(lowerCase);
            default:
                in.swiggy.kmm.asseturlbuilder.util.a aVar3 = (in.swiggy.kmm.asseturlbuilder.util.a) obj;
                String strB = aVar3 != null ? aVar3.b() : null;
                Uri uri = strB != null ? Uri.parse(strB) : null;
                in.swiggy.android.commons.utils.urltransformer.a aVar4 = in.swiggy.android.commons.utils.imageutil.g.f31996h;
                Uri uriB = aVar4 != null ? aVar4.b(uri) : null;
                int i2 = in.swiggy.kmm.asseturlbuilder.util.a.b;
                String string = uriB != null ? uriB.toString() : null;
                if (string == null) {
                    string = "";
                }
                return new in.swiggy.kmm.asseturlbuilder.util.h(string);
        }
    }

    public /* synthetic */ a(int i2) {
        this.f30117a = i2;
    }
}
