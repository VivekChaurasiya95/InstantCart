package in.swiggy.android.apputils.swiggymoneywallet;

import android.content.SharedPreferences;
import android.net.Uri;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.LynxData;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f30404a;

    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    public final String a(String str) {
        c cVar;
        String newConfig;
        Object next;
        String oldConfig;
        SharedPreferences sharedPreferences = this.f30404a;
        if (sharedPreferences == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        String strConcat = "https://webviews.swiggy.com/swiggy-money/ledger/index.html";
        String string = sharedPreferences.getString("android_swiggy_money_new_stack_url", "https://webviews.swiggy.com/swiggy-money/ledger/index.html");
        if (string == null) {
            string = "https://webviews.swiggy.com/swiggy-money/ledger/index.html";
        }
        if (com.google.android.play.core.appupdate.b.t0(str)) {
            return string;
        }
        if (!b(str)) {
            return str == null ? "" : str;
        }
        if (str == null) {
            str = "";
        }
        SharedPreferences sharedPreferences2 = this.f30404a;
        if (sharedPreferences2 == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        String string2 = sharedPreferences2.getString("android_swiggy_money_new_stack_mapping_config", "{\n        \"mappings\":[{\n         \"old_config\":\"swiggy-money/add-money\",\n          \"new_config\":\"payments/index.html\"\n        },{\n         \"old_config\":\"swiggy-money/add-voucher\",\n          \"new_config\":\"voucher/index.html\"\n        },{\n            \"old_config\":\"swiggy-money\",\n            \"new_config\":\"ledger/index.html\"\n        },{\n         \"old_config\":\"swiggy-money/kyc\",\n          \"new_config\":\"ledger/index.html\"\n        }\n       ]\n    }");
        try {
            Object objA = in.swiggy.android.tejas.commons.utils.a.a().a(string2 != null ? string2 : "{\n        \"mappings\":[{\n         \"old_config\":\"swiggy-money/add-money\",\n          \"new_config\":\"payments/index.html\"\n        },{\n         \"old_config\":\"swiggy-money/add-voucher\",\n          \"new_config\":\"voucher/index.html\"\n        },{\n            \"old_config\":\"swiggy-money\",\n            \"new_config\":\"ledger/index.html\"\n        },{\n         \"old_config\":\"swiggy-money/kyc\",\n          \"new_config\":\"ledger/index.html\"\n        }\n       ]\n    }", c.class);
            objA.getClass();
            cVar = (c) objA;
        } catch (Exception e2) {
            w.l("SwiggyMoneyUtil", e2);
            cVar = new c(0);
        }
        List mappings = cVar.getMappings();
        if (mappings != null) {
            Iterator it = mappings.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                oldConfig = ((a) next).getOldConfig();
                if (oldConfig == null) {
                    oldConfig = "";
                }
            } while (!StringsKt.K(str, oldConfig, false));
            a aVar = (a) next;
            if (aVar != null) {
                newConfig = aVar.getNewConfig();
            } else {
                newConfig = null;
            }
        } else {
            newConfig = null;
        }
        SharedPreferences sharedPreferences3 = this.f30404a;
        if (newConfig == null) {
            if (sharedPreferences3 == null) {
                Intrinsics.l("mSharedPreferences");
                throw null;
            }
            String string3 = sharedPreferences3.getString("android_swiggy_money_new_stack_url", "https://webviews.swiggy.com/swiggy-money/ledger/index.html");
            if (string3 != null) {
                strConcat = string3;
            }
        } else {
            if (sharedPreferences3 == null) {
                Intrinsics.l("mSharedPreferences");
                throw null;
            }
            String string4 = sharedPreferences3.getString("android_swiggy_money_new_stack_base_url", "https://webviews.swiggy.com/swiggy-money/");
            strConcat = (string4 != null ? string4 : "https://webviews.swiggy.com/swiggy-money/").concat(newConfig);
        }
        Uri uri = Uri.parse(str);
        String query = uri.getQuery();
        if (query == null || query.length() == 0) {
            return strConcat;
        }
        String string5 = new Uri.Builder().encodedPath(strConcat).encodedQuery(uri.getQuery()).build().toString();
        string5.getClass();
        return string5;
    }

    public final boolean b(String str) {
        List urls;
        SharedPreferences sharedPreferences = this.f30404a;
        if (sharedPreferences == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        String string = sharedPreferences.getString("android_swiggy_money_old_stack_url_list", "{\n        \"urls\":[\"my-account/swiggy-money\"]\n    }");
        try {
            b bVar = (b) in.swiggy.android.tejas.commons.utils.a.a().a(string != null ? string : "{\n        \"urls\":[\"my-account/swiggy-money\"]\n    }", b.class);
            if (bVar == null || (urls = bVar.getUrls()) == null) {
                return false;
            }
            Iterator it = urls.iterator();
            while (it.hasNext()) {
                if (Intrinsics.e(str != null ? Boolean.valueOf(StringsKt.K(str, (String) it.next(), false)) : null, Boolean.TRUE)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            w.l("SwiggyMoneyUtil", e2);
            return false;
        }
    }

    public final LynxData c(String str) {
        return new LynxData(a(str), false, 0, null, x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData()), null, false, null, 238, null);
    }
}
