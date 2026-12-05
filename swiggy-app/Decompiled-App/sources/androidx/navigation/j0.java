package androidx.navigation;

import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 extends n0 {
    public final Class s;

    public j0(Class cls) {
        super(0, cls);
        if (cls.isEnum()) {
            this.s = cls;
        } else {
            coil.request.f.h(cls, " is not an Enum type.");
            throw null;
        }
    }

    @Override // androidx.navigation.n0, androidx.navigation.o0
    public final String b() {
        return this.s.getName();
    }

    @Override // androidx.navigation.n0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final Enum h(String str) {
        Object obj;
        str.getClass();
        Class cls = this.s;
        Object[] enumConstants = cls.getEnumConstants();
        enumConstants.getClass();
        int length = enumConstants.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i2];
            if (kotlin.text.x.q(((Enum) obj).name(), str, true)) {
                break;
            }
            i2++;
        }
        Enum r3 = (Enum) obj;
        if (r3 != null) {
            return r3;
        }
        StringBuilder sbV = defpackage.w.v("Enum value ", str, " not found for type ");
        sbV.append(cls.getName());
        sbV.append(FilenameUtils.EXTENSION_SEPARATOR);
        throw new IllegalArgumentException(sbV.toString());
    }
}
