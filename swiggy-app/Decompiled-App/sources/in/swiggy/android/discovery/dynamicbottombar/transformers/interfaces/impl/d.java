package in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DashWebLinkResolver;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class d implements in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.apputils.bottombar.d f41834a;
    public final DashWebLinkResolver b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.apputils.bottombar.c f41835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f41836d;

    public d(in.swiggy.android.apputils.bottombar.d dVar, DashWebLinkResolver dashWebLinkResolver, in.swiggy.android.apputils.bottombar.c cVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar) {
        dVar.getClass();
        cVar.getClass();
        bVar.getClass();
        this.f41834a = dVar;
        this.b = dashWebLinkResolver;
        this.f41835c = cVar;
        this.f41836d = bVar;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a
    public final boolean a(String str) {
        str.getClass();
        try {
            return this.b.resolve(str);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a
    public final String b(String str) {
        in.swiggy.android.apputils.bottombar.c cVar;
        Object next;
        Object next2;
        str.getClass();
        if (a(str)) {
            List listB = this.f41834a.b();
            ArrayList arrayList = new ArrayList(b0.q(listB, 10));
            Iterator it = listB.iterator();
            while (true) {
                String str2 = "";
                if (!it.hasNext()) {
                    break;
                }
                String link = ((BottomBarInfo) it.next()).getCta().getLink();
                if (link != null) {
                    str2 = link;
                }
                arrayList.add(str2);
            }
            ArrayList<String> arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                cVar = this.f41835c;
                if (!zHasNext) {
                    break;
                }
                Object next3 = it2.next();
                String str3 = (String) next3;
                cVar.getClass();
                if (in.swiggy.android.apputils.bottombar.c.b(str3) || in.swiggy.android.apputils.bottombar.c.a(str3)) {
                    arrayList2.add(next3);
                }
            }
            cVar.getClass();
            if (in.swiggy.android.apputils.bottombar.c.b(str) && ((in.swiggy.android.discovery.datamanager.c) this.f41836d).w()) {
                Iterator it3 = arrayList2.iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (!in.swiggy.android.apputils.bottombar.c.b((String) next2));
                String str4 = (String) next2;
                String strD = in.swiggy.android.apputils.bottombar.c.d(str);
                if (strD != null && x.p(strD, "instamart", false) && str4 != null) {
                    return str4;
                }
            } else {
                for (String str5 : arrayList2) {
                    boolean z = in.swiggy.android.apputils.bottombar.c.b(str) && in.swiggy.android.apputils.bottombar.c.b(str5);
                    if (!in.swiggy.android.apputils.bottombar.c.a(str) || !in.swiggy.android.apputils.bottombar.c.a(str5)) {
                        if (z) {
                        }
                    }
                    return str5;
                }
                if (androidx.compose.ui.unit.a.C("swiggy://stores/listing/\\d+/*$", (String) StringsKt__StringsKt.split$default(str, new String[]{"?"}, false, 0, 6, null).get(0))) {
                    Integer intOrNull = StringsKt.toIntOrNull(x.t(StringsKt.Z((String) StringsKt__StringsKt.split$default(str, new String[]{"?"}, false, 0, 6, null).get(0), RemoteSettings.FORWARD_SLASH_STRING), "swiggy://stores/listing/", "", false));
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : arrayList) {
                        if (androidx.compose.ui.unit.a.C("swiggy://stores/listing/\\d+/*$", (String) StringsKt__StringsKt.split$default((String) obj, new String[]{"?"}, false, 0, 6, null).get(0))) {
                            arrayList3.add(obj);
                        }
                    }
                    Iterator it4 = arrayList3.iterator();
                    do {
                        if (!it4.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it4.next();
                    } while (!Intrinsics.e(StringsKt.toIntOrNull(x.t(StringsKt.Z((String) StringsKt__StringsKt.split$default((String) next, new String[]{"?"}, false, 0, 6, null).get(0), RemoteSettings.FORWARD_SLASH_STRING), "swiggy://stores/listing/", "", false)), intOrNull));
                    String str6 = (String) next;
                    if (str6 != null) {
                        return str6;
                    }
                }
            }
        }
        return null;
    }
}
