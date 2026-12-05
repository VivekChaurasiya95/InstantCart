package in.swiggy.android.nux.login;

import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.commons.validation.a {
    public final /* synthetic */ f b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super("");
        this.b = fVar;
    }

    @Override // in.swiggy.android.commons.validation.a
    public final String a() {
        return "";
    }

    @Override // in.swiggy.android.commons.validation.a
    public final boolean b(Object obj) {
        Character chValueOf;
        Object next;
        String str = (String) obj;
        f fVar = this.b;
        String str2 = (String) fVar.g1.b;
        if (str2 != null && str != null) {
            Iterator it = fVar.x1.values().iterator();
            do {
                chValueOf = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!f.x4(((in.swiggy.android.nux.onboarding.d) next).f60874a).equals(str2));
            in.swiggy.android.nux.onboarding.d dVar = (in.swiggy.android.nux.onboarding.d) next;
            if (dVar != null) {
                for (int i2 = 0; i2 < str.length(); i2++) {
                    char cCharAt = str.charAt(i2);
                    if (!Character.isDigit(cCharAt)) {
                        chValueOf = Character.valueOf(cCharAt);
                        break;
                    }
                }
                if (chValueOf == null && str.length() <= dVar.f60875c && str.length() >= dVar.f60876d) {
                    return true;
                }
            }
        }
        return false;
    }
}
