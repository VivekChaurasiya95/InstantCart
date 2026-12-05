package com.google.net.cronet.okhttptransport;

import androidx.camera.camera2.internal.u1;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.s1;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.k0;
import okio.p0;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ImmutableSet f23490a = ImmutableSet.s("br", Constants.Network.Encoding.DEFLATE, "gzip", "x-gzip");
    public static final u1 b;

    static {
        u1 u1VarW = u1.w(',');
        com.google.common.base.g gVar = com.google.common.base.g.f22911c;
        gVar.getClass();
        b = new u1((com.google.android.material.snackbar.e) u1VarW.f1239d, true, (com.google.common.base.h) gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Response.Builder a(Request request, UrlResponseInfo urlResponseInfo, p0 p0Var) {
        Protocol protocol;
        long j2;
        List<String> list;
        Response.Builder builder = new Response.Builder();
        List<String> list2 = urlResponseInfo.getAllHeaders().get(Constants.Network.CONTENT_TYPE_HEADER);
        ResponseBody responseBodyCreate = null;
        String str = (list2 == null || list2.isEmpty()) ? null : (String) s1.d(list2);
        ArrayList arrayList = new ArrayList();
        Map<String, List<String>> allHeaders = urlResponseInfo.getAllHeaders();
        List<String> list3 = Collections.EMPTY_LIST;
        List<String> list4 = allHeaders.get("Content-Encoding");
        if (list4 == null) {
            list3.getClass();
        } else {
            list3 = list4;
        }
        for (String str2 : list3) {
            u1 u1Var = b;
            u1Var.getClass();
            str2.getClass();
            com.google.common.base.p pVar = new com.google.common.base.p(u1Var, str2);
            if (pVar instanceof Collection) {
                arrayList.addAll((Collection) pVar);
            } else {
                Iterator it = pVar.iterator();
                while (true) {
                    com.google.common.base.o oVar = (com.google.common.base.o) it;
                    if (oVar.hasNext()) {
                        arrayList.add(oVar.next());
                    }
                }
            }
        }
        boolean z = arrayList.isEmpty() || !f23490a.containsAll(arrayList);
        String str3 = (!z || (list = urlResponseInfo.getAllHeaders().get(Constants.Network.CONTENT_LENGTH_HEADER)) == null || list.isEmpty()) ? null : (String) s1.d(list);
        if (p0Var != null) {
            int httpStatusCode = urlResponseInfo.getHttpStatusCode();
            if (request.getMethod().equals("HEAD")) {
                j2 = 0;
            } else {
                j2 = -1;
                if (str3 != null) {
                    try {
                        j2 = Long.parseLong(str3);
                    } catch (NumberFormatException unused) {
                    }
                }
            }
            if ((httpStatusCode == 204 || httpStatusCode == 205) && j2 > 0) {
                throw new ProtocolException(androidx.activity.a.i(httpStatusCode, "HTTP ", " had non-zero Content-Length: ", str3));
            }
            responseBodyCreate = ResponseBody.create(str != null ? MediaType.parse(str) : null, j2, new k0(p0Var));
        }
        Response.Builder builderMessage = builder.request(request).code(urlResponseInfo.getHttpStatusCode()).message(urlResponseInfo.getHttpStatusText());
        String negotiatedProtocol = urlResponseInfo.getNegotiatedProtocol();
        if (negotiatedProtocol.contains("quic") || negotiatedProtocol.contains("h3")) {
            protocol = Protocol.QUIC;
        } else if (negotiatedProtocol.contains("spdy") || negotiatedProtocol.contains("h2")) {
            protocol = Protocol.HTTP_2;
        } else {
            protocol = negotiatedProtocol.contains("http/1.1") ? Protocol.HTTP_1_1 : Protocol.HTTP_1_0;
        }
        Response.Builder builderProtocol = builderMessage.protocol(protocol);
        if (builderProtocol == null) {
            builderProtocol.body(responseBodyCreate);
        } else {
            OkHttp3Instrumentation.body(builderProtocol, responseBodyCreate);
        }
        for (Map.Entry<String, String> entry : urlResponseInfo.getAllHeadersAsList()) {
            if (z || (!com.google.common.base.n.c(entry.getKey(), Constants.Network.CONTENT_LENGTH_HEADER) && !com.google.common.base.n.c(entry.getKey(), "Content-Encoding"))) {
                builder.addHeader(entry.getKey(), entry.getValue());
            }
        }
        return builder;
    }
}
