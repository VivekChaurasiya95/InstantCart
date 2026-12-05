package com.google.android.play.core.integrity;

import androidx.compose.foundation.text.selection.y0;
import androidx.compose.runtime.t0;
import com.bureau.devicefingerprint.models.ErrorResponse;
import com.bureau.devicefingerprint.models.SubmitResponse;
import com.bureau.devicefingerprint.tools.DataCallback;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyper.constants.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.dagger.j4;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.google.android.play.integrity.internal.i, DataCallback, io.reactivex.functions.c, io.reactivex.n, OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f22678a;

    public d(int i2) {
        switch (i2) {
            case 4:
                this.f22678a = new AtomicBoolean(false);
                break;
            default:
                this.f22678a = new com.moengage.core.internal.cache.b(0);
                break;
        }
    }

    public static String b(in.swiggy.android.payment.utility.juspay.model.a aVar) {
        String strD;
        String strF;
        String strF2;
        String strF3;
        String strF4;
        String strF5;
        String strF6;
        String strF7;
        String strF8;
        String strF9;
        String strF10;
        String strF11;
        if (aVar.getValue() == null || (strD = aVar.getValue().getScreenName()) == null) {
            return "-";
        }
        switch (strD.hashCode()) {
            case -1751204163:
                return (strD.equals("mgmtoptions") && j4.y(aVar, "selectoption") && (strF = aVar.getValue().getValue()) != null) ? strF : "-";
            case -1006550130:
                return (strD.equals("simselection_errorpopup") && j4.y(aVar, "buttontwoclick") && (strF2 = aVar.getValue().getValue()) != null) ? strF2 : "-";
            case -717752442:
                if (!strD.equals("mgmtoptions_deregisterpopup")) {
                    return "-";
                }
                String strB = aVar.getValue().getAction();
                return ((Intrinsics.e(strB, "buttontwoclick") || Intrinsics.e(strB, "buttononeclick")) && (strF3 = aVar.getValue().getValue()) != null) ? strF3 : "-";
            case -517618225:
                return (strD.equals(Labels.System.PERMISSION) && j4.y(aVar, "getpermission")) ? "continue" : "-";
            case -394435740:
                return (strD.equals("faq_questions") && j4.y(aVar, "selectquestion") && (strF4 = aVar.getValue().getValue()) != null) ? strF4 : "-";
            case -373632255:
                if (!strD.equals("linkedaccounts_listmgmt_primaryaccountpopup")) {
                    return "-";
                }
                String strB2 = aVar.getValue().getAction();
                return ((Intrinsics.e(strB2, "buttontwoclick") || Intrinsics.e(strB2, "buttononeclick")) && (strF5 = aVar.getValue().getValue()) != null) ? strF5 : "-";
            case 130126957:
                return (strD.equals("raiseissue") && j4.y(aVar, "submit") && (strF6 = aVar.getValue().getValue()) != null) ? strF6 : "-";
            case 456432449:
                if (!strD.equals("linkedaccounts_listmgmt_deletepopup")) {
                    return "-";
                }
                String strB3 = aVar.getValue().getAction();
                return ((Intrinsics.e(strB3, "buttononeclick") || Intrinsics.e(strB3, "buttontwoclick")) && (strF7 = aVar.getValue().getValue()) != null) ? strF7 : "-";
            case 597178005:
                return (strD.equals("simselection") && j4.y(aVar, "proceed")) ? "continue" : "-";
            case 1368614629:
                return (strD.equals("faq_categories") && j4.y(aVar, "selectcategory") && (strF8 = aVar.getValue().getValue()) != null) ? strF8 : "-";
            case 1637699642:
                return (strD.equals("myqueries") && j4.y(aVar, "showquerydetail") && (strF9 = aVar.getValue().getValue()) != null) ? strF9 : "-";
            case 1802177685:
                if (!strD.equals("confirmation_exitsetup")) {
                    return "-";
                }
                String strB4 = aVar.getValue().getAction();
                if (Intrinsics.e(strB4, "continuesetup")) {
                    return "retry";
                }
                return Intrinsics.e(strB4, "exitsetup") ? "yes" : "-";
            case 1985739114:
                return (strD.equals("setmpin") && j4.y(aVar, "proceed") && (strF10 = aVar.getValue().getValue()) != null) ? strF10 : "-";
            case 2049480698:
                if (!strD.equals("linkedaccounts_listmgmt_litederegisterpopup")) {
                    return "-";
                }
                String strB5 = aVar.getValue().getAction();
                return ((Intrinsics.e(strB5, "buttononeclick") || Intrinsics.e(strB5, "buttontwoclick")) && (strF11 = aVar.getValue().getValue()) != null) ? strF11 : "-";
            default:
                return "-";
        }
    }

    @Override // com.google.android.play.integrity.internal.k
    public /* bridge */ /* synthetic */ Object a() {
        return new c((h) ((com.google.android.play.integrity.internal.h) this.f22678a).a());
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        return ((Class) this.f22678a).cast(obj);
    }

    public String c() {
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) this.f22678a)).f85010f.getValue()).b;
        if (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
            return ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).a();
        }
        return null;
    }

    public double d() {
        return ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) this.f22678a)).f85010f.getValue()).f84864a.f85061a;
    }

    public double e() {
        return ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) this.f22678a)).f85010f.getValue()).f84864a.b;
    }

    public Object f(String str, Function0 function0) {
        str.getClass();
        com.moengage.core.internal.cache.b bVar = (com.moengage.core.internal.cache.b) this.f22678a;
        bVar.getClass();
        ConcurrentHashMap concurrentHashMap = bVar.f23997a;
        final y0 y0Var = new y0(2, function0);
        Object objComputeIfAbsent = concurrentHashMap.computeIfAbsent(str, new Function() { // from class: com.moengage.core.internal.cache.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return y0Var.invoke(obj);
            }
        });
        objComputeIfAbsent.getClass();
        return objComputeIfAbsent;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:158:0x049b  */
    /* JADX WARN: Code duplicated, block: B:161:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:162:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:165:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:168:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:171:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:177:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:181:0x050c  */
    /* JADX WARN: Code duplicated, block: B:283:0x06af A[PHI: r3 r4
  0x06af: PHI (r3v43 java.lang.Object) = 
  (r3v37 java.lang.Object)
  (r3v37 java.lang.Object)
  (r3v37 java.lang.Object)
  (r3v37 java.lang.Object)
  (r3v37 java.lang.Object)
  (r3v39 java.lang.Object)
  (r3v44 java.lang.Object)
 binds: [B:277:0x069b, B:280:0x06a6, B:282:0x06ac, B:289:0x06c5, B:285:0x06b9, B:200:0x0554, B:181:0x050c] A[DONT_GENERATE, DONT_INLINE]
  0x06af: PHI (r4v69 in.swiggy.android.payment.utility.juspay.model.a) = 
  (r4v50 in.swiggy.android.payment.utility.juspay.model.a)
  (r4v50 in.swiggy.android.payment.utility.juspay.model.a)
  (r4v50 in.swiggy.android.payment.utility.juspay.model.a)
  (r4v50 in.swiggy.android.payment.utility.juspay.model.a)
  (r4v50 in.swiggy.android.payment.utility.juspay.model.a)
  (r4v63 in.swiggy.android.payment.utility.juspay.model.a)
  (r4v70 in.swiggy.android.payment.utility.juspay.model.a)
 binds: [B:277:0x069b, B:280:0x06a6, B:282:0x06ac, B:289:0x06c5, B:285:0x06b9, B:200:0x0554, B:181:0x050c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:303:0x06f7 A[PHI: r6
  0x06f7: PHI (r6v41 java.lang.String) = (r6v39 java.lang.String), (r6v42 java.lang.String) binds: [B:301:0x06f3, B:295:0x06da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:313:0x071e A[PHI: r6
  0x071e: PHI (r6v44 java.lang.String) = 
  (r6v36 java.lang.String)
  (r6v37 java.lang.String)
  (r6v38 java.lang.String)
  (r6v40 java.lang.String)
  (r6v43 java.lang.String)
  (r6v45 java.lang.String)
 binds: [B:311:0x071a, B:308:0x070d, B:305:0x0701, B:298:0x06e7, B:292:0x06ce, B:287:0x06bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:388:0x0862  */
    /* JADX WARN: Code duplicated, block: B:392:0x0874 A[PHI: r3 r4 r6
  0x0874: PHI (r3v32 java.lang.Object) = (r3v26 java.lang.Object), (r3v33 java.lang.Object) binds: [B:390:0x0871, B:335:0x078f] A[DONT_GENERATE, DONT_INLINE]
  0x0874: PHI (r4v45 in.swiggy.android.payment.utility.juspay.model.a) = (r4v39 in.swiggy.android.payment.utility.juspay.model.a), (r4v46 in.swiggy.android.payment.utility.juspay.model.a) binds: [B:390:0x0871, B:335:0x078f] A[DONT_GENERATE, DONT_INLINE]
  0x0874: PHI (r6v31 java.lang.String) = (r6v25 java.lang.String), (r6v32 java.lang.String) binds: [B:390:0x0871, B:335:0x078f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:394:0x087c  */
    /* JADX WARN: Code duplicated, block: B:395:0x087f  */
    /* JADX WARN: Code duplicated, block: B:398:0x0887  */
    /* JADX WARN: Code duplicated, block: B:400:0x0895  */
    /* JADX WARN: Code duplicated, block: B:402:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:406:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:409:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:413:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:416:0x08ef  */
    /* JADX WARN: Code duplicated, block: B:417:0x0907  */
    /* JADX WARN: Code duplicated, block: B:420:0x0915  */
    /* JADX WARN: Code duplicated, block: B:422:0x091b  */
    /* JADX WARN: Code duplicated, block: B:426:0x0924  */
    /* JADX WARN: Code duplicated, block: B:429:0x092c  */
    /* JADX WARN: Code duplicated, block: B:448:0x097c  */
    /* JADX WARN: Code duplicated, block: B:451:0x098a  */
    /* JADX WARN: Code duplicated, block: B:459:0x09a6  */
    /* JADX WARN: Code duplicated, block: B:460:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:462:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:465:0x09c7  */
    /* JADX WARN: Code duplicated, block: B:473:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:474:0x09e6  */
    /* JADX WARN: Code duplicated, block: B:476:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:479:0x0a04  */
    /* JADX WARN: Code duplicated, block: B:487:0x0a20  */
    /* JADX WARN: Code duplicated, block: B:488:0x0a23  */
    /* JADX WARN: Code duplicated, block: B:490:0x0a33  */
    /* JADX WARN: Code duplicated, block: B:493:0x0a41  */
    /* JADX WARN: Code duplicated, block: B:501:0x0a5d  */
    /* JADX WARN: Code duplicated, block: B:502:0x0a60  */
    /* JADX WARN: Code duplicated, block: B:504:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:507:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:514:0x0aa4  */
    /* JADX WARN: Code duplicated, block: B:517:0x0aac  */
    /* JADX WARN: Code duplicated, block: B:518:0x0ab0  */
    /* JADX WARN: Code duplicated, block: B:521:0x0ab8  */
    /* JADX WARN: Code duplicated, block: B:522:0x0abc  */
    /* JADX WARN: Code duplicated, block: B:525:0x0ac4  */
    /* JADX WARN: Code duplicated, block: B:526:0x0ac8  */
    /* JADX WARN: Code duplicated, block: B:529:0x0ad0  */
    /* JADX WARN: Code duplicated, block: B:530:0x0ad4  */
    /* JADX WARN: Code duplicated, block: B:533:0x0adc  */
    /* JADX WARN: Code duplicated, block: B:534:0x0ae0  */
    /* JADX WARN: Code duplicated, block: B:537:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:538:0x0aec  */
    /* JADX WARN: Code duplicated, block: B:541:0x0af4  */
    /* JADX WARN: Code duplicated, block: B:542:0x0af8  */
    /* JADX WARN: Code duplicated, block: B:545:0x0b02  */
    /* JADX WARN: Code duplicated, block: B:546:0x0b06  */
    /* JADX WARN: Code duplicated, block: B:549:0x0b0e  */
    /* JADX WARN: Code duplicated, block: B:550:0x0b12  */
    /* JADX WARN: Code duplicated, block: B:553:0x0b1a  */
    /* JADX WARN: Code duplicated, block: B:554:0x0b1e  */
    /* JADX WARN: Code duplicated, block: B:557:0x0b26  */
    /* JADX WARN: Code duplicated, block: B:560:0x0b2e  */
    /* JADX WARN: Code duplicated, block: B:561:0x0b32  */
    /* JADX WARN: Code duplicated, block: B:564:0x0b3a  */
    /* JADX WARN: Code duplicated, block: B:565:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:568:0x0b46  */
    /* JADX WARN: Code duplicated, block: B:569:0x0b4a  */
    /* JADX WARN: Code duplicated, block: B:572:0x0b51  */
    /* JADX WARN: Code duplicated, block: B:575:0x0b5a  */
    /* JADX WARN: Code duplicated, block: B:576:0x0b5d  */
    /* JADX WARN: Code duplicated, block: B:579:0x0b66  */
    /* JADX WARN: Code duplicated, block: B:580:0x0b69  */
    /* JADX WARN: Code duplicated, block: B:583:0x0b72  */
    /* JADX WARN: Code duplicated, block: B:584:0x0b75  */
    /* JADX WARN: Code duplicated, block: B:587:0x0b7e  */
    /* JADX WARN: Code duplicated, block: B:588:0x0b81  */
    /* JADX WARN: Code duplicated, block: B:591:0x0b8a  */
    /* JADX WARN: Code duplicated, block: B:592:0x0b8d  */
    /* JADX WARN: Code duplicated, block: B:595:0x0b96  */
    /* JADX WARN: Code duplicated, block: B:596:0x0b99  */
    /* JADX WARN: Code duplicated, block: B:598:0x0ba1  */
    /* JADX WARN: Code duplicated, block: B:599:0x0ba3  */
    /* JADX WARN: Code duplicated, block: B:601:0x0ba7  */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0647, code lost:
    
        if (in.swiggy.android.dagger.j4.y(r4, "pay") == false) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0649, code lost:
    
        r0 = "click-click-to-pay-1-tap-upi";
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x068e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.e(r0, "(buttonaction click)") != false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x06b9, code lost:
    
        if (r0.equals("checkbal") == false) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x06bc, code lost:
    
        r6 = "setupliteacc";
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x06c5, code lost:
    
        if (r0.equals("changepin") == false) goto L283;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:282:0x06ac. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(String str, JSONObject jSONObject) {
        Object failure;
        Object obj;
        Object obj2;
        Object obj3;
        String str2;
        Object obj4;
        String strA;
        String str3;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        in.swiggy.android.payment.utility.juspay.model.b bVarB;
        String strD;
        String str4;
        in.swiggy.android.payment.utility.juspay.model.b bVarB2;
        String strE;
        String strA2;
        String str5;
        in.swiggy.android.payment.utility.juspay.model.b bVarB3;
        String strE2;
        String strA3;
        String str6;
        in.swiggy.android.payment.utility.juspay.model.b bVarB4;
        String strE3;
        String strA4;
        String str7;
        in.swiggy.android.payment.utility.juspay.model.b bVarB5;
        String strE4;
        String strA5;
        String str8;
        in.swiggy.android.payment.utility.juspay.model.b bVarB6;
        String str9;
        in.swiggy.android.payment.utility.juspay.model.b bVarB7;
        String strD2;
        String strC;
        in.swiggy.android.payment.utility.juspay.model.b bVarB8;
        in.swiggy.android.payment.utility.juspay.model.b bVarB9;
        String str10;
        in.swiggy.android.payment.utility.juspay.model.a aVar;
        String str11;
        HashMap map;
        in.swiggy.android.payment.utility.juspay.model.b bVarB10;
        String strB;
        String strF;
        String strD3;
        String strF2;
        String strB2;
        in.swiggy.android.payment.utility.juspay.model.b bVarB11;
        Object obj9;
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) this.f22678a;
        try {
            kotlin.k kVar = Result.b;
            failure = ((in.swiggy.android.payment.utility.juspay.model.a) kotlin.jvm.internal.m.t().a(jSONObject.getString(PaymentConstants.PAYLOAD), in.swiggy.android.payment.utility.juspay.model.a.class)).c();
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            failure = null;
        }
        in.swiggy.android.payment.utility.juspay.model.a aVar3 = (in.swiggy.android.payment.utility.juspay.model.a) failure;
        if (aVar3 == null || aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() == null) {
            return;
        }
        boolean zE = Intrinsics.e(aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String(), "check_balance_cs");
        String str12 = "current_screen";
        String str13 = "change_upi_pin_cs";
        String str14 = "status_info_cs";
        String str15 = "delete_vpa_account_cs";
        Object obj10 = "txnhistory_0";
        String str16 = "set_upi_pin_cs";
        Object obj11 = "faq_answers";
        Object obj12 = "mgmtoptions";
        Object obj13 = "confirmation_safetyinfo";
        Object obj14 = "simselection_errorpopup";
        Object obj15 = "litetopup";
        Object obj16 = "mgmtoptions_deregisterpopup";
        Object obj17 = "loader_onboarding_sendsms";
        Object obj18 = "linkedaccounts_fetchmgmt";
        Object obj19 = Labels.System.PERMISSION;
        Object obj20 = "faq_questions";
        Object obj21 = "linkedaccounts_listmgmt_primaryaccountpopup";
        Object obj22 = "linkedaccounts_list";
        Object obj23 = "linkedaccounts_pay";
        Object obj24 = "txnhistory";
        Object obj25 = "loader_onboarding_searchaccounts";
        Object obj26 = "linkedaccounts_listmgmt_deletepopup";
        if (zE) {
            obj = "raiseissue";
            str12 = "current_screen";
            obj2 = "linkedaccounts_listmgmt";
        } else {
            obj2 = "linkedaccounts_listmgmt";
            if (!Intrinsics.e(aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String(), "set_upi_pin_cs") && !Intrinsics.e(aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String(), "delete_vpa_account_cs") && !Intrinsics.e(aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String(), "status_info_cs") && !Intrinsics.e(aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String(), "change_upi_pin_cs")) {
                if ((!Intrinsics.e(aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String(), "current_screen") && !Intrinsics.e(aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String(), "on_click")) || (bVarB11 = aVar3.getValue()) == null || bVarB11.getScreenName() == null) {
                    return;
                }
                String strD4 = aVar3.getValue().getScreenName();
                switch (strD4.hashCode()) {
                    case -1946048646:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        obj3 = "linkedaccounts_fetch";
                        if (!strD4.equals(obj3)) {
                        }
                        str2 = "payment";
                        if (str != null) {
                            str2 = "management";
                            obj4 = obj3;
                            if (!str.equals("management")) {
                                str2 = "payment";
                            }
                        } else {
                            obj4 = obj3;
                        }
                        if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                            strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                            str3 = str2;
                            switch (strA.hashCode()) {
                                case -1453746702:
                                    obj5 = obj2;
                                    obj6 = obj18;
                                    obj7 = obj19;
                                    obj8 = obj20;
                                    if (strA.equals(str12) && (bVarB = aVar3.getValue()) != null && bVarB.getScreenName() != null) {
                                        strD = aVar3.getValue().getScreenName();
                                        switch (strD.hashCode()) {
                                            case -1946048646:
                                                if (strD.equals(obj4)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                }
                                                break;
                                            case -1751204163:
                                                if (strD.equals(obj12)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-1tapupi-account-page";
                                                }
                                                break;
                                            case -1508216805:
                                                if (strD.equals(obj10)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-transaction-history-page";
                                                }
                                                break;
                                            case -1355451316:
                                                if (strD.equals(obj11)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-FAQ-l2-detail-page";
                                                }
                                                break;
                                            case -1115860790:
                                                if (strD.equals(obj13)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-safety-check-1-tap-upi";
                                                }
                                                break;
                                            case -746759486:
                                                if (strD.equals(obj15)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-upi-lite-add-money";
                                                }
                                                break;
                                            case -684658087:
                                                if (strD.equals(obj17)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-sms-verification-1-tap-upi";
                                                }
                                                break;
                                            case -608143557:
                                                if (strD.equals(obj6)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                }
                                                break;
                                            case -517618225:
                                                if (strD.equals(obj7)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-permission-halfcard";
                                                }
                                                break;
                                            case -394435740:
                                                if (strD.equals(obj8)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-FAQ-l1-detail-page";
                                                }
                                                break;
                                            case -157354593:
                                                if (strD.equals(obj5)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-linked-accounts-page";
                                                }
                                                break;
                                            case 75954142:
                                                if (strD.equals(obj22)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-click-to-pay-1-tap-upi";
                                                }
                                                break;
                                            case 130126957:
                                                if (strD.equals(obj)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-transaction-history-l2-submit";
                                                }
                                                break;
                                            case 141001064:
                                                if (strD.equals(obj23)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-click-to-pay-1-tap-upi";
                                                }
                                                break;
                                            case 428416774:
                                                if (strD.equals(obj25)) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-bank-verification-1-tap-upi";
                                                }
                                                break;
                                            case 597178005:
                                                if (strD.equals("simselection")) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-mobile-verification-1-tap-upi";
                                                }
                                                break;
                                            case 1368614629:
                                                if (strD.equals("faq_categories")) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-FAQ-page";
                                                }
                                                break;
                                            case 1558930603:
                                                if (strD.equals("setuplite")) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-UPI-lite-halfcard";
                                                }
                                                break;
                                            case 1637699642:
                                                if (strD.equals("myqueries")) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-query-history-page";
                                                }
                                                break;
                                            case 1800479926:
                                                if (strD.equals("allbanks")) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                }
                                                break;
                                            case 1802177685:
                                                if (strD.equals("confirmation_exitsetup")) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-close-activation-1-tap-upi";
                                                }
                                                break;
                                            case 1985739114:
                                                if (strD.equals("setmpin")) {
                                                    str4 = null;
                                                } else {
                                                    str4 = "impression-check-credentials-setuppin";
                                                }
                                                break;
                                            default:
                                                str4 = null;
                                                break;
                                        }
                                        if (str4 != null) {
                                            aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                        }
                                    }
                                    break;
                                case -1267361926:
                                    if (strA.equals(str13) && (bVarB2 = aVar3.getValue()) != null && (strE = bVarB2.getStatus()) != null && strE.equals("success")) {
                                        strA2 = aVar3.getValue().getAccRefId();
                                        if (strA2 == null) {
                                            str5 = "-";
                                        } else {
                                            str5 = strA2;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                    }
                                    break;
                                case -753472632:
                                    if (strA.equals(str16) && (bVarB3 = aVar3.getValue()) != null && (strE2 = bVarB3.getStatus()) != null && strE2.equals("success")) {
                                        strA3 = aVar3.getValue().getAccRefId();
                                        if (strA3 == null) {
                                            str6 = "-";
                                        } else {
                                            str6 = strA3;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                    }
                                    break;
                                case -545996726:
                                    if (strA.equals("check_balance_cs") && (bVarB4 = aVar3.getValue()) != null && (strE3 = bVarB4.getStatus()) != null && strE3.equals("success")) {
                                        strA4 = aVar3.getValue().getAccRefId();
                                        if (strA4 == null) {
                                            str7 = "-";
                                        } else {
                                            str7 = strA4;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                    }
                                    break;
                                case -187408594:
                                    if (strA.equals(str15) && (bVarB5 = aVar3.getValue()) != null && (strE4 = bVarB5.getStatus()) != null && strE4.equals("success")) {
                                        strA5 = aVar3.getValue().getAccRefId();
                                        if (strA5 == null) {
                                            str8 = "-";
                                        } else {
                                            str8 = strA5;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                    }
                                    break;
                                case 751045204:
                                    if (!strA.equals(str14)) {
                                        bVarB6 = aVar3.getValue();
                                        if (bVarB6 != null || (strC = bVarB6.getCom.payu.threedsbase.constants.APIConstants.BIN_INFO_ERROR_MESSAGE java.lang.String()) == null) {
                                            str9 = "-";
                                        } else {
                                            str9 = strC;
                                        }
                                        bVarB7 = aVar3.getValue();
                                        if (bVarB7 == null && (strD2 = bVarB7.getScreenName()) != null) {
                                            String strD5 = aVar3.getValue().getScreenName();
                                            int iHashCode = strD5.hashCode();
                                            if (iHashCode != -1997062807) {
                                                if (iHashCode != 284841764) {
                                                    if (iHashCode != 335112158 || !strD5.equals("simselection_error")) {
                                                    }
                                                } else if (!strD5.equals("status_half_success")) {
                                                }
                                            } else if (!strD5.equals("status_half_error")) {
                                            }
                                            aVar2.a(aVar2.f(9999, str3, strD2, "1-tap-upi", str9));
                                            break;
                                        }
                                    }
                                    break;
                                case 1834095400:
                                    if (strA.equals("on_click") && (bVarB8 = aVar3.getValue()) != null && bVarB8.getScreenName() != null) {
                                        bVarB9 = aVar3.getValue();
                                        if (bVarB9 == null && (strD3 = bVarB9.getScreenName()) != null) {
                                            Object obj27 = obj22;
                                            Object obj28 = obj;
                                            switch (strD3.hashCode()) {
                                                case -1946048646:
                                                    obj2 = obj2;
                                                    aVar = aVar3;
                                                    str10 = "setupliteacc";
                                                    if (strD3.equals(obj4)) {
                                                        if (j4.y(aVar, "continue")) {
                                                            str11 = "click-select-tag-bank-ac-to-reg-1-tap-upi";
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    obj2 = obj2;
                                                    aVar = aVar3;
                                                    str10 = "setupliteacc";
                                                    if (strD3.equals(obj12) && j4.y(aVar, "selectoption") && (strF2 = aVar.getValue().getValue()) != null) {
                                                        switch (strF2.hashCode()) {
                                                            case -1177391934:
                                                                if (strF2.equals("accmgmt")) {
                                                                    str11 = "click-1tapupi-account-page";
                                                                    break;
                                                                }
                                                                break;
                                                            case 101142:
                                                                if (strF2.equals("faq")) {
                                                                    str11 = "click-1tapupi-account-page";
                                                                    break;
                                                                }
                                                                break;
                                                            case 190609130:
                                                                if (strF2.equals(obj24)) {
                                                                    str11 = "click-1tapupi-account-page";
                                                                    break;
                                                                }
                                                                break;
                                                            case 655087462:
                                                                if (strF2.equals("queries")) {
                                                                    str11 = "click-1tapupi-account-page";
                                                                }
                                                                break;
                                                            case 1671308008:
                                                                if (strF2.equals("disable")) {
                                                                    str11 = "click-1tapupi-account-page";
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                    break;
                                                case -1115860790:
                                                    obj2 = obj2;
                                                    aVar = aVar3;
                                                    str10 = "setupliteacc";
                                                    if (strD3.equals(obj13) && j4.y(aVar, "continuesetup")) {
                                                        str11 = "click-safety-check-1-tap-upi";
                                                    }
                                                    break;
                                                case -1006550130:
                                                    obj2 = obj2;
                                                    aVar = aVar3;
                                                    str10 = "setupliteacc";
                                                    if (strD3.equals(obj14) && j4.y(aVar, "buttontwoclick")) {
                                                        str11 = "click-retry-sms-verification-failure-1-tap-upi";
                                                    }
                                                    break;
                                                case -746759486:
                                                    obj2 = obj2;
                                                    aVar = aVar3;
                                                    str10 = "setupliteacc";
                                                    if (strD3.equals(obj15) && j4.y(aVar, "proceed")) {
                                                        str11 = "click-upi-lite-add-money";
                                                    }
                                                    break;
                                                case -717752442:
                                                    obj2 = obj2;
                                                    aVar = aVar3;
                                                    str10 = "setupliteacc";
                                                    if (strD3.equals(obj16)) {
                                                        String strB3 = aVar.getValue().getAction();
                                                        if (Intrinsics.e(strB3, "buttontwoclick") || Intrinsics.e(strB3, "buttononeclick")) {
                                                            str11 = "click-delink-1tapupi-account";
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                case -608143557:
                                                    obj2 = obj2;
                                                    aVar = aVar3;
                                                    str10 = "setupliteacc";
                                                    if (strD3.equals(obj18)) {
                                                        if (j4.y(aVar, "continue")) {
                                                            str11 = "click-select-tag-bank-ac-to-reg-1-tap-upi";
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                case -517618225:
                                                    obj2 = obj2;
                                                    aVar = aVar3;
                                                    str10 = "setupliteacc";
                                                    if (strD3.equals(obj19) && j4.y(aVar, "getpermission")) {
                                                        str11 = "click-permission-halfcard";
                                                    }
                                                    break;
                                                case -394435740:
                                                    obj2 = obj2;
                                                    aVar = aVar3;
                                                    str10 = "setupliteacc";
                                                    if (strD3.equals(obj20) && j4.y(aVar, "selectquestion")) {
                                                        str11 = "click-l2-FAQ-page";
                                                    }
                                                    break;
                                                case -373632255:
                                                    obj2 = obj2;
                                                    aVar = aVar3;
                                                    str10 = "setupliteacc";
                                                    if (strD3.equals(obj21)) {
                                                        String strB4 = aVar.getValue().getAction();
                                                        if (Intrinsics.e(strB4, "buttontwoclick") || Intrinsics.e(strB4, "buttononeclick")) {
                                                            str11 = "click-set-default-account-halfcard";
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                case -157354593:
                                                    obj2 = obj2;
                                                    aVar = aVar3;
                                                    if (strD3.equals(obj2) && (strB2 = aVar.getValue().getAction()) != null) {
                                                        switch (strB2.hashCode()) {
                                                            case -1449044114:
                                                                str10 = "setupliteacc";
                                                                if (strB2.equals("setasprimary")) {
                                                                    str11 = "click-1tapupi-acc-update-action";
                                                                    break;
                                                                }
                                                                break;
                                                            case -1335458389:
                                                                str10 = "setupliteacc";
                                                                if (strB2.equals("delete")) {
                                                                    str11 = "click-1tapupi-acc-update-action";
                                                                    break;
                                                                }
                                                                break;
                                                            case -1148172707:
                                                                str10 = "setupliteacc";
                                                                if (strB2.equals("addbank")) {
                                                                    str11 = "click-1tapupi-acc-update-action";
                                                                    break;
                                                                }
                                                                break;
                                                            case -746759486:
                                                                str10 = "setupliteacc";
                                                                if (strB2.equals(obj15)) {
                                                                    str11 = "click-upi-lite-select-on-acc-page";
                                                                    break;
                                                                }
                                                                break;
                                                            case -350331418:
                                                                str10 = "setupliteacc";
                                                                if (strB2.equals("resetpin")) {
                                                                    str11 = "click-1tapupi-acc-update-action";
                                                                    break;
                                                                }
                                                                break;
                                                            case 445929810:
                                                                str10 = "setupliteacc";
                                                                if (strB2.equals("litederegister")) {
                                                                    str11 = "click-upi-lite-select-on-acc-page";
                                                                    break;
                                                                }
                                                                break;
                                                            case 620318710:
                                                                str10 = "setupliteacc";
                                                                if (strB2.equals(str10)) {
                                                                    str11 = "click-1tapupi-acc-update-action";
                                                                    break;
                                                                }
                                                                break;
                                                            case 1455276005:
                                                                break;
                                                            case 1536891397:
                                                                break;
                                                            default:
                                                                str10 = "setupliteacc";
                                                                break;
                                                        }
                                                    } else {
                                                        str10 = "setupliteacc";
                                                        break;
                                                    }
                                                    break;
                                                case 75954142:
                                                    aVar = aVar3;
                                                    if (strD3.equals(obj27)) {
                                                        String strB5 = aVar.getValue().getAction();
                                                        if (Intrinsics.e(strB5, "addbank")) {
                                                            str11 = "click-add-new-bank-ac-reg-1-tap-upi";
                                                            str10 = "setupliteacc";
                                                        }
                                                    }
                                                    obj2 = obj2;
                                                    str10 = "setupliteacc";
                                                    break;
                                                case 130126957:
                                                    aVar = aVar3;
                                                    if (strD3.equals(obj28) && j4.y(aVar, "submit")) {
                                                        str11 = "click-transaction-history-l2-submit";
                                                        str10 = "setupliteacc";
                                                    }
                                                    obj2 = obj2;
                                                    str10 = "setupliteacc";
                                                    break;
                                                case 141001064:
                                                    aVar = aVar3;
                                                    if (strD3.equals(obj23)) {
                                                    }
                                                    obj2 = obj2;
                                                    str10 = "setupliteacc";
                                                    break;
                                                case 456432449:
                                                    aVar = aVar3;
                                                    if (strD3.equals(obj26)) {
                                                        String strB6 = aVar.getValue().getAction();
                                                        if (Intrinsics.e(strB6, "buttononeclick") || Intrinsics.e(strB6, "buttontwoclick")) {
                                                            str11 = "click-remove-account-halfcard";
                                                            str10 = "setupliteacc";
                                                        }
                                                    }
                                                    obj2 = obj2;
                                                    str10 = "setupliteacc";
                                                    break;
                                                case 597178005:
                                                    aVar = aVar3;
                                                    if (strD3.equals("simselection") && j4.y(aVar, "proceed")) {
                                                        str11 = "click-mobile-verification-1-tap-upi";
                                                        str10 = "setupliteacc";
                                                    }
                                                    obj2 = obj2;
                                                    str10 = "setupliteacc";
                                                    break;
                                                case 821396632:
                                                    aVar = aVar3;
                                                    if (strD3.equals("txndetails") && j4.y(aVar, "transactiondetails") && Intrinsics.e(aVar.getValue().getValue(), "gotoraiseissue")) {
                                                        str11 = "click-transaction-history-page";
                                                        str10 = "setupliteacc";
                                                    }
                                                    obj2 = obj2;
                                                    str10 = "setupliteacc";
                                                    break;
                                                case 1368614629:
                                                    aVar = aVar3;
                                                    if (strD3.equals("faq_categories") && j4.y(aVar, "selectcategory")) {
                                                        str11 = "click-l1-FAQ-page";
                                                        str10 = "setupliteacc";
                                                    }
                                                    obj2 = obj2;
                                                    str10 = "setupliteacc";
                                                    break;
                                                case 1558930603:
                                                    aVar = aVar3;
                                                    if (strD3.equals("setuplite") && j4.y(aVar, "openlitetopupscreen")) {
                                                        str11 = "click-UPI-lite-halfcard";
                                                        str10 = "setupliteacc";
                                                    }
                                                    obj2 = obj2;
                                                    str10 = "setupliteacc";
                                                    break;
                                                case 1637699642:
                                                    aVar = aVar3;
                                                    if (strD3.equals("myqueries") && j4.y(aVar, "showquerydetail")) {
                                                        str11 = "click-here-query-history-page";
                                                        str10 = "setupliteacc";
                                                    }
                                                    obj2 = obj2;
                                                    str10 = "setupliteacc";
                                                    break;
                                                case 1800479926:
                                                    aVar = aVar3;
                                                    if (strD3.equals("allbanks")) {
                                                        String strB7 = aVar.getValue().getAction();
                                                        if (Intrinsics.e(strB7, "selectbank")) {
                                                            str11 = "click-select-bank-ac-to-reg-1-tap-upi";
                                                        } else if (Intrinsics.e(strB7, "changesimclick")) {
                                                            str11 = "click-change-number-to-reg-1-tap-upi";
                                                        }
                                                        str10 = "setupliteacc";
                                                    }
                                                    obj2 = obj2;
                                                    str10 = "setupliteacc";
                                                    break;
                                                case 1802177685:
                                                    aVar = aVar3;
                                                    if (strD3.equals("confirmation_exitsetup")) {
                                                        String strB8 = aVar.getValue().getAction();
                                                        if (Intrinsics.e(strB8, "continuesetup") || Intrinsics.e(strB8, "exitsetup")) {
                                                            str11 = "click-quit-activation-1-tap-upi";
                                                            str10 = "setupliteacc";
                                                        }
                                                    }
                                                    obj2 = obj2;
                                                    str10 = "setupliteacc";
                                                    break;
                                                case 1985739114:
                                                    if (strD3.equals("setmpin")) {
                                                        aVar = aVar3;
                                                        if (j4.y(aVar, "proceed")) {
                                                            str11 = "click-continue-check-credentials-setuppin";
                                                            str10 = "setupliteacc";
                                                        }
                                                        obj2 = obj2;
                                                    } else {
                                                        obj2 = obj2;
                                                        aVar = aVar3;
                                                    }
                                                    str10 = "setupliteacc";
                                                    break;
                                                case 2049480698:
                                                    if (strD3.equals("linkedaccounts_listmgmt_litederegisterpopup")) {
                                                        String strB9 = aVar3.getValue().getAction();
                                                        if (Intrinsics.e(strB9, "buttononeclick") || Intrinsics.e(strB9, "buttontwoclick")) {
                                                            str11 = "click-upi-lite-deactivate";
                                                            aVar = aVar3;
                                                            str10 = "setupliteacc";
                                                        }
                                                    }
                                                    obj2 = obj2;
                                                    aVar = aVar3;
                                                    str10 = "setupliteacc";
                                                    break;
                                                default:
                                                    obj2 = obj2;
                                                    aVar = aVar3;
                                                    str10 = "setupliteacc";
                                                    break;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null && Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null && !j4.y(aVar, str10)) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                        } else {
                                            obj2 = obj2;
                                            str10 = "setupliteacc";
                                            aVar = aVar3;
                                        }
                                        str11 = null;
                                        if (str11 != null) {
                                            if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                            } else {
                                                map = new HashMap();
                                                bVarB10 = aVar.getValue();
                                                if (bVarB10 != null) {
                                                    strB = aVar.getValue().getAction();
                                                    if (strB == null) {
                                                        strB = "-";
                                                    }
                                                    map.put("action", strB);
                                                    if (bVarB10.getValue() != null) {
                                                        strF = aVar.getValue().getValue();
                                                        if (strF == null) {
                                                            strF = "-";
                                                        }
                                                        map.put("account_id", strF);
                                                    }
                                                }
                                                aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                            }
                                        }
                                    }
                                    break;
                            }
                        }
                        break;
                    case -1751204163:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj12)) {
                            obj12 = obj12;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case -1508216805:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj10)) {
                            obj10 = obj10;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case -1447027675:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (!strD4.equals("allbanks_bank")) {
                        }
                        obj3 = "linkedaccounts_fetch";
                        str2 = "payment";
                        if (str != null) {
                            str2 = "management";
                            obj4 = obj3;
                            if (!str.equals("management")) {
                                str2 = "payment";
                            }
                        } else {
                            obj4 = obj3;
                        }
                        if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                            strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                            str3 = str2;
                            switch (strA.hashCode()) {
                                case -1453746702:
                                    obj5 = obj2;
                                    obj6 = obj18;
                                    obj7 = obj19;
                                    obj8 = obj20;
                                    if (strA.equals(str12)) {
                                        strD = aVar3.getValue().getScreenName();
                                        switch (strD.hashCode()) {
                                            case -1946048646:
                                                if (strD.equals(obj4)) {
                                                    str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1751204163:
                                                if (strD.equals(obj12)) {
                                                    str4 = "impression-1tapupi-account-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1508216805:
                                                if (strD.equals(obj10)) {
                                                    str4 = "impression-transaction-history-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1355451316:
                                                if (strD.equals(obj11)) {
                                                    str4 = "impression-FAQ-l2-detail-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1115860790:
                                                if (strD.equals(obj13)) {
                                                    str4 = "impression-safety-check-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -746759486:
                                                if (strD.equals(obj15)) {
                                                    str4 = "impression-upi-lite-add-money";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -684658087:
                                                if (strD.equals(obj17)) {
                                                    str4 = "impression-sms-verification-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -608143557:
                                                if (strD.equals(obj6)) {
                                                    str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -517618225:
                                                if (strD.equals(obj7)) {
                                                    str4 = "impression-permission-halfcard";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -394435740:
                                                if (strD.equals(obj8)) {
                                                    str4 = "impression-FAQ-l1-detail-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -157354593:
                                                if (strD.equals(obj5)) {
                                                    str4 = "impression-linked-accounts-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 75954142:
                                                if (strD.equals(obj22)) {
                                                    str4 = "impression-click-to-pay-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 130126957:
                                                if (strD.equals(obj)) {
                                                    str4 = "impression-transaction-history-l2-submit";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 141001064:
                                                if (strD.equals(obj23)) {
                                                    str4 = "impression-click-to-pay-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 428416774:
                                                if (strD.equals(obj25)) {
                                                    str4 = "impression-bank-verification-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 597178005:
                                                if (strD.equals("simselection")) {
                                                    str4 = "impression-mobile-verification-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1368614629:
                                                if (strD.equals("faq_categories")) {
                                                    str4 = "impression-FAQ-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1558930603:
                                                if (strD.equals("setuplite")) {
                                                    str4 = "impression-UPI-lite-halfcard";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1637699642:
                                                if (strD.equals("myqueries")) {
                                                    str4 = "impression-query-history-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1800479926:
                                                if (strD.equals("allbanks")) {
                                                    str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1802177685:
                                                if (strD.equals("confirmation_exitsetup")) {
                                                    str4 = "impression-close-activation-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1985739114:
                                                if (strD.equals("setmpin")) {
                                                    str4 = "impression-check-credentials-setuppin";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            default:
                                                str4 = null;
                                                break;
                                        }
                                        if (str4 != null) {
                                            aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                        }
                                        break;
                                    }
                                    break;
                                case -1267361926:
                                    if (strA.equals(str13)) {
                                        strA2 = aVar3.getValue().getAccRefId();
                                        if (strA2 == null) {
                                            str5 = "-";
                                        } else {
                                            str5 = strA2;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                        break;
                                    }
                                    break;
                                case -753472632:
                                    if (strA.equals(str16)) {
                                        strA3 = aVar3.getValue().getAccRefId();
                                        if (strA3 == null) {
                                            str6 = "-";
                                        } else {
                                            str6 = strA3;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                        break;
                                    }
                                    break;
                                case -545996726:
                                    if (strA.equals("check_balance_cs")) {
                                        strA4 = aVar3.getValue().getAccRefId();
                                        if (strA4 == null) {
                                            str7 = "-";
                                        } else {
                                            str7 = strA4;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                        break;
                                    }
                                    break;
                                case -187408594:
                                    if (strA.equals(str15)) {
                                        strA5 = aVar3.getValue().getAccRefId();
                                        if (strA5 == null) {
                                            str8 = "-";
                                        } else {
                                            str8 = strA5;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                        break;
                                    }
                                    break;
                                case 751045204:
                                    if (!strA.equals(str14)) {
                                        bVarB6 = aVar3.getValue();
                                        if (bVarB6 != null) {
                                            str9 = "-";
                                        } else {
                                            str9 = "-";
                                        }
                                        bVarB7 = aVar3.getValue();
                                        if (bVarB7 == null) {
                                        }
                                        break;
                                    }
                                    break;
                                case 1834095400:
                                    if (strA.equals("on_click")) {
                                        bVarB9 = aVar3.getValue();
                                        if (bVarB9 == null) {
                                            obj2 = obj2;
                                            str10 = "setupliteacc";
                                            aVar = aVar3;
                                            str11 = null;
                                        } else {
                                            obj2 = obj2;
                                            str10 = "setupliteacc";
                                            aVar = aVar3;
                                            str11 = null;
                                        }
                                        if (str11 != null) {
                                            if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                            } else {
                                                map = new HashMap();
                                                bVarB10 = aVar.getValue();
                                                if (bVarB10 != null) {
                                                    strB = aVar.getValue().getAction();
                                                    if (strB == null) {
                                                        strB = "-";
                                                    }
                                                    map.put("action", strB);
                                                    if (bVarB10.getValue() != null) {
                                                        strF = aVar.getValue().getValue();
                                                        if (strF == null) {
                                                            strF = "-";
                                                        }
                                                        map.put("account_id", strF);
                                                    }
                                                }
                                                aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                            }
                                        }
                                        break;
                                    }
                                    break;
                            }
                        }
                        break;
                    case -1355451316:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj11)) {
                            obj11 = obj11;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case -1115860790:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj13)) {
                            obj13 = obj13;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case -1006550130:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj14)) {
                            obj14 = obj14;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case -746759486:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj15)) {
                            obj15 = obj15;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case -717752442:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj16)) {
                            obj16 = obj16;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case -684658087:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj17)) {
                            obj17 = obj17;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case -608143557:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj18)) {
                            obj18 = obj18;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case -517618225:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj19)) {
                            obj19 = obj19;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case -394435740:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj20)) {
                            obj20 = obj20;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case -373632255:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj21)) {
                            obj21 = obj21;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case -157354593:
                        str14 = "status_info_cs";
                        obj22 = obj22;
                        obj24 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj2)) {
                            obj2 = obj2;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case 75954142:
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        obj9 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        str15 = "delete_vpa_account_cs";
                        obj = "raiseissue";
                        obj22 = obj22;
                        if (!strD4.equals(obj22)) {
                        }
                        obj24 = obj9;
                        obj3 = "linkedaccounts_fetch";
                        str2 = "payment";
                        if (str != null) {
                            str2 = "management";
                            obj4 = obj3;
                            if (!str.equals("management")) {
                                str2 = "payment";
                            }
                        } else {
                            obj4 = obj3;
                        }
                        if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                            strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                            str3 = str2;
                            switch (strA.hashCode()) {
                                case -1453746702:
                                    obj5 = obj2;
                                    obj6 = obj18;
                                    obj7 = obj19;
                                    obj8 = obj20;
                                    if (strA.equals(str12)) {
                                        strD = aVar3.getValue().getScreenName();
                                        switch (strD.hashCode()) {
                                            case -1946048646:
                                                if (strD.equals(obj4)) {
                                                    str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1751204163:
                                                if (strD.equals(obj12)) {
                                                    str4 = "impression-1tapupi-account-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1508216805:
                                                if (strD.equals(obj10)) {
                                                    str4 = "impression-transaction-history-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1355451316:
                                                if (strD.equals(obj11)) {
                                                    str4 = "impression-FAQ-l2-detail-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1115860790:
                                                if (strD.equals(obj13)) {
                                                    str4 = "impression-safety-check-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -746759486:
                                                if (strD.equals(obj15)) {
                                                    str4 = "impression-upi-lite-add-money";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -684658087:
                                                if (strD.equals(obj17)) {
                                                    str4 = "impression-sms-verification-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -608143557:
                                                if (strD.equals(obj6)) {
                                                    str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -517618225:
                                                if (strD.equals(obj7)) {
                                                    str4 = "impression-permission-halfcard";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -394435740:
                                                if (strD.equals(obj8)) {
                                                    str4 = "impression-FAQ-l1-detail-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -157354593:
                                                if (strD.equals(obj5)) {
                                                    str4 = "impression-linked-accounts-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 75954142:
                                                if (strD.equals(obj22)) {
                                                    str4 = "impression-click-to-pay-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 130126957:
                                                if (strD.equals(obj)) {
                                                    str4 = "impression-transaction-history-l2-submit";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 141001064:
                                                if (strD.equals(obj23)) {
                                                    str4 = "impression-click-to-pay-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 428416774:
                                                if (strD.equals(obj25)) {
                                                    str4 = "impression-bank-verification-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 597178005:
                                                if (strD.equals("simselection")) {
                                                    str4 = "impression-mobile-verification-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1368614629:
                                                if (strD.equals("faq_categories")) {
                                                    str4 = "impression-FAQ-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1558930603:
                                                if (strD.equals("setuplite")) {
                                                    str4 = "impression-UPI-lite-halfcard";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1637699642:
                                                if (strD.equals("myqueries")) {
                                                    str4 = "impression-query-history-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1800479926:
                                                if (strD.equals("allbanks")) {
                                                    str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1802177685:
                                                if (strD.equals("confirmation_exitsetup")) {
                                                    str4 = "impression-close-activation-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1985739114:
                                                if (strD.equals("setmpin")) {
                                                    str4 = "impression-check-credentials-setuppin";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            default:
                                                str4 = null;
                                                break;
                                        }
                                        if (str4 != null) {
                                            aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                        }
                                        break;
                                    }
                                    break;
                                case -1267361926:
                                    if (strA.equals(str13)) {
                                        strA2 = aVar3.getValue().getAccRefId();
                                        if (strA2 == null) {
                                            str5 = "-";
                                        } else {
                                            str5 = strA2;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                        break;
                                    }
                                    break;
                                case -753472632:
                                    if (strA.equals(str16)) {
                                        strA3 = aVar3.getValue().getAccRefId();
                                        if (strA3 == null) {
                                            str6 = "-";
                                        } else {
                                            str6 = strA3;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                        break;
                                    }
                                    break;
                                case -545996726:
                                    if (strA.equals("check_balance_cs")) {
                                        strA4 = aVar3.getValue().getAccRefId();
                                        if (strA4 == null) {
                                            str7 = "-";
                                        } else {
                                            str7 = strA4;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                        break;
                                    }
                                    break;
                                case -187408594:
                                    if (strA.equals(str15)) {
                                        strA5 = aVar3.getValue().getAccRefId();
                                        if (strA5 == null) {
                                            str8 = "-";
                                        } else {
                                            str8 = strA5;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                        break;
                                    }
                                    break;
                                case 751045204:
                                    if (!strA.equals(str14)) {
                                        bVarB6 = aVar3.getValue();
                                        if (bVarB6 != null) {
                                            str9 = "-";
                                        } else {
                                            str9 = "-";
                                        }
                                        bVarB7 = aVar3.getValue();
                                        if (bVarB7 == null) {
                                        }
                                        break;
                                    }
                                    break;
                                case 1834095400:
                                    if (strA.equals("on_click")) {
                                        bVarB9 = aVar3.getValue();
                                        if (bVarB9 == null) {
                                            obj2 = obj2;
                                            str10 = "setupliteacc";
                                            aVar = aVar3;
                                            str11 = null;
                                        } else {
                                            obj2 = obj2;
                                            str10 = "setupliteacc";
                                            aVar = aVar3;
                                            str11 = null;
                                        }
                                        if (str11 != null) {
                                            if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                            } else {
                                                map = new HashMap();
                                                bVarB10 = aVar.getValue();
                                                if (bVarB10 != null) {
                                                    strB = aVar.getValue().getAction();
                                                    if (strB == null) {
                                                        strB = "-";
                                                    }
                                                    map.put("action", strB);
                                                    if (bVarB10.getValue() != null) {
                                                        strF = aVar.getValue().getValue();
                                                        if (strF == null) {
                                                            strF = "-";
                                                        }
                                                        map.put("account_id", strF);
                                                    }
                                                }
                                                aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                            }
                                        }
                                        break;
                                    }
                                    break;
                            }
                        }
                        break;
                    case 130126957:
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        obj9 = obj24;
                        str16 = "set_upi_pin_cs";
                        obj23 = obj23;
                        obj = "raiseissue";
                        if (!strD4.equals(obj)) {
                        }
                        obj22 = obj22;
                        obj24 = obj9;
                        obj3 = "linkedaccounts_fetch";
                        str2 = "payment";
                        if (str != null) {
                            str2 = "management";
                            obj4 = obj3;
                            if (!str.equals("management")) {
                                str2 = "payment";
                            }
                        } else {
                            obj4 = obj3;
                        }
                        if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                            strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                            str3 = str2;
                            switch (strA.hashCode()) {
                                case -1453746702:
                                    obj5 = obj2;
                                    obj6 = obj18;
                                    obj7 = obj19;
                                    obj8 = obj20;
                                    if (strA.equals(str12)) {
                                        strD = aVar3.getValue().getScreenName();
                                        switch (strD.hashCode()) {
                                            case -1946048646:
                                                if (strD.equals(obj4)) {
                                                    str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1751204163:
                                                if (strD.equals(obj12)) {
                                                    str4 = "impression-1tapupi-account-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1508216805:
                                                if (strD.equals(obj10)) {
                                                    str4 = "impression-transaction-history-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1355451316:
                                                if (strD.equals(obj11)) {
                                                    str4 = "impression-FAQ-l2-detail-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1115860790:
                                                if (strD.equals(obj13)) {
                                                    str4 = "impression-safety-check-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -746759486:
                                                if (strD.equals(obj15)) {
                                                    str4 = "impression-upi-lite-add-money";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -684658087:
                                                if (strD.equals(obj17)) {
                                                    str4 = "impression-sms-verification-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -608143557:
                                                if (strD.equals(obj6)) {
                                                    str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -517618225:
                                                if (strD.equals(obj7)) {
                                                    str4 = "impression-permission-halfcard";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -394435740:
                                                if (strD.equals(obj8)) {
                                                    str4 = "impression-FAQ-l1-detail-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -157354593:
                                                if (strD.equals(obj5)) {
                                                    str4 = "impression-linked-accounts-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 75954142:
                                                if (strD.equals(obj22)) {
                                                    str4 = "impression-click-to-pay-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 130126957:
                                                if (strD.equals(obj)) {
                                                    str4 = "impression-transaction-history-l2-submit";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 141001064:
                                                if (strD.equals(obj23)) {
                                                    str4 = "impression-click-to-pay-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 428416774:
                                                if (strD.equals(obj25)) {
                                                    str4 = "impression-bank-verification-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 597178005:
                                                if (strD.equals("simselection")) {
                                                    str4 = "impression-mobile-verification-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1368614629:
                                                if (strD.equals("faq_categories")) {
                                                    str4 = "impression-FAQ-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1558930603:
                                                if (strD.equals("setuplite")) {
                                                    str4 = "impression-UPI-lite-halfcard";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1637699642:
                                                if (strD.equals("myqueries")) {
                                                    str4 = "impression-query-history-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1800479926:
                                                if (strD.equals("allbanks")) {
                                                    str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1802177685:
                                                if (strD.equals("confirmation_exitsetup")) {
                                                    str4 = "impression-close-activation-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1985739114:
                                                if (strD.equals("setmpin")) {
                                                    str4 = "impression-check-credentials-setuppin";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            default:
                                                str4 = null;
                                                break;
                                        }
                                        if (str4 != null) {
                                            aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                        }
                                        break;
                                    }
                                    break;
                                case -1267361926:
                                    if (strA.equals(str13)) {
                                        strA2 = aVar3.getValue().getAccRefId();
                                        if (strA2 == null) {
                                            str5 = "-";
                                        } else {
                                            str5 = strA2;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                        break;
                                    }
                                    break;
                                case -753472632:
                                    if (strA.equals(str16)) {
                                        strA3 = aVar3.getValue().getAccRefId();
                                        if (strA3 == null) {
                                            str6 = "-";
                                        } else {
                                            str6 = strA3;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                        break;
                                    }
                                    break;
                                case -545996726:
                                    if (strA.equals("check_balance_cs")) {
                                        strA4 = aVar3.getValue().getAccRefId();
                                        if (strA4 == null) {
                                            str7 = "-";
                                        } else {
                                            str7 = strA4;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                        break;
                                    }
                                    break;
                                case -187408594:
                                    if (strA.equals(str15)) {
                                        strA5 = aVar3.getValue().getAccRefId();
                                        if (strA5 == null) {
                                            str8 = "-";
                                        } else {
                                            str8 = strA5;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                        break;
                                    }
                                    break;
                                case 751045204:
                                    if (!strA.equals(str14)) {
                                        bVarB6 = aVar3.getValue();
                                        if (bVarB6 != null) {
                                            str9 = "-";
                                        } else {
                                            str9 = "-";
                                        }
                                        bVarB7 = aVar3.getValue();
                                        if (bVarB7 == null) {
                                        }
                                        break;
                                    }
                                    break;
                                case 1834095400:
                                    if (strA.equals("on_click")) {
                                        bVarB9 = aVar3.getValue();
                                        if (bVarB9 == null) {
                                            obj2 = obj2;
                                            str10 = "setupliteacc";
                                            aVar = aVar3;
                                            str11 = null;
                                        } else {
                                            obj2 = obj2;
                                            str10 = "setupliteacc";
                                            aVar = aVar3;
                                            str11 = null;
                                        }
                                        if (str11 != null) {
                                            if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                            } else {
                                                map = new HashMap();
                                                bVarB10 = aVar.getValue();
                                                if (bVarB10 != null) {
                                                    strB = aVar.getValue().getAction();
                                                    if (strB == null) {
                                                        strB = "-";
                                                    }
                                                    map.put("action", strB);
                                                    if (bVarB10.getValue() != null) {
                                                        strF = aVar.getValue().getValue();
                                                        if (strF == null) {
                                                            strF = "-";
                                                        }
                                                        map.put("account_id", strF);
                                                    }
                                                }
                                                aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                            }
                                        }
                                        break;
                                    }
                                    break;
                            }
                        }
                        break;
                    case 141001064:
                        obj9 = obj24;
                        obj23 = obj23;
                        if (!strD4.equals(obj23)) {
                        }
                        obj = "raiseissue";
                        obj22 = obj22;
                        obj24 = obj9;
                        obj3 = "linkedaccounts_fetch";
                        str2 = "payment";
                        if (str != null) {
                            str2 = "management";
                            obj4 = obj3;
                            if (!str.equals("management")) {
                                str2 = "payment";
                            }
                        } else {
                            obj4 = obj3;
                        }
                        if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                            strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                            str3 = str2;
                            switch (strA.hashCode()) {
                                case -1453746702:
                                    obj5 = obj2;
                                    obj6 = obj18;
                                    obj7 = obj19;
                                    obj8 = obj20;
                                    if (strA.equals(str12)) {
                                        strD = aVar3.getValue().getScreenName();
                                        switch (strD.hashCode()) {
                                            case -1946048646:
                                                if (strD.equals(obj4)) {
                                                    str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1751204163:
                                                if (strD.equals(obj12)) {
                                                    str4 = "impression-1tapupi-account-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1508216805:
                                                if (strD.equals(obj10)) {
                                                    str4 = "impression-transaction-history-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1355451316:
                                                if (strD.equals(obj11)) {
                                                    str4 = "impression-FAQ-l2-detail-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -1115860790:
                                                if (strD.equals(obj13)) {
                                                    str4 = "impression-safety-check-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -746759486:
                                                if (strD.equals(obj15)) {
                                                    str4 = "impression-upi-lite-add-money";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -684658087:
                                                if (strD.equals(obj17)) {
                                                    str4 = "impression-sms-verification-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -608143557:
                                                if (strD.equals(obj6)) {
                                                    str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -517618225:
                                                if (strD.equals(obj7)) {
                                                    str4 = "impression-permission-halfcard";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -394435740:
                                                if (strD.equals(obj8)) {
                                                    str4 = "impression-FAQ-l1-detail-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case -157354593:
                                                if (strD.equals(obj5)) {
                                                    str4 = "impression-linked-accounts-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 75954142:
                                                if (strD.equals(obj22)) {
                                                    str4 = "impression-click-to-pay-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 130126957:
                                                if (strD.equals(obj)) {
                                                    str4 = "impression-transaction-history-l2-submit";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 141001064:
                                                if (strD.equals(obj23)) {
                                                    str4 = "impression-click-to-pay-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 428416774:
                                                if (strD.equals(obj25)) {
                                                    str4 = "impression-bank-verification-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 597178005:
                                                if (strD.equals("simselection")) {
                                                    str4 = "impression-mobile-verification-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1368614629:
                                                if (strD.equals("faq_categories")) {
                                                    str4 = "impression-FAQ-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1558930603:
                                                if (strD.equals("setuplite")) {
                                                    str4 = "impression-UPI-lite-halfcard";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1637699642:
                                                if (strD.equals("myqueries")) {
                                                    str4 = "impression-query-history-page";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1800479926:
                                                if (strD.equals("allbanks")) {
                                                    str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1802177685:
                                                if (strD.equals("confirmation_exitsetup")) {
                                                    str4 = "impression-close-activation-1-tap-upi";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            case 1985739114:
                                                if (strD.equals("setmpin")) {
                                                    str4 = "impression-check-credentials-setuppin";
                                                } else {
                                                    str4 = null;
                                                }
                                                break;
                                            default:
                                                str4 = null;
                                                break;
                                        }
                                        if (str4 != null) {
                                            aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                        }
                                        break;
                                    }
                                    break;
                                case -1267361926:
                                    if (strA.equals(str13)) {
                                        strA2 = aVar3.getValue().getAccRefId();
                                        if (strA2 == null) {
                                            str5 = "-";
                                        } else {
                                            str5 = strA2;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                        break;
                                    }
                                    break;
                                case -753472632:
                                    if (strA.equals(str16)) {
                                        strA3 = aVar3.getValue().getAccRefId();
                                        if (strA3 == null) {
                                            str6 = "-";
                                        } else {
                                            str6 = strA3;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                        break;
                                    }
                                    break;
                                case -545996726:
                                    if (strA.equals("check_balance_cs")) {
                                        strA4 = aVar3.getValue().getAccRefId();
                                        if (strA4 == null) {
                                            str7 = "-";
                                        } else {
                                            str7 = strA4;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                        break;
                                    }
                                    break;
                                case -187408594:
                                    if (strA.equals(str15)) {
                                        strA5 = aVar3.getValue().getAccRefId();
                                        if (strA5 == null) {
                                            str8 = "-";
                                        } else {
                                            str8 = strA5;
                                        }
                                        aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                        break;
                                    }
                                    break;
                                case 751045204:
                                    if (!strA.equals(str14)) {
                                        bVarB6 = aVar3.getValue();
                                        if (bVarB6 != null) {
                                            str9 = "-";
                                        } else {
                                            str9 = "-";
                                        }
                                        bVarB7 = aVar3.getValue();
                                        if (bVarB7 == null) {
                                        }
                                        break;
                                    }
                                    break;
                                case 1834095400:
                                    if (strA.equals("on_click")) {
                                        bVarB9 = aVar3.getValue();
                                        if (bVarB9 == null) {
                                            obj2 = obj2;
                                            str10 = "setupliteacc";
                                            aVar = aVar3;
                                            str11 = null;
                                        } else {
                                            obj2 = obj2;
                                            str10 = "setupliteacc";
                                            aVar = aVar3;
                                            str11 = null;
                                        }
                                        if (str11 != null) {
                                            if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                            } else {
                                                map = new HashMap();
                                                bVarB10 = aVar.getValue();
                                                if (bVarB10 != null) {
                                                    strB = aVar.getValue().getAction();
                                                    if (strB == null) {
                                                        strB = "-";
                                                    }
                                                    map.put("action", strB);
                                                    if (bVarB10.getValue() != null) {
                                                        strF = aVar.getValue().getValue();
                                                        if (strF == null) {
                                                            strF = "-";
                                                        }
                                                        map.put("account_id", strF);
                                                    }
                                                }
                                                aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                            }
                                        }
                                        break;
                                    }
                                    break;
                            }
                        }
                        break;
                    case 190609130:
                        obj9 = obj24;
                        if (strD4.equals(obj9)) {
                            obj23 = obj23;
                            obj = "raiseissue";
                            obj22 = obj22;
                            obj24 = obj9;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case 428416774:
                        str12 = "current_screen";
                        obj26 = obj26;
                        str13 = "change_upi_pin_cs";
                        if (strD4.equals(obj25)) {
                            str14 = "status_info_cs";
                            obj22 = obj22;
                            obj24 = obj24;
                            str16 = "set_upi_pin_cs";
                            obj23 = obj23;
                            str15 = "delete_vpa_account_cs";
                            obj = "raiseissue";
                            obj25 = obj25;
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case 456432449:
                        str12 = "current_screen";
                        obj26 = obj26;
                        if (strD4.equals(obj26)) {
                            str14 = "status_info_cs";
                            obj22 = obj22;
                            obj24 = obj24;
                            str16 = "set_upi_pin_cs";
                            obj23 = obj23;
                            str15 = "delete_vpa_account_cs";
                            obj = "raiseissue";
                            str13 = "change_upi_pin_cs";
                            obj3 = "linkedaccounts_fetch";
                            str2 = "payment";
                            if (str != null) {
                                str2 = "management";
                                obj4 = obj3;
                                if (!str.equals("management")) {
                                    str2 = "payment";
                                }
                            } else {
                                obj4 = obj3;
                            }
                            if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
                                strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
                                str3 = str2;
                                switch (strA.hashCode()) {
                                    case -1453746702:
                                        obj5 = obj2;
                                        obj6 = obj18;
                                        obj7 = obj19;
                                        obj8 = obj20;
                                        if (strA.equals(str12)) {
                                            strD = aVar3.getValue().getScreenName();
                                            switch (strD.hashCode()) {
                                                case -1946048646:
                                                    if (strD.equals(obj4)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1751204163:
                                                    if (strD.equals(obj12)) {
                                                        str4 = "impression-1tapupi-account-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1508216805:
                                                    if (strD.equals(obj10)) {
                                                        str4 = "impression-transaction-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1355451316:
                                                    if (strD.equals(obj11)) {
                                                        str4 = "impression-FAQ-l2-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -1115860790:
                                                    if (strD.equals(obj13)) {
                                                        str4 = "impression-safety-check-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -746759486:
                                                    if (strD.equals(obj15)) {
                                                        str4 = "impression-upi-lite-add-money";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -684658087:
                                                    if (strD.equals(obj17)) {
                                                        str4 = "impression-sms-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -608143557:
                                                    if (strD.equals(obj6)) {
                                                        str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -517618225:
                                                    if (strD.equals(obj7)) {
                                                        str4 = "impression-permission-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -394435740:
                                                    if (strD.equals(obj8)) {
                                                        str4 = "impression-FAQ-l1-detail-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case -157354593:
                                                    if (strD.equals(obj5)) {
                                                        str4 = "impression-linked-accounts-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 75954142:
                                                    if (strD.equals(obj22)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 130126957:
                                                    if (strD.equals(obj)) {
                                                        str4 = "impression-transaction-history-l2-submit";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 141001064:
                                                    if (strD.equals(obj23)) {
                                                        str4 = "impression-click-to-pay-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 428416774:
                                                    if (strD.equals(obj25)) {
                                                        str4 = "impression-bank-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 597178005:
                                                    if (strD.equals("simselection")) {
                                                        str4 = "impression-mobile-verification-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1368614629:
                                                    if (strD.equals("faq_categories")) {
                                                        str4 = "impression-FAQ-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1558930603:
                                                    if (strD.equals("setuplite")) {
                                                        str4 = "impression-UPI-lite-halfcard";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1637699642:
                                                    if (strD.equals("myqueries")) {
                                                        str4 = "impression-query-history-page";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1800479926:
                                                    if (strD.equals("allbanks")) {
                                                        str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1802177685:
                                                    if (strD.equals("confirmation_exitsetup")) {
                                                        str4 = "impression-close-activation-1-tap-upi";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                case 1985739114:
                                                    if (strD.equals("setmpin")) {
                                                        str4 = "impression-check-credentials-setuppin";
                                                    } else {
                                                        str4 = null;
                                                    }
                                                    break;
                                                default:
                                                    str4 = null;
                                                    break;
                                            }
                                            if (str4 != null) {
                                                aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                                            }
                                            break;
                                        }
                                        break;
                                    case -1267361926:
                                        if (strA.equals(str13)) {
                                            strA2 = aVar3.getValue().getAccRefId();
                                            if (strA2 == null) {
                                                str5 = "-";
                                            } else {
                                                str5 = strA2;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                                            break;
                                        }
                                        break;
                                    case -753472632:
                                        if (strA.equals(str16)) {
                                            strA3 = aVar3.getValue().getAccRefId();
                                            if (strA3 == null) {
                                                str6 = "-";
                                            } else {
                                                str6 = strA3;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                                            break;
                                        }
                                        break;
                                    case -545996726:
                                        if (strA.equals("check_balance_cs")) {
                                            strA4 = aVar3.getValue().getAccRefId();
                                            if (strA4 == null) {
                                                str7 = "-";
                                            } else {
                                                str7 = strA4;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                                            break;
                                        }
                                        break;
                                    case -187408594:
                                        if (strA.equals(str15)) {
                                            strA5 = aVar3.getValue().getAccRefId();
                                            if (strA5 == null) {
                                                str8 = "-";
                                            } else {
                                                str8 = strA5;
                                            }
                                            aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                                            break;
                                        }
                                        break;
                                    case 751045204:
                                        if (!strA.equals(str14)) {
                                            bVarB6 = aVar3.getValue();
                                            if (bVarB6 != null) {
                                                str9 = "-";
                                            } else {
                                                str9 = "-";
                                            }
                                            bVarB7 = aVar3.getValue();
                                            if (bVarB7 == null) {
                                            }
                                            break;
                                        }
                                        break;
                                    case 1834095400:
                                        if (strA.equals("on_click")) {
                                            bVarB9 = aVar3.getValue();
                                            if (bVarB9 == null) {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            } else {
                                                obj2 = obj2;
                                                str10 = "setupliteacc";
                                                aVar = aVar3;
                                                str11 = null;
                                            }
                                            if (str11 != null) {
                                                if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                                    aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                                                } else {
                                                    map = new HashMap();
                                                    bVarB10 = aVar.getValue();
                                                    if (bVarB10 != null) {
                                                        strB = aVar.getValue().getAction();
                                                        if (strB == null) {
                                                            strB = "-";
                                                        }
                                                        map.put("action", strB);
                                                        if (bVarB10.getValue() != null) {
                                                            strF = aVar.getValue().getValue();
                                                            if (strF == null) {
                                                                strF = "-";
                                                            }
                                                            map.put("account_id", strF);
                                                        }
                                                    }
                                                    aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                                                }
                                            }
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        break;
                    case 597178005:
                        if (!strD4.equals("simselection")) {
                        }
                        obj = "raiseissue";
                        break;
                    case 821396632:
                        if (!strD4.equals("txndetails")) {
                        }
                        obj = "raiseissue";
                        break;
                    case 1298726301:
                        if (!strD4.equals("linkedaccounts_list_infopopup")) {
                        }
                        obj = "raiseissue";
                        break;
                    case 1368614629:
                        if (!strD4.equals("faq_categories")) {
                        }
                        obj = "raiseissue";
                        break;
                    case 1558930603:
                        if (!strD4.equals("setuplite")) {
                        }
                        obj = "raiseissue";
                        break;
                    case 1637699642:
                        if (!strD4.equals("myqueries")) {
                        }
                        obj = "raiseissue";
                        break;
                    case 1800479926:
                        if (!strD4.equals("allbanks")) {
                        }
                        obj = "raiseissue";
                        break;
                    case 1802177685:
                        if (!strD4.equals("confirmation_exitsetup")) {
                        }
                        obj = "raiseissue";
                        break;
                    case 1985739114:
                        if (!strD4.equals("setmpin")) {
                        }
                        obj = "raiseissue";
                        break;
                    case 2049480698:
                        if (!strD4.equals("linkedaccounts_listmgmt_litederegisterpopup")) {
                        }
                        obj = "raiseissue";
                        break;
                    case 2099153973:
                        if (!strD4.equals("confirmation")) {
                        }
                        obj = "raiseissue";
                        break;
                }
            }
            obj = "raiseissue";
            str12 = "current_screen";
        }
        obj26 = obj26;
        str13 = "change_upi_pin_cs";
        obj3 = "linkedaccounts_fetch";
        str2 = "payment";
        if (str != null) {
            str2 = "management";
            obj4 = obj3;
            if (!str.equals("management")) {
                str2 = "payment";
            }
        } else {
            obj4 = obj3;
        }
        if (aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String() != null) {
            strA = aVar3.getCom.google.firebase.messaging.Constants.ScionAnalytics.PARAM_LABEL java.lang.String();
            str3 = str2;
            switch (strA.hashCode()) {
                case -1453746702:
                    obj5 = obj2;
                    obj6 = obj18;
                    obj7 = obj19;
                    obj8 = obj20;
                    if (strA.equals(str12)) {
                        strD = aVar3.getValue().getScreenName();
                        switch (strD.hashCode()) {
                            case -1946048646:
                                if (strD.equals(obj4)) {
                                    str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case -1751204163:
                                if (strD.equals(obj12)) {
                                    str4 = "impression-1tapupi-account-page";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case -1508216805:
                                if (strD.equals(obj10)) {
                                    str4 = "impression-transaction-history-page";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case -1355451316:
                                if (strD.equals(obj11)) {
                                    str4 = "impression-FAQ-l2-detail-page";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case -1115860790:
                                if (strD.equals(obj13)) {
                                    str4 = "impression-safety-check-1-tap-upi";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case -746759486:
                                if (strD.equals(obj15)) {
                                    str4 = "impression-upi-lite-add-money";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case -684658087:
                                if (strD.equals(obj17)) {
                                    str4 = "impression-sms-verification-1-tap-upi";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case -608143557:
                                if (strD.equals(obj6)) {
                                    str4 = "impression-select-tag-bank-ac-to-reg-1-tap-upi";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case -517618225:
                                if (strD.equals(obj7)) {
                                    str4 = "impression-permission-halfcard";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case -394435740:
                                if (strD.equals(obj8)) {
                                    str4 = "impression-FAQ-l1-detail-page";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case -157354593:
                                if (strD.equals(obj5)) {
                                    str4 = "impression-linked-accounts-page";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case 75954142:
                                if (strD.equals(obj22)) {
                                    str4 = "impression-click-to-pay-1-tap-upi";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case 130126957:
                                if (strD.equals(obj)) {
                                    str4 = "impression-transaction-history-l2-submit";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case 141001064:
                                if (strD.equals(obj23)) {
                                    str4 = "impression-click-to-pay-1-tap-upi";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case 428416774:
                                if (strD.equals(obj25)) {
                                    str4 = "impression-bank-verification-1-tap-upi";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case 597178005:
                                if (strD.equals("simselection")) {
                                    str4 = "impression-mobile-verification-1-tap-upi";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case 1368614629:
                                if (strD.equals("faq_categories")) {
                                    str4 = "impression-FAQ-page";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case 1558930603:
                                if (strD.equals("setuplite")) {
                                    str4 = "impression-UPI-lite-halfcard";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case 1637699642:
                                if (strD.equals("myqueries")) {
                                    str4 = "impression-query-history-page";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case 1800479926:
                                if (strD.equals("allbanks")) {
                                    str4 = "impression-select-bank-ac-to-reg-1-tap-upi";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case 1802177685:
                                if (strD.equals("confirmation_exitsetup")) {
                                    str4 = "impression-close-activation-1-tap-upi";
                                } else {
                                    str4 = null;
                                }
                                break;
                            case 1985739114:
                                if (strD.equals("setmpin")) {
                                    str4 = "impression-check-credentials-setuppin";
                                } else {
                                    str4 = null;
                                }
                                break;
                            default:
                                str4 = null;
                                break;
                        }
                        if (str4 != null) {
                            aVar2.a(aVar2.f(9999, str3, str4, "1-tap-upi", b(aVar3)));
                        }
                        break;
                    }
                    break;
                case -1267361926:
                    if (strA.equals(str13)) {
                        strA2 = aVar3.getValue().getAccRefId();
                        if (strA2 == null) {
                            str5 = "-";
                        } else {
                            str5 = strA2;
                        }
                        aVar2.a(aVar2.f(9999, str3, "impression-change-pin-succesful", "1-tap-upi", str5));
                        break;
                    }
                    break;
                case -753472632:
                    if (strA.equals(str16)) {
                        strA3 = aVar3.getValue().getAccRefId();
                        if (strA3 == null) {
                            str6 = "-";
                        } else {
                            str6 = strA3;
                        }
                        aVar2.a(aVar2.f(9999, str3, "impression-reset-pin-succesful", "1-tap-upi", str6));
                        break;
                    }
                    break;
                case -545996726:
                    if (strA.equals("check_balance_cs")) {
                        strA4 = aVar3.getValue().getAccRefId();
                        if (strA4 == null) {
                            str7 = "-";
                        } else {
                            str7 = strA4;
                        }
                        aVar2.a(aVar2.f(9999, str3, "impression-view-balance", "1-tap-upi", str7));
                        break;
                    }
                    break;
                case -187408594:
                    if (strA.equals(str15)) {
                        strA5 = aVar3.getValue().getAccRefId();
                        if (strA5 == null) {
                            str8 = "-";
                        } else {
                            str8 = strA5;
                        }
                        aVar2.a(aVar2.f(9999, str3, "impression-acc-removed-successfully-halfcard", "1-tap-upi", str8));
                        break;
                    }
                    break;
                case 751045204:
                    if (!strA.equals(str14)) {
                        bVarB6 = aVar3.getValue();
                        if (bVarB6 != null) {
                            str9 = "-";
                        } else {
                            str9 = "-";
                        }
                        bVarB7 = aVar3.getValue();
                        if (bVarB7 == null) {
                        }
                        break;
                    }
                    break;
                case 1834095400:
                    if (strA.equals("on_click")) {
                        bVarB9 = aVar3.getValue();
                        if (bVarB9 == null) {
                            obj2 = obj2;
                            str10 = "setupliteacc";
                            aVar = aVar3;
                            str11 = null;
                        } else {
                            obj2 = obj2;
                            str10 = "setupliteacc";
                            aVar = aVar3;
                            str11 = null;
                        }
                        if (str11 != null) {
                            if (!Intrinsics.e(aVar.getValue().getScreenName(), obj2)) {
                                aVar2.d(aVar2.f(9999, str3, str11, "1-tap-upi", b(aVar)));
                            } else {
                                map = new HashMap();
                                bVarB10 = aVar.getValue();
                                if (bVarB10 != null) {
                                    strB = aVar.getValue().getAction();
                                    if (strB == null) {
                                        strB = "-";
                                    }
                                    map.put("action", strB);
                                    if (bVarB10.getValue() != null) {
                                        strF = aVar.getValue().getValue();
                                        if (strF == null) {
                                            strF = "-";
                                        }
                                        map.put("account_id", strF);
                                    }
                                }
                                aVar2.d(aVar2.v(9999, str3, str11, "1-tap-upi", map));
                            }
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public String h(String str) {
        String strB;
        str.getClass();
        for (in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a aVar : (Set) this.f22678a) {
            if (aVar.a(str) && (strB = aVar.b(str)) != null) {
                return strB;
            }
        }
        return null;
    }

    public void i(int i2, String str) {
        if (i2 <= 0) {
            return;
        }
        l("screenshot_metadata_send_failed", p0.g(new Pair(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, str), new Pair("count", Integer.valueOf(i2))));
    }

    public void j(String str, in.swiggy.android.screenshotcapture.kit.f fVar) {
        str.getClass();
        fVar.getClass();
        LinkedHashMap linkedHashMapI = p0.i(new Pair("screen_name", str));
        if (fVar instanceof in.swiggy.android.screenshotcapture.kit.e) {
            linkedHashMapI.put("status", "success");
            in.swiggy.android.screenshotcapture.kit.e eVar = (in.swiggy.android.screenshotcapture.kit.e) fVar;
            linkedHashMapI.put("file_size_bytes", Long.valueOf(eVar.a()));
            linkedHashMapI.put("width_px", Integer.valueOf(eVar.c()));
            linkedHashMapI.put("height_px", Integer.valueOf(eVar.b()));
        } else if (fVar instanceof in.swiggy.android.screenshotcapture.kit.d) {
            linkedHashMapI.put("status", "skipped");
            linkedHashMapI.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, ((in.swiggy.android.screenshotcapture.kit.d) fVar).a().name());
        } else {
            if (!(fVar instanceof in.swiggy.android.screenshotcapture.kit.c)) {
                androidx.work.impl.model.p.j();
                return;
            }
            linkedHashMapI.put("status", "failed");
            in.swiggy.android.screenshotcapture.kit.c cVar = (in.swiggy.android.screenshotcapture.kit.c) fVar;
            linkedHashMapI.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, cVar.b().name());
            Throwable thA = cVar.a();
            if (thA != null) {
                in.swiggy.android.commons.utils.w.k(thA);
            }
        }
        l("screenshot_capture", linkedHashMapI);
    }

    public void k(int i2, String str) {
        str.getClass();
        if (i2 <= 0) {
            return;
        }
        l("screenshot_upload", p0.g(new Pair("status", "failed"), new Pair(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, str), new Pair("count", Integer.valueOf(i2))));
    }

    public void l(String str, Map map) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            ((in.swiggy.android.analytics.newrelic.b) ((dagger.a) this.f22678a).get()).a(str, map);
            failure = Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            in.swiggy.android.commons.utils.w.k(thA);
        }
    }

    public void m(String str) {
        str.getClass();
        com.moengage.core.internal.cache.b bVar = (com.moengage.core.internal.cache.b) this.f22678a;
        bVar.getClass();
        bVar.f23997a.remove(str);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        kotlinx.coroutines.m mVar = (kotlinx.coroutines.m) this.f22678a;
        Exception excM = task.m();
        if (excM != null) {
            kotlin.k kVar = Result.b;
            mVar.resumeWith(new Result.Failure(excM));
        } else if (task.p()) {
            mVar.b(null);
        } else {
            kotlin.k kVar2 = Result.b;
            mVar.resumeWith(task.n());
        }
    }

    @Override // com.bureau.devicefingerprint.tools.DataCallback
    public void onError(ErrorResponse errorResponse) {
        errorResponse.getClass();
        in.swiggy.android.feature.fingerprint.bureau.a aVar = (in.swiggy.android.feature.fingerprint.bureau.a) this.f22678a;
        String message = errorResponse.getMessage();
        if (message == null) {
            message = "";
        }
        aVar.f48831c.h("BUREAU_ERROR_LOG_EVENT", p0.e(new Pair("BUREAU_ERROR_LOG_ATTR", message)));
    }

    @Override // io.reactivex.n
    public void onNext(Object obj) {
        ((io.reactivex.n) ((t0) this.f22678a).f6799c).onNext(obj);
    }

    @Override // com.bureau.devicefingerprint.tools.DataCallback
    public void onResult(SubmitResponse submitResponse) {
        submitResponse.getClass();
        in.swiggy.android.feature.fingerprint.bureau.a aVar = (in.swiggy.android.feature.fingerprint.bureau.a) this.f22678a;
        String message = submitResponse.getMessage();
        if (message == null) {
            message = "";
        }
        aVar.f48831c.a("BUREAU_SUCCESS_LOG_EVENT", p0.e(new Pair("BUREAU_SUCCESS_LOG_ATTR", message)));
    }

    @Override // io.reactivex.n
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.set((SequentialDisposable) ((t0) this.f22678a).b, bVar);
    }

    public /* synthetic */ d(Object obj) {
        this.f22678a = obj;
    }

    @Override // io.reactivex.n
    public void onError(Throwable th) {
        ((io.reactivex.n) ((t0) this.f22678a).f6799c).onError(th);
    }

    @Override // io.reactivex.n
    public void onComplete() {
        ((io.reactivex.n) ((t0) this.f22678a).f6799c).onComplete();
    }
}
