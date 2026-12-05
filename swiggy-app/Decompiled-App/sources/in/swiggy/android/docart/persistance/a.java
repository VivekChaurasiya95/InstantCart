package in.swiggy.android.docart.persistance;

import android.content.SharedPreferences;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.analytics.newrelic.b;
import in.swiggy.android.analytics.newrelic.h;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DealCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DineoutMenuCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DinersCartStorageData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.EventsTicketCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.PayBillCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.g;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;
import okio.b0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f45509a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f45510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f45511d;

    public a(SwiggyApplication swiggyApplication, b bVar) {
        swiggyApplication.getClass();
        bVar.getClass();
        this.f45509a = bVar;
        this.b = swiggyApplication.getSharedPreferences("do_cart_pref", 0);
        this.f45510c = s.a(new h(18));
        this.f45511d = new LinkedHashMap();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String c(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1817196730:
                    if (str.equals("DIGITAL_MENU")) {
                        return "digital_menu_cart_data";
                    }
                    break;
                case -1442680764:
                    if (str.equals("TABLE_RESERVATION_CART")) {
                        return "do_deal_cart_data";
                    }
                    break;
                case -1361477629:
                    if (str.equals("STEAL_DEAL_CART")) {
                        return "steal_deal_cart_data";
                    }
                    break;
                case -902201583:
                    if (str.equals("BILL_PAYMENT_CART")) {
                        return "do_bill_payment_cart_data";
                    }
                    break;
                case -572024565:
                    str.equals("EVENT_BOOKING_CART");
                    return "events_ticket_cart_data";
            }
        }
        return "events_ticket_cart_data";
    }

    public final void a(String str) {
        String strC = c(str);
        SharedPreferences sharedPreferences = this.b;
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.remove(strC);
        editorEdit.apply();
        Function0 function0 = (Function0) this.f45511d.get(str);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final DinersCartStorageData b(String str) {
        String strC = c(str);
        String string = this.b.getString(strC, null);
        if (string != null) {
            try {
                r rVar = this.f45510c;
                return (DinersCartStorageData) rVar.b(string, b0.f(rVar.b, q.c(DinersCartStorageData.class)));
            } catch (Exception e2) {
                this.f45509a.a("diners_get_cart_exception", p0.i(new Pair("type", strC), new Pair(LogLevel.EXCEPTION, String.valueOf(e2.getMessage()))));
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void d(String str, DinersCartStorageData dinersCartStorageData) {
        String strC = c(str);
        Object obj = null;
        if (str != null) {
            switch (str.hashCode()) {
                case -1817196730:
                    if (str.equals("DIGITAL_MENU") && (dinersCartStorageData instanceof DineoutMenuCartData)) {
                        obj = (DineoutMenuCartData) dinersCartStorageData;
                    }
                    break;
                case -1442680764:
                    if (str.equals("TABLE_RESERVATION_CART") && (dinersCartStorageData instanceof DealCartData)) {
                        obj = (DealCartData) dinersCartStorageData;
                    }
                    break;
                case -1361477629:
                    if (str.equals("STEAL_DEAL_CART") && (dinersCartStorageData instanceof StealDealCartData)) {
                        obj = (StealDealCartData) dinersCartStorageData;
                    }
                    break;
                case -902201583:
                    if (str.equals("BILL_PAYMENT_CART") && (dinersCartStorageData instanceof PayBillCartData)) {
                        obj = (PayBillCartData) dinersCartStorageData;
                    }
                    break;
                case -572024565:
                    if (str.equals("EVENT_BOOKING_CART") && (dinersCartStorageData instanceof EventsTicketCartData)) {
                        obj = (EventsTicketCartData) dinersCartStorageData;
                    }
                    break;
            }
        }
        if (obj != null) {
            try {
                String strD = this.f45510c.d(DinersCartStorageData.INSTANCE.serializer(), obj);
                SharedPreferences.Editor editorEdit = this.b.edit();
                editorEdit.putString(strC, strD);
                editorEdit.apply();
                Function0 function0 = (Function0) this.f45511d.get(str);
                if (function0 != null) {
                    function0.invoke();
                }
            } catch (Exception e2) {
                this.f45509a.a("diners_save_cart_exception", p0.i(new Pair("type", strC), new Pair(LogLevel.EXCEPTION, String.valueOf(e2.getMessage()))));
            }
        }
    }
}
