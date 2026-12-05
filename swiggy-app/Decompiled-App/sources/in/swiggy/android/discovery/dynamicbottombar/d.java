package in.swiggy.android.discovery.dynamicbottombar;

import com.google.common.collect.ImmutableSet;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.a0;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.play.core.integrity.d f41808a;
    public final in.swiggy.android.apputils.bottombar.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f41809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f41810d;

    public d(com.google.android.play.core.integrity.d dVar, in.swiggy.android.apputils.bottombar.d dVar2, ImmutableSet immutableSet) {
        dVar2.getClass();
        immutableSet.getClass();
        this.f41808a = dVar;
        this.b = dVar2;
        this.f41809c = immutableSet;
        this.f41810d = new LinkedHashMap();
    }

    public final int a(String str) {
        Integer num;
        str.getClass();
        if (str.length() == 0) {
            return -1;
        }
        List listB = this.b.b();
        ArrayList arrayList = new ArrayList(b0.q(listB, 10));
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            String link = ((BottomBarInfo) it.next()).getCta().getLink();
            if (link == null) {
                link = "";
            }
            arrayList.add(link);
        }
        LinkedHashMap linkedHashMap = this.f41810d;
        linkedHashMap.clear();
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        while (true) {
            boolean zHasNext = it2.hasNext();
            com.google.android.play.core.integrity.d dVar = this.f41808a;
            if (!zHasNext) {
                String strH = dVar.h(str);
                if (strH == null || (num = (Integer) linkedHashMap.get(strH)) == null) {
                    return -1;
                }
                return num.intValue();
            }
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            String strH2 = dVar.h((String) next);
            if (strH2 != null) {
                linkedHashMap.put(strH2, Integer.valueOf(i2));
            }
            i2 = i3;
        }
    }
}
