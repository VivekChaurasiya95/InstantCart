package io.ktor.http;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.o0;

/* JADX INFO: loaded from: classes8.dex */
public final class u implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f86223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f86224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f86225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u f86226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u f86227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List f86228h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86229a;
    public final String b;

    static {
        u uVar = new u(100, "Continue");
        u uVar2 = new u(101, "Switching Protocols");
        u uVar3 = new u(102, "Processing");
        u uVar4 = new u(200, in.swiggy.android.tejas.oldapi.models.googleplace.c.OK_RESPONSE);
        u uVar5 = new u(MlKitException.CODE_SCANNER_CANCELLED, "Created");
        u uVar6 = new u(MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, "Accepted");
        u uVar7 = new u(MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE, "Non-Authoritative Information");
        u uVar8 = new u(MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, "No Content");
        u uVar9 = new u(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, "Reset Content");
        u uVar10 = new u(MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR, "Partial Content");
        u uVar11 = new u(MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, "Multi-Status");
        u uVar12 = new u(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, "Multiple Choices");
        u uVar13 = new u(MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, "Moved Permanently");
        f86223c = uVar13;
        u uVar14 = new u(302, "Found");
        f86224d = uVar14;
        u uVar15 = new u(303, "See Other");
        f86225e = uVar15;
        u uVar16 = new u(304, "Not Modified");
        u uVar17 = new u(305, "Use Proxy");
        u uVar18 = new u(306, "Switch Proxy");
        u uVar19 = new u(307, "Temporary Redirect");
        f86226f = uVar19;
        u uVar20 = new u(308, "Permanent Redirect");
        f86227g = uVar20;
        List listJ = kotlin.collections.a0.j(uVar, uVar2, uVar3, uVar4, uVar5, uVar6, uVar7, uVar8, uVar9, uVar10, uVar11, uVar12, uVar13, uVar14, uVar15, uVar16, uVar17, uVar18, uVar19, uVar20, new u(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST, "Bad Request"), new u(in.swiggy.android.tejas.r.ERROR_CODE_UNAUTHENTICATED_INVALID_TOKEN, "Unauthorized"), new u(402, "Payment Required"), new u(in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL_SECONDARY, "Forbidden"), new u(404, "Not Found"), new u(in.swiggy.android.tejas.r.ERROR_CODE_IRCTC_LANDING_FAILURE, "Method Not Allowed"), new u(in.swiggy.android.tejas.r.ERROR_CODE_IRCTC_VALIDATION_FAILURE, "Not Acceptable"), new u(407, "Proxy Authentication Required"), new u(in.swiggy.android.tejas.r.ERROR_CODE_REQUEST_TIMEOUT, "Request Timeout"), new u(409, "Conflict"), new u(410, "Gone"), new u(411, "Length Required"), new u(412, "Precondition Failed"), new u(413, "Payload Too Large"), new u(414, "Request-URI Too Long"), new u(415, "Unsupported Media Type"), new u(416, "Requested Range Not Satisfiable"), new u(417, "Expectation Failed"), new u(in.swiggy.android.tejas.r.ERROR_CODE_UNPROCESSABLE_CONTENT, "Unprocessable Entity"), new u(423, "Locked"), new u(424, "Failed Dependency"), new u(425, "Too Early"), new u(426, "Upgrade Required"), new u(in.swiggy.android.tejas.r.ERROR_CODE_THROTTLE, "Too Many Requests"), new u(431, "Request Header Fields Too Large"), new u(500, "Internal Server Error"), new u(GenAiException.ErrorCode.NOT_ENOUGH_DISK_SPACE, "Not Implemented"), new u(in.swiggy.android.tejas.r.ERROR_CODE_BAD_GATEWAY, "Bad Gateway"), new u(in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL, "Service Unavailable"), new u(504, "Gateway Timeout"), new u(505, "HTTP Version Not Supported"), new u(506, "Variant Also Negotiates"), new u(507, "Insufficient Storage"));
        f86228h = listJ;
        List list = listJ;
        int iA = o0.a(kotlin.collections.b0.q(list, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : list) {
            linkedHashMap.put(Integer.valueOf(((u) obj).f86229a), obj);
        }
    }

    public u(int i2, String str) {
        str.getClass();
        this.f86229a = i2;
        this.b = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        u uVar = (u) obj;
        uVar.getClass();
        return this.f86229a - uVar.f86229a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof u) && ((u) obj).f86229a == this.f86229a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f86229a);
    }

    public final String toString() {
        return this.f86229a + SafeJsonPrimitive.NULL_CHAR + this.b;
    }
}
