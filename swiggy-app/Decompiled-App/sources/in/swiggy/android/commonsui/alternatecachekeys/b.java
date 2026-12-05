package in.swiggy.android.commonsui.alternatecachekeys;

import com.bumptech.glide.integration.okhttp3.c;
import com.bumptech.glide.load.d;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.model.m;
import com.bumptech.glide.load.model.u;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.utils.f0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    public final OkHttpClient b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f32090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.apps.swiggy.a f32091d;

    public b(OkHttpClient okHttpClient, List list, in.swiggy.android.apps.swiggy.a aVar) {
        super(okHttpClient);
        this.b = okHttpClient;
        this.f32090c = list;
        this.f32091d = aVar;
    }

    @Override // com.bumptech.glide.integration.okhttp3.c, com.bumptech.glide.load.model.v
    public final /* bridge */ /* synthetic */ u b(Object obj, int i2, int i3, g gVar) {
        return c((m) obj, gVar);
    }

    @Override // com.bumptech.glide.integration.okhttp3.c
    public final u c(m mVar, g gVar) {
        mVar.getClass();
        gVar.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = this.f32090c.iterator();
        while (it.hasNext()) {
            d dVarA = ((f0) it.next()).a(mVar);
            if (!(dVarA instanceof m) || !Intrinsics.e(((m) dVarA).c(), mVar.c())) {
                linkedHashSet.add(dVarA);
            }
        }
        this.f32091d.getClass();
        String strC = mVar.c();
        strC.getClass();
        String strSubstring = "";
        try {
            int iR = StringsKt.R(strC, "upload/", 0, false, 6);
            if (iR != -1) {
                int i2 = iR + 7;
                int iR2 = StringsKt.R(strC, RemoteSettings.FORWARD_SLASH_STRING, i2, false, 4);
                strSubstring = (iR2 != -1 && StringsKt.K(strC.substring(i2, iR2), ",", false)) ? strC.substring(iR2 + 1) : strC.substring(i2);
            }
        } catch (Exception e2) {
            FirebaseCrashlytics.getInstance().recordException(e2);
        }
        if (!StringsKt.T(strSubstring)) {
            in.swiggy.android.commons.utils.imageutil.b.b(strSubstring);
        }
        return new u(mVar, CollectionsKt.E0(linkedHashSet), new com.bumptech.glide.integration.okhttp3.a(this.b, mVar));
    }
}
