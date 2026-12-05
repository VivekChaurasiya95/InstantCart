package io.ktor.http;

import androidx.compose.foundation.lazy.layout.v0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f86202c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i2) {
        super(8);
        this.f86202c = i2;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public void H(String str) {
        switch (this.f86202c) {
            case 0:
                str.getClass();
                List list = p.f86203a;
                int i2 = 0;
                int i3 = 0;
                while (i2 < str.length()) {
                    char cCharAt = str.charAt(i2);
                    int i4 = i3 + 1;
                    if (Intrinsics.f(cCharAt, 32) <= 0 || StringsKt.L("\"(),/:;<=>?@[\\]{}", cCharAt)) {
                        StringBuilder sbV = defpackage.w.v("Header name '", str, "' contains illegal character '");
                        sbV.append(str.charAt(i3));
                        sbV.append("' (code ");
                        throw new IllegalHeaderNameException(defpackage.w.o(sbV, str.charAt(i3) & 255, ')'));
                    }
                    i2++;
                    i3 = i4;
                }
                return;
            default:
                super.H(str);
                return;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public void I(String str) {
        switch (this.f86202c) {
            case 0:
                str.getClass();
                str.getClass();
                List list = p.f86203a;
                int i2 = 0;
                int i3 = 0;
                while (i2 < str.length()) {
                    char cCharAt = str.charAt(i2);
                    int i4 = i3 + 1;
                    if (Intrinsics.f(cCharAt, 32) < 0 && cCharAt != '\t') {
                        StringBuilder sbV = defpackage.w.v("Header value '", str, "' contains illegal character '");
                        sbV.append(str.charAt(i3));
                        sbV.append("' (code ");
                        throw new IllegalHeaderValueException(defpackage.w.o(sbV, str.charAt(i3) & 255, ')'));
                    }
                    i2++;
                    i3 = i4;
                }
                return;
            default:
                super.I(str);
                return;
        }
    }
}
