package in.swiggy.android.commonsui.rv;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f32362a = new ConcurrentHashMap();

    public static int a(int i2, ItemThemeType itemThemeType, i iVar, BusinessLine businessLine) {
        itemThemeType.getClass();
        j jVar = new j(i2, itemThemeType, iVar, businessLine);
        int iHashCode = jVar.hashCode();
        f32362a.put(Integer.valueOf(iHashCode), jVar);
        return iHashCode;
    }

    public static j b(int i2) {
        return (j) f32362a.get(Integer.valueOf(i2));
    }
}
