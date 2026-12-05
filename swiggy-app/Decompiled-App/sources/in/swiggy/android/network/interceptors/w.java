package in.swiggy.android.network.interceptors;

import android.content.Context;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f60259a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.feature.logout.b f60260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f60261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f60262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.l f60263f;

    public w(Context context, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.feature.logout.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.newrelic.b bVar2, in.swiggy.android.commoninterfaces.l lVar) {
        context.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        bVar2.getClass();
        lVar.getClass();
        this.f60259a = context;
        this.b = aVar;
        this.f60260c = bVar;
        this.f60261d = iFeatureFlags;
        this.f60262e = bVar2;
        this.f60263f = lVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        String name;
        String name2;
        Charset charset;
        String name3;
        String name4;
        in.swiggy.android.tejas.commons.api.models.b bVar;
        String name5;
        in.swiggy.android.tejas.commons.api.models.b bVar2;
        in.swiggy.android.feature.logout.b bVar3;
        Pair pair;
        String name6;
        String name7;
        Context context = this.f60259a;
        chain.getClass();
        Request request = chain.request();
        String url = request.getUrl().getUrl();
        try {
            Response responseProceed = chain.proceed(request);
            ResponseBody body = responseProceed.getBody();
            if (body != null && !in.swiggy.android.tejas.network.utils.i.q(request, in.swiggy.android.tejas.network.utils.k.class, in.swiggy.android.tejas.network.utils.l.class, in.swiggy.android.tejas.network.utils.c.class, in.swiggy.android.tejas.network.utils.a.class)) {
                BufferedSource bodySource = body.getBodySource();
                bodySource.request(Long.MAX_VALUE);
                okio.f fVarClone = bodySource.c().clone();
                if (body.getContentLength() != 0) {
                    MediaType mediaType = body.getMediaType();
                    if (mediaType == null || (charset = mediaType.charset(StandardCharsets.UTF_8)) == null) {
                        charset = StandardCharsets.UTF_8;
                        charset.getClass();
                    }
                    try {
                        bVar = (in.swiggy.android.tejas.commons.api.models.b) in.swiggy.android.tejas.commons.utils.a.a().a(fVarClone.H(fVarClone.b, charset), in.swiggy.android.tejas.commons.api.models.b.class);
                    } catch (Exception e2) {
                        if (w.class.isAnonymousClass()) {
                            name3 = w.class.getName();
                            if (name3.length() > 23) {
                                name3 = name3.substring(name3.length() - 23, name3.length());
                            }
                        } else {
                            name3 = w.class.getSimpleName();
                            if (name3.length() > 23) {
                                name3 = name3.substring(0, 23);
                            }
                        }
                        in.swiggy.android.commons.utils.w.l(name3, e2);
                        if (w.class.isAnonymousClass()) {
                            name4 = w.class.getName();
                            if (name4.length() > 23) {
                                name4 = name4.substring(name4.length() - 23, name4.length());
                            }
                        } else {
                            name4 = w.class.getSimpleName();
                            if (name4.length() > 23) {
                                name4 = name4.substring(0, 23);
                            }
                        }
                        in.swiggy.android.commons.utils.w.h(name4, "apiRequestUrl " + url + " " + e2);
                        in.swiggy.android.tejas.network.utils.i.c(url, e2, context);
                        bVar = null;
                    }
                    boolean zI = in.swiggy.android.utils.k.i(this.f60261d);
                    in.swiggy.android.feature.logout.b bVar4 = this.f60260c;
                    in.swiggy.android.repositories.interfaces.a aVar = this.b;
                    if (zI) {
                        in.swiggy.android.commoninterfaces.l lVar = this.f60263f;
                        ((in.swiggy.android.feature.web.a) lVar).f50656c.getClass();
                        if (Intrinsics.e(url, "https://disc.swiggy.com/api/v2/launch")) {
                            if (w.class.isAnonymousClass()) {
                                name7 = w.class.getName();
                                if (name7.length() > 23) {
                                    name7 = name7.substring(name7.length() - 23, name7.length());
                                }
                            } else {
                                name7 = w.class.getSimpleName();
                                if (name7.length() > 23) {
                                    name7 = name7.substring(0, 23);
                                }
                            }
                            String str = name7;
                            bVar2 = bVar;
                            bVar3 = bVar4;
                            try {
                                JSONObject jSONObjectOptJSONObject = new JSONObject(responseProceed.peekBody(Long.MAX_VALUE).string()).optJSONObject("food");
                                String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("tid", "") : null;
                                if (strOptString == null) {
                                    strOptString = "";
                                }
                                String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("sid", "") : null;
                                if (strOptString2 == null) {
                                    strOptString2 = "";
                                }
                                pair = new Pair(strOptString, strOptString2);
                            } catch (Exception e3) {
                                in.swiggy.android.commons.utils.w.l(str, e3);
                                pair = new Pair("", "");
                            }
                        } else {
                            bVar2 = bVar;
                            bVar3 = bVar4;
                            pair = new Pair("", "");
                        }
                        String str2 = (String) pair.f87263a;
                        String str3 = (String) pair.b;
                        if (bVar2 != null) {
                            String tid = bVar2.getTid();
                            ((in.swiggy.android.feature.web.a) lVar).f50656c.getClass();
                            url.getClass();
                            str2.getClass();
                            in.swiggy.android.analytics.newrelic.b bVar5 = this.f60262e;
                            bVar5.getClass();
                            if (!url.equals("https://disc.swiggy.com/api/v2/launch") || StringsKt.T(str2)) {
                                str2 = tid == null ? "" : tid;
                            }
                            String strHeader$default = Response.header$default(responseProceed, "tid", null, 2, null);
                            String strQ = in.swiggy.android.utils.k.q(bVar5, strHeader$default == null ? "" : strHeader$default, str2, "tid", url);
                            String sid = bVar2.getSid();
                            ((in.swiggy.android.feature.web.a) lVar).f50656c.getClass();
                            str3.getClass();
                            if (!url.equals("https://disc.swiggy.com/api/v2/launch") || StringsKt.T(str3)) {
                                str3 = sid == null ? "" : sid;
                            }
                            String strHeader$default2 = Response.header$default(responseProceed, "sid", null, 2, null);
                            String strQ2 = in.swiggy.android.utils.k.q(bVar5, strHeader$default2 != null ? strHeader$default2 : "", str3, "sid", url);
                            try {
                                Integer statusCode = bVar2.getStatusCode();
                                if (statusCode == null || statusCode.intValue() != 0) {
                                    in.swiggy.android.tejas.network.utils.i.b(new in.swiggy.android.tejas.network.utils.b(url, String.valueOf(request.getBody()), bVar2.toString(), in.swiggy.android.tejas.network.utils.i.e()));
                                }
                                v.x(strQ2, url, aVar);
                                v.y(strQ, url, aVar);
                            } catch (Exception e4) {
                                if (bVar2.getClass().isAnonymousClass()) {
                                    name6 = bVar2.getClass().getName();
                                    if (name6.length() > 23) {
                                        name6 = name6.substring(name6.length() - 23, name6.length());
                                    }
                                } else {
                                    name6 = bVar2.getClass().getSimpleName();
                                    if (name6.length() > 23) {
                                        name6 = name6.substring(0, 23);
                                    }
                                }
                                in.swiggy.android.commons.utils.w.l(name6, e4);
                            }
                            bVar3.c(bVar2.getStatusCode(), url);
                        }
                    } else {
                        in.swiggy.android.tejas.commons.api.models.b bVar6 = bVar;
                        if (bVar6 != null) {
                            try {
                                Integer statusCode2 = bVar6.getStatusCode();
                                if (statusCode2 == null || statusCode2.intValue() != 0) {
                                    in.swiggy.android.tejas.network.utils.i.b(new in.swiggy.android.tejas.network.utils.b(url, String.valueOf(request.getBody()), bVar6.toString(), in.swiggy.android.tejas.network.utils.i.e()));
                                }
                                v.x(bVar6.getSid(), url, aVar);
                                v.y(bVar6.getTid(), url, aVar);
                            } catch (Exception e5) {
                                if (bVar6.getClass().isAnonymousClass()) {
                                    name5 = bVar6.getClass().getName();
                                    if (name5.length() > 23) {
                                        name5 = name5.substring(name5.length() - 23, name5.length());
                                    }
                                } else {
                                    name5 = bVar6.getClass().getSimpleName();
                                    if (name5.length() > 23) {
                                        name5 = name5.substring(0, 23);
                                    }
                                }
                                in.swiggy.android.commons.utils.w.l(name5, e5);
                            }
                            bVar4.c(bVar6.getStatusCode(), url);
                        }
                    }
                }
            }
            return responseProceed;
        } catch (IOException e6) {
            if (w.class.isAnonymousClass()) {
                name = w.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = w.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name, e6);
            if (w.class.isAnonymousClass()) {
                name2 = w.class.getName();
                if (name2.length() > 23) {
                    name2 = name2.substring(name2.length() - 23, name2.length());
                }
            } else {
                name2 = w.class.getSimpleName();
                if (name2.length() > 23) {
                    name2 = name2.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.h(name2, "apiRequestUrl " + url + " " + e6);
            in.swiggy.android.tejas.network.utils.i.c(url, e6, context);
            throw e6;
        }
    }
}
