package in.swiggy.android.tejas.commons.error;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends s {

    @NotNull
    private final String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str) {
        super(null, null);
        str.getClass();
        this.message = str;
    }

    public final String a() {
        return this.message;
    }
}
