package in.swiggy.android.swiggylynx.plugin.dash;

import android.content.SharedPreferences;
import com.swiggy.lynx.webinterface.f;
import in.swiggy.android.imCart.data.i;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.store.m;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartUpdateLocalCartPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.im.feature.model.GetIMCartResponse;
import in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData;
import in.swiggy.android.tejas.im.feature.model.cartdata.InstamartStoresInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.ShipmentDetail;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.dash.DashPlugin$processUpdateIMCart$1", f = "DashPlugin.kt", l = {314, 328}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DashPlugin$processUpdateIMCart$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f65156a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f65157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InstamartUpdateLocalCartPayload f65158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f65160f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashPlugin$processUpdateIMCart$1(c cVar, InstamartUpdateLocalCartPayload instamartUpdateLocalCartPayload, SwiggyLynxWebView swiggyLynxWebView, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f65157c = cVar;
        this.f65158d = instamartUpdateLocalCartPayload;
        this.f65159e = swiggyLynxWebView;
        this.f65160f = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DashPlugin$processUpdateIMCart$1(this.f65157c, this.f65158d, this.f65159e, this.f65160f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DashPlugin$processUpdateIMCart$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0152, code lost:
    
        if (r4.d(r2) == r1) goto L56;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objB;
        GetIMCartData data;
        List<ShipmentDetail> shipmentDetailsV2;
        GetIMCartData data2;
        List<InstamartStoresInfo> storesInfo;
        List list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        c cVar = this.f65157c;
        m mVarL = null;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.imCart.data.persistance.b bVar = (in.swiggy.android.imCart.data.persistance.b) ((dagger.a) cVar.f65172i.f1977c).get();
            this.b = 1;
            objB = bVar.b();
            if (objB != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
            objB = obj;
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cVar = this.f65156a;
            l.b(obj);
        }
        ((y) ((dagger.a) cVar.f65172i.b).get()).w();
        ((y) ((dagger.a) cVar.f65172i.b).get()).C((j) ((in.swiggy.koordinates.compass.impl.c) cVar.f65168e).f85010f.getValue());
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        f.b(this.f65159e, this.f65160f, null, aVar, aVar.serializer(), 6);
        return Unit.f87273a;
        i iVar = (i) objB;
        m mVar = (iVar == null || (list = iVar.f52260a) == null) ? null : new m(list);
        InstamartUpdateLocalCartPayload instamartUpdateLocalCartPayload = this.f65158d;
        GetIMCartResponse getIMCartResponse = instamartUpdateLocalCartPayload.f65209a;
        GetIMCartResponse getIMCartResponse2 = instamartUpdateLocalCartPayload.f65209a;
        if (getIMCartResponse != null && (data2 = getIMCartResponse.getData()) != null && (storesInfo = data2.getStoresInfo()) != null) {
            mVarL = in.swiggy.android.imCart.data.network.utils.a.l(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.U(storesInfo, mVar));
        }
        m mVarM = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.m(mVar, mVarL);
        if (getIMCartResponse2 != null && (data = getIMCartResponse2.getData()) != null && (shipmentDetailsV2 = data.getShipmentDetailsV2()) != null) {
            androidx.camera.view.c cVar2 = cVar.f65172i;
            if (com.facebook.appevents.j.O(cVar.f65166c.getString("enable_shipment_id_sync", "true"), true)) {
                in.swiggy.android.imCart.shipment.a aVar2 = (in.swiggy.android.imCart.shipment.a) cVar2.f1979e;
                aVar2.b.clear();
                aVar2.f52449c.clear();
                SharedPreferences.Editor editorEdit = aVar2.f52448a.edit();
                editorEdit.remove("KEY_SHIPMENT_SLA_MAP");
                editorEdit.apply();
                for (ShipmentDetail shipmentDetail : shipmentDetailsV2) {
                    String storeId = shipmentDetail.getStoreId();
                    String sla = shipmentDetail.getServiceabilityDetails().getSla();
                    if (sla == null) {
                        sla = "";
                    }
                    String icon = shipmentDetail.getIcon();
                    if (icon == null) {
                        icon = "";
                    }
                    in.swiggy.android.imCart.shipment.b bVar2 = new in.swiggy.android.imCart.shipment.b(sla, icon, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.U(shipmentDetail.getServiceabilityDetails().getServiceabilityStatus()), shipmentDetail.getMeta(), shipmentDetail.getStoreId());
                    aVar2.getClass();
                    storeId.getClass();
                    aVar2.b.put(storeId, bVar2);
                    String id = shipmentDetail.getId();
                    String sla2 = shipmentDetail.getServiceabilityDetails().getSla();
                    if (sla2 == null) {
                        sla2 = "";
                    }
                    String icon2 = shipmentDetail.getIcon();
                    if (icon2 == null) {
                        icon2 = "";
                    }
                    aVar2.a(id, new in.swiggy.android.imCart.shipment.b(sla2, icon2, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.U(shipmentDetail.getServiceabilityDetails().getServiceabilityStatus()), shipmentDetail.getMeta(), shipmentDetail.getStoreId()));
                }
            }
        }
        if (mVarL != null) {
            c.D(cVar, mVarM);
            GetIMCartData data3 = getIMCartResponse2.getData();
            if (data3 != null) {
                i iVarM = in.swiggy.android.imCart.data.network.utils.a.m(data3, mVarM);
                in.swiggy.android.imCart.data.persistance.b bVar3 = (in.swiggy.android.imCart.data.persistance.b) ((dagger.a) cVar.f65172i.f1977c).get();
                this.f65156a = cVar;
                this.b = 2;
            }
            com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
            f.b(this.f65159e, this.f65160f, null, aVar3, aVar3.serializer(), 6);
        }
        return Unit.f87273a;
    }
}
