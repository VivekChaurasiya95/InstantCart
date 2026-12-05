package in.swiggy.android.reels.viewmodel;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.dls.imageloading.h;
import java.util.HashMap;
import java.util.Map;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f62512a;

    public a(b bVar) {
        this.f62512a = bVar;
    }

    @Override // in.swiggy.android.dls.imageloading.h
    public final String a(String str, int i2, int i3, Map map) {
        str.getClass();
        c cVar = this.f62512a.r;
        String strM = c.m(cVar, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d(), str, map);
        int iR = StringsKt.R(strM, "/upload/", 0, false, 6) + 8;
        int iR2 = StringsKt.R(strM, RemoteSettings.FORWARD_SLASH_STRING, iR, false, 4);
        return (iR < 8 || iR2 < 0) ? strM : new StringBuilder(strM).insert(iR2, ",f_webp").toString();
    }

    @Override // in.swiggy.android.dls.imageloading.h
    public final String b(int i2, int i3, String str) {
        str.getClass();
        b bVar = this.f62512a;
        c cVar = bVar.r;
        String strM = c.m(cVar, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d(), str, (HashMap) bVar.f59118d.getF87262a());
        int iR = StringsKt.R(strM, "/upload/", 0, false, 6) + 8;
        int iR2 = StringsKt.R(strM, RemoteSettings.FORWARD_SLASH_STRING, iR, false, 4);
        return (iR < 8 || iR2 < 0) ? strM : new StringBuilder(strM).insert(iR2, ",f_webp").toString();
    }
}
