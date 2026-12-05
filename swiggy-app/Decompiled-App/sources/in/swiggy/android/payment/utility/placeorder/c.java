package in.swiggy.android.payment.utility.placeorder;

import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.k;
import in.swiggy.android.commonsui.ui.fragment.CustomDialog;
import in.swiggy.android.mvvm.home.i0;
import in.swiggy.android.mvvm.home.viewmodel.s;
import in.swiggy.android.tejas.api.BaseException;
import in.swiggy.android.tejas.api.SwiggyGenericErrorException;
import in.swiggy.android.tejas.feature.order.legacy.model.Order;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61803a = 1;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f61804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f61805d;

    public /* synthetic */ c(j jVar, f fVar, Map map) {
        this.b = jVar;
        this.f61804c = fVar;
        this.f61805d = map;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        String strC;
        in.swiggy.android.tejas.feature.order.model.network.serialized.a aVar;
        Long lD;
        Integer numC;
        LinkedHashMap linkedHashMap;
        Order orderB;
        FragmentManager supportFragmentManager;
        int i2 = this.f61803a;
        Map map = this.f61805d;
        f fVar = this.f61804c;
        j jVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.payment.utility.paymentservice.service.a aVar2 = fVar.f61814g;
                f fVar2 = (f) jVar.f69688c;
                k kVar = (k) obj;
                in.swiggy.android.tejas.api.models.d dVar = (in.swiggy.android.tejas.api.models.d) kVar.f32014a;
                if (dVar != null) {
                    if (dVar.a() == null) {
                        in.swiggy.android.tejas.payment.model.placeorder.e eVar = (in.swiggy.android.tejas.payment.model.placeorder.e) dVar.b();
                        Order orderB2 = eVar != null ? eVar.getOrder() : null;
                        if (orderB2 != null) {
                            try {
                                orderB2.i();
                            } catch (Throwable th) {
                                FirebaseCrashlytics.getInstance().recordException(th);
                            }
                        }
                        in.swiggy.android.tejas.payment.model.placeorder.e eVar2 = (in.swiggy.android.tejas.payment.model.placeorder.e) dVar.b();
                        f fVar3 = (f) jVar.f69688c;
                        if (eVar2 == null) {
                            jVar.n(eVar2, null);
                        } else if (eVar2.getRetryDelayTime() == null || ((lD = eVar2.getRetryDelayTime()) != null && lD.longValue() == 0)) {
                            s sVar = (s) jVar.b;
                            SharedPreferences.Editor editorEdit = fVar3.f61815h.edit();
                            Order orderB3 = eVar2.getOrder();
                            editorEdit.putString("last_placed_order_id", orderB3 != null ? orderB3.getOrderId() : null);
                            Order orderB4 = eVar2.getOrder();
                            editorEdit.putString("last_placed_order", orderB4 != null ? orderB4.j() : null);
                            editorEdit.putBoolean("fire_launch_api_after_order_placed", true);
                            editorEdit.apply();
                            if (sVar != null) {
                                Order orderB5 = eVar2.getOrder();
                                String strJ = orderB5 != null ? orderB5.j() : null;
                                List listA = eVar2.getDashOrders();
                                if (listA == null || (aVar = (in.swiggy.android.tejas.feature.order.model.network.serialized.a) CollectionsKt.firstOrNull(listA)) == null) {
                                    strC = null;
                                } else {
                                    strC = m.t().c(aVar);
                                    strC.getClass();
                                }
                                if (strJ != null || strC != null) {
                                    sVar.f57856a.R4().a(new i0(strJ, strC));
                                }
                            }
                            com.bumptech.glide.f.O(new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(29, fVar3, eVar2));
                        } else {
                            if (eVar2.getRetryCount() == null || ((numC = eVar2.getRetryCount()) != null && numC.intValue() == 0)) {
                                fVar3.f61819l = fVar3.f61820m;
                            } else {
                                Integer numC2 = eVar2.getRetryCount();
                                numC2.getClass();
                                fVar3.f61819l = numC2.intValue();
                            }
                            Long lD2 = eVar2.getRetryDelayTime();
                            lD2.getClass();
                            fVar3.n = lD2.longValue();
                            jVar.o();
                        }
                        break;
                    } else {
                        if (map != null) {
                            linkedHashMap = new LinkedHashMap(map);
                            BaseException baseException = (BaseException) dVar.a();
                            linkedHashMap.put("paymentStatusCode", String.valueOf(baseException != null ? Integer.valueOf(baseException.errorCode) : null));
                        } else {
                            linkedHashMap = null;
                        }
                        BaseException baseException2 = (BaseException) dVar.a();
                        String strA = baseException2 != null ? baseException2.a() : null;
                        aVar2.getClass();
                        in.swiggy.android.tejas.payment.model.placeorder.e eVar3 = (in.swiggy.android.tejas.payment.model.placeorder.e) dVar.b();
                        fVar.d(strA, "confirm_order", (eVar3 == null || (orderB = eVar3.getOrder()) == null) ? null : orderB.getOrderId(), linkedHashMap);
                        BaseException baseException3 = (BaseException) dVar.a();
                        Integer numValueOf = baseException3 != null ? Integer.valueOf(baseException3.errorCode) : null;
                        if (numValueOf != null && numValueOf.intValue() == 1) {
                            in.swiggy.android.tejas.payment.model.placeorder.e eVar4 = (in.swiggy.android.tejas.payment.model.placeorder.e) dVar.b();
                            BaseException baseException4 = (BaseException) dVar.a();
                            f.a(fVar2, eVar4 != null ? eVar4.getOrder() : null);
                            fVar2.f61817j.v(baseException4 != null ? baseException4.errorCode : 0, baseException4 != null ? baseException4.a() : null);
                        } else if (numValueOf != null && numValueOf.intValue() == 2) {
                            in.swiggy.android.tejas.payment.model.placeorder.e eVar5 = (in.swiggy.android.tejas.payment.model.placeorder.e) dVar.b();
                            BaseException baseException5 = (BaseException) dVar.a();
                            f.a(fVar2, eVar5 != null ? eVar5.getOrder() : null);
                            fVar2.f61817j.v(baseException5 != null ? baseException5.errorCode : 0, baseException5 != null ? baseException5.a() : null);
                        } else if (numValueOf != null && numValueOf.intValue() == 4) {
                            in.swiggy.android.tejas.payment.model.placeorder.e eVar6 = (in.swiggy.android.tejas.payment.model.placeorder.e) dVar.b();
                            BaseException baseException6 = (BaseException) dVar.a();
                            f.a(fVar2, eVar6 != null ? eVar6.getOrder() : null);
                            fVar2.f61817j.v(baseException6 != null ? baseException6.errorCode : 0, baseException6 != null ? baseException6.a() : null);
                        } else if (numValueOf != null && numValueOf.intValue() == 5) {
                            in.swiggy.android.tejas.payment.model.placeorder.e eVar7 = (in.swiggy.android.tejas.payment.model.placeorder.e) dVar.b();
                            BaseException baseException7 = (BaseException) dVar.a();
                            f.a(fVar2, eVar7 != null ? eVar7.getOrder() : null);
                            fVar2.f61817j.v(baseException7 != null ? baseException7.errorCode : 0, baseException7 != null ? baseException7.a() : null);
                        } else if (numValueOf != null && numValueOf.intValue() == 6) {
                            in.swiggy.android.tejas.payment.model.placeorder.e eVar8 = (in.swiggy.android.tejas.payment.model.placeorder.e) dVar.b();
                            BaseException baseException8 = (BaseException) dVar.a();
                            s sVar2 = (s) jVar.b;
                            if (sVar2 != null) {
                                sVar2.b(baseException8);
                            }
                            f.a(fVar2, eVar8 != null ? eVar8.getOrder() : null);
                            fVar2.f61817j.v(baseException8 != null ? baseException8.errorCode : 0, baseException8 != null ? baseException8.a() : null);
                        } else if (numValueOf != null && numValueOf.intValue() == 7) {
                            in.swiggy.android.tejas.payment.model.placeorder.e eVar9 = (in.swiggy.android.tejas.payment.model.placeorder.e) dVar.b();
                            BaseException baseException9 = (BaseException) dVar.a();
                            f.a(fVar2, eVar9 != null ? eVar9.getOrder() : null);
                            fVar2.f61817j.v(baseException9 != null ? baseException9.errorCode : 0, baseException9 != null ? baseException9.a() : null);
                        } else if (numValueOf != null && numValueOf.intValue() == 64) {
                            in.swiggy.android.tejas.payment.model.placeorder.e eVar10 = (in.swiggy.android.tejas.payment.model.placeorder.e) dVar.b();
                            BaseException baseException10 = (BaseException) dVar.a();
                            f.a(fVar2, eVar10 != null ? eVar10.getOrder() : null);
                            fVar2.f61817j.v(baseException10 != null ? baseException10.errorCode : 0, baseException10 != null ? baseException10.a() : null);
                        } else if (numValueOf != null && numValueOf.intValue() == 23) {
                            jVar.o();
                        } else {
                            jVar.n((in.swiggy.android.tejas.payment.model.placeorder.e) dVar.b(), (BaseException) dVar.a());
                        }
                    }
                }
                SwiggyGenericErrorException swiggyGenericErrorException = (SwiggyGenericErrorException) kVar.b;
                if (swiggyGenericErrorException != null) {
                    jVar.n(null, swiggyGenericErrorException);
                    String strC2 = swiggyGenericErrorException.c();
                    aVar2.getClass();
                    fVar.d(strC2, "confirm_order", null, map);
                }
                break;
            default:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                th2.getClass();
                s sVar3 = (s) jVar.b;
                f fVar4 = (f) jVar.f69688c;
                String string = fVar4.f61813f.getString(in.swiggy.android.payment.f.payment_timeout_message);
                string.getClass();
                try {
                    CustomDialog customDialogU = in.swiggy.android.commonapp.navigator.a.u(1, null, string, null, null, in.swiggy.android.tejas.oldapi.models.googleplace.c.OK_RESPONSE, ((in.swiggy.android.dependencyconfig.d) fVar4.f61818k).a(), BusinessLine.Food);
                    customDialogU.y1(new in.swiggy.android.nux.loginsignup.ui.otp.a(10, sVar3, fVar4));
                    AppCompatActivity appCompatActivity = (AppCompatActivity) fVar4.f61812e.get();
                    if (appCompatActivity != null && (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) != null) {
                        in.swiggy.android.dodineoutwidgets.di.a.M(customDialogU, supportFragmentManager, "dialog", false);
                    }
                } catch (Exception e2) {
                    FirebaseCrashlytics.getInstance().recordException(e2);
                }
                String message = th2.getMessage();
                fVar.f61814g.getClass();
                fVar.d(message, "confirm_order", null, map);
                break;
        }
    }

    public /* synthetic */ c(Map map, f fVar, j jVar) {
        this.f61805d = map;
        this.f61804c = fVar;
        this.b = jVar;
    }
}
