package in.swiggy.android.commonsFeature.orderIdStore.liveOrder;

import android.content.SharedPreferences;
import com.facebook.appevents.internal.e;
import com.facebook.b;
import defpackage.w;
import in.swiggy.android.commonsFeature.orderIdStore.BusinessLine;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f32078a;

    public a(b bVar) {
        this.f32078a = bVar;
    }

    public final void a(String str, BusinessLine businessLine) {
        str.getClass();
        businessLine.getClass();
        String strM = w.m(str, ":", businessLine.name());
        SharedPreferences sharedPreferences = this.f32078a.f16243a;
        String string = sharedPreferences.getString("live_order_ids_list", null);
        if (string == null || string.length() == 0) {
            e.P(sharedPreferences, "live_order_ids_list", strM);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null)) {
            if (!Intrinsics.e((String) StringsKt__StringsKt.split$default(str2, new String[]{":"}, false, 0, 6, null).get(0), str)) {
                arrayList.add(str2);
            }
        }
        arrayList.add(strM);
        e.P(sharedPreferences, "live_order_ids_list", CollectionsKt.b0(arrayList, ",", null, null, null, 62));
    }

    public final void b() {
        androidx.compose.ui.unit.a.s(this.f32078a.f16243a, "live_order_ids_list");
    }
}
