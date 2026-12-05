package in.swiggy.android.web;

import android.net.Uri;
import android.webkit.ServiceWorkerClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.google.android.gms.ads.y;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
public final class m extends ServiceWorkerClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f68608a;

    public m(n nVar) {
        this.f68608a = nVar;
    }

    public static WebResourceResponse a(WebResourceRequest webResourceRequest, m mVar, n nVar) {
        Uri url;
        String string;
        if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null && (string = url.toString()) != null) {
            nVar.f(string, nVar.f68617j);
        }
        return super.shouldInterceptRequest(webResourceRequest);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00af  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fb  */
    @Override // android.webkit.ServiceWorkerClient
    public final WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest) throws Throwable {
        String strF;
        String strE;
        String strM;
        Throwable th;
        String str;
        String strH;
        String strE2;
        n nVar = this.f68608a;
        nVar.f68617j = nVar.j(webResourceRequest);
        BufferedInputStream bufferedInputStream = null;
        String strValueOf = String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        String str2 = nVar.f68617j;
        in.swiggy.android.web.utility.f fVar = nVar.f68609a;
        ArrayList arrayListG = fVar != null ? fVar.g() : null;
        boolean zE = Intrinsics.e(nVar.f68610c.getString("android_intercept_web_links_v4", "true"), "true");
        if (arrayListG != null) {
            Boolean boolValueOf = Boolean.valueOf(arrayListG.isEmpty());
            Boolean bool = Boolean.TRUE;
            if (!boolValueOf.equals(bool) && zE) {
                in.swiggy.android.web.utility.f fVar2 = nVar.f68609a;
                String strSubstring = "";
                if (Intrinsics.e(fVar2 != null ? Boolean.valueOf(fVar2.b(strValueOf, str2)) : null, bool)) {
                    in.swiggy.android.web.utility.f fVar3 = nVar.f68609a;
                    String strH2 = fVar3 != null ? fVar3.h(strValueOf) : null;
                    if (strH2 != null && strH2.length() > 1) {
                        strSubstring = strH2.substring(StringsKt.U(6, strH2, CLConstants.DOT_SALT_DELIMETER) + 1, strH2.length());
                    }
                } else if (strValueOf.length() > 1) {
                    strSubstring = strValueOf.substring(StringsKt.U(6, strValueOf, CLConstants.DOT_SALT_DELIMETER) + 1, strValueOf.length());
                }
                in.swiggy.android.web.utility.f fVar4 = nVar.f68609a;
                boolean zE2 = Intrinsics.e(fVar4 != null ? Boolean.valueOf(fVar4.b(strValueOf, str2)) : null, bool);
                in.swiggy.android.web.utility.f fVar5 = nVar.f68609a;
                if (zE2) {
                    if (fVar5 != null) {
                        strF = fVar5.h(strValueOf);
                    } else {
                        strF = null;
                    }
                } else if (fVar5 != null) {
                    strF = in.swiggy.android.web.utility.f.f(strValueOf);
                } else {
                    strF = null;
                }
                if (com.facebook.appevents.j.C(Boolean.valueOf(CollectionsKt.N(arrayListG, strF)))) {
                    return a(webResourceRequest, this, nVar);
                }
                in.swiggy.android.web.utility.f fVar6 = nVar.f68609a;
                boolean zE3 = Intrinsics.e(fVar6 != null ? Boolean.valueOf(fVar6.b(strValueOf, str2)) : null, bool);
                in.swiggy.android.web.utility.f fVar7 = nVar.f68609a;
                if (zE3) {
                    if (fVar7 == null || (strH = fVar7.h(strValueOf)) == null || !fVar7.c(strH) || (strE2 = fVar7.e()) == null) {
                        strM = null;
                    } else {
                        strM = w.m(strE2, RemoteSettings.FORWARD_SLASH_STRING, strH);
                    }
                } else if (fVar7 != null) {
                    String strF2 = in.swiggy.android.web.utility.f.f(strValueOf);
                    if (!fVar7.c(strF2) || (strE = fVar7.e()) == null || strF2 == null) {
                        strM = null;
                    } else {
                        strM = w.m(strE, RemoteSettings.FORWARD_SLASH_STRING, strF2);
                    }
                } else {
                    strM = null;
                }
                if (strM != null && strM.length() > 0) {
                    String strA = y.A(strSubstring);
                    if (strA == null || StringsKt.T(strA)) {
                        try {
                            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(strM));
                            try {
                                String strGuessContentTypeFromStream = URLConnection.guessContentTypeFromStream(bufferedInputStream2);
                                bufferedInputStream2.close();
                                str = strGuessContentTypeFromStream;
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedInputStream = bufferedInputStream2;
                                if (bufferedInputStream == null) {
                                    throw th;
                                }
                                bufferedInputStream.close();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        str = strA;
                    }
                    if (str != null && str.length() > 0) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(new File(strM));
                            nVar.e(strValueOf, "cache_hit");
                            HashMap map = new HashMap();
                            map.put("Access-Control-Allow-Origin", ComposeSessionReplayConstants.Masking.MASK_CHARACTER);
                            return new WebResourceResponse(str, "utf-8", 200, in.swiggy.android.tejas.oldapi.models.googleplace.c.OK_RESPONSE, map, fileInputStream);
                        } catch (FileNotFoundException e2) {
                            n.c(nVar, strValueOf, e2.toString());
                            return a(webResourceRequest, this, nVar);
                        }
                    }
                }
                return a(webResourceRequest, this, nVar);
            }
        }
        return a(webResourceRequest, this, nVar);
    }
}
