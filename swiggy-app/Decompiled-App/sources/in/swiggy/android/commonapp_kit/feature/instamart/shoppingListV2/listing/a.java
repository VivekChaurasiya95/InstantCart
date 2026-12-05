package in.swiggy.android.commonapp_kit.feature.instamart.shoppingListV2.listing;

import com.facebook.appevents.j;
import in.swiggy.android.imCart.p0;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f31847a;
    public static final d0 b;

    static {
        j0 j0VarB = k.b(0, 1, null, 5);
        f31847a = j0VarB;
        b = i.c(j0VarB);
    }

    public static void a(in.swiggy.android.mvvm.services.k kVar, String str, String str2) {
        kVar.getClass();
        str.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("swiggy://stores/instamart/shopping-list?listId=");
        sb.append(str);
        j.i(sb, Boolean.TRUE, "isFullScreen");
        f31847a.a(new in.swiggy.android.commonapp_kit.feature.instamart.shoppingListV2.listing.data.a(kVar.d(p0.list_saved_toast_message, str2), kVar.getString(p0.list_saved_cta_text), sb.toString()));
    }
}
