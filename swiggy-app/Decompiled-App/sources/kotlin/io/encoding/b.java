package kotlin.io.encoding;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f87396f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f87397g = {13, 10};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f87398a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f87399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Base64$PaddingOption f87400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f87401e;

    static {
        Base64$PaddingOption base64$PaddingOption = Base64$PaddingOption.PRESENT;
        new b(true, false, -1, base64$PaddingOption);
        new b(false, true, 76, base64$PaddingOption);
        new b(false, true, 64, base64$PaddingOption);
    }

    public b(boolean z, boolean z2, int i2, Base64$PaddingOption base64$PaddingOption) {
        this.f87398a = z;
        this.b = z2;
        this.f87399c = i2;
        this.f87400d = base64$PaddingOption;
        if (z && z2) {
            com.google.gson.internal.c.t("Failed requirement.");
            throw null;
        }
        this.f87401e = i2 / 4;
    }

    public final int a(int i2) {
        int i3 = i2 / 3;
        int i4 = i2 % 3;
        int i5 = 4;
        int i6 = i3 * 4;
        if (i4 != 0) {
            Base64$PaddingOption base64$PaddingOption = Base64$PaddingOption.PRESENT;
            Base64$PaddingOption base64$PaddingOption2 = this.f87400d;
            if (base64$PaddingOption2 != base64$PaddingOption && base64$PaddingOption2 != Base64$PaddingOption.PRESENT_OPTIONAL) {
                i5 = i4 + 1;
            }
            i6 += i5;
        }
        if (i6 < 0) {
            com.google.gson.internal.c.t("Input is too big");
            return 0;
        }
        if (this.b) {
            i6 += ((i6 - 1) / this.f87399c) * 2;
        }
        if (i6 >= 0) {
            return i6;
        }
        com.google.gson.internal.c.t("Input is too big");
        return 0;
    }
}
