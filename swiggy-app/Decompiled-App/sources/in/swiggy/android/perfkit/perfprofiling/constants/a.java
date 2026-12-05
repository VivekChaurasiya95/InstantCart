package in.swiggy.android.perfkit.perfprofiling.constants;

import java.util.List;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f61970a = new a();

    public static String a(int i2) {
        if (i2 == 0) {
            return "LAUNCH";
        }
        if (i2 == 1) {
            return "FRAME";
        }
        if (i2 == 2) {
            return "MEMORY";
        }
        if (i2 == 3) {
            return "STORAGE";
        }
        if (i2 != 4) {
            return i2 != 5 ? String.valueOf(i2) : "BATTERY";
        }
        return "NETWORK";
    }

    public static List b() {
        return a0.j(0, 1, 2, 3, 4, 5);
    }
}
