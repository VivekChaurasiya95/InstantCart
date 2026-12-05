package in.swiggy.android.commons.validation;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {
    public final ArrayList b;

    public d() {
        super(null);
        this.b = new ArrayList();
    }

    @Override // in.swiggy.android.commons.validation.a
    public final String a() {
        return this.f32045a;
    }

    @Override // in.swiggy.android.commons.validation.a
    public final boolean b(Object obj) {
        for (a aVar : this.b) {
            if (!aVar.b(obj)) {
                this.f32045a = aVar.a();
                return false;
            }
        }
        this.f32045a = null;
        return true;
    }

    public final void c(a... aVarArr) {
        Collections.addAll(this.b, aVarArr);
    }
}
