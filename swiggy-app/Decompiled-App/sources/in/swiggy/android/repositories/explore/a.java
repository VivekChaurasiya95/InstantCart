package in.swiggy.android.repositories.explore;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62787a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f62788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f62789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f62790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f62791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f62792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f62793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f62794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f62795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f62796k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f62797l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f62798m;
    public final boolean n;
    public final String o;
    public final String p;
    public final String q;
    public final Map r;
    public final MarketPlace s;
    public final boolean t;
    public final Map u;
    public final String v;
    public final ArrayList w;
    public final boolean x;
    public final boolean y;

    public a(String str, String str2, boolean z, String str3, boolean z2, String str4, boolean z3, String str5, String str6, String str7, String str8, String str9, boolean z4, boolean z5, String str10, String str11, String str12, Map map, MarketPlace marketPlace, boolean z6, Map map2, String str13, ArrayList arrayList, boolean z7, boolean z8, int i2) {
        boolean z9 = (i2 & 16) != 0 ? false : z;
        String str14 = (i2 & 32) != 0 ? null : str3;
        boolean z10 = (i2 & 64) != 0 ? false : z2;
        String str15 = (i2 & 128) != 0 ? null : str4;
        boolean z11 = (i2 & 256) != 0 ? true : z3;
        String str16 = (i2 & 512) != 0 ? null : str5;
        String str17 = (i2 & 1024) != 0 ? null : str6;
        String str18 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str7;
        String str19 = (i2 & 4096) != 0 ? null : str8;
        String str20 = (i2 & 8192) != 0 ? null : str9;
        boolean z12 = (i2 & 16384) != 0 ? false : z4;
        boolean z13 = (32768 & i2) != 0 ? false : z5;
        String str21 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : str10;
        String str22 = (i2 & 131072) != 0 ? null : str11;
        String str23 = (i2 & 262144) != 0 ? null : str12;
        Map map3 = (i2 & 524288) != 0 ? null : map;
        MarketPlace marketPlace2 = (i2 & 1048576) != 0 ? null : marketPlace;
        boolean z14 = (i2 & 2097152) != 0 ? false : z6;
        Map map4 = (i2 & 4194304) != 0 ? null : map2;
        String str24 = (i2 & 8388608) != 0 ? null : str13;
        ArrayList arrayList2 = (i2 & 16777216) != 0 ? null : arrayList;
        boolean z15 = (i2 & 33554432) != 0 ? false : z7;
        boolean z16 = (i2 & 67108864) != 0 ? false : z8;
        this.f62787a = str;
        this.b = str2;
        this.f62788c = z9;
        this.f62789d = str14;
        this.f62790e = z10;
        this.f62791f = str15;
        this.f62792g = z11;
        this.f62793h = str16;
        this.f62794i = str17;
        this.f62795j = str18;
        this.f62796k = str19;
        this.f62797l = str20;
        this.f62798m = z12;
        this.n = z13;
        this.o = str21;
        this.p = str22;
        this.q = str23;
        this.r = map3;
        this.s = marketPlace2;
        this.t = z14;
        this.u = map4;
        this.v = str24;
        this.w = arrayList2;
        this.x = z15;
        this.y = z16;
    }
}
