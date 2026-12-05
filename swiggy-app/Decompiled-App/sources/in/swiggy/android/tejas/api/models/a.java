package in.swiggy.android.tejas.api.models;

import in.swiggy.android.tejas.api.BaseException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    private final Object extraParams;
    private final Object responseModel;

    public a(BaseException baseException, Object obj) {
        this.extraParams = baseException;
        this.responseModel = obj;
    }

    public final Object a() {
        return this.extraParams;
    }

    public final Object b() {
        return this.responseModel;
    }
}
