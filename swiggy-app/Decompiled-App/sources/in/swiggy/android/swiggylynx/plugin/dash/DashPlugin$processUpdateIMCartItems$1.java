package in.swiggy.android.swiggylynx.plugin.dash;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.lynx.webinterface.f;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.imCart.data.i;
import in.swiggy.android.imCart.data.o;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.BulkCartConstraints;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartUpdateCartItemsPayload;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.StoreInfo;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.WebCartItem;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemCustomisationDetails;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemVariation;
import in.swiggy.android.tejas.r;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.dash.DashPlugin$processUpdateIMCartItems$1", f = "DashPlugin.kt", l = {396, r.ERROR_CODE_BAD_REQUEST, r.ERROR_CODE_IRCTC_VALIDATION_FAILURE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DashPlugin$processUpdateIMCartItems$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65161a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InstamartUpdateCartItemsPayload f65162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f65164e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashPlugin$processUpdateIMCartItems$1(c cVar, InstamartUpdateCartItemsPayload instamartUpdateCartItemsPayload, SwiggyLynxWebView swiggyLynxWebView, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f65162c = instamartUpdateCartItemsPayload;
        this.f65163d = swiggyLynxWebView;
        this.f65164e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DashPlugin$processUpdateIMCartItems$1(this.b, this.f65162c, this.f65163d, this.f65164e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DashPlugin$processUpdateIMCartItems$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:170:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:173:0x02cf A[PHI: r40
  0x02cf: PHI (r40v7 in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView) = (r40v4 in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView), (r40v9 in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView) binds: [B:171:0x02cc, B:10:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:175:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:179:0x0327  */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0314, code lost:
    
        if (r3.y(r2) == r1) goto L177;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objB;
        SwiggyLynxWebView swiggyLynxWebView;
        i iVar;
        String str;
        SwiggyLynxWebView swiggyLynxWebView2;
        String strValueOf;
        ArrayList arrayList;
        String upperCase;
        String string;
        in.swiggy.android.imCart.data.persistance.b bVar;
        Double d2;
        Integer num;
        androidx.camera.view.c cVar;
        List list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65161a;
        SwiggyLynxWebView swiggyLynxWebView3 = this.f65163d;
        InstamartUpdateCartItemsPayload instamartUpdateCartItemsPayload = this.f65162c;
        c cVar2 = this.b;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.imCart.data.persistance.b bVar2 = (in.swiggy.android.imCart.data.persistance.b) ((dagger.a) cVar2.f65172i.f1977c).get();
            this.f65161a = 1;
            objB = bVar2.b();
            if (objB != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
            objB = obj;
        } else if (i2 == 2) {
            l.b(obj);
            swiggyLynxWebView = swiggyLynxWebView3;
            androidx.camera.view.c cVar3 = cVar2.f65172i;
            cVar = cVar2.f65172i;
            ((y) ((dagger.a) cVar3.b).get()).w();
            ((y) ((dagger.a) cVar.b).get()).C((j) ((in.swiggy.koordinates.compass.impl.c) cVar2.f65168e).f85010f.getValue());
            list = instamartUpdateCartItemsPayload.f65208c;
            if (list != null) {
                y yVar = (y) ((dagger.a) cVar.b).get();
                Set setI0 = CollectionsKt.I0(list);
                this.f65161a = 3;
            }
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            swiggyLynxWebView = swiggyLynxWebView3;
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        f.b(swiggyLynxWebView, this.f65164e, null, aVar, aVar.serializer(), 6);
        return Unit.f87273a;
        i iVar2 = (i) objB;
        instamartUpdateCartItemsPayload.getClass();
        List list2 = instamartUpdateCartItemsPayload.f65207a;
        List<WebCartItem> list3 = instamartUpdateCartItemsPayload.b;
        List<StoreInfo> list4 = list2;
        ArrayList arrayList2 = new ArrayList(b0.q(list4, 10));
        for (StoreInfo storeInfo : list4) {
            int i3 = storeInfo.f65210a;
            BulkCartConstraints bulkCartConstraints = storeInfo.f65213e;
            String strValueOf2 = String.valueOf(i3);
            Integer num2 = storeInfo.f65212d;
            int iIntValue = num2 != null ? num2.intValue() : 200;
            Double d3 = storeInfo.f65211c;
            double dDoubleValue = d3 != null ? d3.doubleValue() : 25000.0d;
            Double d4 = storeInfo.b;
            double dDoubleValue2 = d4 != null ? d4.doubleValue() : 100000.0d;
            ArrayList arrayList3 = arrayList2;
            in.swiggy.android.instamart_base.store.c cVar4 = new in.swiggy.android.instamart_base.store.c((bulkCartConstraints == null || (num = bulkCartConstraints.f65191a) == null) ? 100000 : num.intValue(), (bulkCartConstraints == null || (d2 = bulkCartConstraints.b) == null) ? 9999999.0d : d2.doubleValue());
            String str2 = storeInfo.f65214f;
            String string2 = str2 != null ? StringsKt.u0(str2).toString() : null;
            arrayList2 = arrayList3;
            arrayList2.add(new in.swiggy.android.instamart_base.store.l(strValueOf2, iIntValue, dDoubleValue, dDoubleValue2, cVar4, Intrinsics.e(string2, "PRIMARY") ? StoreType.PRIMARY : Intrinsics.e(string2, "SECONDARY") ? StoreType.SECONDARY : StoreType.INVALID, 352));
        }
        if (list3 != null) {
            ArrayList arrayList4 = new ArrayList();
            for (WebCartItem webCartItem : list3) {
                Integer num3 = webCartItem.f65218e;
                InstamartItemVariation instamartItemVariation = webCartItem.f65221h;
                if (num3 != null && num3.intValue() > 0 && (str = webCartItem.f65217d) != null) {
                    Boolean bool = webCartItem.f65222i;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    String str3 = webCartItem.f65215a;
                    if (str3 != null) {
                        Integer num4 = webCartItem.b;
                        if (num4 == null || (strValueOf = String.valueOf(num4.intValue())) == null) {
                            swiggyLynxWebView2 = swiggyLynxWebView3;
                            swiggyLynxWebView3 = swiggyLynxWebView2;
                        } else {
                            String str4 = webCartItem.f65223j;
                            if (str4 != null) {
                                swiggyLynxWebView2 = swiggyLynxWebView3;
                                String str5 = webCartItem.f65224k;
                                if (instamartItemVariation != null) {
                                    Double d5 = webCartItem.f65216c;
                                    Variation variationI0 = h0.i0(instamartItemVariation, d5 != null ? d5.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, str3, true, false, false, strValueOf, null, str4, null);
                                    if (variationI0 != null) {
                                        List<InstamartItemCustomisationDetails> customisationDetails = instamartItemVariation.getCustomisationDetails();
                                        if (customisationDetails != null) {
                                            List<InstamartItemCustomisationDetails> list5 = customisationDetails;
                                            arrayList = new ArrayList(b0.q(list5, 10));
                                            for (InstamartItemCustomisationDetails instamartItemCustomisationDetails : list5) {
                                                String recipientType = instamartItemCustomisationDetails.getRecipientType();
                                                if (recipientType == null || (string = StringsKt.u0(recipientType).toString()) == null) {
                                                    upperCase = null;
                                                } else {
                                                    upperCase = string.toUpperCase(Locale.ROOT);
                                                    upperCase.getClass();
                                                }
                                                String str6 = upperCase == null ? "" : upperCase;
                                                String recipientNumber = instamartItemCustomisationDetails.getRecipientNumber();
                                                String str7 = recipientNumber == null ? "" : recipientNumber;
                                                String message = instamartItemCustomisationDetails.getMessage();
                                                String str8 = message == null ? "" : message;
                                                String themeId = instamartItemCustomisationDetails.getThemeId();
                                                String str9 = themeId == null ? "" : themeId;
                                                String recipientName = instamartItemCustomisationDetails.getRecipientName();
                                                String str10 = recipientName == null ? "" : recipientName;
                                                String imageUrl = instamartItemCustomisationDetails.getImageUrl();
                                                arrayList.add(new o(str7, str8, str9, str10, str6, imageUrl == null ? "" : imageUrl));
                                                str5 = str5;
                                            }
                                        } else {
                                            arrayList = null;
                                        }
                                        String str11 = str5;
                                        List list6 = arrayList;
                                        if (arrayList == null) {
                                            list6 = EmptyList.f87280a;
                                        }
                                        arrayList4.add(new in.swiggy.android.imCart.data.l(str, num3.intValue(), variationI0, zBooleanValue, strValueOf, str11, null, null, null, null, list6, 32672));
                                    }
                                }
                                swiggyLynxWebView3 = swiggyLynxWebView2;
                            }
                        }
                    }
                }
            }
            swiggyLynxWebView = swiggyLynxWebView3;
            if (!arrayList4.isEmpty()) {
                iVar = new i(arrayList2, arrayList4, iVar2 != null ? iVar2.f52261c : null, iVar2 != null ? iVar2.f52262d : null, iVar2 != null ? iVar2.f52263e : null, iVar2 != null ? iVar2.f52266h : null, iVar2 != null ? iVar2.f52265g : null, iVar2 != null ? iVar2.f52266h : null, iVar2 != null ? iVar2.f52267i : null, iVar2 != null ? iVar2.f52268j : null, (Boolean) null, iVar2 != null ? iVar2.f52270l : null, (Integer) null, (List) null, 13312);
            }
            if (iVar != null) {
                c.D(cVar2, in.swiggy.android.discovery.viewmodels.l.L(iVar.f52260a));
                bVar = (in.swiggy.android.imCart.data.persistance.b) ((dagger.a) cVar2.f65172i.f1977c).get();
                this.f65161a = 2;
                if (bVar.d(iVar) != coroutineSingletons) {
                    androidx.camera.view.c cVar5 = cVar2.f65172i;
                    cVar = cVar2.f65172i;
                    ((y) ((dagger.a) cVar5.b).get()).w();
                    ((y) ((dagger.a) cVar.b).get()).C((j) ((in.swiggy.koordinates.compass.impl.c) cVar2.f65168e).f85010f.getValue());
                    list = instamartUpdateCartItemsPayload.f65208c;
                    if (list != null) {
                        y yVar2 = (y) ((dagger.a) cVar.b).get();
                        Set setI1 = CollectionsKt.I0(list);
                        this.f65161a = 3;
                    }
                    com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                    f.b(swiggyLynxWebView, this.f65164e, null, aVar2, aVar2.serializer(), 6);
                }
                return coroutineSingletons;
            }
            com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(this.f65164e, 1, "Incorrect item update request", aVar3, aVar3.serializer());
            return Unit.f87273a;
        }
        swiggyLynxWebView = swiggyLynxWebView3;
        iVar = null;
        if (iVar != null) {
            c.D(cVar2, in.swiggy.android.discovery.viewmodels.l.L(iVar.f52260a));
            bVar = (in.swiggy.android.imCart.data.persistance.b) ((dagger.a) cVar2.f65172i.f1977c).get();
            this.f65161a = 2;
            if (bVar.d(iVar) != coroutineSingletons) {
                androidx.camera.view.c cVar6 = cVar2.f65172i;
                cVar = cVar2.f65172i;
                ((y) ((dagger.a) cVar6.b).get()).w();
                ((y) ((dagger.a) cVar.b).get()).C((j) ((in.swiggy.koordinates.compass.impl.c) cVar2.f65168e).f85010f.getValue());
                list = instamartUpdateCartItemsPayload.f65208c;
                if (list != null) {
                    y yVar3 = (y) ((dagger.a) cVar.b).get();
                    Set setI2 = CollectionsKt.I0(list);
                    this.f65161a = 3;
                }
                com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                f.b(swiggyLynxWebView, this.f65164e, null, aVar4, aVar4.serializer(), 6);
            }
            return coroutineSingletons;
        }
        com.swiggy.lynx.model.response.a aVar5 = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.a(this.f65164e, 1, "Incorrect item update request", aVar5, aVar5.serializer());
        return Unit.f87273a;
    }
}
