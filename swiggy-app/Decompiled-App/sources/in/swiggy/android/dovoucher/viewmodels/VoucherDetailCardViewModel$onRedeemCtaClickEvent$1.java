package in.swiggy.android.dovoucher.viewmodels;

import android.net.Uri;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import in.swiggy.android.dovoucher.models.VoucherItem;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.viewmodels.VoucherDetailCardViewModel$onRedeemCtaClickEvent$1", f = "VoucherDetailCardViewModel.kt", l = {546}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VoucherDetailCardViewModel$onRedeemCtaClickEvent$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47507a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SkuData f47508c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherDetailCardViewModel$onRedeemCtaClickEvent$1(p pVar, SkuData skuData, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pVar;
        this.f47508c = skuData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoucherDetailCardViewModel$onRedeemCtaClickEvent$1(this.b, this.f47508c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherDetailCardViewModel$onRedeemCtaClickEvent$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0199  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x0132  */
    /* JADX WARN: Code duplicated, block: B:98:0x0157  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int minAllowed;
        DealInformation deal;
        String str;
        String str2;
        String str3;
        Object objA;
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        JsonArray asJsonArray;
        JsonElement jsonElement;
        String asString;
        JsonElement jsonElement2;
        String string;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47507a;
        p pVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            pVar.Q.f(true);
            Integer num = new Integer(pVar.M.b);
            if (num.intValue() <= 0) {
                num = null;
            }
            SkuData skuData = this.f47508c;
            if (num != null) {
                minAllowed = num.intValue();
            } else {
                SkuInfoData info = skuData.getInfo();
                minAllowed = (info == null || (deal = info.getDeal()) == null) ? 1 : deal.getMinAllowed();
            }
            VoucherItem voucherItemC = pVar.c4().c(skuData, minAllowed);
            if (voucherItemC.getItemId().length() == 0) {
                p.R3(pVar);
                return Unit.f87273a;
            }
            String str4 = (String) pVar.f47555j.getValue(pVar, p.U[1]);
            String str5 = (str4 == null || str4.equalsIgnoreCase("DINECASH_DEAL_DETAIL")) ? null : str4;
            in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b bVar = pVar.A;
            String strI = bVar != null ? bVar.i() : null;
            Set set = in.swiggy.android.dovoucher.utils.a.f47483a;
            if (strI == null || StringsKt.T(strI)) {
                str = null;
            } else {
                Uri uri = Uri.parse(strI);
                uri.getClass();
                Uri uriA = in.swiggy.android.dovoucher.utils.a.a(uri);
                if (uriA == null || (queryParameter3 = uriA.getQueryParameter("childId")) == null) {
                    queryParameter3 = uri.getQueryParameter("childId");
                }
                str = queryParameter3;
            }
            if (strI == null || StringsKt.T(strI)) {
                str2 = null;
            } else {
                Uri uri2 = Uri.parse(strI);
                uri2.getClass();
                Uri uriA2 = in.swiggy.android.dovoucher.utils.a.a(uri2);
                if (uriA2 == null || (queryParameter2 = uriA2.getQueryParameter("subjectType")) == null) {
                    queryParameter2 = uri2.getQueryParameter("subjectType");
                }
                str2 = queryParameter2;
            }
            if (strI == null || StringsKt.T(strI)) {
                str3 = null;
            } else {
                Uri uri3 = Uri.parse(strI);
                uri3.getClass();
                Uri uriA3 = in.swiggy.android.dovoucher.utils.a.a(uri3);
                if (uriA3 == null || (queryParameter = uriA3.getQueryParameter("dealId")) == null) {
                    queryParameter = uri3.getQueryParameter("dealId");
                }
                str3 = queryParameter;
            }
            in.swiggy.android.dovoucher.repositories.a aVar = pVar.L;
            if (aVar == null) {
                Intrinsics.l("dineCashCartRepository");
                throw null;
            }
            List listC = z.c(voucherItemC);
            this.f47507a = 1;
            objA = aVar.a(listC, str5, str, str2, str3, this);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            objA = ((Result) obj).f87264a;
        }
        kotlin.k kVar = Result.b;
        if (!(objA instanceof Result.Failure)) {
            JsonObject jsonObject = (JsonObject) objA;
            if (jsonObject == null) {
                p.R3(pVar);
            } else {
                if (pVar.L == null) {
                    Intrinsics.l("dineCashCartRepository");
                    throw null;
                }
                JsonElement jsonElement3 = jsonObject.get("data");
                if (jsonElement3 != null && jsonElement3.isJsonObject()) {
                    JsonObject asJsonObject = jsonElement3.getAsJsonObject();
                    JsonElement jsonElement4 = asJsonObject.get("orders");
                    if (jsonElement4 == null) {
                        asJsonArray = null;
                    } else {
                        if (!jsonElement4.isJsonArray()) {
                            jsonElement4 = null;
                        }
                        if (jsonElement4 != null) {
                            asJsonArray = jsonElement4.getAsJsonArray();
                        } else {
                            asJsonArray = null;
                        }
                    }
                    if (asJsonArray == null || asJsonArray.size() <= 0) {
                        jsonElement = asJsonObject.get("order_group_id");
                        if (jsonElement == null) {
                            asString = null;
                        } else {
                            if (!jsonElement.isJsonPrimitive()) {
                                jsonElement = null;
                            }
                            if (jsonElement != null || (asString = jsonElement.getAsString()) == null || asString.length() <= 0) {
                                asString = null;
                            }
                        }
                    } else {
                        JsonElement jsonElement5 = asJsonArray.get(0);
                        if (!jsonElement5.isJsonObject()) {
                            jsonElement5 = null;
                        }
                        JsonObject asJsonObject2 = jsonElement5 != null ? jsonElement5.getAsJsonObject() : null;
                        if (asJsonObject2 == null || (jsonElement2 = asJsonObject2.get("order_id")) == null) {
                            jsonElement = asJsonObject.get("order_group_id");
                            if (jsonElement == null) {
                                asString = null;
                            } else {
                                if (!jsonElement.isJsonPrimitive()) {
                                    jsonElement = null;
                                }
                                if (jsonElement != null) {
                                    asString = null;
                                } else {
                                    asString = null;
                                }
                            }
                        } else {
                            if (!jsonElement2.isJsonPrimitive()) {
                                jsonElement2 = null;
                            }
                            if (jsonElement2 == null || (asString = jsonElement2.getAsString()) == null) {
                                jsonElement = asJsonObject.get("order_group_id");
                                if (jsonElement == null) {
                                    asString = null;
                                } else {
                                    if (!jsonElement.isJsonPrimitive()) {
                                        jsonElement = null;
                                    }
                                    if (jsonElement != null) {
                                        asString = null;
                                    } else {
                                        asString = null;
                                    }
                                }
                            } else {
                                if (asString.length() <= 0) {
                                    asString = null;
                                }
                                if (asString == null) {
                                    jsonElement = asJsonObject.get("order_group_id");
                                    if (jsonElement == null) {
                                        asString = null;
                                    } else {
                                        if (!jsonElement.isJsonPrimitive()) {
                                            jsonElement = null;
                                        }
                                        if (jsonElement != null) {
                                            asString = null;
                                        } else {
                                            asString = null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    asString = null;
                }
                if (asString == null || asString.length() == 0) {
                    p.R3(pVar);
                } else {
                    Set set2 = in.swiggy.android.dovoucher.utils.a.f47483a;
                    in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b bVar2 = pVar.A;
                    String strI2 = bVar2 != null ? bVar2.i() : null;
                    if (strI2 == null || StringsKt.T(strI2) || StringsKt.T(asString)) {
                        string = null;
                    } else {
                        Uri uri4 = Uri.parse(strI2);
                        uri4.getClass();
                        Uri uriA4 = in.swiggy.android.dovoucher.utils.a.a(uri4);
                        if (uriA4 == null) {
                            string = null;
                        } else {
                            String queryParameter4 = uri4.getQueryParameter("pushScreen");
                            if (queryParameter4 == null || StringsKt.T(queryParameter4)) {
                                queryParameter4 = null;
                            }
                            Uri.Builder builderAppendQueryParameter = uriA4.buildUpon().appendQueryParameter("orderId", asString);
                            if (queryParameter4 != null) {
                                builderAppendQueryParameter.appendQueryParameter("pushScreen", queryParameter4);
                            }
                            String string2 = builderAppendQueryParameter.build().toString();
                            string2.getClass();
                            Uri.Builder builderBuildUpon = Uri.parse("swiggy://webviewV2").buildUpon();
                            Set<String> queryParameterNames = uri4.getQueryParameterNames();
                            queryParameterNames.getClass();
                            ArrayList<String> arrayList = new ArrayList();
                            for (Object obj2 : queryParameterNames) {
                                String str6 = (String) obj2;
                                if (in.swiggy.android.dovoucher.utils.a.f47483a.contains(str6) && !Intrinsics.e(str6, "webview_url") && !Intrinsics.e(str6, "pushScreen")) {
                                    arrayList.add(obj2);
                                }
                            }
                            for (String str7 : arrayList) {
                                String queryParameter5 = uri4.getQueryParameter(str7);
                                if (queryParameter5 != null) {
                                    builderBuildUpon.appendQueryParameter(str7, queryParameter5);
                                }
                            }
                            if (queryParameter4 != null) {
                                builderBuildUpon.appendQueryParameter("pushScreen", queryParameter4);
                            }
                            if (uri4.getQueryParameter("payment_plugin") == null) {
                                builderBuildUpon.appendQueryParameter("payment_plugin", "true");
                            }
                            builderBuildUpon.appendQueryParameter("webview_url", string2);
                            string = builderBuildUpon.build().toString();
                        }
                    }
                    if (string == null || string.length() == 0) {
                        p.R3(pVar);
                    } else {
                        pVar.Q.f(false);
                        pVar.R.f(true);
                        in.swiggy.android.discovery.services.a aVar2 = pVar.T;
                        if (aVar2 != null) {
                            aVar2.c(string, null, null);
                        }
                        pVar.r.setValue(Boolean.TRUE);
                    }
                }
            }
        }
        if (Result.a(objA) != null) {
            p.R3(pVar);
        }
        return Unit.f87273a;
    }
}
