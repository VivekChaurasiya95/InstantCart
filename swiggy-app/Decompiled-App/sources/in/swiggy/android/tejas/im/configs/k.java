package in.swiggy.android.tejas.im.configs;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends d {

    @NotNull
    private final q disabledItemSelectedComms;
    private final int maxSelectableItems;
    private final int maxUsage;

    @NotNull
    private final q maximumItemsSelectedComms;

    @NotNull
    private final String passId;
    private final int validityInDays;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, int i2, int i3, int i4, q qVar, q qVar2) {
        super(0);
        str.getClass();
        this.passId = str;
        this.validityInDays = i2;
        this.maxUsage = i3;
        this.maxSelectableItems = i4;
        this.maximumItemsSelectedComms = qVar;
        this.disabledItemSelectedComms = qVar2;
    }

    public final q b() {
        return this.disabledItemSelectedComms;
    }

    public final int c() {
        return this.maxSelectableItems;
    }

    public final int d() {
        return this.maxUsage;
    }

    public final q e() {
        return this.maximumItemsSelectedComms;
    }

    public final String f() {
        return this.passId;
    }

    public final int g() {
        return this.validityInDays;
    }
}
