package in.swiggy.android.nux.loginsignup.phonenumber;

import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class j extends in.swiggy.android.commons.validation.a {
    public final /* synthetic */ k b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super("");
        this.b = kVar;
    }

    @Override // in.swiggy.android.commons.validation.a
    public final String a() {
        return "";
    }

    @Override // in.swiggy.android.commons.validation.a
    public final boolean b(Object obj) {
        Object next;
        String str = (String) obj;
        k kVar = this.b;
        Integer num = kVar.r2;
        if (num == null || str == null) {
            return false;
        }
        Iterator it = kVar.n2.values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((in.swiggy.android.nux.onboarding.d) next).f60874a != num.intValue());
        in.swiggy.android.nux.onboarding.d dVar = (in.swiggy.android.nux.onboarding.d) next;
        return dVar != null && TextUtils.isDigitsOnly(str) && str.length() <= dVar.f60875c && str.length() >= dVar.f60876d;
    }
}
