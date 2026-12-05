package in.swiggy.android.searchcommons.emoji;

import android.content.SharedPreferences;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.searchkit.exploretab.c;
import in.swiggy.android.searchkit.f;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63491a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f63492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f63493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f63494e;

    public a(String str, SharedPreferences sharedPreferences, in.swiggy.android.analytics.interfaces.a aVar, f fVar) {
        str.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        fVar.getClass();
        this.f63491a = str;
        this.b = aVar;
        this.f63492c = fVar;
        this.f63493d = new ArrayList();
        boolean zT = v.t(sharedPreferences, "explore_emoji_search_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        this.f63494e = zT;
        if (zT) {
            com.bumptech.glide.f.O(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 20));
        }
    }

    public final String a(String str, boolean z) {
        if (!this.f63494e) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        String strT = str;
        for (c cVar : this.f63493d) {
            String str2 = cVar.f63583a;
            String str3 = cVar.b;
            if (StringsKt.R(str, str2, 0, false, 6) != -1) {
                arrayList.add(str3);
                strT = x.t(strT, cVar.f63583a, " " + str3, false);
            }
        }
        if (z && !arrayList.isEmpty()) {
            String strB0 = CollectionsKt.b0(arrayList, null, null, null, null, 63);
            in.swiggy.android.analytics.interfaces.a aVar = this.b;
            aVar.a(aVar.t(this.f63491a, "impression-auto-suggest-emoticon", strB0, 9999));
        }
        return strT;
    }
}
