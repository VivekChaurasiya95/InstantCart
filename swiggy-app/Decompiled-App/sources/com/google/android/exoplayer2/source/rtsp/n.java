package com.google.android.exoplayer2.source.rtsp;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.m0;
import com.google.common.collect.s1;
import com.newrelic.agent.android.util.Constants;
import com.payu.threeDS2.constants.PayU3DS2Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableListMultimap f18767a;

    static {
        new n(new com.google.android.gms.auth.api.signin.internal.h(29));
    }

    public n(com.google.android.gms.auth.api.signin.internal.h hVar) {
        this.f18767a = ((m0) hVar.b).J();
    }

    public static String a(String str) {
        if (com.google.common.base.n.c(str, "Accept")) {
            return "Accept";
        }
        if (com.google.common.base.n.c(str, "Allow")) {
            return "Allow";
        }
        if (com.google.common.base.n.c(str, "Authorization")) {
            return "Authorization";
        }
        if (com.google.common.base.n.c(str, "Bandwidth")) {
            return "Bandwidth";
        }
        if (com.google.common.base.n.c(str, "Blocksize")) {
            return "Blocksize";
        }
        if (com.google.common.base.n.c(str, "Cache-Control")) {
            return "Cache-Control";
        }
        if (com.google.common.base.n.c(str, "Connection")) {
            return "Connection";
        }
        if (com.google.common.base.n.c(str, "Content-Base")) {
            return "Content-Base";
        }
        if (com.google.common.base.n.c(str, "Content-Encoding")) {
            return "Content-Encoding";
        }
        if (com.google.common.base.n.c(str, "Content-Language")) {
            return "Content-Language";
        }
        if (com.google.common.base.n.c(str, Constants.Network.CONTENT_LENGTH_HEADER)) {
            return Constants.Network.CONTENT_LENGTH_HEADER;
        }
        if (com.google.common.base.n.c(str, "Content-Location")) {
            return "Content-Location";
        }
        if (com.google.common.base.n.c(str, Constants.Network.CONTENT_TYPE_HEADER)) {
            return Constants.Network.CONTENT_TYPE_HEADER;
        }
        if (com.google.common.base.n.c(str, "CSeq")) {
            return "CSeq";
        }
        if (com.google.common.base.n.c(str, PayU3DS2Constants.DATE)) {
            return PayU3DS2Constants.DATE;
        }
        if (com.google.common.base.n.c(str, "Expires")) {
            return "Expires";
        }
        if (com.google.common.base.n.c(str, "Location")) {
            return "Location";
        }
        if (com.google.common.base.n.c(str, "Proxy-Authenticate")) {
            return "Proxy-Authenticate";
        }
        if (com.google.common.base.n.c(str, "Proxy-Require")) {
            return "Proxy-Require";
        }
        if (com.google.common.base.n.c(str, "Public")) {
            return "Public";
        }
        if (com.google.common.base.n.c(str, "Range")) {
            return "Range";
        }
        if (com.google.common.base.n.c(str, "RTP-Info")) {
            return "RTP-Info";
        }
        if (com.google.common.base.n.c(str, "RTCP-Interval")) {
            return "RTCP-Interval";
        }
        if (com.google.common.base.n.c(str, "Scale")) {
            return "Scale";
        }
        if (com.google.common.base.n.c(str, "Session")) {
            return "Session";
        }
        if (com.google.common.base.n.c(str, "Speed")) {
            return "Speed";
        }
        if (com.google.common.base.n.c(str, "Supported")) {
            return "Supported";
        }
        if (com.google.common.base.n.c(str, "Timestamp")) {
            return "Timestamp";
        }
        if (com.google.common.base.n.c(str, "Transport")) {
            return "Transport";
        }
        if (com.google.common.base.n.c(str, Constants.Network.USER_AGENT_HEADER)) {
            return Constants.Network.USER_AGENT_HEADER;
        }
        if (com.google.common.base.n.c(str, "Via")) {
            return "Via";
        }
        return com.google.common.base.n.c(str, "WWW-Authenticate") ? "WWW-Authenticate" : str;
    }

    public final String b(String str) {
        ImmutableList immutableListG = this.f18767a.g(a(str));
        if (immutableListG.isEmpty()) {
            return null;
        }
        return (String) s1.d(immutableListG);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            return this.f18767a.equals(((n) obj).f18767a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f18767a.hashCode();
    }
}
