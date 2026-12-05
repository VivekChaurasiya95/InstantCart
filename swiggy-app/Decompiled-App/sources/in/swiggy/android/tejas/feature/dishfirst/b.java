package in.swiggy.android.tejas.feature.dishfirst;

import com.google.android.gms.maps.model.LatLng;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.feature.google.directions.model.e;
import in.swiggy.android.tejas.feature.locationbased.h;
import in.swiggy.android.tejas.feature.order.model.network.DashPackageDetails;
import in.swiggy.android.tejas.feature.order.model.network.g;
import in.swiggy.android.tejas.feature.order.model.network.p;
import in.swiggy.android.tejas.feature.recommends.i;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66141a;

    public /* synthetic */ b(int i2) {
        this.f66141a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x022c  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        Integer statusCode;
        Integer statusCode2;
        in.swiggy.android.tejas.feature.order.refund.a aVar;
        List refundDetails;
        switch (this.f66141a) {
            case 0:
                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) obj;
                c cVar = c.INSTANCE;
                menuItemV2Entity.getClass();
                String strO = menuItemV2Entity.getData().getRestaurant().o();
                return Boolean.valueOf((strO == null || StringsKt.T(strO) || !menuItemV2Entity.getShowRestaurantInfo()) ? false : true);
            case 1:
                Response response = (Response) obj;
                response.getClass();
                if (response.isSuccessful()) {
                    in.swiggy.android.tejas.commons.api.models.a aVar2 = (in.swiggy.android.tejas.commons.api.models.a) response.body();
                    z = Intrinsics.e(aVar2 != null ? Boolean.valueOf(aVar2.h()) : null, Boolean.TRUE);
                }
                return Boolean.valueOf(z);
            case 2:
                Response response2 = (Response) obj;
                response2.getClass();
                return Boolean.valueOf(response2.isSuccessful());
            case 3:
                Response response3 = (Response) obj;
                response3.getClass();
                return Boolean.valueOf(response3.body() != null);
            case 4:
                Response response4 = (Response) obj;
                response4.getClass();
                in.swiggy.android.tejas.commons.api.models.a aVar3 = (in.swiggy.android.tejas.commons.api.models.a) response4.body();
                return Boolean.valueOf((aVar3 == null || (statusCode = aVar3.getStatusCode()) == null || statusCode.intValue() != 0) ? false : true);
            case 5:
                Response response5 = (Response) obj;
                response5.getClass();
                return Boolean.valueOf(response5.isSuccessful());
            case 6:
                Response response6 = (Response) obj;
                response6.getClass();
                return Boolean.valueOf(response6.isSuccessful());
            case 7:
                Response response7 = (Response) obj;
                response7.getClass();
                return (in.swiggy.android.tejas.feature.google.directions.model.c) response7.body();
            case 8:
                in.swiggy.android.tejas.feature.google.directions.model.c cVar2 = (in.swiggy.android.tejas.feature.google.directions.model.c) obj;
                cVar2.getClass();
                List directions = cVar2.getDirections();
                return Boolean.valueOf(Intrinsics.e(directions != null ? Boolean.valueOf(!directions.isEmpty()) : null, Boolean.TRUE));
            case 9:
                Response response8 = (Response) obj;
                response8.getClass();
                return (e) response8.body();
            case 10:
                e eVar = (e) obj;
                eVar.getClass();
                List directions2 = eVar.getDirections();
                return Boolean.valueOf(Intrinsics.e(directions2 != null ? Boolean.valueOf(!directions2.isEmpty()) : null, Boolean.TRUE));
            case 11:
                LatLng latLng = (LatLng) obj;
                latLng.getClass();
                return latLng.f21233a + "," + latLng.b;
            case 12:
                Response response9 = (Response) obj;
                response9.getClass();
                return Boolean.valueOf(response9.isSuccessful());
            case 13:
                Response response10 = (Response) obj;
                response10.getClass();
                return (in.swiggy.android.tejas.commons.api.models.a) response10.body();
            case 14:
                in.swiggy.android.tejas.commons.api.models.a aVar4 = (in.swiggy.android.tejas.commons.api.models.a) obj;
                aVar4.getClass();
                return (h) aVar4.getData();
            case 15:
                Response response11 = (Response) obj;
                response11.getClass();
                return Boolean.valueOf(response11.isSuccessful());
            case 16:
                Response response12 = (Response) obj;
                response12.getClass();
                in.swiggy.android.tejas.commons.api.models.a aVar5 = (in.swiggy.android.tejas.commons.api.models.a) response12.body();
                return Boolean.valueOf((aVar5 == null || (statusCode2 = aVar5.getStatusCode()) == null || statusCode2.intValue() != 200) ? false : true);
            case 17:
                Response response13 = (Response) obj;
                response13.getClass();
                return Boolean.valueOf(response13.isSuccessful());
            case 18:
                Response response14 = (Response) obj;
                response14.getClass();
                return (in.swiggy.android.tejas.feature.order.model.network.serialized.c) response14.body();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Response response15 = (Response) obj;
                response15.getClass();
                in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) response15.body();
                return Boolean.valueOf(bVar != null ? bVar.h() : false);
            case 20:
                Response response16 = (Response) obj;
                response16.getClass();
                return response16;
            case 21:
                Response response17 = (Response) obj;
                response17.getClass();
                return Boolean.valueOf(response17.isSuccessful());
            case 22:
                Response response18 = (Response) obj;
                response18.getClass();
                in.swiggy.android.tejas.commons.api.models.a aVar6 = (in.swiggy.android.tejas.commons.api.models.a) response18.body();
                return Boolean.valueOf(aVar6 != null ? aVar6.h() : false);
            case 23:
                Response response19 = (Response) obj;
                response19.getClass();
                in.swiggy.android.tejas.commons.api.models.a aVar7 = (in.swiggy.android.tejas.commons.api.models.a) response19.body();
                return (aVar7 == null || (aVar = (in.swiggy.android.tejas.feature.order.refund.a) aVar7.getData()) == null || (refundDetails = aVar.getRefundDetails()) == null) ? EmptyList.f87280a : refundDetails;
            case 24:
                p pVar = (p) obj;
                in.swiggy.android.tejas.feature.orderdetails.c.a aVar8 = in.swiggy.android.tejas.feature.orderdetails.c.Companion;
                pVar.getClass();
                return String.valueOf(pVar.getPaymentMethod());
            case 25:
                g gVar = (g) obj;
                in.swiggy.android.tejas.feature.orderdetails.c.a aVar9 = in.swiggy.android.tejas.feature.orderdetails.c.Companion;
                gVar.getClass();
                DashPackageDetails dashPackageDetailsF = gVar.getPackageDetails();
                return String.valueOf(dashPackageDetailsF != null ? dashPackageDetailsF.getType() : null);
            case 26:
                g gVar2 = (g) obj;
                in.swiggy.android.tejas.feature.orderdetails.c.a aVar10 = in.swiggy.android.tejas.feature.orderdetails.c.Companion;
                gVar2.getClass();
                DashPackageDetails dashPackageDetailsF2 = gVar2.getPackageDetails();
                return String.valueOf(dashPackageDetailsF2 != null ? dashPackageDetailsF2.getDetails() : null);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Response response20 = (Response) obj;
                response20.getClass();
                return Boolean.valueOf(response20.isSuccessful());
            case 28:
                Response response21 = (Response) obj;
                response21.getClass();
                return (i) response21.body();
            default:
                i iVar = (i) obj;
                iVar.getClass();
                return iVar;
        }
    }
}
