package in.swiggy.android.tejas.feature.listing.collection.model;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String postString;

    @NotNull
    private final String preString;

    @NotNull
    private final String title;

    public a(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.title = str;
        this.preString = str2;
        this.postString = str3;
    }

    public final String a() {
        return this.postString;
    }

    public final String b() {
        return this.preString;
    }

    public final String c() {
        return this.title;
    }
}
