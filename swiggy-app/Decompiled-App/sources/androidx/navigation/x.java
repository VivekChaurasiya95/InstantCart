package androidx.navigation;

import android.net.Uri;
import android.os.Bundle;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class x {
    public static final Regex q = new Regex("^[a-zA-Z]+[+\\w\\-.]*:");
    public static final Regex r = new Regex("\\{(.+?)\\}");
    public static final Regex s = new Regex("http[s]?://");
    public static final Regex t = new Regex(in.swiggy.android.tejas.utils.g.patternWildcard);
    public static final Regex u = new Regex("([^/]*?|)");
    public static final Regex v = new Regex("^[^?#]+\\?([^#]*).*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11096a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f11098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f11099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f11100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f11101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f11102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11103i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f11104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f11105k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f11106l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f11107m;
    public final String n;
    public final Lazy o;
    public final boolean p;

    public x(String str, String str2, String str3) {
        List listW0;
        this.f11096a = str;
        this.b = str2;
        this.f11097c = str3;
        ArrayList arrayList = new ArrayList();
        this.f11098d = arrayList;
        final int i2 = 0;
        this.f11100f = LazyKt.lazy(new Function0(this) { // from class: androidx.navigation.t
            public final /* synthetic */ x b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i3 = i2;
                x xVar = this.b;
                switch (i3) {
                    case 0:
                        String str4 = xVar.f11099e;
                        if (str4 != null) {
                            return new Regex(str4, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = xVar.f11096a;
                        return Boolean.valueOf(str5 != null && x.v.f(str5));
                    case 2:
                        String str6 = xVar.f11096a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) xVar.f11101g.getF87262a()).booleanValue()) {
                            str6.getClass();
                            Uri uri = Uri.parse(str6);
                            uri.getClass();
                            for (String str7 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    kotlinx.io.a.q(androidx.camera.camera2.internal.l.q("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    xVar.f11103i = true;
                                    str8 = str7;
                                }
                                w wVar = new w();
                                int i4 = 0;
                                for (kotlin.text.n nVarB = x.r.b(str8); nVarB != null; nVarB = nVarB.next()) {
                                    MatchGroup matchGroupA = nVarB.f87565c.a(1);
                                    matchGroupA.getClass();
                                    String str9 = matchGroupA.f87539a;
                                    str9.getClass();
                                    wVar.b.add(str9);
                                    if (nVarB.b().f87487a > i4) {
                                        String strSubstring = str8.substring(i4, nVarB.b().f87487a);
                                        Regex.b.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i4 = nVarB.b().b + 1;
                                }
                                if (i4 < str8.length()) {
                                    kotlin.text.o oVar = Regex.b;
                                    String strSubstring2 = str8.substring(i4);
                                    oVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                wVar.f11095a = x.o(sb.toString());
                                linkedHashMap.put(str7, wVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str10 = xVar.f11096a;
                        if (str10 == null) {
                            return null;
                        }
                        Uri uri2 = Uri.parse(str10);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str10);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        x.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) xVar.f11104j.getF87262a();
                        return (pair == null || (list = (List) pair.f87263a) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) xVar.f11104j.getF87262a();
                        if (pair2 != null) {
                            return (String) pair2.b;
                        }
                        return null;
                    case 6:
                        String str11 = (String) xVar.f11106l.getF87262a();
                        if (str11 != null) {
                            return new Regex(str11, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str12 = xVar.n;
                        if (str12 != null) {
                            return new Regex(str12);
                        }
                        return null;
                }
            }
        });
        final int i3 = 1;
        this.f11101g = LazyKt.lazy(new Function0(this) { // from class: androidx.navigation.t
            public final /* synthetic */ x b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i4 = i3;
                x xVar = this.b;
                switch (i4) {
                    case 0:
                        String str4 = xVar.f11099e;
                        if (str4 != null) {
                            return new Regex(str4, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = xVar.f11096a;
                        return Boolean.valueOf(str5 != null && x.v.f(str5));
                    case 2:
                        String str6 = xVar.f11096a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) xVar.f11101g.getF87262a()).booleanValue()) {
                            str6.getClass();
                            Uri uri = Uri.parse(str6);
                            uri.getClass();
                            for (String str7 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    kotlinx.io.a.q(androidx.camera.camera2.internal.l.q("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    xVar.f11103i = true;
                                    str8 = str7;
                                }
                                w wVar = new w();
                                int i5 = 0;
                                for (kotlin.text.n nVarB = x.r.b(str8); nVarB != null; nVarB = nVarB.next()) {
                                    MatchGroup matchGroupA = nVarB.f87565c.a(1);
                                    matchGroupA.getClass();
                                    String str9 = matchGroupA.f87539a;
                                    str9.getClass();
                                    wVar.b.add(str9);
                                    if (nVarB.b().f87487a > i5) {
                                        String strSubstring = str8.substring(i5, nVarB.b().f87487a);
                                        Regex.b.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i5 = nVarB.b().b + 1;
                                }
                                if (i5 < str8.length()) {
                                    kotlin.text.o oVar = Regex.b;
                                    String strSubstring2 = str8.substring(i5);
                                    oVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                wVar.f11095a = x.o(sb.toString());
                                linkedHashMap.put(str7, wVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str10 = xVar.f11096a;
                        if (str10 == null) {
                            return null;
                        }
                        Uri uri2 = Uri.parse(str10);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str10);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        x.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) xVar.f11104j.getF87262a();
                        return (pair == null || (list = (List) pair.f87263a) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) xVar.f11104j.getF87262a();
                        if (pair2 != null) {
                            return (String) pair2.b;
                        }
                        return null;
                    case 6:
                        String str11 = (String) xVar.f11106l.getF87262a();
                        if (str11 != null) {
                            return new Regex(str11, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str12 = xVar.n;
                        if (str12 != null) {
                            return new Regex(str12);
                        }
                        return null;
                }
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i4 = 2;
        this.f11102h = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.navigation.t
            public final /* synthetic */ x b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i5 = i4;
                x xVar = this.b;
                switch (i5) {
                    case 0:
                        String str4 = xVar.f11099e;
                        if (str4 != null) {
                            return new Regex(str4, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = xVar.f11096a;
                        return Boolean.valueOf(str5 != null && x.v.f(str5));
                    case 2:
                        String str6 = xVar.f11096a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) xVar.f11101g.getF87262a()).booleanValue()) {
                            str6.getClass();
                            Uri uri = Uri.parse(str6);
                            uri.getClass();
                            for (String str7 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    kotlinx.io.a.q(androidx.camera.camera2.internal.l.q("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    xVar.f11103i = true;
                                    str8 = str7;
                                }
                                w wVar = new w();
                                int i6 = 0;
                                for (kotlin.text.n nVarB = x.r.b(str8); nVarB != null; nVarB = nVarB.next()) {
                                    MatchGroup matchGroupA = nVarB.f87565c.a(1);
                                    matchGroupA.getClass();
                                    String str9 = matchGroupA.f87539a;
                                    str9.getClass();
                                    wVar.b.add(str9);
                                    if (nVarB.b().f87487a > i6) {
                                        String strSubstring = str8.substring(i6, nVarB.b().f87487a);
                                        Regex.b.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i6 = nVarB.b().b + 1;
                                }
                                if (i6 < str8.length()) {
                                    kotlin.text.o oVar = Regex.b;
                                    String strSubstring2 = str8.substring(i6);
                                    oVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                wVar.f11095a = x.o(sb.toString());
                                linkedHashMap.put(str7, wVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str10 = xVar.f11096a;
                        if (str10 == null) {
                            return null;
                        }
                        Uri uri2 = Uri.parse(str10);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str10);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        x.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) xVar.f11104j.getF87262a();
                        return (pair == null || (list = (List) pair.f87263a) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) xVar.f11104j.getF87262a();
                        if (pair2 != null) {
                            return (String) pair2.b;
                        }
                        return null;
                    case 6:
                        String str11 = (String) xVar.f11106l.getF87262a();
                        if (str11 != null) {
                            return new Regex(str11, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str12 = xVar.n;
                        if (str12 != null) {
                            return new Regex(str12);
                        }
                        return null;
                }
            }
        });
        final int i5 = 3;
        this.f11104j = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.navigation.t
            public final /* synthetic */ x b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i6 = i5;
                x xVar = this.b;
                switch (i6) {
                    case 0:
                        String str4 = xVar.f11099e;
                        if (str4 != null) {
                            return new Regex(str4, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = xVar.f11096a;
                        return Boolean.valueOf(str5 != null && x.v.f(str5));
                    case 2:
                        String str6 = xVar.f11096a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) xVar.f11101g.getF87262a()).booleanValue()) {
                            str6.getClass();
                            Uri uri = Uri.parse(str6);
                            uri.getClass();
                            for (String str7 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    kotlinx.io.a.q(androidx.camera.camera2.internal.l.q("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    xVar.f11103i = true;
                                    str8 = str7;
                                }
                                w wVar = new w();
                                int i7 = 0;
                                for (kotlin.text.n nVarB = x.r.b(str8); nVarB != null; nVarB = nVarB.next()) {
                                    MatchGroup matchGroupA = nVarB.f87565c.a(1);
                                    matchGroupA.getClass();
                                    String str9 = matchGroupA.f87539a;
                                    str9.getClass();
                                    wVar.b.add(str9);
                                    if (nVarB.b().f87487a > i7) {
                                        String strSubstring = str8.substring(i7, nVarB.b().f87487a);
                                        Regex.b.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i7 = nVarB.b().b + 1;
                                }
                                if (i7 < str8.length()) {
                                    kotlin.text.o oVar = Regex.b;
                                    String strSubstring2 = str8.substring(i7);
                                    oVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                wVar.f11095a = x.o(sb.toString());
                                linkedHashMap.put(str7, wVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str10 = xVar.f11096a;
                        if (str10 == null) {
                            return null;
                        }
                        Uri uri2 = Uri.parse(str10);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str10);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        x.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) xVar.f11104j.getF87262a();
                        return (pair == null || (list = (List) pair.f87263a) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) xVar.f11104j.getF87262a();
                        if (pair2 != null) {
                            return (String) pair2.b;
                        }
                        return null;
                    case 6:
                        String str11 = (String) xVar.f11106l.getF87262a();
                        if (str11 != null) {
                            return new Regex(str11, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str12 = xVar.n;
                        if (str12 != null) {
                            return new Regex(str12);
                        }
                        return null;
                }
            }
        });
        final int i6 = 4;
        this.f11105k = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.navigation.t
            public final /* synthetic */ x b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i7 = i6;
                x xVar = this.b;
                switch (i7) {
                    case 0:
                        String str4 = xVar.f11099e;
                        if (str4 != null) {
                            return new Regex(str4, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = xVar.f11096a;
                        return Boolean.valueOf(str5 != null && x.v.f(str5));
                    case 2:
                        String str6 = xVar.f11096a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) xVar.f11101g.getF87262a()).booleanValue()) {
                            str6.getClass();
                            Uri uri = Uri.parse(str6);
                            uri.getClass();
                            for (String str7 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    kotlinx.io.a.q(androidx.camera.camera2.internal.l.q("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    xVar.f11103i = true;
                                    str8 = str7;
                                }
                                w wVar = new w();
                                int i8 = 0;
                                for (kotlin.text.n nVarB = x.r.b(str8); nVarB != null; nVarB = nVarB.next()) {
                                    MatchGroup matchGroupA = nVarB.f87565c.a(1);
                                    matchGroupA.getClass();
                                    String str9 = matchGroupA.f87539a;
                                    str9.getClass();
                                    wVar.b.add(str9);
                                    if (nVarB.b().f87487a > i8) {
                                        String strSubstring = str8.substring(i8, nVarB.b().f87487a);
                                        Regex.b.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i8 = nVarB.b().b + 1;
                                }
                                if (i8 < str8.length()) {
                                    kotlin.text.o oVar = Regex.b;
                                    String strSubstring2 = str8.substring(i8);
                                    oVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                wVar.f11095a = x.o(sb.toString());
                                linkedHashMap.put(str7, wVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str10 = xVar.f11096a;
                        if (str10 == null) {
                            return null;
                        }
                        Uri uri2 = Uri.parse(str10);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str10);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        x.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) xVar.f11104j.getF87262a();
                        return (pair == null || (list = (List) pair.f87263a) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) xVar.f11104j.getF87262a();
                        if (pair2 != null) {
                            return (String) pair2.b;
                        }
                        return null;
                    case 6:
                        String str11 = (String) xVar.f11106l.getF87262a();
                        if (str11 != null) {
                            return new Regex(str11, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str12 = xVar.n;
                        if (str12 != null) {
                            return new Regex(str12);
                        }
                        return null;
                }
            }
        });
        final int i7 = 5;
        this.f11106l = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.navigation.t
            public final /* synthetic */ x b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i8 = i7;
                x xVar = this.b;
                switch (i8) {
                    case 0:
                        String str4 = xVar.f11099e;
                        if (str4 != null) {
                            return new Regex(str4, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = xVar.f11096a;
                        return Boolean.valueOf(str5 != null && x.v.f(str5));
                    case 2:
                        String str6 = xVar.f11096a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) xVar.f11101g.getF87262a()).booleanValue()) {
                            str6.getClass();
                            Uri uri = Uri.parse(str6);
                            uri.getClass();
                            for (String str7 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    kotlinx.io.a.q(androidx.camera.camera2.internal.l.q("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    xVar.f11103i = true;
                                    str8 = str7;
                                }
                                w wVar = new w();
                                int i9 = 0;
                                for (kotlin.text.n nVarB = x.r.b(str8); nVarB != null; nVarB = nVarB.next()) {
                                    MatchGroup matchGroupA = nVarB.f87565c.a(1);
                                    matchGroupA.getClass();
                                    String str9 = matchGroupA.f87539a;
                                    str9.getClass();
                                    wVar.b.add(str9);
                                    if (nVarB.b().f87487a > i9) {
                                        String strSubstring = str8.substring(i9, nVarB.b().f87487a);
                                        Regex.b.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i9 = nVarB.b().b + 1;
                                }
                                if (i9 < str8.length()) {
                                    kotlin.text.o oVar = Regex.b;
                                    String strSubstring2 = str8.substring(i9);
                                    oVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                wVar.f11095a = x.o(sb.toString());
                                linkedHashMap.put(str7, wVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str10 = xVar.f11096a;
                        if (str10 == null) {
                            return null;
                        }
                        Uri uri2 = Uri.parse(str10);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str10);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        x.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) xVar.f11104j.getF87262a();
                        return (pair == null || (list = (List) pair.f87263a) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) xVar.f11104j.getF87262a();
                        if (pair2 != null) {
                            return (String) pair2.b;
                        }
                        return null;
                    case 6:
                        String str11 = (String) xVar.f11106l.getF87262a();
                        if (str11 != null) {
                            return new Regex(str11, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str12 = xVar.n;
                        if (str12 != null) {
                            return new Regex(str12);
                        }
                        return null;
                }
            }
        });
        final int i8 = 6;
        this.f11107m = LazyKt.lazy(new Function0(this) { // from class: androidx.navigation.t
            public final /* synthetic */ x b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i9 = i8;
                x xVar = this.b;
                switch (i9) {
                    case 0:
                        String str4 = xVar.f11099e;
                        if (str4 != null) {
                            return new Regex(str4, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = xVar.f11096a;
                        return Boolean.valueOf(str5 != null && x.v.f(str5));
                    case 2:
                        String str6 = xVar.f11096a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) xVar.f11101g.getF87262a()).booleanValue()) {
                            str6.getClass();
                            Uri uri = Uri.parse(str6);
                            uri.getClass();
                            for (String str7 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    kotlinx.io.a.q(androidx.camera.camera2.internal.l.q("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    xVar.f11103i = true;
                                    str8 = str7;
                                }
                                w wVar = new w();
                                int i10 = 0;
                                for (kotlin.text.n nVarB = x.r.b(str8); nVarB != null; nVarB = nVarB.next()) {
                                    MatchGroup matchGroupA = nVarB.f87565c.a(1);
                                    matchGroupA.getClass();
                                    String str9 = matchGroupA.f87539a;
                                    str9.getClass();
                                    wVar.b.add(str9);
                                    if (nVarB.b().f87487a > i10) {
                                        String strSubstring = str8.substring(i10, nVarB.b().f87487a);
                                        Regex.b.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i10 = nVarB.b().b + 1;
                                }
                                if (i10 < str8.length()) {
                                    kotlin.text.o oVar = Regex.b;
                                    String strSubstring2 = str8.substring(i10);
                                    oVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                wVar.f11095a = x.o(sb.toString());
                                linkedHashMap.put(str7, wVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str10 = xVar.f11096a;
                        if (str10 == null) {
                            return null;
                        }
                        Uri uri2 = Uri.parse(str10);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str10);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        x.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) xVar.f11104j.getF87262a();
                        return (pair == null || (list = (List) pair.f87263a) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) xVar.f11104j.getF87262a();
                        if (pair2 != null) {
                            return (String) pair2.b;
                        }
                        return null;
                    case 6:
                        String str11 = (String) xVar.f11106l.getF87262a();
                        if (str11 != null) {
                            return new Regex(str11, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str12 = xVar.n;
                        if (str12 != null) {
                            return new Regex(str12);
                        }
                        return null;
                }
            }
        });
        final int i9 = 7;
        this.o = LazyKt.lazy(new Function0(this) { // from class: androidx.navigation.t
            public final /* synthetic */ x b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list;
                int i10 = i9;
                x xVar = this.b;
                switch (i10) {
                    case 0:
                        String str4 = xVar.f11099e;
                        if (str4 != null) {
                            return new Regex(str4, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    case 1:
                        String str5 = xVar.f11096a;
                        return Boolean.valueOf(str5 != null && x.v.f(str5));
                    case 2:
                        String str6 = xVar.f11096a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) xVar.f11101g.getF87262a()).booleanValue()) {
                            str6.getClass();
                            Uri uri = Uri.parse(str6);
                            uri.getClass();
                            for (String str7 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str7);
                                if (queryParameters.size() > 1) {
                                    kotlinx.io.a.q(androidx.camera.camera2.internal.l.q("Query parameter ", str7, " must only be present once in ", str6, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str8 = (String) CollectionsKt.firstOrNull(queryParameters);
                                if (str8 == null) {
                                    xVar.f11103i = true;
                                    str8 = str7;
                                }
                                w wVar = new w();
                                int i11 = 0;
                                for (kotlin.text.n nVarB = x.r.b(str8); nVarB != null; nVarB = nVarB.next()) {
                                    MatchGroup matchGroupA = nVarB.f87565c.a(1);
                                    matchGroupA.getClass();
                                    String str9 = matchGroupA.f87539a;
                                    str9.getClass();
                                    wVar.b.add(str9);
                                    if (nVarB.b().f87487a > i11) {
                                        String strSubstring = str8.substring(i11, nVarB.b().f87487a);
                                        Regex.b.getClass();
                                        String strQuote = Pattern.quote(strSubstring);
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i11 = nVarB.b().b + 1;
                                }
                                if (i11 < str8.length()) {
                                    kotlin.text.o oVar = Regex.b;
                                    String strSubstring2 = str8.substring(i11);
                                    oVar.getClass();
                                    String strQuote2 = Pattern.quote(strSubstring2);
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                wVar.f11095a = x.o(sb.toString());
                                linkedHashMap.put(str7, wVar);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str10 = xVar.f11096a;
                        if (str10 == null) {
                            return null;
                        }
                        Uri uri2 = Uri.parse(str10);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str10);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        x.a(fragment, sb2, arrayList2);
                        return new Pair(arrayList2, sb2.toString());
                    case 4:
                        Pair pair = (Pair) xVar.f11104j.getF87262a();
                        return (pair == null || (list = (List) pair.f87263a) == null) ? new ArrayList() : list;
                    case 5:
                        Pair pair2 = (Pair) xVar.f11104j.getF87262a();
                        if (pair2 != null) {
                            return (String) pair2.b;
                        }
                        return null;
                    case 6:
                        String str11 = (String) xVar.f11106l.getF87262a();
                        if (str11 != null) {
                            return new Regex(str11, RegexOption.IGNORE_CASE);
                        }
                        return null;
                    default:
                        String str12 = xVar.n;
                        if (str12 != null) {
                            return new Regex(str12);
                        }
                        return null;
                }
            }
        });
        if (str != null) {
            StringBuilder sb = new StringBuilder("^");
            if (!q.a(str)) {
                String strPattern = s.f87540a.pattern();
                strPattern.getClass();
                sb.append(strPattern);
            }
            kotlin.text.n nVarB = new Regex("(\\?|#|$)").b(str);
            if (nVarB != null) {
                a(str.substring(0, nVarB.b().f87487a), sb, arrayList);
                this.p = (t.a(sb) || u.a(sb)) ? false : true;
                sb.append("($|(\\?(.)*)|(#(.)*))");
            }
            this.f11099e = o(sb.toString());
        }
        if (str3 == null) {
            return;
        }
        if (!androidx.compose.ui.unit.a.C("^[\\s\\S]+/[\\s\\S]+$", str3)) {
            kotlinx.io.a.q(defpackage.w.D("The given mimeType ", str3, " does not match to required \"type/subtype\" format"));
            throw null;
        }
        List listI = new Regex(RemoteSettings.FORWARD_SLASH_STRING).i(str3);
        if (listI.isEmpty()) {
            listW0 = EmptyList.f87280a;
        } else {
            ListIterator listIterator = listI.listIterator(listI.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listW0 = CollectionsKt.w0(listI, listIterator.nextIndex() + 1);
                }
            }
            listW0 = EmptyList.f87280a;
        }
        this.n = kotlin.text.x.t(androidx.camera.camera2.internal.l.q("^(", (String) listW0.get(0), "|[*]+)/(", (String) listW0.get(1), "|[*]+)$"), "*|[*]", "[\\s\\S]", false);
    }

    public static void a(String str, StringBuilder sb, ArrayList arrayList) {
        int i2 = 0;
        for (kotlin.text.n nVarB = r.b(str); nVarB != null; nVarB = nVarB.next()) {
            MatchGroup matchGroupA = nVarB.f87565c.a(1);
            matchGroupA.getClass();
            arrayList.add(matchGroupA.f87539a);
            if (nVarB.b().f87487a > i2) {
                kotlin.text.o oVar = Regex.b;
                String strSubstring = str.substring(i2, nVarB.b().f87487a);
                oVar.getClass();
                String strQuote = Pattern.quote(strSubstring);
                strQuote.getClass();
                sb.append(strQuote);
            }
            String strPattern = u.f87540a.pattern();
            strPattern.getClass();
            sb.append(strPattern);
            i2 = nVarB.b().b + 1;
        }
        if (i2 < str.length()) {
            kotlin.text.o oVar2 = Regex.b;
            String strSubstring2 = str.substring(i2);
            oVar2.getClass();
            String strQuote2 = Pattern.quote(strSubstring2);
            strQuote2.getClass();
            sb.append(strQuote2);
        }
    }

    public static void n(Bundle bundle, String str, String str2, j jVar) {
        if (jVar == null) {
            str.getClass();
            bundle.putString(str, str2);
        } else {
            o0 o0Var = jVar.f11046a;
            str.getClass();
            o0Var.e(bundle, str, o0Var.d(str2));
        }
    }

    public static String o(String str) {
        if (StringsKt.K(str, "\\Q", false) && StringsKt.K(str, "\\E", false)) {
            return kotlin.text.x.t(str, in.swiggy.android.tejas.utils.g.patternWildcard, "\\E.*\\Q", false);
        }
        return StringsKt.K(str, "\\.\\*", false) ? kotlin.text.x.t(str, "\\.\\*", in.swiggy.android.tejas.utils.g.patternWildcard, false) : str;
    }

    public final int b(Uri uri) {
        String str;
        if (uri == null || (str = this.f11096a) == null) {
            return 0;
        }
        List<String> pathSegments = uri.getPathSegments();
        Uri uri2 = Uri.parse(str);
        uri2.getClass();
        return CollectionsKt.Y(pathSegments, uri2.getPathSegments()).size();
    }

    public final String c() {
        return this.b;
    }

    public final ArrayList d() {
        Collection collectionValues = ((Map) this.f11102h.getF87262a()).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            kotlin.collections.f0.u(((w) it.next()).b, arrayList);
        }
        return CollectionsKt.j0((List) this.f11105k.getF87262a(), CollectionsKt.j0(arrayList, this.f11098d));
    }

    public final Bundle e(Uri uri, LinkedHashMap linkedHashMap) {
        kotlin.text.n nVarE;
        kotlin.text.n nVarE2;
        String strDecode;
        String str;
        uri.getClass();
        linkedHashMap.getClass();
        Regex regex = (Regex) this.f11100f.getF87262a();
        if (regex != null && (nVarE = regex.e(uri.toString())) != null) {
            kotlin.collections.p0.c();
            Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
            if (g(nVarE, bundleG, linkedHashMap) && (!((Boolean) this.f11101g.getF87262a()).booleanValue() || h(uri, bundleG, linkedHashMap))) {
                String fragment = uri.getFragment();
                Regex regex2 = (Regex) this.f11107m.getF87262a();
                if (regex2 != null && (nVarE2 = regex2.e(String.valueOf(fragment))) != null) {
                    List list = (List) this.f11105k.getF87262a();
                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                    int i2 = 0;
                    for (Object obj : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        String str2 = (String) obj;
                        MatchGroup matchGroupA = nVarE2.f87565c.a(i3);
                        if (matchGroupA == null || (str = matchGroupA.f87539a) == null) {
                            strDecode = null;
                        } else {
                            strDecode = Uri.decode(str);
                            strDecode.getClass();
                        }
                        if (strDecode == null) {
                            strDecode = "";
                        }
                        try {
                            n(bundleG, str2, strDecode, (j) linkedHashMap.get(str2));
                            arrayList.add(Unit.f87273a);
                            i2 = i3;
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                }
                if (in.swiggy.android.menu.header.s.C(linkedHashMap, new u(0, bundleG)).isEmpty()) {
                    return bundleG;
                }
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof x)) {
            x xVar = (x) obj;
            if (Intrinsics.e(this.f11096a, xVar.f11096a) && Intrinsics.e(this.b, xVar.b) && Intrinsics.e(this.f11097c, xVar.f11097c)) {
                return true;
            }
        }
        return false;
    }

    public final Bundle f(Uri uri, LinkedHashMap linkedHashMap) {
        Regex regex;
        kotlin.text.n nVarE;
        linkedHashMap.getClass();
        kotlin.collections.p0.c();
        Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
        if (uri != null && (regex = (Regex) this.f11100f.getF87262a()) != null && (nVarE = regex.e(uri.toString())) != null) {
            g(nVarE, bundleG, linkedHashMap);
            if (((Boolean) this.f11101g.getF87262a()).booleanValue()) {
                h(uri, bundleG, linkedHashMap);
            }
        }
        return bundleG;
    }

    public final boolean g(kotlin.text.n nVar, Bundle bundle, Map map) {
        String str;
        ArrayList arrayList = this.f11098d;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            String strDecode = null;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            String str2 = (String) obj;
            MatchGroup matchGroupA = nVar.f87565c.a(i3);
            if (matchGroupA != null && (str = matchGroupA.f87539a) != null) {
                strDecode = Uri.decode(str);
                strDecode.getClass();
            }
            if (strDecode == null) {
                strDecode = "";
            }
            try {
                n(bundle, str2, strDecode, (j) map.get(str2));
                arrayList2.add(Unit.f87273a);
                i2 = i3;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [int] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.util.Map] */
    public final boolean h(Uri uri, Bundle bundle, Map map) {
        Object objValueOf;
        boolean z;
        Object obj;
        String query;
        for (Map.Entry entry : ((Map) this.f11102h.getF87262a()).entrySet()) {
            String str = (String) entry.getKey();
            w wVar = (w) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.f11103i && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = kotlin.collections.z.c(query);
            }
            kotlin.collections.p0.c();
            boolean z2 = false;
            Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
            Iterator it = wVar.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    String str2 = (String) it.next();
                    j jVar = (j) map.get(str2);
                    o0 o0Var = jVar != null ? jVar.f11046a : null;
                    if ((o0Var instanceof c) && !jVar.f11047c) {
                        c cVar = (c) o0Var;
                        switch (cVar.r) {
                            case 0:
                                obj = new boolean[0];
                                break;
                            case 1:
                                obj = EmptyList.f87280a;
                                break;
                            case 2:
                                obj = new float[0];
                                break;
                            case 3:
                                obj = EmptyList.f87280a;
                                break;
                            case 4:
                                obj = new int[0];
                                break;
                            case 5:
                                obj = EmptyList.f87280a;
                                break;
                            case 6:
                                obj = new long[0];
                                break;
                            case 7:
                                obj = EmptyList.f87280a;
                                break;
                            case 8:
                                obj = new String[0];
                                break;
                            default:
                                obj = EmptyList.f87280a;
                                break;
                        }
                        cVar.e(bundleG, str2, obj);
                    }
                } else {
                    for (String str3 : queryParameters) {
                        String str4 = wVar.f11095a;
                        kotlin.text.n nVarE = str4 != null ? new Regex(str4).e(str3) : null;
                        if (nVarE == null) {
                            return z2;
                        }
                        ArrayList arrayList = wVar.b;
                        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
                        ?? r13 = z2;
                        for (Object obj2 : arrayList) {
                            int i2 = r13 + 1;
                            if (r13 < 0) {
                                kotlin.collections.a0.p();
                                throw null;
                            }
                            String str5 = (String) obj2;
                            MatchGroup matchGroupA = nVarE.f87565c.a(i2);
                            String str6 = matchGroupA != null ? matchGroupA.f87539a : null;
                            if (str6 == null) {
                                str6 = "";
                            }
                            j jVar2 = (j) map.get(str5);
                            try {
                                if (com.google.android.play.core.appupdate.b.N(bundleG, str5)) {
                                    if (bundleG.containsKey(str5)) {
                                        if (jVar2 != null) {
                                            o0 o0Var2 = jVar2.f11046a;
                                            Object objA = o0Var2.a(bundleG, str5);
                                            if (!bundleG.containsKey(str5)) {
                                                throw new IllegalArgumentException("There is no previous value in this savedState.");
                                            }
                                            o0Var2.e(bundleG, str5, o0Var2.c(objA, str6));
                                        }
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    objValueOf = Boolean.valueOf(z);
                                } else {
                                    n(bundleG, str5, str6, jVar2);
                                    objValueOf = Unit.f87273a;
                                }
                            } catch (IllegalArgumentException unused) {
                                objValueOf = Unit.f87273a;
                            }
                            arrayList2.add(objValueOf);
                            r13 = i2;
                            z2 = false;
                        }
                    }
                    bundle.putAll(bundleG);
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f11096a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f11097c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String i() {
        return this.f11097c;
    }

    public final int j(String str) {
        List listW0;
        List listW1;
        str.getClass();
        String str2 = this.f11097c;
        if (str2 == null) {
            return -1;
        }
        Regex regex = (Regex) this.o.getF87262a();
        regex.getClass();
        if (!regex.f(str)) {
            return -1;
        }
        List listI = new Regex(RemoteSettings.FORWARD_SLASH_STRING).i(str2);
        if (!listI.isEmpty()) {
            ListIterator listIterator = listI.listIterator(listI.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listW0 = EmptyList.f87280a;
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    listW0 = CollectionsKt.w0(listI, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listW0 = EmptyList.f87280a;
            break;
        }
        String str3 = (String) listW0.get(0);
        String str4 = (String) listW0.get(1);
        List listI2 = new Regex(RemoteSettings.FORWARD_SLASH_STRING).i(str);
        if (!listI2.isEmpty()) {
            ListIterator listIterator2 = listI2.listIterator(listI2.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    listW1 = EmptyList.f87280a;
                    break;
                }
                if (((String) listIterator2.previous()).length() != 0) {
                    listW1 = CollectionsKt.w0(listI2, listIterator2.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listW1 = EmptyList.f87280a;
            break;
        }
        String str5 = (String) listW1.get(0);
        String str6 = (String) listW1.get(1);
        int i2 = Intrinsics.e(str3, str5) ? 2 : 0;
        return Intrinsics.e(str4, str6) ? i2 + 1 : i2;
    }

    public final String k() {
        return this.f11096a;
    }

    public final boolean l() {
        return this.p;
    }

    public final boolean m(com.facebook.applinks.c cVar) {
        boolean zF;
        boolean zEquals;
        boolean zF2;
        Uri uri = (Uri) cVar.b;
        Lazy lazy = this.f11100f;
        if (((Regex) lazy.getF87262a()) == null) {
            zF = true;
        } else if (uri == null) {
            zF = false;
        } else {
            Regex regex = (Regex) lazy.getF87262a();
            regex.getClass();
            zF = regex.f(uri.toString());
        }
        if (zF) {
            String str = (String) cVar.f16241c;
            String str2 = this.b;
            if (str2 == null) {
                zEquals = true;
            } else {
                zEquals = str == null ? false : str2.equals(str);
            }
            if (zEquals) {
                String str3 = (String) cVar.f16242d;
                if (this.f11097c == null) {
                    zF2 = true;
                } else if (str3 == null) {
                    zF2 = false;
                } else {
                    Regex regex2 = (Regex) this.o.getF87262a();
                    regex2.getClass();
                    zF2 = regex2.f(str3);
                }
                if (zF2) {
                    return true;
                }
            }
        }
        return false;
    }
}
