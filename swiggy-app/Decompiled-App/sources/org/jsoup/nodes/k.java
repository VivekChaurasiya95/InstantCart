package org.jsoup.nodes;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f90286a = {',', ';'};
    public static final HashMap b = new HashMap();

    static {
        Entities$EscapeMode entities$EscapeMode = Entities$EscapeMode.xhtml;
        new ThreadLocal();
        Document$OutputSettings$Syntax document$OutputSettings$Syntax = Document$OutputSettings$Syntax.html;
        Charset.forName("UTF8");
    }

    public static void a(Appendable appendable, Entities$EscapeMode entities$EscapeMode, int i2) throws IOException {
        String strNameForCodepoint = entities$EscapeMode.nameForCodepoint(i2);
        if ("".equals(strNameForCodepoint)) {
            appendable.append("&#x").append(Integer.toHexString(i2)).append(';');
        } else {
            appendable.append('&').append(strNameForCodepoint).append(';');
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    /* JADX WARN: Code duplicated, block: B:41:0x0086  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:44:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0094  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x009c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00dc  */
    public static void b(Appendable appendable, String str, f fVar, boolean z, boolean z2, boolean z3) throws IOException {
        String str2;
        char c2;
        int i2;
        Entities$EscapeMode entities$EscapeMode = fVar.f90270a;
        ThreadLocal threadLocal = fVar.f90271c;
        CharsetEncoder charsetEncoderNewEncoder = (CharsetEncoder) threadLocal.get();
        if (charsetEncoderNewEncoder == null) {
            charsetEncoderNewEncoder = fVar.b.newEncoder();
            threadLocal.set(charsetEncoderNewEncoder);
            fVar.f90272d = Entities$CoreCharset.byName(charsetEncoderNewEncoder.charset().name());
        }
        Entities$CoreCharset entities$CoreCharset = fVar.f90272d;
        int length = str.length();
        int iCharCount = 0;
        boolean z4 = false;
        boolean z5 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            boolean zCanEncode = true;
            if (z2) {
                if (!org.jsoup.internal.b.e(iCodePointAt)) {
                    z5 = false;
                    z4 = true;
                    if (iCodePointAt < 65536) {
                        c2 = (char) iCodePointAt;
                        if (c2 != '\"') {
                            if (c2 != '&') {
                                appendable.append("&amp;");
                            } else if (c2 != '<') {
                                if (c2 != '>') {
                                    if (c2 != 160) {
                                        i2 = j.f90285a[entities$CoreCharset.ordinal()];
                                        if (i2 != 1) {
                                            if (i2 != 2) {
                                                zCanEncode = charsetEncoderNewEncoder.canEncode(c2);
                                            }
                                        } else if (c2 >= 128) {
                                            zCanEncode = false;
                                        }
                                        if (zCanEncode) {
                                            appendable.append(c2);
                                        } else {
                                            a(appendable, entities$EscapeMode, iCodePointAt);
                                        }
                                    } else if (entities$EscapeMode != Entities$EscapeMode.xhtml) {
                                        appendable.append("&nbsp;");
                                    } else {
                                        appendable.append("&#xa0;");
                                    }
                                } else if (z) {
                                    appendable.append(c2);
                                } else {
                                    appendable.append("&gt;");
                                }
                            } else if (z) {
                                appendable.append("&lt;");
                            } else {
                                appendable.append("&lt;");
                            }
                        } else if (z) {
                            appendable.append("&quot;");
                        } else {
                            appendable.append(c2);
                        }
                    } else {
                        str2 = new String(Character.toChars(iCodePointAt));
                        if (charsetEncoderNewEncoder.canEncode(str2)) {
                            appendable.append(str2);
                        } else {
                            a(appendable, entities$EscapeMode, iCodePointAt);
                        }
                    }
                } else if ((!z3 || z4) && !z5) {
                    appendable.append(SafeJsonPrimitive.NULL_CHAR);
                    z5 = true;
                }
            } else if (iCodePointAt < 65536) {
                c2 = (char) iCodePointAt;
                if (c2 != '\"') {
                    if (c2 != '&') {
                        appendable.append("&amp;");
                    } else if (c2 != '<') {
                        if (c2 != '>') {
                            if (c2 != 160) {
                                i2 = j.f90285a[entities$CoreCharset.ordinal()];
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        zCanEncode = charsetEncoderNewEncoder.canEncode(c2);
                                    }
                                } else if (c2 >= 128) {
                                    zCanEncode = false;
                                }
                                if (zCanEncode) {
                                    appendable.append(c2);
                                } else {
                                    a(appendable, entities$EscapeMode, iCodePointAt);
                                }
                            } else if (entities$EscapeMode != Entities$EscapeMode.xhtml) {
                                appendable.append("&nbsp;");
                            } else {
                                appendable.append("&#xa0;");
                            }
                        } else if (z) {
                            appendable.append("&gt;");
                        } else {
                            appendable.append(c2);
                        }
                    } else if (z || entities$EscapeMode == Entities$EscapeMode.xhtml) {
                        appendable.append("&lt;");
                    } else {
                        appendable.append(c2);
                    }
                } else if (z) {
                    appendable.append("&quot;");
                } else {
                    appendable.append(c2);
                }
            } else {
                str2 = new String(Character.toChars(iCodePointAt));
                if (charsetEncoderNewEncoder.canEncode(str2)) {
                    appendable.append(str2);
                } else {
                    a(appendable, entities$EscapeMode, iCodePointAt);
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }
}
