package in.swiggy.android.tejas.im.feature;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    public static final b Companion = new b(0);
    public static final int OK_STATUS_CODE = 0;

    @NotNull
    private final IInstamartApi instamartApi;

    public g(IInstamartApi iInstamartApi) {
        iInstamartApi.getClass();
        this.instamartApi = iInstamartApi;
    }

    public final d a() {
        return new d(this.instamartApi.clearInstamartCart());
    }

    public final f b() {
        return new f(this.instamartApi.getInstamartCart(null));
    }
}
