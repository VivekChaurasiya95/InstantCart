package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.camera.core.w;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f981a;
    public static final HashMap b;

    static {
        w wVar;
        HashMap map = new HashMap();
        f981a = map;
        HashMap map2 = new HashMap();
        b = map2;
        w wVar2 = w.f1945d;
        map.put(1L, wVar2);
        map2.put(wVar2, Collections.singletonList(1L));
        map.put(2L, w.f1946e);
        map2.put((w) map.get(2L), Collections.singletonList(2L));
        w wVar3 = w.f1947f;
        map.put(4L, wVar3);
        map2.put(wVar3, Collections.singletonList(4L));
        w wVar4 = w.f1948g;
        map.put(8L, wVar4);
        map2.put(wVar4, Collections.singletonList(8L));
        List listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it = listAsList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            wVar = w.f1949h;
            if (!zHasNext) {
                break;
            }
            f981a.put((Long) it.next(), wVar);
        }
        b.put(wVar, listAsList);
        List listAsList2 = Arrays.asList(Long.valueOf(FileUtils.ONE_KB), 2048L, 256L, 512L);
        Iterator it2 = listAsList2.iterator();
        while (true) {
            boolean zHasNext2 = it2.hasNext();
            w wVar5 = w.f1950i;
            if (!zHasNext2) {
                b.put(wVar5, listAsList2);
                return;
            } else {
                f981a.put((Long) it2.next(), wVar5);
            }
        }
    }

    public static Long a(w wVar, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = (List) b.get(wVar);
        if (list == null) {
            return null;
        }
        Set<Long> supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l2 : list) {
            if (supportedProfiles.contains(l2)) {
                return l2;
            }
        }
        return null;
    }
}
