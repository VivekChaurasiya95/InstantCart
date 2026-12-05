package com.nimbusds.jose.shaded.json.reader;

import com.nimbusds.jose.shaded.json.e;
import com.nimbusds.jose.shaded.json.f;
import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f25060c = new a(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f25061d = new a(15);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f25062e = new a(16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f25063f = new a(17);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f25064g = new a(18);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f25065h = new a(19);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f25066i = new a(20);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f25067j = new a(21);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f25068k = new a(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f25069a;
    public LinkedList b;

    public static void c(String str, Object obj, StringBuilder sb, e eVar) {
        if (str == null) {
            sb.append("null");
        } else if (eVar.b.e(str)) {
            sb.append('\"');
            e eVar2 = f.f25041a;
            eVar.f25040d.i(sb, str);
            sb.append('\"');
        } else {
            sb.append((CharSequence) str);
        }
        eVar.getClass();
        sb.append(':');
        if (obj instanceof String) {
            eVar.a(sb, (String) obj);
        } else {
            f.a(obj, sb, eVar);
        }
    }

    public final void a(Class cls, a aVar) {
        LinkedList linkedList = this.b;
        b bVar = new b();
        bVar.f25059a = cls;
        bVar.b = aVar;
        linkedList.addLast(bVar);
    }

    public final void b(a aVar, Class... clsArr) {
        for (Class cls : clsArr) {
            this.f25069a.put(cls, aVar);
        }
    }
}
