package in.swiggy.android.tejas.feature.listing.recentsearch.model;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String id;

    @NotNull
    private final List<b> items;
    private final int maxItemToDisplay;
    private final int minItemToDisplay;

    @NotNull
    private final String title;

    public a(int i2, int i3, String str, String str2, List list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.id = str;
        this.title = str2;
        this.maxItemToDisplay = i2;
        this.minItemToDisplay = i3;
        this.items = list;
    }

    public final String a() {
        return this.id;
    }

    public final List b() {
        return this.items;
    }

    public final int c() {
        return this.maxItemToDisplay;
    }

    public final int d() {
        return this.minItemToDisplay;
    }

    public final String e() {
        return this.title;
    }
}
