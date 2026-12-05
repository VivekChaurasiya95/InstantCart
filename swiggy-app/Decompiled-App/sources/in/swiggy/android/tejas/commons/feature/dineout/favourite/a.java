package in.swiggy.android.tejas.commons.feature.dineout.favourite;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String entity_id;
    private final int entity_type;
    private final boolean favorite;

    public a(boolean z, String str, int i2) {
        str.getClass();
        this.favorite = z;
        this.entity_id = str;
        this.entity_type = i2;
    }

    public final String a() {
        return this.entity_id;
    }

    public final boolean b() {
        return this.favorite;
    }
}
