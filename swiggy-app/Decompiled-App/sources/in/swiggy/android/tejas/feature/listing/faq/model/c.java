package in.swiggy.android.tejas.feature.listing.faq.model;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final List<b> items;
    private final String title;

    public c(String str, ArrayList arrayList) {
        this.title = str;
        this.items = arrayList;
    }

    public final List a() {
        return this.items;
    }

    public final String b() {
        return this.title;
    }
}
