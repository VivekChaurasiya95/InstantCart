package in.swiggy.android.commonsui.utils.dls;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f32598a;
    public final com.moengage.core.internal.utils.f b;

    public j(in.swiggy.android.commons.utils.contextservice.c cVar, com.moengage.core.internal.utils.f fVar) {
        cVar.getClass();
        this.f32598a = cVar;
        this.b = fVar;
    }

    public static a a(j jVar, BusinessLine businessLine, Integer num, Integer num2, boolean z, boolean z2, int i2) {
        Integer num3 = (i2 & 4) != 0 ? null : num;
        Integer num4 = (i2 & 8) != 0 ? null : num2;
        boolean z3 = (i2 & 16) == 0;
        boolean z4 = (i2 & 32) == 0;
        boolean z5 = (i2 & 64) == 0;
        boolean z6 = (i2 & 128) == 0;
        boolean z7 = (i2 & 256) != 0 ? false : z;
        boolean z8 = (i2 & 512) != 0 ? false : z2;
        jVar.getClass();
        businessLine.getClass();
        return new a(jVar.f32598a, jVar.b, false, num3, num4, z3, z4, z5, businessLine, z6, z7, z8);
    }

    public static a b(j jVar, boolean z, Integer num, Integer num2, boolean z2, boolean z3, int i2) {
        return new a(jVar.f32598a, jVar.b, (i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : num2, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? false : z3);
    }
}
