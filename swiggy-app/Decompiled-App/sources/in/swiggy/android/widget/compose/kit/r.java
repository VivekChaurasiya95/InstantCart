package in.swiggy.android.widget.compose.kit;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f69950a = new i0();
    public static final r b = new r();

    public static String a(int i2, int i3, int i4, BusinessLine businessLine, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        if ((i4 & 8) != 0) {
            businessLine = BusinessLine.Food;
        }
        BusinessLine businessLine2 = businessLine;
        boolean z5 = (i4 & 16) != 0 ? false : z;
        boolean z6 = (i4 & 32) != 0 ? false : z2;
        boolean z7 = (i4 & 64) != 0 ? false : z3;
        boolean z8 = (i4 & 128) != 0 ? false : z4;
        str.getClass();
        businessLine2.getClass();
        return kotlin.text.x.x(str, "http", false) ? str : in.swiggy.android.commons.utils.imageutil.g.m(i2, i3, 32, businessLine2, str, z6, z5, z7, z8);
    }
}
