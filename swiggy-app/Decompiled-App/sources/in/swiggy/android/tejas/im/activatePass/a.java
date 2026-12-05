package in.swiggy.android.tejas.im.activatePass;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a INSTANCE = new a();

    private a() {
    }

    public static b a(String str, List list, double d2, double d3) {
        str.getClass();
        list.getClass();
        return new b(str, list, new in.swiggy.android.tejas.im.userPrefrence.d(new in.swiggy.android.tejas.im.userPrefrence.c(d2, d3)));
    }
}
