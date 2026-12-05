package in.swiggy.android.tejas.transformer;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c transformer;

    @NotNull
    private final in.swiggy.android.tejas.validator.a validator;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.validator.a aVar) {
        this.transformer = cVar;
        this.validator = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        if (this.validator.a(obj)) {
            return this.transformer.transform(obj);
        }
        return null;
    }
}
