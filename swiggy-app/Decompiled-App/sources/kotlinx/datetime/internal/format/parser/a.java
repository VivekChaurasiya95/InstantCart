package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f88374c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f88375d;

    public a(String str) {
        super(Integer.valueOf(str.length()), "the predefined string ".concat(str));
        this.f88375d = str;
    }

    @Override // kotlinx.datetime.internal.format.parser.c
    public final e a(String str, int i2, int i3, Object obj) {
        int i4 = this.f88374c;
        Object obj2 = this.f88375d;
        switch (i4) {
            case 0:
                String str2 = (String) obj2;
                if (Intrinsics.e(str.subSequence(i2, i3).toString(), str2)) {
                    return null;
                }
                return new com.google.common.base.k(str2, 4);
            default:
                int i5 = i3 - i2;
                int i6 = 1;
                if (i5 < 1) {
                    return new com.airbnb.lottie.parser.l(i6, 6);
                }
                int i7 = 9;
                if (i5 > 9) {
                    return new com.airbnb.lottie.parser.l(i7, 7);
                }
                kotlinx.datetime.internal.format.q qVar = (kotlinx.datetime.internal.format.q) obj2;
                int iCharAt = 0;
                while (i2 < i3) {
                    iCharAt = (iCharAt * 10) + (str.charAt(i2) - '0');
                    i2++;
                }
                Object objB = qVar.b(obj, new kotlinx.datetime.internal.a(iCharAt, i5));
                if (objB == null) {
                    return null;
                }
                return new in.swiggy.dls.dodigitalmenu.databinding.f(objB);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(kotlinx.datetime.internal.format.q qVar, String str) {
        super(null, str);
        qVar.getClass();
        str.getClass();
        this.f88375d = qVar;
    }
}
