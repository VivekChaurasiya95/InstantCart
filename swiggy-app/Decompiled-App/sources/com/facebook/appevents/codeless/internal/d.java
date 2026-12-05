package com.facebook.appevents.codeless.internal;

import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import java.util.Set;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f16010a = new d();

    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e A[Catch: all -> 0x00cf, TRY_LEAVE, TryCatch #5 {all -> 0x00cf, blocks: (B:5:0x000f, B:7:0x0013, B:19:0x0037, B:21:0x0040, B:31:0x005e, B:41:0x007c, B:51:0x0099, B:65:0x00c8, B:49:0x0093, B:39:0x0076, B:29:0x0058, B:17:0x0031, B:11:0x001f, B:14:0x0029, B:44:0x0089, B:34:0x006b, B:24:0x004d, B:54:0x00a5, B:57:0x00af, B:59:0x00b5, B:62:0x00bc), top: B:85:0x000f, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c A[Catch: all -> 0x00cf, TRY_LEAVE, TryCatch #5 {all -> 0x00cf, blocks: (B:5:0x000f, B:7:0x0013, B:19:0x0037, B:21:0x0040, B:31:0x005e, B:41:0x007c, B:51:0x0099, B:65:0x00c8, B:49:0x0093, B:39:0x0076, B:29:0x0058, B:17:0x0031, B:11:0x001f, B:14:0x0029, B:44:0x0089, B:34:0x006b, B:24:0x004d, B:54:0x00a5, B:57:0x00af, B:59:0x00b5, B:62:0x00bc), top: B:85:0x000f, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0099 A[Catch: all -> 0x00cf, TRY_LEAVE, TryCatch #5 {all -> 0x00cf, blocks: (B:5:0x000f, B:7:0x0013, B:19:0x0037, B:21:0x0040, B:31:0x005e, B:41:0x007c, B:51:0x0099, B:65:0x00c8, B:49:0x0093, B:39:0x0076, B:29:0x0058, B:17:0x0031, B:11:0x001f, B:14:0x0029, B:44:0x0089, B:34:0x006b, B:24:0x004d, B:54:0x00a5, B:57:0x00af, B:59:0x00b5, B:62:0x00bc), top: B:85:0x000f, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:57:0x00af A[Catch: all -> 0x00c7, TryCatch #4 {all -> 0x00c7, blocks: (B:54:0x00a5, B:57:0x00af, B:59:0x00b5, B:62:0x00bc), top: B:83:0x00a5, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5 A[Catch: all -> 0x00c7, TryCatch #4 {all -> 0x00c7, blocks: (B:54:0x00a5, B:57:0x00af, B:59:0x00b5, B:62:0x00bc), top: B:83:0x00a5, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final boolean b(View view) {
        boolean z;
        boolean z2;
        TextView textView;
        boolean z3;
        TextView textView2;
        boolean z4;
        TextView textView3;
        String strJ;
        boolean zMatches;
        d dVar = f16010a;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(d.class)) {
            return false;
        }
        try {
            if (!(view instanceof TextView)) {
                return false;
            }
            TextView textView4 = (TextView) view;
            if (set.contains(dVar)) {
                z = false;
            } else {
                try {
                    z = textView4.getInputType() == 128 ? true : textView4.getTransformationMethod() instanceof PasswordTransformationMethod;
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, dVar);
                    z = false;
                }
            }
            if (!z && !dVar.a((TextView) view)) {
                TextView textView5 = (TextView) view;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                    z2 = false;
                    if (!z2) {
                        textView = (TextView) view;
                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                            z3 = false;
                            if (!z3) {
                                textView2 = (TextView) view;
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                                    z4 = false;
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                                            zMatches = false;
                                        } else {
                                            try {
                                                if (textView3.getInputType() == 32) {
                                                    zMatches = true;
                                                } else {
                                                    strJ = e.j(textView3);
                                                    if (strJ != null || strJ.length() == 0) {
                                                        zMatches = false;
                                                    } else {
                                                        zMatches = Patterns.EMAIL_ADDRESS.matcher(strJ).matches();
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                com.facebook.internal.instrument.crashshield.a.a(th2, dVar);
                                            }
                                        }
                                        if (!zMatches) {
                                            return false;
                                        }
                                    }
                                } else {
                                    try {
                                        if (textView2.getInputType() == 3) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                    } catch (Throwable th3) {
                                        com.facebook.internal.instrument.crashshield.a.a(th3, dVar);
                                    }
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strJ = e.j(textView3);
                                            if (strJ != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (!zMatches) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        } else {
                            try {
                                if (textView.getInputType() == 112) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            } catch (Throwable th4) {
                                com.facebook.internal.instrument.crashshield.a.a(th4, dVar);
                            }
                            if (!z3) {
                                textView2 = (TextView) view;
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                                    z4 = false;
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strJ = e.j(textView3);
                                            if (strJ != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (!zMatches) {
                                            return false;
                                        }
                                    }
                                } else {
                                    if (textView2.getInputType() == 3) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strJ = e.j(textView3);
                                            if (strJ != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (!zMatches) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    try {
                        if (textView5.getInputType() == 96) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } catch (Throwable th5) {
                        com.facebook.internal.instrument.crashshield.a.a(th5, dVar);
                    }
                    if (!z2) {
                        textView = (TextView) view;
                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                            z3 = false;
                            if (!z3) {
                                textView2 = (TextView) view;
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                                    z4 = false;
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strJ = e.j(textView3);
                                            if (strJ != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (!zMatches) {
                                            return false;
                                        }
                                    }
                                } else {
                                    if (textView2.getInputType() == 3) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strJ = e.j(textView3);
                                            if (strJ != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (!zMatches) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (textView.getInputType() == 112) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z3) {
                                textView2 = (TextView) view;
                                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                                    z4 = false;
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strJ = e.j(textView3);
                                            if (strJ != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (!zMatches) {
                                            return false;
                                        }
                                    }
                                } else {
                                    if (textView2.getInputType() == 3) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        textView3 = (TextView) view;
                                        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(dVar)) {
                                            zMatches = false;
                                        } else if (textView3.getInputType() == 32) {
                                            zMatches = true;
                                        } else {
                                            strJ = e.j(textView3);
                                            if (strJ != null) {
                                                zMatches = false;
                                            } else {
                                                zMatches = false;
                                            }
                                        }
                                        if (!zMatches) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        } catch (Throwable th6) {
            com.facebook.internal.instrument.crashshield.a.a(th6, d.class);
            return false;
        }
    }

    public final boolean a(TextView textView) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return false;
        }
        try {
            String strReplace = new Regex("\\s").replace(e.j(textView), "");
            int length = strReplace.length();
            if (length >= 12 && length <= 19) {
                int i2 = 0;
                boolean z = false;
                for (int i3 = length - 1; -1 < i3; i3--) {
                    char cCharAt = strReplace.charAt(i3);
                    if (!Character.isDigit(cCharAt)) {
                        return false;
                    }
                    int iDigit = Character.digit((int) cCharAt, 10);
                    if (iDigit < 0) {
                        throw new IllegalArgumentException("Char " + cCharAt + " is not a decimal digit");
                    }
                    if (z && (iDigit = iDigit * 2) > 9) {
                        iDigit = (iDigit % 10) + 1;
                    }
                    i2 += iDigit;
                    z = !z;
                }
                if (i2 % 10 == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return false;
        }
    }
}
