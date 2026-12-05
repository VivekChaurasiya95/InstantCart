package io.ktor.http;

import com.payu.threedsbase.constants.APIConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r {
    public static final r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f86204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f86205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f86206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f86207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r f86208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final r f86209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final r f86210i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final r f86211j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final List f86212k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86213a;

    static {
        r rVar = new r(APIConstants.HTTP_REQUEST_TYPE_GET);
        b = rVar;
        r rVar2 = new r(APIConstants.HTTP_REQUEST_TYPE_POST);
        f86204c = rVar2;
        r rVar3 = new r("PUT");
        f86205d = rVar3;
        r rVar4 = new r("PATCH");
        f86206e = rVar4;
        r rVar5 = new r("DELETE");
        f86207f = rVar5;
        r rVar6 = new r("HEAD");
        f86208g = rVar6;
        r rVar7 = new r("OPTIONS");
        f86209h = rVar7;
        f86210i = new r("TRACE");
        f86211j = new r("QUERY");
        f86212k = kotlin.collections.a0.j(rVar, rVar2, rVar3, rVar4, rVar5, rVar6, rVar7);
    }

    public r(String str) {
        str.getClass();
        this.f86213a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && Intrinsics.e(this.f86213a, ((r) obj).f86213a);
    }

    public final int hashCode() {
        return this.f86213a.hashCode();
    }

    public final String toString() {
        return this.f86213a;
    }
}
