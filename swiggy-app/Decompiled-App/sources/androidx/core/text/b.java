package androidx.core.text;

import android.text.SpannableStringBuilder;
import androidx.appcompat.app.t0;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f9847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f9848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f9849e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9850a;

    static {
        t0 t0Var = f.f9856c;
        b = Character.toString((char) 8206);
        f9847c = Character.toString((char) 8207);
        f9848d = new b(false);
        f9849e = new b(true);
    }

    public b(boolean z) {
        t0 t0Var = f.f9855a;
        this.f9850a = z;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        a aVar = new a(charSequence);
        aVar.f9845c = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = aVar.f9845c;
            if (i5 < aVar.b && i2 == 0) {
                CharSequence charSequence2 = aVar.f9844a;
                char cCharAt = charSequence2.charAt(i5);
                aVar.f9846d = cCharAt;
                boolean zIsHighSurrogate = Character.isHighSurrogate(cCharAt);
                int i6 = aVar.f9845c;
                if (zIsHighSurrogate) {
                    int iCodePointAt = Character.codePointAt(charSequence2, i6);
                    aVar.f9845c = Character.charCount(iCodePointAt) + aVar.f9845c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    aVar.f9845c = i6 + 1;
                    char c2 = aVar.f9846d;
                    directionality = c2 < 1792 ? a.f9843e[c2] : Character.getDirectionality(c2);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i4 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i4++;
                                i3 = -1;
                                continue;
                            case 16:
                            case 17:
                                i4++;
                                i3 = 1;
                                continue;
                            case 18:
                                i4--;
                                i3 = 0;
                                continue;
                        }
                    }
                } else if (i4 == 0) {
                    return -1;
                }
                i2 = i4;
            }
        }
        if (i2 != 0) {
            if (i3 == 0) {
                while (aVar.f9845c > 0) {
                    switch (aVar.a()) {
                        case 14:
                        case 15:
                            if (i2 == i4) {
                                return -1;
                            }
                            i4--;
                            break;
                        case 16:
                        case 17:
                            if (i2 == i4) {
                                return 1;
                            }
                            i4--;
                            break;
                        case 18:
                            i4++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                return i3;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        a aVar = new a(charSequence);
        aVar.f9845c = aVar.b;
        int i2 = 0;
        while (true) {
            int i3 = i2;
            while (aVar.f9845c > 0) {
                byte bA = aVar.a();
                if (bA == 0) {
                    if (i2 == 0) {
                        return -1;
                    }
                    if (i3 == 0) {
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i2 == 0) {
                        return 1;
                    }
                    if (i3 == 0) {
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i3 == i2) {
                                return -1;
                            }
                            i2--;
                            break;
                        case 16:
                        case 17:
                            if (i3 == i2) {
                                return 1;
                            }
                            i2--;
                            break;
                        case 18:
                            i2++;
                            break;
                        default:
                            if (i3 != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    public final SpannableStringBuilder c(CharSequence charSequence) {
        String str;
        t0 t0Var = f.f9856c;
        if (charSequence == null) {
            return null;
        }
        boolean zP = t0Var.p(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean zP2 = (zP ? f.b : f.f9855a).p(charSequence.length(), charSequence);
        String str2 = "";
        String str3 = f9847c;
        String str4 = b;
        boolean z = this.f9850a;
        if (z || !(zP2 || a(charSequence) == 1)) {
            str = (!z || (zP2 && a(charSequence) != -1)) ? "" : str3;
        } else {
            str = str4;
        }
        spannableStringBuilder.append((CharSequence) str);
        if (zP != z) {
            spannableStringBuilder.append(zP ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zP3 = (zP ? f.b : f.f9855a).p(charSequence.length(), charSequence);
        if (!z && (zP3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z && (!zP3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
